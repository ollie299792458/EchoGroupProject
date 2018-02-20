package uk.ac.cam.cl.part1b.groupproject.echo.energybudget;

import android.bluetooth.BluetoothClass;
import android.content.Context;
import android.graphics.PorterDuff;
import android.support.v4.content.ContextCompat;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;

import java.util.HashMap;
import java.util.Map;


public class BadgeAdapter extends BaseAdapter {
    private Context mContext;
    private Map<Integer,Boolean> badgeState;
    private Analytics analytics;

    public BadgeAdapter(Context c) {
        mContext = c;
        badgeState = new HashMap<>();
        for(Integer icon : deviceBadgeIcons){
            badgeState.put(icon, false);
        }
        UserData.getUser(user -> {
            analytics = new Analytics(user);
            calculateBadges();
        });
    }

    //hardcoded for now
    public void calculateBadges() {
        setBadgeState(R.drawable.kettle_badge,analytics.checkBadge1());
        setBadgeState(R.drawable.drier_badge, analytics.checkBadge1());
        setBadgeState(R.drawable.tv_badge, analytics.checkBadge1());
        setBadgeState(R.drawable.heater_badge, analytics.checkBadge1());
        setBadgeState(R.drawable.light_badge, analytics.checkBadge1());
    }

    public void setBadgeState(Integer icon, Boolean value){
        badgeState.put(icon, value);
        notifyDataSetChanged();
    }


    public int getCount() {
        return deviceBadgeIcons.length;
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
            int width = displayMetrics.widthPixels / 3;
            int height = width;
            imageView.setLayoutParams(new GridView.LayoutParams(width, height));
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView.setPadding(8, 8, 8, 8);
        } else {
            imageView = (ImageView) convertView;
        }
        Integer icon = deviceBadgeIcons[position];
        imageView.setImageResource(icon);
        String category = deviceBadgeCategories[position];
        if(!badgeState.get(icon)){
            imageView.clearColorFilter();
        } else {
            setIconColour(imageView, colourSelection(category));
        }
        return imageView;
    }

    // references to our images
    private Integer[] deviceBadgeIcons = {
            R.drawable.kettle_badge,
            R.drawable.drier_badge,
            R.drawable.tv_badge,
            R.drawable.heater_badge,
            R.drawable.light_badge
    };

    private String[] deviceBadgeCategories = {
            DevicesFragment.kitchen,
            DevicesFragment.bathroom,
            DevicesFragment.entertainment,
            DevicesFragment.heating,
            DevicesFragment.light
    };

    public static void setIconColour(ImageView imageView, int colour){
        //Set the colour for the particular icon
        imageView.setColorFilter(ContextCompat.getColor(imageView.getContext(), colour),
                PorterDuff.Mode.SRC_ATOP);
    }

    public static int colourSelection(String category){
        //get colour depending on category
        int colour = 0;
        switch(category){
            case DevicesFragment.kitchen:
                colour = R.color.kitchen_badge;
                break;
            case DevicesFragment.bathroom:
                colour = R.color.bathroom_badge;
                break;
            case DevicesFragment.entertainment:
                colour = R.color.entertainment_badge;
                break;
            case DevicesFragment.housekeeping:
                colour = R.color.housekeeping_badge;
                break;
            case DevicesFragment.heating:
                colour = R.color.heating_badge;
                break;
            case DevicesFragment.light:
                colour = R.color.light_badge;
                break;
        }
        return colour;
    }
}
