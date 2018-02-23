package uk.ac.cam.cl.part1b.groupproject.echo.energybudget;

import android.app.Activity;
import android.graphics.Color;
import android.support.annotation.NonNull;
import android.support.v4.content.ContextCompat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.TextView;

import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;

import java.sql.Time;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class DeviceCustomListAdapter extends ArrayAdapter<String> implements Filterable {

    private int selectedDeviceItem = -1;
    private final Activity context;
    //keep a hidden positions list in order to dynamically adjust displayed content
    private ArrayList<Integer> hiddenPositions = new ArrayList<>();
    private ArrayList<Integer> visiblePositions = new ArrayList<>();
    //initialise displayedCategory to empty strng
    private String displayedCategory;
    private TimeUnit displayedTime;

    private List<Integer> idList;
    private Map<Integer, Integer> idMap;
    public HashMap<Integer, Double> currentMap;


    public DeviceCustomListAdapter(Activity context, List<String> deviceNames, HashMap<Integer, Double> percentageDevicesDay) {
        super(context, R.layout.custom_list, deviceNames);
        this.context=context;

        //get a list of ids
        idList = new ArrayList<>(DevicesFragment.iconMap.keySet());

        //map from typeIds which are used in iconMap and nameMap to actual Ids in user data
        idMap = new HashMap<>();
        for (int j=0; j<DevicesFragment.userData.appliances.size(); j++){
            //for each available appliance for the user, map the typeId to actual id
            int key = DevicesFragment.userData.appliances.keyAt(j);
            int typeId = DevicesFragment.userData.appliances.get(key).getTypeId();
            idMap.put(typeId, key);
        }

        displayedCategory = "";
        displayedTime = TimeUnit.DAY;
        currentMap = percentageDevicesDay;
        sortIdList();
        updateHiddenPositions();
        notifyDataSetChanged();
    }

    private void updateHiddenPositions(){
        //add an id to hidden position if the user has no data for this appliance
        //or if the category is different than the selected category
        hiddenPositions.clear();
        visiblePositions.clear();
        for(int i=0; i<idList.size(); i++){
            String category = DevicesFragment.iconCategories.get(DevicesFragment.iconMap.get(idList.get(i)));
            if (!displayedCategory.equals(category)
                    && !displayedCategory.isEmpty()
                    || !currentMap.keySet().contains(idMap.get(idList.get(i)))){
                hiddenPositions.add(i);
            } else {
                visiblePositions.add(i);
            }
        }
    }

    private void sortIdList(){
        //sort the list of appliances in list view
        idList.sort(new Comparator<Integer>(){
            public int compare(Integer id1,Integer id2){
                //compare if both are in user data
                //if not in user data treat as smaller
                if (currentMap.keySet().contains(idMap.get(id1))){
                    if (currentMap.keySet().contains(idMap.get(id2))){
                        double usage1 = currentMap.get(idMap.get(id1));
                        double usage2 = currentMap.get(idMap.get(id2));
                        return (int)(usage2 - usage1);
                    } else {
                        return -1;
                    }
                } else {
                    if (currentMap.keySet().contains(idMap.get(id2))) {
                        return 1;
                    }
                    else{
                        return 0;
                    }
                }
            }});
    }

    //get count of visible objects
    public int getCount() {
        return idList.size() - hiddenPositions.size();
    }

    public void updateCurrentCategory(){
        //update the list
        if (!displayedCategory.equals(DevicesFragment.currentCategory)
                || !(displayedTime == DevicesFragment.currentTimeUnit)){
            displayedCategory = DevicesFragment.currentCategory;
            displayedTime = DevicesFragment.currentTimeUnit;
            sortIdList();
            updateHiddenPositions();
            notifyDataSetChanged();
        }
    }

    //TODO: use recycled view (see fragment tips adapter)
    @NonNull
    public View getView(int position, View view, @NonNull ViewGroup parent) {
        updateCurrentCategory();

        //hide items as necessary
        for(Integer hiddenIndex : hiddenPositions) {
            if(hiddenIndex <= position) {
                position = position + 1;
            }
        }

        //inflate the template layout
        LayoutInflater inflater=context.getLayoutInflater();
        View rowView = inflater.inflate(R.layout.custom_list, null,true);
        TextView title = rowView.findViewById(R.id.item);
        ImageView image = rowView.findViewById(R.id.icon);
        TextView extra = rowView.findViewById(R.id.textView);
        LineChart lineChart = rowView.findViewById(R.id.lineChart);
        //RadioGroup timeRadioGroup = rowView.findViewById(R.id.timeRadioGroup);

        //get the icon and name
        int id = idList.get(position);
        int icon = DevicesFragment.iconMap.get(id);
        title.setText(DevicesFragment.nameMap.get(id));
        image.setImageResource(icon);

        //set text colour
        String category = DevicesFragment.iconCategories.get(icon);
        int colour = DevicesFragment.colourSelection(category);
        title.setTextColor(ContextCompat.getColor(getContext(),colour));
        //set icon colour
        DevicesFragment.setIconColour(image,colour);
        //set line chart data
        lineChart.setTouchEnabled(false);
        lineChart.getXAxis().setEnabled(false);
        lineChart.getAxisLeft().setEnabled(false);
        lineChart.getAxisRight().setEnabled(false);

        // Fill chart with some random data
        List<Entry> entries = new ArrayList<Entry>();
        for (int i = 0; i < 100; i++) {
            entries.add(new Entry((float) i, (float) Math.random()));
        }

        LineDataSet dataSet = new LineDataSet(entries, "Nice");
        dataSet.setColors(Color.BLUE);
        LineData lineData = new LineData(dataSet);
        lineChart.setData(lineData);

        //if (clickedItemIndex != -1 && position == visiblePositions.get(clickedItemIndex)) {
        if (id == selectedDeviceItem){
            lineChart.setVisibility(View.VISIBLE);
            lineChart.invalidate();

            //timeRadioGroup.setVisibility(View.VISIBLE);
        }

        //TODO:this should display usage or something later
        String text = String.format(Locale.getDefault(),"%,.1f", currentMap.get(idMap.get(id)))+"%";
        extra.setText(text);
        notifyDataSetChanged();
        return rowView;
    }

    public void setVisibleChartIndex(int i) {
        if (selectedDeviceItem == idList.get(visiblePositions.get(i))) {
            selectedDeviceItem = -1;
        }else{
            selectedDeviceItem = idList.get(visiblePositions.get(i));
        }
        notifyDataSetChanged();
    }
}