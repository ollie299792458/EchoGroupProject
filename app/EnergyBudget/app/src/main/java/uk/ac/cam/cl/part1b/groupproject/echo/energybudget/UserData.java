package uk.ac.cam.cl.part1b.groupproject.echo.energybudget;

import android.os.Build;
import android.support.annotation.RequiresApi;

import android.util.Log;
import android.util.SparseArray;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Locale;
import java.util.function.Consumer;

import java.util.Map;

public class UserData {
    private static String TAG = "UserData";
    // Global access to the main user data
    private static UserData user = null;

    public static final String CUSTOMER = "0055_UK00000008";

    /**
     * Returns the user is it exists or null otherwise
     * @return
     */
    public static UserData getUserSync() {
        return user;
    }

    public static void getUser(Consumer<UserData> callback) {
        if (user == null) {
            ApiRequestTask task = new ApiRequestTask(userObj -> {
                try {
                    user = new UserData(userObj);
                    callback.accept(user);
                    user.populateUsageData();
                } catch (JSONException e) {
                    Log.w(TAG, "Failed to parse user data.");
                }
            }, e -> {
                Log.w(TAG, "Failed to parse user data.");
            });

            String queryString = String.format(Locale.US,
                    "https://api.energybudget.co.uk/get_customer?" +
                            "customer=%s", CUSTOMER);
            // TODO: remove hardcoded bits
            try {
                URL url = new URL(queryString);
                task.execute(url);
            } catch (MalformedURLException e) {
                Log.w(TAG, e.getMessage());
                e.printStackTrace();
            }
            return;
        }
        callback.accept(user);
    }

    public enum TimeUnit { SEC, MIN, HALFHOUR, HOUR, DAY, WEEK, MONTH, YEAR }

    public static final SparseArray<TimeUnit> timeUnitFromId;
    public static final HashMap<TimeUnit, Integer> timeUnitToSec;

    static {
        timeUnitFromId = new SparseArray<>();
        timeUnitFromId.put(10, TimeUnit.SEC);
        timeUnitFromId.put(20, TimeUnit.MIN);
        timeUnitFromId.put(25, TimeUnit.HALFHOUR);
        timeUnitFromId.put(30, TimeUnit.HOUR);
        timeUnitFromId.put(40, TimeUnit.DAY);
        timeUnitFromId.put(45, TimeUnit.WEEK); // Not in database but we might need it
        timeUnitFromId.put(50, TimeUnit.MONTH);
        timeUnitFromId.put(60, TimeUnit.YEAR);

        timeUnitToSec = new HashMap<>();
        timeUnitToSec.put(TimeUnit.SEC, 1);
        timeUnitToSec.put(TimeUnit.MIN, 60);
        timeUnitToSec.put(TimeUnit.HALFHOUR, timeUnitToSec.get(TimeUnit.MIN) * 30);
        timeUnitToSec.put(TimeUnit.HOUR, timeUnitToSec.get(TimeUnit.MIN) * 60);
        timeUnitToSec.put(TimeUnit.DAY, timeUnitToSec.get(TimeUnit.HOUR) * 24);
        timeUnitToSec.put(TimeUnit.WEEK, timeUnitToSec.get(TimeUnit.DAY) * 7);
        timeUnitToSec.put(TimeUnit.MONTH, timeUnitToSec.get(TimeUnit.DAY) * 31); // round up
        timeUnitToSec.put(TimeUnit.YEAR, timeUnitToSec.get(TimeUnit.DAY) * 366); // round up
    }

    public String customerId;
    public String postcode; // Only the first 4 digits provided

    private SparseArray<ApplianceData> appliances;
    private HashMap<TimeUnit, HashMap<Integer, Double>> totalUsage = new HashMap<>();

    /**
     * @param json CM customer json
     * @throws JSONException if any of the required field are missing in the Json
     */
    UserData(JSONObject json) throws JSONException {
        customerId = json.getString("customer");
        postcode = json.getString("postcode");

        JSONArray meters = json.getJSONArray("meters");
        int len = meters.length();

        appliances = new SparseArray<>();
        for (int i = 0; i < len; i += 1) {
            JSONObject meter = meters.getJSONObject(i);
            ApplianceData appliance = new ApplianceData(meter);
            appliances.put(appliance.getId(), appliance);
        }

        for (TimeUnit t : TimeUnit.values()) {
            totalUsage.put(t, new HashMap<>());
        }
    }

    /**
     * Will query populate the data we are most likely to use
     */
    public void populateUsageData() {
        cacheRecentUsage(TimeUnit.MIN, 120);
        cacheRecentUsage(TimeUnit.HOUR, 48);
        cacheRecentUsage(TimeUnit.DAY, 60);
        cacheRecentUsage(TimeUnit.MONTH, 12);
        cacheRecentUsage(TimeUnit.YEAR, 2);
    }

