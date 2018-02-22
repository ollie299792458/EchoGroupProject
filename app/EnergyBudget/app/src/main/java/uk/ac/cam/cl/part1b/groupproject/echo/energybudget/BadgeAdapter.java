package uk.ac.cam.cl.part1b.groupproject.echo.energybudget;

import android.content.Context;
import android.graphics.PorterDuff;
import android.support.v4.content.ContextCompat;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


public class BadgeAdapter extends BaseAdapter {
    private Context mContext;
    private String mType;
    private Map<String,Integer> badgeState;
    private Analytics analytics;
    private final static String tree = "tree";
    private final static String flower = "flower";
    private final static String animal = "animal";
    private final static String mountain = "mountain";
    private static final String kitchen = "kitchen";
    private static final String bathroom = "bathroom";
    private static final String entertainment = "entertainment";
    private static final String housekeeping = "housekeeping";
    private static final String heating = "heating";
    private static final String light = "light";

    private static Map<Integer, Integer> badgeLevels;
    static{
        badgeLevels = new HashMap<>();
        badgeLevels.put(R.drawable.tree1_badge, 1);
        badgeLevels.put(R.drawable.tree2_badge, 2);
        badgeLevels.put(R.drawable.tree3_badge, 3);
        badgeLevels.put(R.drawable.flower1_badge, 1);
        badgeLevels.put(R.drawable.flower2_badge, 2);
        badgeLevels.put(R.drawable.flower3_badge, 3);
        badgeLevels.put(R.drawable.sheep_badge, 1);
        badgeLevels.put(R.drawable.rabbit_badge, 2);
        badgeLevels.put(R.drawable.fox_badge, 3);
        badgeLevels.put(R.drawable.mountain_badge, 1);
        badgeLevels.put(R.drawable.kettle_badge, 1);
        badgeLevels.put(R.drawable.drier_badge, 1);
        badgeLevels.put(R.drawable.tv_badge, 1);
        badgeLevels.put(R.drawable.heater_badge, 1);
        badgeLevels.put(R.drawable.light_badge, 1);
    }


    // references to our images
    private Integer[] deviceBadgeIcons = {
            R.drawable.kettle_badge,
            R.drawable.drier_badge,
            R.drawable.tv_badge,
            R.drawable.heater_badge,
            R.drawable.light_badge
    };

    private Integer[] houseBadgeIcons = {
            R.drawable.tree1_badge,
            R.drawable.tree2_badge,
            R.drawable.tree3_badge,
            R.drawable.flower1_badge,
            R.drawable.flower2_badge,
            R.drawable.flower3_badge,
            R.drawable.sheep_badge,
            R.drawable.rabbit_badge,
            R.drawable.fox_badge,
            R.drawable.mountain_badge,
    };

    private static Map<Integer, String> badgeCategoryMap;
    static{
        badgeCategoryMap = new HashMap<>();
        badgeCategoryMap.put(R.drawable.tree1_badge, tree);
        badgeCategoryMap.put(R.drawable.tree2_badge, tree);
        badgeCategoryMap.put(R.drawable.tree3_badge, tree);
        badgeCategoryMap.put(R.drawable.flower1_badge, flower);
        badgeCategoryMap.put(R.drawable.flower2_badge, flower);
        badgeCategoryMap.put(R.drawable.flower3_badge, flower);
        badgeCategoryMap.put(R.drawable.sheep_badge, animal);
        badgeCategoryMap.put(R.drawable.rabbit_badge, animal);
        badgeCategoryMap.put(R.drawable.fox_badge, animal);
        badgeCategoryMap.put(R.drawable.mountain_badge, mountain);
        badgeCategoryMap.put(R.drawable.kettle_badge, kitchen);
        badgeCategoryMap.put(R.drawable.drier_badge, bathroom);
        badgeCategoryMap.put(R.drawable.tv_badge, entertainment);
        badgeCategoryMap.put(R.drawable.heater_badge, heating);
        badgeCategoryMap.put(R.drawable.light_badge, light);
    }


    public BadgeAdapter(Context c, String type) {
        mContext = c;
        mType = type;
        badgeState = new HashMap<>();
        for(Integer icon : deviceBadgeIcons){
            badgeState.put(badgeCategoryMap.get(icon), 0);
        }
        for(Integer icon : houseBadgeIcons){
            badgeState.put(badgeCategoryMap.get(icon), 0);
        }
        UserData.getUser(user -> {
            analytics = new Analytics(user);
            calculateBadges();
        });
    }

    //hardcoded for now
    public void calculateBadges() {
        for(String category : badgeCategoryMap.values()){
            setBadgeState(category,analytics.checkBadge(category));
        }
    }

    public void setBadgeState(String category, Integer value){
        badgeState.put(category, value);
        notifyDataSetChanged();
    }


    public int getCount() {
        if (mType.equals(BadgesFragment.device)){
            return deviceBadgeIcons.length;
        } else {
            return houseBadgeIcons.length;
        }
    }

    public Object getItem(int position) {
        return null;
    }

    public long getItemId(int position) {
        return 0;
    }

    // create a new ImageView for each item referenced by the Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        ImageView imageView;
        if (convertView == null) {
            // if it's not recycled, initialize some attributes
            imageView = new ImageView(mContext);
            DisplayMetrics displayMetrics = mContext.getResources().getDisplayMetrics();
            int width = displayMetrics.widthPixels / 4;
            int height = width;
            imageView.setLayoutParams(new GridView.LayoutParams(width, height));
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView.setPadding(8, 8, 8, 8);
        } else {
            imageView = (ImageView) convertView;
        }

        Integer[] currentIcons;
        if (mType.equals(BadgesFragment.house)){
            currentIcons = houseBadgeIcons;
        } else {
            currentIcons = deviceBadgeIcons;
        }

        Integer icon = currentIcons[position];
        imageView.setImageResource(icon);
        String category = badgeCategoryMap.get(icon);
        if(badgeState.get(category)<badgeLevels.get(icon)){
            imageView.clearColorFilter();
        } else {
            setIconColour(imageView, colourSelection(category));
        }
        return imageView;
    }

    public static void setIconColour(ImageView imageView, int colour){
        //Set the colour for the particular icon
        imageView.setColorFilter(ContextCompat.getColor(imageView.getContext(), colour),
                PorterDuff.Mode.SRC_ATOP);
    }

    public static int colourSelection(String category){
        //get colour depending on category
        int colour = 0;
        switch(category){
            case tree:
                colour = R.color.tree_badge;
                break;
            case flower:
                colour = R.color.flower_badge;
                break;
            case animal:
                colour = R.color.animal_badge;
                break;
            case mountain:
                colour = R.color.mountain_badge;
                break;
            case kitchen:
                colour = R.color.kitchen_badge;
                break;
            case bathroom:
                colour = R.color.bathroom_badge;
                break;
            case entertainment:
                colour = R.color.entertainment_badge;
                break;
            case housekeeping:
                colour = R.color.housekeeping_badge;
                break;
            case heating:
                colour = R.color.heating_badge;
                break;
            case light:
                colour = R.color.light_badge;
                break;
        }
        return colour;
    }
}
