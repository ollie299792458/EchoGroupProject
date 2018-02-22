package uk.ac.cam.cl.part1b.groupproject.echo.energybudget;

import android.util.SparseArray;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.HashMap;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.stream.Collectors;

import uk.ac.cam.cl.part1b.groupproject.echo.energybudget.fragments.tips.TipsFragment;

/**
 * Created by henrymattinson on 17/02/2018.
 */

public class Analytics {

    public UserData userData;
    private static SparseArray<Double> efficiencyBenchmark = new SparseArray<>();
    private static SparseArray<Double> usagePercentageIncreases = new SparseArray<>();

    private static HashMap<TimeUnit, TreeMap<Integer, Double>> percentageUsage = new HashMap<>();
    private static SparseArray<TimeUnit> deviceUseTime = new SparseArray<>();
    private static double threshold = 0.5;
    private static Integer lastCalculated = null;

    private static int[] applianceIDs = {5,6,8,9,15,16,20,24,28,30,31,33,34,35,36,37,41,42,43,44,304};

    static {
        deviceUseTime.put(5, TimeUnit.HOUR);
        deviceUseTime.put(6, TimeUnit.MIN);
        deviceUseTime.put(8, TimeUnit.HOUR);
        deviceUseTime.put(9, TimeUnit.MIN);
        deviceUseTime.put(15, TimeUnit.MIN);
        deviceUseTime.put(16, TimeUnit.HALFHOUR);
        deviceUseTime.put(20, TimeUnit.MIN);
        deviceUseTime.put(24, TimeUnit.MONTH);
        deviceUseTime.put(28, TimeUnit.MIN);
        deviceUseTime.put(30, TimeUnit.HALFHOUR);
        deviceUseTime.put(31, TimeUnit.MIN);
        deviceUseTime.put(33, TimeUnit.HALFHOUR);
        deviceUseTime.put(34, TimeUnit.HOUR);
        deviceUseTime.put(35, TimeUnit.HOUR);
        deviceUseTime.put(36, TimeUnit.HOUR);
        deviceUseTime.put(37, TimeUnit.MIN);
        deviceUseTime.put(41, TimeUnit.HOUR);
        deviceUseTime.put(42, TimeUnit.HOUR);
        deviceUseTime.put(43, TimeUnit.HOUR);
        deviceUseTime.put(44, TimeUnit.MONTH);
        deviceUseTime.put(304, TimeUnit.HALFHOUR);

        for (int i : applianceIDs) {
            //TODO: make this actual sensible amounts of data
            efficiencyBenchmark.put(i,10.0);
            usagePercentageIncreases.put(i,1.3);
        }
    }

    private boolean badge1Computed;
    //badge state as integers to indicate levels for house badges
    private int badge1;

    private ApplianceData appDataCache;

    public Analytics(UserData userData) {
        this.userData = userData;
        this.badge1Computed = false;
    }

    /* Badges checks
    * Badges class calls the check badge function for each badge */

    public int checkBadge1() {
        if (this.badge1Computed) {
            return this.badge1;
        }
        // Calculate Badge1

        this.badge1 = 1;
        this.badge1Computed = true;
        return this.badge1;
    }

    /* Tips checks */

    //For each appliance carry out the following calculations as appropriate
    // compare to benchmark for efficiency √
    // usage frequency
    // compare to past usage √
    // energy per use

    public void checkAppliance(int applianceTypeID) {
        // See if data for appliance is already cached
        if (this.appDataCache.getId() != applianceTypeID) {
            this.appDataCache = this.userData.getAppliance(applianceTypeID);
        }

        updateEfficiency(applianceTypeID);
        checkForIncreasedUsage(applianceTypeID);
    }

    // returns the efficiency compared to a recommended baseline
    public void updateEfficiency(int applianceTypeID) {
        // Check efficiency
        appDataCache.getRange(TimeUnit.HOUR, TimeUnit.nowSecs(), 12, result -> {
            // find average from last 12 hours
            double hourlyUsage = 0;
            //sum the amounts in the returned array
            for (double i: result.values()) {
                hourlyUsage += i;
            }
            //divide by the total number of hours
            hourlyUsage = hourlyUsage/result.values().size();
            //compare with benchmark
            double applianceComparisonEfficiency = this.efficiencyBenchmark.get(applianceTypeID)/hourlyUsage;
            // TODO: Put in application efficiencies;
        });
    }