    /**
     * Will query for a range of time units, ending now
     * TODO: will ignore WEEKLY. implement if needed
     * @param unit TimeUnit for which to pull data.
     * @param numUnits how many units back to fetch(note API limitations)
     */
    private void cacheRecentUsage(TimeUnit unit, int numUnits) {
        cacheUsageRange(unit, (int) (System.currentTimeMillis() / 1000), numUnits);
    }

    private void cacheUsageRange(TimeUnit unit, int endTime, int numUnits) {
        if (unit == TimeUnit.WEEK) return;

        int timeUnitId = timeUnitFromId.keyAt(timeUnitFromId.indexOfValue(unit));

        int unitSecs = timeUnitToSec.get(unit);

        int sts = endTime - (unitSecs * numUnits);
        int ets = endTime + 1;

        String queryString = String.format(Locale.US,
                "https://api.energybudget.co.uk/observed_data?" +
                        "customer=%s&sts=%d&ets=%d&time_units=%d", CUSTOMER, sts, ets, timeUnitId);

        try {
            URL url = new URL(queryString);
            ApiRequestTask task = new ApiRequestTask(dataObj -> {
                try {
                    updateData(dataObj);
                } catch (JSONException e) {
                    Log.w(TAG, "Invalid Json received.");
                    Log.w(TAG, e.getMessage());
                }
            }, e -> {});
            task.execute(url);
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
    }
    /**
     * @param applianceID
     * @return the ApplianceData, or null if id is invalid
     */
    public ApplianceData getAppliance(int applianceID) {
        return appliances.get(applianceID);
    }

    public HashMap<TimeUnit, HashMap<Integer, Double>> getTotalUsage() { return totalUsage; }

    private int[] convertJsonIntArray(JSONArray json) throws JSONException {
        int len = json.length();

        int[] result = new int[len];
        for (int i = 0; i < len; i += 1) {
            result[i] = json.getInt(i);
        }
        return result;
    }

    private double[] convertJsonDoubleArray(JSONArray json) throws JSONException {
        int len = json.length();

        double[] result = new double[len];
        for (int i = 0; i < len; i += 1) {
            result[i] = json.getDouble(i);
        }
        return result;
    }

    private HashMap<Integer, Double> buildUsageMap(int[] timestamps, double[] powers) throws JSONException {
        if (powers.length != timestamps.length) {
            throw new JSONException("Timestamps and data do not match.");
        }

        HashMap<Integer, Double> usage = new HashMap<>();
        for (int l = 0; l < powers.length; l += 1) {
            usage.put(timestamps[l], powers[l]);
        }
        return usage;
    }

    @RequiresApi(api = Build.VERSION_CODES.N)
    public void updateData(JSONObject json) throws JSONException {
        JSONArray data = json.getJSONArray("data");
        int dataLen = data.length();

        // I don't know why this is an array
        for (int i = 0; i < dataLen; i += 1) {
            JSONObject datum = data.getJSONObject(i);

            TimeUnit unit = timeUnitFromId.get(datum.getInt("time_unit_id"));
            int[] timestamps = convertJsonIntArray(datum.getJSONArray("timestamps"));

            JSONArray types = datum.getJSONArray("appliance_types");
            int typesLen = types.length();

            for (int j = 0; j < typesLen; j += 1) {
                JSONObject type = types.getJSONObject(j);

                JSONArray appliances = type.getJSONArray("appliances");
                int appliancesLen = appliances.length();

                for (int k = 0; k < appliancesLen; k += 1) {
                    JSONObject appliance = appliances.getJSONObject(k);

                    int applianceId = appliance.getInt("appliance_id");
                    if (this.appliances.indexOfKey(applianceId) < 0) {
                        Log.w(TAG, "Unrecognised appliance id. Skipping.");
                        continue;
                    }

                    double[] powers = convertJsonDoubleArray(appliance.getJSONArray("powers"));

                    HashMap<Integer, Double> usage = buildUsageMap(timestamps, powers);

                    this.appliances.get(applianceId).updateData(unit, usage);
                }
            }

            double[] totalPowers = convertJsonDoubleArray(datum.getJSONArray("root_powers"));
            HashMap<Integer, Double> totalMap = buildUsageMap(timestamps, totalPowers);

            this.totalUsage.get(unit).putAll(totalMap);
        }
    }

//    public void getUsageRange(TimeUnit timeUnit, int endTime, int numUnits, Consumer<double[]> callback) {
//        boolean isCached = true;
//
//        int startTime = endTime - numUnits *
//        for (int t = endTime - numUnits * )
//    }

    public Map<Integer, Double> percentageChangeAppliance(int timeUnit) {
        return null;
    }
}
