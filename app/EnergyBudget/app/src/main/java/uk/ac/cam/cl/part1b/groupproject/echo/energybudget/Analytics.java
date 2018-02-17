package uk.ac.cam.cl.part1b.groupproject.echo.energybudget;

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

}
