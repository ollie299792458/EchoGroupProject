package uk.ac.cam.cl.part1b.groupproject.echo.energybudget.fragments.tips;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import android.content.Context;
import android.widget.ListView;

/**
 * Created by henrymattinson on 20/02/2018.
 * Updated by oliver on 26/02/2018
 */

public class TipDatabase {

    private transient Context context;
    private List<Tip> upgrades, advice;
    private Map<Integer,Double> applianceEfficiencies;
    private static final String FILENAME = "data.tipdatabase";
    // Singleton instance
    private static TipDatabase instance;
    //TODO: Automatic update after a certain time

    //Constructor
    private TipDatabase(Context context) {
        this.context = context;
        this.upgrades = new LinkedList<>();
        this.advice = new LinkedList<>();
        this.applianceEfficiencies = new HashMap<>();
    }

    // May return null
    public static synchronized TipDatabase getInstance() {
        return TipDatabase.instance;
    }

    public static synchronized TipDatabase getInstance(Context context) {
        if(TipDatabase.instance == null) TipDatabase.instance = new TipDatabase(context);
        return TipDatabase.instance;
    }

    //Adding tips
    public void addTip(Tip t) {
        if (t.getType()==TipType.UPGRADE) {
            upgrades.add(t);
        } else if (t.getType()==TipType.ADVICE) {
            advice.add(t);
        }
    }

    //Getting tips
    public List<Tip> getAllTips() {
        List<Tip> tips = new LinkedList<>();
        tips.addAll(upgrades);
        tips.addAll(advice);
        return tips;
    }

    public List<Tip> getAdvice() {
        return this.advice;
    }

    public List<Tip> getUpgrades() {
        return this.upgrades;
    }

    //Get tips that are neither complete nor ignored, use getIncomplete(List<Tip> tips) instead
    @Deprecated
    public List<Tip> getIncompleteTips() {
        List<Tip> incompleteTips = new ArrayList<>();
        List<Tip> tips = getAllTips();
        for (Tip t : tips) {
            if (!(t.isDone()) && !(t.isIgnored())){
                incompleteTips.add(t);
            }
        }
        return incompleteTips;
    }

    public List<Tip> getIncomplete(List<Tip> tips) {
        List<Tip> incompleteTips = new ArrayList<>();
        for (Tip t : tips) {
            if (!(t.isDone()) && !(t.isIgnored())){
                incompleteTips.add(t);
            }
        }
        return incompleteTips;
    }

    //APPLICATION EFFICIENCIES

    public void addEfficiency(int appID, double effiecencyComp) {
        applianceEfficiencies.put(appID,effiecencyComp);
    }

    //May need adjusting if values are not present
    public double getApplianceEfficiency(int appID) {
        return applianceEfficiencies.get(appID);
    }

    /* DISK */

    public void writeInstanceToDisk() throws IOException {
        FileOutputStream f = context.openFileOutput(FILENAME, Context.MODE_PRIVATE);
        ObjectOutputStream o = new ObjectOutputStream(f);

        // Write objects to file
        o.writeObject( this );

        o.close();
        f.close();
    }

    public void readInstanceFromDisk() throws IOException, ClassNotFoundException {
        FileInputStream fi = context.openFileInput( FILENAME );
        ObjectInputStream oi = new ObjectInputStream(fi);

        // Read objects
        TipDatabase tipDB = (TipDatabase) oi.readObject();

//        this.id = ball1.getId();


        oi.close();
        fi.close();
    }

    /* DISK END */
}
