package uk.ac.cam.cl.part1b.groupproject.echo.energybudget;

import android.util.SparseArray;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

import uk.ac.cam.cl.part1b.groupproject.echo.energybudget.fragments.tips.TipsFragment;

/**
 * Created by henrymattinson on 17/02/2018.
 */

public class Analytics {

    public UserData userData;
    private static SparseArray<Double> efficiencyBenchmark = new SparseArray<>();
    private static SparseArray<Double> usagePercentageIncreases = new SparseArray<>();

    private static SparseArray<TimeUnit> deviceUseTime = new SparseArray<>();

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
    private boolean badge1;

    private ApplianceData appDataCache;

    public Analytics(UserData userData) {
        this.userData = userData;
        this.badge1Computed = false;
    }

    /* Badges checks
    * Badges class calls the check badge function for each badge */

    public boolean checkBadge1() {
        if (this.badge1Computed) {
            return this.badge1;
        }
        // Calculate Badge1

        this.badge1 = true;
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
        //TODO: Make this actually compatable
        appDataCache.getRange(TimeUnit.HOUR, System.currentTimeMillis()/1000, 12, result -> {
            // find average from last 12 hours
            double hourlyUsage = 0;
            //sum the amounts in the returned array
            for (int i: result.values()) {
                hourlyUsage += i;
            }
            //divide by the total number of hours
            hourlyUsage = hourlyUsage/result.values().size;
            //compare with benchmark
            double applianceComparisonEfficiency = this.efficiencyBenchmark.get(applianceTypeID)/hourlyUsage;
            // TODO: Put in application efficiencies;
        });
    }

    //Compare to past usage
    public void checkForIncreasedUsage(int applianceTypeID) {
        //TODO:MAke this compatable
//        appDataCache.getRecentUsage(TimeUnit.DAY, System.currentTimeMillis()/1000, 28, result -> {
//            double oldUsage = 0;
//            double newUsage = 0;
//            //comparing last week with the 3 weeks before it
//            for (int i=0; i<28; i++) {
//                if (i<21) {
//                    oldUsage += result[i];
//                }
//                else {
//                    newUsage += result[i];
//                }
//            }
//            oldUsage = oldUsage/3;
//            newUsage = newUsage;
//
//            //check if there has been a significant increase
//            if (newUsage/oldUsage > usagePercentageIncreases.get(applianceTypeID)) {
//                //TODO: make a new tip
//            }
//        });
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
        return 0.0;
    }

    private double percentageChange(Map<Integer, Double> times) {
        if(times.size() > 1) {
            TreeMap<Integer, Double> keys = new TreeMap<>(times);
            int stamp = keys.lastKey();
            double thisWeek = keys.get(stamp);
            double lastWeek = keys.get(keys.lowerKey(stamp));

            return ((thisWeek/lastWeek - 1)*100);
        }
        return 0.0;
    }

    public int getNumUsage(int applianceID, int timeframe) {
        return 0;
    }
}
