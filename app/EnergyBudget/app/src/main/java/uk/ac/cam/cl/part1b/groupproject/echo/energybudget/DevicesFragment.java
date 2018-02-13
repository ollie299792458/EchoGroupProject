package uk.ac.cam.cl.part1b.groupproject.echo.energybudget;


import android.graphics.PorterDuff;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.content.ContextCompat;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;


public class DevicesFragment extends Fragment {
    public static SparseArray<String> iconCategories;
    public static final String kitchen = "kitchen";
    public static final String bathroom = "bathroom";
    public static final String entertainment = "entertainment";
    public static final String housekeeping = "housekeeping";
    public static final String heating = "heating";
    public static final String light = "light";
    public static String currentCategory = "";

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

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.devices_fragment, container, false);
        populateIconCategories();
        final CustomListAdapter adapter = new CustomListAdapter(getActivity(), deviceNames, icons);
        listView = view.findViewById(R.id.list);
        listView.setAdapter(adapter);

        ImageButton imageButton = view.findViewById(R.id.imageButton);
        imageButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int random = (int)(Math.random() * 6);
                switch(random){
                    case 0:
                        currentCategory = kitchen;
                        break;
                    case 1:
                        currentCategory = bathroom;
                        break;
                    case 2:
                        currentCategory = entertainment;
                        break;
                    case 3:
                        currentCategory = housekeeping;
                        break;
                    case 4:
                        currentCategory = heating;
                        break;
                    case 5:
                        currentCategory = light;
                        break;
                }
                adapter.updateCurrentCategory();
            }
        });
        //LinearLayout linearLayout = view.findViewById(R.id.devices_layout);
        //addImageView(linearLayout, R.drawable.kettle);
        //addImageView(linearLayout, R.drawable.desk_lamp);
        //addImageView(linearLayout, R.drawable.vacuum_cleaner);
        //setAllIconColours(linearLayout);
        return view;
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
