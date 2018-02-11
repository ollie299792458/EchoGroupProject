package uk.ac.cam.cl.part1b.groupproject.echo.energybudget;


import android.graphics.PorterDuff;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.content.ContextCompat;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import java.util.ArrayList;
import java.util.HashMap;

public class DevicesFragment extends Fragment {
    View mView;
    SparseArray<String> iconCategories;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        mView = inflater.inflate(R.layout.devices_fragment, container, false);
        populateIconCategories();
        setIconColour(R.id.imageView, R.color.grass_green);
        return mView;
    }

    public void setIconColour(int imageViewId, int colour){
        ImageView imageView = mView.findViewById(imageViewId);
        imageView.setColorFilter(ContextCompat.getColor(imageView.getContext(), colour),
                PorterDuff.Mode.SRC_ATOP);
    }

    public void populateIconCategories(){
        //populate kitchen icons
        iconCategories.append(R.drawable.coffee_machine, "kitchen");
        iconCategories.append(R.drawable.kettle, "kitchen");
        iconCategories.append(R.drawable.electric_pot, "kitchen");
        iconCategories.append(R.drawable.food_mixer, "kitchen");
        iconCategories.append(R.drawable.heated_table, "kitchen");
        iconCategories.append(R.drawable.microwave, "kitchen");
        iconCategories.append(R.drawable.fridge, "kitchen");
        iconCategories.append(R.drawable.rice_cooker, "kitchen");
        iconCategories.append(R.drawable.toaster, "kitchen");
        iconCategories.append(R.drawable.dishwasher, "kitchen");
        iconCategories.append(R.drawable.oven, "kitchen");
        iconCategories.append(R.drawable.bread_machine, "kitchen");
        iconCategories.append(R.drawable.inductive_heater, "kitchen");
        //populate bathroom icons
        iconCategories.append(R.drawable.iron, "bathroom");
        iconCategories.append(R.drawable.washing_machine, "bathroom");
        iconCategories.append(R.drawable.hair_drier, "bathroom");
        iconCategories.append(R.drawable.toilet, "bathroom");
        iconCategories.append(R.drawable.drier, "bathroom");
        //populate entertainment icons
        iconCategories.append(R.drawable.electric_piano, "entertainment");
        iconCategories.append(R.drawable.gaming, "entertainment");
        iconCategories.append(R.drawable.scanner, "entertainment");
        iconCategories.append(R.drawable.laptop, "entertainment");
        iconCategories.append(R.drawable.music_player, "entertainment");
        iconCategories.append(R.drawable.printer, "entertainment");
        iconCategories.append(R.drawable.tablet, "entertainment");
        iconCategories.append(R.drawable.telephone, "entertainment");
        iconCategories.append(R.drawable.tv, "entertainment");
        iconCategories.append(R.drawable.video_recorder, "entertainment");
        //populate housekeeping icons
        iconCategories.append(R.drawable.air_cleaner, "housekeeping");
        iconCategories.append(R.drawable.humidifier, "housekeeping");
        iconCategories.append(R.drawable.vacuum_cleaner, "housekeeping");
        iconCategories.append(R.drawable.sewing_machine, "housekeeping");
        //populate heating icons
        iconCategories.append(R.drawable.ceiling_fan, "heating");
        iconCategories.append(R.drawable.electric_heater, "heating");
        iconCategories.append(R.drawable.floor_heating, "heating");
        iconCategories.append(R.drawable.vent_fan, "heating");
        iconCategories.append(R.drawable.heater, "heating");
        //populate light icons
        iconCategories.append(R.drawable.desk_lamp, "light");
        iconCategories.append(R.drawable.overhead_light, "light");
        iconCategories.append(R.drawable.light, "light");
    }
}
