package uk.ac.cam.cl.part1b.groupproject.echo.energybudget.fragments.tips;

/**
 * Created by oliver on 13/02/18.
 */

public class Tip {
    private String title = "";
    private String description = "";
    private boolean ignored;
    private boolean done;
    private int importance;

    public Tip(String title, String description, boolean ignored, boolean done, int importance) {
        this.title = title;
        this.description = description;
        this.ignored = ignored;
        this.done = done;
        this.importance = importance;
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

    public boolean isIgnored() {
        return ignored;
    }

    public void setIgnored(boolean ignored) {
        this.ignored = ignored;
    }

    public int getImportance() {
        return importance;
    }

    public void setImportance(int importance) {
        this.importance = importance;
    }
}
