package uk.ac.cam.cl.part1b.groupproject.echo.energybudget;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.content.ContextCompat;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RelativeLayout;

import com.github.mikephil.charting.animation.Easing;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.Description;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static android.content.ContentValues.TAG;


public class DevicesFragment extends Fragment implements OnChartValueSelectedListener{

    public static SparseArray<String> iconCategories;
    public static final String kitchen = "kitchen";
    public static final String bathroom = "bathroom";
    public static final String entertainment = "entertainment";
    public static final String housekeeping = "housekeeping";
    public static final String heating = "heating";
    public static final String light = "light";
    public static String currentCategory = "";
    public int viewCount;

    ListView listView;
    String[] deviceNames ={
            "Coffee machine",
            "Kettle",
            "Electric pot",
            "Food mixer",
            "Heated table",
            "Microwave",
            "Fridge",
            "Rice cooker",
            "Toaster",
            "Dishwasher",
            "Oven",
            "Bread machine",
            "Inductive heater",
            "Iron",
            "Washing machine",
            "Hair drier",
            "Toilet",
            "Drier",
            "Electric piano",
            "Gaming",
            "Scanner",
            "Laptop",
            "Music player",
            "Printer",
            "Tablet",
            "Telephone",
            "Tv",
            "Video recorder",
            "Air cleaner",
            "Humidifier",
            "Vacuum cleaner",
            "Sewing machine",
            "Ceiling fan",
            "Electric heater",
            "Floor heating",
            "Vent fan",
            "Heater",
            "Desk lamp",
            "Overhead light",
            "Light"
    };

    int[] icons={
            R.drawable.coffee_machine,
            R.drawable.kettle,
            R.drawable.electric_pot,
            R.drawable.food_mixer,
            R.drawable.heated_table,
            R.drawable.microwave,
            R.drawable.fridge,
            R.drawable.rice_cooker,
            R.drawable.toaster,
            R.drawable.dishwasher,
            R.drawable.oven,
            R.drawable.bread_machine,
            R.drawable.inductive_heater,
            R.drawable.iron,
            R.drawable.washing_machine,
            R.drawable.hair_drier,
            R.drawable.toilet,
            R.drawable.drier,
            R.drawable.electric_piano,
            R.drawable.gaming,
            R.drawable.scanner,
            R.drawable.laptop,
            R.drawable.music_player,
            R.drawable.printer,
            R.drawable.tablet,
            R.drawable.telephone,
            R.drawable.tv,
            R.drawable.video_recorder,
            R.drawable.air_cleaner,
            R.drawable.humidifier,
            R.drawable.vacuum_cleaner,
            R.drawable.sewing_machine,
            R.drawable.ceiling_fan,
            R.drawable.electric_heater,
            R.drawable.floor_heating,
            R.drawable.vent_fan,
            R.drawable.heater,
            R.drawable.desk_lamp,
            R.drawable.overhead_light,
            R.drawable.light
    };

