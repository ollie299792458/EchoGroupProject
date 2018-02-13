package uk.ac.cam.cl.part1b.groupproject.echo.energybudget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.support.constraint.ConstraintLayout;
import android.support.v4.app.Fragment;
import android.support.v4.content.ContextCompat;
import android.support.v4.content.res.ResourcesCompat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;

import java.util.Date;
import java.util.Calendar;
import java.util.Random;

public class HomeFragment extends Fragment {

    private ConstraintLayout mLandscape;

    private ImageView mSun;
    private ImageView mMoon;
    private View mGrass;
    private ImageView mPines;
    private ImageView mPoppy;
    private ImageView mPoppy2;
    private ImageView mTulip;
    private ImageView mTulip2;
    private ImageView mTree1;
    private ImageView mTree2;
    private ImageView mSheep;

    private double rootWidth;
    private double rootHeight;

    private void moveSunAndMoon() {
        //Defining size of elipse the sun moves through
        double minorAxis = 0.4*rootHeight;
        double majorAxis = 0.35*rootWidth;

        //Finding the time
        Date date = new Date();
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        int hours = cal.get(Calendar.HOUR_OF_DAY);
        int minutes = cal.get(Calendar.MINUTE);
        double time = hours+minutes/60;

        // finding parametric t
        // t should change from 0 to 2π during the course of the day
        // 0  at sunrise, π at sunset
        // using 7am as sunrise and 7pm as sunset to allow uniform motion
        double t = (Math.PI/12)*(time-7);
        t = t%(2*Math.PI);

        //coordinates
        double xMiddle = rootWidth/2;
        double yMiddle = mGrass.getTop();

        //position on elipse
        double xDelta = majorAxis*Math.cos(t);
        double yDelta = -minorAxis*Math.sin(t);

        mSun.animate().xBy((float)xDelta);
        mSun.animate().yBy((float)yDelta);
        mMoon.animate().xBy((float)-xDelta);
        mMoon.animate().yBy((float)-yDelta);

    }

    private void colourSky() {
        //TODO: FIX
        //Finding the time
        Date date = new Date();
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        int hours = cal.get(Calendar.HOUR_OF_DAY);
        int minutes = cal.get(Calendar.MINUTE);
        int time = 60*hours+minutes;
        int skyColour;
        if (time < 310 || time > 1265) {
            skyColour = R.color.night;
        }
        else if (time >= 310 && time < 355 || time <= 1265 && time >1220) {
            skyColour = R.color.astronomical_twilight;
        }
        else if (time >= 355 && time < 395 || time <= 1220 && time >1180) {
            skyColour = R.color.astronomical_twilight;
        }
        else if (time >= 395 && time < 420 || time <= 1180 && time >1140) {
            skyColour = R.color.nautical_twilight;
        }
        else {
            skyColour = R.color.daylight;
        }
        mLandscape.setBackgroundColor(ResourcesCompat.getColor(getResources(), skyColour, null));
    }

    private boolean hasUnlockedPines() {
        return true;
    }

    private boolean hasUnlockedFlowers() {
        return true;
    }

    private boolean hasUnlockedTrees() {
        return true;
    }

    private boolean hasUnlockedSheep() {
        return true;
    }

    private void performAnimations() {
        // the times in miliseconds between starting an the animations happening
        int[] times = {0,5000,10000,20000};

        //shuffling times so that it's not the same every time
        int index, temp;
        Random random = new Random();
        for (int i=times.length-1; i>0; i--) {
            index = random.nextInt(i + 1);
            temp = times[index];
            times[index] = times[i];
            times[i] = temp;
        }

        ObjectAnimator flip = ObjectAnimator.ofFloat(mTree1, "rotationY", 0f, 180f);
        flip.setStartDelay(1000);
        flip.setDuration(1000);
        flip.start();
    }

    private void drawLandscape() {
        moveSunAndMoon();
        //colourSky();

        if (!hasUnlockedPines()){
            mPines.setVisibility(View.GONE);
        }

        if (!hasUnlockedFlowers()){
            mPoppy2.setVisibility(View.GONE);
            mTulip2.setVisibility(View.GONE);
            mPoppy.setVisibility(View.GONE);
            mTulip.setVisibility(View.GONE);
        }

        if (!hasUnlockedTrees()) {
            mTree1.setVisibility(View.GONE);
            mTree2.setVisibility(View.GONE);
        }

        if (!hasUnlockedSheep()) {
            mSheep.setVisibility(View.GONE);
        }

        performAnimations();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.home_fragment, container, false);
        //mLandscape = (ConstraintLayout)rootView.findViewByID(R.layout.house_frame);
        this.rootHeight = rootView.getHeight();
        this.rootWidth = rootView.getWidth();
        //TODO: These are currently 0
        mSun = rootView.findViewById( R.id.SunView );
        mMoon = rootView.findViewById( R.id.Moon );
        mGrass = rootView.findViewById(R.id.grass);
        mPines = rootView.findViewById(R.id.Pines);
        mPoppy = rootView.findViewById(R.id.Poppy);
        mPoppy2 = rootView.findViewById(R.id.Poppy2);
        mTulip = rootView.findViewById(R.id.Tulip);
        mTulip2 = rootView.findViewById(R.id.Tulip2);
        mTree1 = rootView.findViewById(R.id.Tree1);
        mTree2 = rootView.findViewById(R.id.Tree2);
        mSheep = rootView.findViewById(R.id.Sheep);

        drawLandscape();


        // Inflate the layout for this fragment
        return rootView;
    }
}
