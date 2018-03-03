package uk.ac.cam.cl.part1b.groupproject.echo.energybudget.fragments.tips;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import android.content.Context;
import android.util.Log;
import android.util.SparseArray;
import android.widget.ListView;

/**
 * Created by henrymattinson on 20/02/2018.
 * Updated by oliver on 26/02/2018
 */

public class TipDatabase implements Serializable{

    private final List<Tip> upgrades, advice;
    private static final String FILENAME = "data.tipdatabase";
    private static final String TAG = "TipDatabase";
    // Singleton instance
    private static TipDatabase instance;

    //Constructor
    private TipDatabase() {
        this.upgrades = new LinkedList<>();
        this.advice = new LinkedList<>();
    }

    public static synchronized TipDatabase getInstance(Context context) {
        if(TipDatabase.instance == null) {
            TipDatabase.instance = new TipDatabase();
            instance.readInstanceFromDisk(context);
        }
        return TipDatabase.instance;
    }

    public void addTip(Tip t, Context context) {
        addTip(t);
        writeInstanceToDisk(context);
    }

    //Adding tips, use addTips for efficiency
    private void addTip(Tip t) {
        if (t.getType()==TipType.UPGRADE) {
            int i = upgrades.indexOf(t);
            if (i != -1) {
                t.setDone(upgrades.get(i).isDone());
                upgrades.set(i, t);
            } else {
                upgrades.add(t);
            }
        } else if (t.getType()==TipType.ADVICE) {
            int i = advice.indexOf(t);
            if (i != -1) {
                t.setDone(advice.get(i).isDone());
                advice.set(i, t);
            } else {
                advice.add(t);
            }
        }
    }

    public void updateTip(Tip t, boolean done, Context context) {
        t.setDone(done);
        writeInstanceToDisk(context);
    }

    public void addTips(List<Tip> ts, Context context) {
        for (Tip t :ts) {
            addTip(t);
        }
        writeInstanceToDisk(context);
    }

    //it trusts you give it an array of only Upgrade tips
    public void setUpgradeTips(List<Tip> tips, Context context) {
        //todo doesn't properly delete outdated upgrades
        addTips(tips,context);
        Log.v(TAG, "Added "+tips.size()+" upgrade tips");
    }

    //it trusts you give it an array of only Advice tips
    public void setAdviceTips(List<Tip> tips, Context context) {
        addTips(tips,context);
        Log.v(TAG, "Added "+tips.size()+" advice tips");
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

    /* DISK */

    private synchronized void writeInstanceToDisk(Context context)  {
        try {
            FileOutputStream f = context.openFileOutput(FILENAME, Context.MODE_PRIVATE);
            ObjectOutputStream o = new ObjectOutputStream(f);

            // Write objects to file
            o.writeObject(instance);

            o.close();
            f.close();
            Log.v(TAG, "Wrote tips to disk");
        } catch (IOException e) {
            Log.e(TAG, "Failure writing database");
        }
    }

    private synchronized void readInstanceFromDisk(Context context) {
        try {
            FileInputStream fi = context.openFileInput(FILENAME);
            ObjectInputStream oi = new ObjectInputStream(fi);

            // Read objects
            instance = (TipDatabase) oi.readObject();

            oi.close();
            fi.close();
            Log.v(TAG, "Read tips from disk");
        } catch (IOException e) {
            Log.e(TAG, "Failure reading database - could be empty");
        } catch (ClassNotFoundException e) {
            Log.e(TAG , "Corrupt database");
        }
    }

    /* DISK END */
}
