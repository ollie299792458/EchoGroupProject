package uk.ac.cam.cl.part1b.groupproject.echo.energybudget;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class CustomListAdapter extends ArrayAdapter<String> {

    private final Activity context;
    private final String[] deviceNames;
    private final Integer[] icons;

    public CustomListAdapter(Activity context, String[] deviceNames, Integer[] icons) {
        super(context, R.layout.custom_list, deviceNames);
        this.context=context;
        this.deviceNames=deviceNames;
        this.icons=icons;
    }

    public View getView(int position,View view,ViewGroup parent) {
        LayoutInflater inflater=context.getLayoutInflater();
        View rowView=inflater.inflate(R.layout.custom_list, null,true);

        TextView title = (TextView) rowView.findViewById(R.id.item);
        ImageView image = (ImageView) rowView.findViewById(R.id.icon);
        TextView extra = (TextView) rowView.findViewById(R.id.textView);

        title.setText(deviceNames[position]);
        image.setImageResource(icons[position]);
        //TODO:this should display usage or something later
        extra.setText(R.string.title_devices);
        return rowView;

    };
}
