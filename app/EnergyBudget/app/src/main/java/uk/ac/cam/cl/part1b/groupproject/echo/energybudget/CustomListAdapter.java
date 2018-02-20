package uk.ac.cam.cl.part1b.groupproject.echo.energybudget;

import android.app.Activity;
import android.bluetooth.BluetoothClass;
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

import com.github.mikephil.charting.animation.Easing;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CustomListAdapter extends ArrayAdapter<String> implements Filterable {

    private int clickedItemIndex = -1;
    private final Activity context;
    private ArrayList<Integer> hiddenPositions = new ArrayList<>();
    private String displayedCategory = "";
    private List<Integer> idList;
    private Map<Integer, Integer> idMap;

    public CustomListAdapter(Activity context, List<String> deviceNames) {
        super(context, R.layout.custom_list, deviceNames);
        this.context=context;
        idList = new ArrayList<>(DevicesFragment.iconMap.keySet());
        idMap = new HashMap<>();
        for (int j=0; j<DevicesFragment.userData.appliances.size(); j++){
            int key = DevicesFragment.userData.appliances.keyAt(j);
            // get the object by the key.
            ApplianceData ad = DevicesFragment.userData.appliances.get(key);
            int typeId = ad.getTypeId();
            idMap.put(typeId, key);
        }
    }

    public void updateHiddenPositions(){
        hiddenPositions.clear();
        for(int i=0; i<idList.size(); i++){
            String category = DevicesFragment.iconCategories.get(DevicesFragment.iconMap.get(idList.get(i)));
            if (!displayedCategory.equals(category) && !displayedCategory.isEmpty()
                    || !idMap.keySet().contains(idList.get(i))){
                hiddenPositions.add(i);
            }
        }
    }

    public void sortIdList(){
        idList.sort(new Comparator<Integer>(){
            public int compare(Integer id1,Integer id2){
                if (idMap.keySet().contains(id1)){
                    if (idMap.keySet().contains(id2)){
                        String name1 = DevicesFragment.userData.getAppliance(idMap.get(id1)).getTypeName();
                        String name2 = DevicesFragment.userData.getAppliance(idMap.get(id2)).getTypeName();
                        return name2.compareTo(name1);
                    } else {
                        return -1;
                    }
                } else {
                    return 1;
                }
            }});
    }

    public int getCount() {
        return idList.size() - hiddenPositions.size();
    }

    public void updateCurrentCategory(){
        String currentCategory = DevicesFragment.currentCategory;
        if (!currentCategory.equals(displayedCategory)){
            displayedCategory = currentCategory;
        }
        sortIdList();
        updateHiddenPositions();
        notifyDataSetChanged();
    }

    //todo use recycled view (see fragment tips adapter)
    @NonNull
    public View getView(int position, View view, @NonNull ViewGroup parent) {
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
        LineChart lineChart = rowView.findViewById(R.id.lineChart);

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

        if (position == clickedItemIndex) {
            lineChart.setVisibility(View.VISIBLE);
            lineChart.animateX(800);
        }

        //TODO:this should display usage or something later
        extra.setText(R.string.title_devices);
        notifyDataSetChanged();
        return rowView;
    }

    public void setVisibleChartIndex(int i) {
        clickedItemIndex = i;
        notifyDataSetChanged();
    }
}