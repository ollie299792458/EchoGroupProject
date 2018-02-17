package uk.ac.cam.cl.part1b.groupproject.echo.energybudget;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

/**
 * Created by henrymattinson on 17/02/2018.
 */

public class Analytics {

    public UserData userData;

    private boolean badge1Computed;
    private boolean badge1;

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



    public void checkAppliance(int applianceTypeID) {
        if (applianceTypeID == 1010101010) {
            checkFridge();
        }
    }

    /* Returns the percentage change in energy usage since last week
    Less than 0 if energy saved
    */
    public double percentageChangeTotal(int timeUnit) {
        UserData.TimeUnit unit = userData.timeUnitFromId.get(timeUnit);
        //Use Vlad's data call
        return(percentageChange(userData.getTotalUsage().get(unit)));
    }

    public double percentageChangeAppliance(int applianceID, int timeUnit) {
        UserData.TimeUnit unit = userData.timeUnitFromId.get(timeUnit);
        //Use Vlad's data call
        return(percentageChange(userData.getAppliance(applianceID).getData().get(unit)));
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
}
