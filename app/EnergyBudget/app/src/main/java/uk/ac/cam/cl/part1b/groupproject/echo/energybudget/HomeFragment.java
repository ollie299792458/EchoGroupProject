package uk.ac.cam.cl.part1b.groupproject.echo.energybudget;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

public class HomeFragment extends Fragment {

    private ImageView mSun;

    private double rootWidth;
    private double rootHeight;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.home_fragment, container, false);

        mSun = rootView.findViewById( R.id.SunView );

        this.rootHeight = rootView.getHeight();
        this.rootWidth = rootView.getWidth();

        double minorAxis = 0.4*rootHeight;
        double majorAxis = 0.35*rootWidth;

        double t = 0;
        // t should change from 0 to 2π during the course of the day

        mSun.setX((float)(majorAxis * Math.cos(t)));
        mSun.setY((float)(minorAxis * Math.sin(t)));


        // Inflate the layout for this fragment
        return rootView;
    }
}
