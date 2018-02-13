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
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CustomListAdapter extends ArrayAdapter<String> implements Filterable {

    private final Activity context;
    private ArrayList<Integer> hiddenPositions = new ArrayList<>();
    private String displayedCategory = "";
    private Map<Integer,String> iconNames;
    private List<Integer> iconList;

    public CustomListAdapter(Activity context, String[] deviceNames, int[] icons) {
        super(context, R.layout.custom_list, deviceNames);
        this.context=context;
        iconNames = new LinkedHashMap<>();
        for (int i=0; i<icons.length; i++){
            iconNames.put(icons[i], deviceNames[i]);
        }
        iconList = new ArrayList<>(iconNames.keySet());
    }

    public void updateHiddenPositions(){
        hiddenPositions.clear();
        for(int i=0; i<iconList.size(); i++){
            String category = DevicesFragment.iconCategories.get(iconList.get(i));
            if (!(displayedCategory.equals(category) || displayedCategory.isEmpty())){
                hiddenPositions.add(i);
            }
        }
    }

    public void sortIconList(){
        Collections.sort(iconList,new Comparator<Integer>(){
            public int compare(Integer icon1,Integer icon2){
                return iconNames.get(icon1).compareTo(iconNames.get(icon2));
            }});
    }

    public int getCount() {
        return iconList.size() - hiddenPositions.size();
    }

    public void updateCurrentCategory(){
        String currentCategory = DevicesFragment.currentCategory;
        if (!currentCategory.equals(displayedCategory)){
            displayedCategory = currentCategory;
        }
        sortIconList();
        updateHiddenPositions();
        notifyDataSetChanged();
    }

    @NonNull
    public View getView(int position,View view, @NonNull ViewGroup parent) {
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
        int icon = iconList.get(position);
        title.setText(iconNames.get(icon));
        image.setImageResource(icon);

        //set text colour
        String category = DevicesFragment.iconCategories.get(icon);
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