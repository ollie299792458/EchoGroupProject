package uk.ac.cam.cl.part1b.groupproject.echo.energybudget.fragments.tips;

import android.support.annotation.NonNull;

import java.io.Serializable;
import java.util.Comparator;

/**
 * Created by oliver on 13/02/18.
 *
 * Basic data class for tips to be displayed, to complement the database
 */
public class Tip implements Comparable<Tip>, Serializable {
    private String title = "";
    private String description = "";
    private boolean done;
    private int importance;
    private TipType type;
    private int applianceId;

    public Tip(String title, String description, boolean done, int importance, TipType type, int applianceId) {
        this.title = title;
        this.description = description;
        this.done = done;
        this.importance = importance;
        this.type = type;
        this.applianceId = applianceId;
    }

    @Deprecated
    public Tip(String title, String description, boolean done, int importance, TipType type) {
        this.title = title;
        this.description = description;
        this.done = done;
        this.importance = importance;
        this.type = type;
    }

    @Deprecated
    public Tip(String title, String description, boolean ignored, boolean done, int importance, TipType type) {
        this.title = title;
        this.description = description;
        this.done = done;
        this.importance = importance;
        this.type = type;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }

    @Deprecated //always returns false
    public boolean isIgnored() {
        return false;
    }

    public int getImportance() {
        return importance;
    }

    public void setImportance(int importance) {
        this.importance = importance;
    }

    /**
     * Imposes an order on lists
     * Not Done or Ignored
     * Done
     * Ignored
     *
     * Ties are broken by importance (higher at top), followed by title (alphabetically first at top)
     *
     * @param o tip to compare to
     * @return
     */
    @Override
    public int compareTo(@NonNull Tip o) {
        Tip tip1 = this;
        Tip tip2 = o;
        int less = 1;
        int more = -1;
        if (tip1.isDone() && !tip2.isDone()) {
            return less;
        } else if (!tip1.isDone() && tip2.isDone()) {
            return more;
        } else {
            if (tip1.isIgnored() && !tip2.isIgnored()) {
                return less;
            } else if (!tip1.isIgnored() && tip2.isIgnored()) {
                return more;
            } else {
                if (tip1.isDone() && tip2.isIgnored()) {
                    return less;
                }
                if (tip1.isIgnored() && tip2.isDone()) {
                    return more;
                }
                if (tip1.getImportance() > tip2.getImportance()) {
                    return more;
                }
                if (tip2.getImportance() > tip1.getImportance()) {
                    return less;
                }
                return tip1.getTitle().compareTo(tip2.getTitle());
            }
        }
    }

    @Override
    public boolean equals(Object t) {
        if (t instanceof  Tip) {
            if (((Tip) t).type == TipType.UPGRADE && type == TipType.UPGRADE) {
                if (applianceId == ((Tip) t).applianceId) {
                    return true;
                }
            }
            if (type == TipType.ADVICE && ((Tip) t).type == TipType.ADVICE) {
                if (applianceId == ((Tip) t).applianceId) {
                    return true;
                }
            }
        }
        return false;
    }

    public TipType getType() {
        return type;
    }

    public void setType(TipType type) {
        this.type = type;
    }

    public int getApplianceId() {
        return applianceId;
    }

    public void setApplianceId(int applianceId) {
        this.applianceId = applianceId;
    }
}