    private PieChart pieChart;
    CustomListAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.devices_fragment, container, false);
        populateIconCategories();
        adapter = new CustomListAdapter(getActivity(), deviceNames, icons);
        listView = view.findViewById(R.id.list);
        listView.setAdapter(adapter);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                // adapter.insert(, i);
            }
        });

        // Initialise pie chart
        pieChart = view.findViewById(R.id.pieChart);

        // Set pie chart options
        pieChart.setDescription(null);
        //pieChart.setEntryLabelColor(Color.BLACK);
        pieChart.setEntryLabelTextSize(9);
        //pieChart.setEntryLabelTypeface(Typeface.DEFAULT_BOLD);
        pieChart.setRotationAngle(115.0f);
        pieChart.setRotation(0.4f);
        pieChart.setRotationEnabled(true);
        pieChart.getLegend().setEnabled(false);
        pieChart.setHoleRadius(50.0f);
        pieChart.setCenterText("Here's how much energy your devices are using...");
        pieChart.setCenterTextColor(Color.DKGRAY);

        // Fill pie chart with bogus data for now
        List<PieEntry> entries = new ArrayList<>();
        PieEntry kitchenEntry = new PieEntry(27.3f, kitchen);
        PieEntry bathroomEntry = new PieEntry(8.32f, bathroom);
        PieEntry entertainmentEntry = new PieEntry(32.12f, entertainment);
        PieEntry housekeepingEntry = new PieEntry(8.56f, housekeeping);
        PieEntry heatingEntry = new PieEntry(22.67f, heating);
        PieEntry lightEntry = new PieEntry(18.12f, light);

        entries.add(kitchenEntry);
        entries.add(bathroomEntry);
        entries.add(entertainmentEntry);
        entries.add(housekeepingEntry);
        entries.add(heatingEntry);
        entries.add(lightEntry);

        PieDataSet dataSet = new PieDataSet(entries, "");
        dataSet.setColors(ContextCompat.getColor(getContext(), R.color.kitchen_icon),
                ContextCompat.getColor(getContext(), R.color.bathroom_icon),
                ContextCompat.getColor(getContext(), R.color.entertainment_icon),
                ContextCompat.getColor(getContext(), R.color.housekeeping_icon),
                ContextCompat.getColor(getContext(), R.color.heating_icon),
                ContextCompat.getColor(getContext(), R.color.light_icon));

        PieData data = new PieData(dataSet);
        pieChart.setData(data);

        pieChart.setOnChartValueSelectedListener(this);

        //pieChart.invalidate();

        Highlight highlight;
        switch(currentCategory){
            case kitchen:
                highlight = new Highlight(0.0f, kitchenEntry.getValue(), 0);
                pieChart.highlightValue(highlight);
                break;
            case bathroom:
                highlight = new Highlight(1.0f, bathroomEntry.getValue(), 0);
                pieChart.highlightValue(highlight);
                break;
            case entertainment:
                highlight = new Highlight(2.0f, entertainmentEntry.getValue(), 0);
                pieChart.highlightValue(highlight);
                break;
            case housekeeping:
                Highlight housekeepingHighlight = new Highlight(3.0f, housekeepingEntry.getValue(), 0);
                pieChart.highlightValue(housekeepingHighlight);
                break;
            case heating:
                Highlight heatingHighlight = new Highlight(4.0f, heatingEntry.getValue(), 0);
                pieChart.highlightValue(heatingHighlight);
                break;
            case light:
                Highlight lightHighlight = new Highlight(5.0f, lightEntry.getValue(), 0);
                pieChart.highlightValue(lightHighlight);
                break;
            case "":
                if (viewCount == 1){
                    pieChart.animateX(1800, Easing.EasingOption.Linear);
                }
                break;
        }


        return view;
    }

    @Override
    public void onValueSelected(Entry e, Highlight h) {
        String label = ((PieEntry) e).getLabel();
        switch (label) {
            case kitchen:
                currentCategory = kitchen;
                break;
            case bathroom:
                currentCategory = bathroom;
                break;
            case entertainment:
                currentCategory = entertainment;
                break;
            case housekeeping:
                currentCategory = housekeeping;
                break;
            case heating:
                currentCategory = heating;
                break;
            case light:
                currentCategory = light;
                break;
            default:
                Log.i(TAG, "The selected category is not recognised." +
                        "Check that the label names match with the case statement.");
        }
        adapter.updateCurrentCategory();
    }

    @Override
    public void onNothingSelected() {
        currentCategory = "";
        adapter.updateCurrentCategory();
    }

    public static void setIconColour(ImageView imageView, int colour){
        //Set the colour for the particular icon
        imageView.setColorFilter(ContextCompat.getColor(imageView.getContext(), colour),
                PorterDuff.Mode.SRC_ATOP);
    }

    public static int colourSelection(String category){
        int colour = 0;
        switch(category){
            case kitchen:
                colour = R.color.kitchen_icon;
                break;
            case bathroom:
                colour = R.color.bathroom_icon;
                break;
            case entertainment:
                colour = R.color.entertainment_icon;
                break;
            case housekeeping:
                colour = R.color.housekeeping_icon;
                break;
            case heating:
                colour = R.color.heating_icon;
                break;
            case light:
                colour = R.color.light_icon;
                break;
        }
        return colour;
    }

    public void populateIconCategories(){
        iconCategories = new SparseArray<String>();
        //populate kitchen icons
        iconCategories.put(R.drawable.coffee_machine, kitchen);
        iconCategories.put(R.drawable.kettle, kitchen);
        iconCategories.put(R.drawable.electric_pot, kitchen);
        iconCategories.put(R.drawable.food_mixer, kitchen);
        iconCategories.put(R.drawable.heated_table, kitchen);
        iconCategories.put(R.drawable.microwave, kitchen);
        iconCategories.put(R.drawable.fridge, kitchen);
        iconCategories.put(R.drawable.rice_cooker, kitchen);
        iconCategories.put(R.drawable.toaster, kitchen);
        iconCategories.put(R.drawable.dishwasher, kitchen);
        iconCategories.put(R.drawable.oven, kitchen);
        iconCategories.put(R.drawable.bread_machine, kitchen);
        iconCategories.put(R.drawable.inductive_heater, kitchen);
        //populate bathroom icons
        iconCategories.put(R.drawable.iron, bathroom);
        iconCategories.put(R.drawable.washing_machine, bathroom);
        iconCategories.put(R.drawable.hair_drier, bathroom);
        iconCategories.put(R.drawable.toilet, bathroom);
        iconCategories.put(R.drawable.drier, bathroom);
        //populate entertainment icons
        iconCategories.put(R.drawable.electric_piano, entertainment);
        iconCategories.put(R.drawable.gaming, entertainment);
        iconCategories.put(R.drawable.scanner, entertainment);
        iconCategories.put(R.drawable.laptop, entertainment);
        iconCategories.put(R.drawable.music_player, entertainment);
        iconCategories.put(R.drawable.printer, entertainment);
        iconCategories.put(R.drawable.tablet, entertainment);
        iconCategories.put(R.drawable.telephone, entertainment);
        iconCategories.put(R.drawable.tv, entertainment);
        iconCategories.put(R.drawable.video_recorder, entertainment);
        //populate housekeeping icons
        iconCategories.put(R.drawable.air_cleaner, housekeeping);
        iconCategories.put(R.drawable.humidifier, housekeeping);
        iconCategories.put(R.drawable.vacuum_cleaner, housekeeping);
        iconCategories.put(R.drawable.sewing_machine, housekeeping);
        //populate heating icons
        iconCategories.put(R.drawable.ceiling_fan, heating);
        iconCategories.put(R.drawable.electric_heater, heating);
        iconCategories.put(R.drawable.floor_heating, heating);
        iconCategories.put(R.drawable.vent_fan, heating);
        iconCategories.put(R.drawable.heater, heating);
        //populate light icons
        iconCategories.put(R.drawable.desk_lamp, light);
        iconCategories.put(R.drawable.overhead_light, light);
        iconCategories.put(R.drawable.light, light);
    }

    /*public void setAllIconColours(LinearLayout linearLayout){
        //Get all imageViews of the Layout and change colours accordingly to categories
        for (int i = 0; i < linearLayout.getChildCount(); i++) {
            View subView = linearLayout.getChildAt(i);
            if (subView instanceof ImageView) {
                ImageView imageView = (ImageView) subView;
                String category = String.valueOf(imageView.getTag());
                int colour = colourSelection(category);
                setIconColour(imageView, colour);
            }
        }
    }
    public void addImageView(LinearLayout linearLayout, int imageId){
        ImageView newIcon = new ImageView(this.getContext());
        newIcon.setImageResource(imageId);
        newIcon.setTag(iconCategories.get(imageId));
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int width = (int) (displayMetrics.widthPixels * 0.2);
        int height = width;
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(width,height);
        newIcon.setLayoutParams(params);
        linearLayout.addView(newIcon);
    }*/
}
