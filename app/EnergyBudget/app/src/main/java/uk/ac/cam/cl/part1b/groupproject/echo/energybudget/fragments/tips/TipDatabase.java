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
import android.util.SparseArray;
import android.widget.ListView;

/**
 * Created by henrymattinson on 20/02/2018.
 * Updated by oliver on 26/02/2018
 */

public class TipDatabase {

    private final List<Tip> upgrades, advice;
    private SparseArray<Double> applianceEfficiencies;
    private static final String FILENAME = "data.tipdatabase";
    // Singleton instance
    private static TipDatabase instance;

    //Constructor
    private TipDatabase() {
        this.upgrades = new LinkedList<>();
        this.advice = new LinkedList<>();
        this.applianceEfficiencies = new SparseArray<>();
    }

    public static synchronized TipDatabase getInstance() {
        if(TipDatabase.instance == null) TipDatabase.instance = new TipDatabase();
        return TipDatabase.instance;
    }

    //Adding tips
    public void addTip(Tip t) {
        if (t.getType()==TipType.UPGRADE) {
            synchronized (upgrades) {
                upgrades.add(t);
            }
        } else if (t.getType()==TipType.ADVICE) {
            synchronized (advice) {
                advice.add(t);
            }
        }
    }

    //Getting tips
    @Deprecated
    public List<Tip> getAllTips() {
        List<Tip> tips = new LinkedList<>();
        tips.addAll(upgrades);
        tips.addAll(advice);
        return tips;
    }

    public List<Tip> getAdvice() {
        synchronized (advice) {
            return this.advice;
        }
    }

    public List<Tip> getUpgrades() {
        synchronized (upgrades) {
            return this.upgrades;
        }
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

    public void writeInstanceToDisk(Context context) throws IOException {
        FileOutputStream f = context.openFileOutput(FILENAME, Context.MODE_PRIVATE);
        ObjectOutputStream o = new ObjectOutputStream(f);

        // Write objects to file
        o.writeObject( this );

        o.close();
        f.close();
    }

    public void readInstanceFromDisk(Context context) throws IOException, ClassNotFoundException {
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