    //Compare to past usage
    public void checkForIncreasedUsage(int applianceTypeID) {
        appDataCache.getRange(TimeUnit.DAY, TimeUnit.nowSecs(), 28, result -> {
            double oldUsage = 0;
            double newUsage = 0;
            //comparing last week with the 3 weeks before it
            Object[] values = result.values().toArray();
            for (int i=0; i<28; i++) {
                if (i<21) {
                    oldUsage += (double)values[i];;
                }
                else {
                    newUsage += (double)values[i];
                }
            }
            oldUsage = oldUsage/3;

            //check if there has been a significant increase
            if (newUsage/oldUsage > usagePercentageIncreases.get(applianceTypeID)) {
                //TODO: make a new tip
            }
        });
    }

    /* Returns the percentage change in energy usage since last week
    Less than 0 if energy saved
    */
    public double percentageChangeTotal(int timeUnit) {
        TimeUnit unit = TimeUnit.fromId(timeUnit);
        //TODO: Use Vlad's data call
//        return(percentageChange(userData.getTotalUsage().get(unit)));
        return 0.0;
    }

    public double percentageChangeAppliance(int applianceID, int timeUnit) {
        TimeUnit unit = TimeUnit.fromId(timeUnit);
        //TODO: Use Vlad's data call
//        return(percentageChange(userData.getAppliance(applianceID).getData().get(unit)));
        userData.getRange(unit, (int) System.currentTimeMillis()/1000, 2, result -> {
            double change = percentageChange((TreeMap) result);
        });
        return 0.0;
    }

    private double percentageChange(TreeMap<Integer, Double> times) {
        if(times.size() > 1) {
            int stamp = times.lastKey();
            double thisWeek = times.get(stamp);
            double lastWeek = times.get(times.lowerKey(stamp));

            return ((thisWeek/lastWeek - 1)*100);
        }
        return 0.0;
    }

    /* Calculates the number of usages and the time used for of the
    appliance for the last day */
    public void calculateUsage(int applianceID) {
        ApplianceData app = userData.getAppliance(applianceID);
        int endStamp = (int) System.currentTimeMillis()/1000;
        TimeUnit t = deviceUseTime.get(applianceID);
        TreeMap<Integer, Integer> numUsagesDaily = app.getNumUsagesDaily();
        TreeMap<Integer, Integer> unitUsagesDaily = app.getTimeUsageDaily();
        if(!numUsagesDaily.isEmpty()) {
            if (endStamp > numUsagesDaily.firstKey() + 86400) {
                endStamp = numUsagesDaily.firstKey() + 86400;
            } else {
                return;
            }
        }
        final int end = endStamp;

        userData.getRange(t, endStamp, 86400/TimeUnit.toSec(t), result -> {
            int numUsages = 0;
            int unitUsages = 0;
            Double[] energies = (Double[]) result.values().toArray();
            double appThreshold = threshold*TimeUnit.toSec(t);
            boolean isOn = false;
            if(energies[0] > appThreshold) {
                isOn = true;
                unitUsages++;
            }

            for(int i=1; i<energies.length; i++) {
                if(isOn) {
                    if(energies[i] < appThreshold) isOn = false;
                    else unitUsages++;
                } else {
                    if(energies[i] > appThreshold) {
                        isOn = true;
                        numUsages++;
                        unitUsages++;
                    }
                }
            }

            numUsagesDaily.put(end, numUsages);
            unitUsagesDaily.put(end, unitUsages*TimeUnit.toSec(t));
        });
    }

    /* Returns an estimate of the number of times the device has been used
    for up to a maximum of numDays days returned as a number of uses per day
     */
    public List<Integer> getNumUsage(int applianceID, int numDays) {
        calculateUsage(applianceID);
        ApplianceData app = userData.getAppliance(applianceID);
        List<Integer> usages = new ArrayList<>(app.getNumUsagesDaily().values());
        if(numDays > usages.size()) return usages;
        else { List<Integer> toReturn = usages
                .stream()
                .limit(numDays)
                .collect(Collectors.toList());
            return toReturn;
        }
    }

    /* Returns an estimate of the amount of time the device has been used in seconds
    for up to a maximum of numDays days returned as a list of seconds per day
     */
    public List<Integer> getUnitUsage(int applianceID, int numDays) {
        calculateUsage(applianceID);
        ApplianceData app = userData.getAppliance(applianceID);
        List<Integer> usages = new ArrayList<>(app.getTimeUsageDaily().values());
        if(numDays > usages.size()) return usages;
        else { List<Integer> toReturn = usages
                .stream()
                .limit(numDays)
                .collect(Collectors.toList());
            return toReturn;
        }
    }
}
