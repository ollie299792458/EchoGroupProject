package uk.ac.cam.cl.part1b.groupproject.echo.energybudget;

import android.app.Activity;
import android.bluetooth.BluetoothClass;
import android.support.annotation.NonNull;
import android.support.v4.content.ContextCompat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;

import java.util.ArrayList;

public class CustomListAdapter extends ArrayAdapter<String> implements Filterable {

    private final Activity context;
    private final String[] deviceNames;
    private final int[] icons;
    private ArrayList<Integer> hiddenPositions = new ArrayList<>();
    private String displayedCategory = "";

    public CustomListAdapter(Activity context, String[] deviceNames, int[] icons) {
        super(context, R.layout.custom_list, deviceNames);
        this.context=context;
        this.deviceNames=deviceNames;
        this.icons=icons;
    }


    public void updateHiddenPositions(){
        hiddenPositions.clear();
        for(int i=0; i<icons.length; i++){
            String category = DevicesFragment.iconCategories.get(icons[i]);
            if (!(displayedCategory.equals(category) || displayedCategory.isEmpty())){
                hiddenPositions.add(i);
            }
        }
    }

    public int getCount() {
        return icons.length - hiddenPositions.size();
    }

    public void updateCurrentCategory(){
        String currentCategory = DevicesFragment.currentCategory;
        if (!currentCategory.equals(displayedCategory)){
            displayedCategory = currentCategory;
            updateHiddenPositions();
            notifyDataSetChanged();
        }
    }

    @NonNull
    public View getView(int position,View view,@NonNull ViewGroup parent) {
        updateCurrentCategory();
        for(Integer hiddenIndex : hiddenPositions) {
            if(hiddenIndex <= position) {
                position = position + 1;
            }
        }
        LayoutInflater inflater=context.getLayoutInflater();
        View rowView = inflater.inflate(R.layout.custom_list, null,true);
        TextView title = rowView.findViewById(R.id.item);
        ImageView image = rowView.findViewById(R.id.icon);
        TextView extra = rowView.findViewById(R.id.textView);
        title.setText(deviceNames[position]);
        image.setImageResource(icons[position]);

        //set text colour
        String category = DevicesFragment.iconCategories.get(icons[position]);
        int colour = DevicesFragment.colourSelection(category);
        title.setTextColor(ContextCompat.getColor(getContext(),colour));
        //set icon colour
        DevicesFragment.setIconColour(image,colour);

        //TODO:this should display usage or something later
        extra.setText(R.string.title_devices);
        notifyDataSetChanged();
        return rowView;
    }
}