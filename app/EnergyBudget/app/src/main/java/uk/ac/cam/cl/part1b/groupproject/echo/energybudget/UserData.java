package uk.ac.cam.cl.part1b.groupproject.echo.energybudget;


import android.os.Build;
import android.support.annotation.RequiresApi;
import android.util.Log;
import android.util.SparseArray;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class UserData {
    public static UserData user;

    private static String TAG = "UserData";
    public enum TimeUnit { SEC, MIN, HALFHOUR, HOUR, DAY, MONTH, YEAR }
    public static final SparseArray<TimeUnit> timeUnitFromId;
    static {
        timeUnitFromId = new SparseArray<>();
        timeUnitFromId.put(10, TimeUnit.SEC);
        timeUnitFromId.put(20, TimeUnit.MIN);
        timeUnitFromId.put(25, TimeUnit.HALFHOUR);
        timeUnitFromId.put(30, TimeUnit.HOUR);
        timeUnitFromId.put(40, TimeUnit.DAY);
        timeUnitFromId.put(50, TimeUnit.MONTH);
        timeUnitFromId.put(60, TimeUnit.YEAR);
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
    }

    /**
     * @param applianceID
     * @return the ApplianceData, or null if id is invalid
     */
    public ApplianceData getAppliance(int applianceID) {
        return appliances.get(applianceID);
    }

    private int[] convertJsonIntArray(JSONArray json) throws JSONException {
        int len = json.length();

        int[] result = new int[len];
        for (int i = 0; i < len; i += 1) {
            result[i] = json.getInt(i);
        }
        return result;
    }

    // I hate Java, btw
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
            this.totalUsage.computeIfAbsent(unit, k -> new HashMap<>()).putAll(totalMap);
        }
    }

    /* Returns the percentage change in energy usage since last week
       Less than 0 if energy saved
    */
    public double percentageChange(int timeUnit) {
        TimeUnit unit = timeUnitFromId.get(timeUnit);

        HashMap<Integer, Double> times = totalUsage.get(unit);

        if(times.size() > 1) {
            TreeMap<Integer, Double> keys = new TreeMap<>(times);
            int stamp = keys.lastKey();
            double thisWeek = keys.get(stamp);
            double lastWeek = keys.get(keys.lowerKey(stamp));

            return ((thisWeek/lastWeek - 1)*100);
        }
        return 0.0;
    }
}
