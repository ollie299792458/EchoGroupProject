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
        setIconColour(R.id.imageView, R.color.grass_green);
        return mView;
    }

    public void setIconColour(int imageViewId, int colour){
        ImageView imageView = mView.findViewById(imageViewId);
        imageView.setColorFilter(ContextCompat.getColor(imageView.getContext(), colour),
                PorterDuff.Mode.SRC_ATOP);
    }

}
