package uk.ac.cam.cl.part1b.groupproject.echo.energybudget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;


public class BadgeAdapter extends BaseAdapter {
    private Context mContext;

    public BadgeAdapter(Context c) {
        mContext = c;
    }

    public int getCount() {
        return badgeIcons.length;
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
            int width = (int) (displayMetrics.widthPixels * 0.25);
            int height = width;
            imageView.setLayoutParams(new GridView.LayoutParams(width, height));
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView.setPadding(8, 8, 8, 8);
        } else {
            imageView = (ImageView) convertView;
        }
        imageView.setImageResource(badgeIcons[position]);
        return imageView;
    }

    // references to our images
    private Integer[] badgeIcons = {
            R.drawable.badge_fridge,
            R.drawable.badge_light,
            R.drawable.badge_tv,
            R.drawable.badge_fridge,
            R.drawable.badge_light,
            R.drawable.badge_tv,
            R.drawable.badge_fridge,
            R.drawable.badge_light,
            R.drawable.badge_tv,R.drawable.badge_fridge,
            R.drawable.badge_light,
            R.drawable.badge_tv
    };
}
