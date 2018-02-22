package uk.ac.cam.cl.part1b.groupproject.echo.energybudget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.media.Image;
import android.os.Build;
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
    private ImageView mFruitTree;
    private ImageView mMountain;
    private ImageView mBigDipper;
    private ImageView mCloud;
    private ImageView mPlant;
    private ImageView mFlowerPot;
    private ImageView mPalmTree;
    private ImageView mFox;
    private ImageView mRabbit;


    private double rootWidth;
    private double rootHeight;

    private Calendar cal;

    // UNLOCKS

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

    private boolean hasUnlockedMountain() {
        return true;
    }

    private boolean hasUnlockedPlant() {
        return true;
    }

    private boolean hasUnlockedFlowerPot() {
        return true;
    }

    private boolean hasUnlockedPalmTree() {
        return true;
    }

    private boolean hasUnlockedFox() {
        return true;
    }

    private boolean hasUnlockedRabbit() {
        return true;
    }

    // DRAWING

    private void moveSunAndMoon() {
        //Defining size of elipse the sun moves through
        double minorAxis = 0.4*rootHeight;
        double majorAxis = 0.35*rootWidth;

        //Finding the time
        int hours = cal.get(Calendar.HOUR_OF_DAY);
        int minutes = cal.get(Calendar.MINUTE);
        double time = hours+minutes/60;

        //FOR SIMULATION ONLY
//        time = cal.get(Calendar.SECOND) * 24/60;

        // finding parametric t
        // t should change from 0 to 2π during the course of the day
        // 0  at sunrise, π at sunset
        // using 7am as sunrise and 7pm as sunset to allow uniform motion
        double t = (Math.PI/12)*(time-7);
        t = t%(2*Math.PI);

        //position on elipse
        double xDelta = majorAxis*Math.cos(t);
        double yDelta = -minorAxis*Math.sin(t);

        mSun.animate().xBy((float)xDelta).setDuration(0);
        mSun.animate().yBy((float)yDelta).setDuration(0);
        mMoon.animate().xBy((float)-xDelta).setDuration(0);
        mMoon.animate().yBy((float)-yDelta).setDuration(0);

    }

    private void colourSky() {
        //Finding the time
        int hours = cal.get(Calendar.HOUR_OF_DAY);
        int minutes = cal.get(Calendar.MINUTE);
        int time = 60*hours+minutes;

        //SIMULATION ONLY
//        time = cal.get(Calendar.SECOND) * 24;

        int skyColour;
        if (time < 310 || time > 1265) {
            skyColour = R.color.night;
            mBigDipper.setVisibility(View.VISIBLE);
        }
        else if (time >= 310 && time < 355 || time <= 1265 && time >1220) {
            skyColour = R.color.astronomical_twilight;
        }
        else if (time >= 355 && time < 395 || time <= 1220 && time >1180) {
            skyColour = R.color.nautical_twilight;
        }
        else if (time >= 395 && time < 420 || time <= 1180 && time >1140) {
            skyColour = R.color.civil_twilight;
        }
        else {
            skyColour = R.color.daylight;
        }
        mLandscape.setBackgroundColor(ResourcesCompat.getColor(getResources(), skyColour, null));
    }

    //TODO:
    private int getCloudColour() {
        int cloudColour = R.color.happyCloud;
        return cloudColour;
    }

    private void moveCloud() {

        // Colour Cloud
        DevicesFragment.setIconColour(mCloud,getCloudColour());

        //Finding the time
        int minutes = cal.get(Calendar.MINUTE);
        double translationFactor = (minutes-30)/30; //between -1 and 1

        // don't want it always on the screen so use time multiplier
        double xDelta = translationFactor*rootWidth;

        mCloud.animate().xBy((float)xDelta).setDuration(0);
    }

    private void performAnimations() {
        // the times in miliseconds between starting an the animations happening
        int[] times = {1000,5000,10000,20000};

        //shuffling times so that it's not the same every time
        int index, temp;
        Random random = new Random();
        for (int i=times.length-1; i>0; i--) {
            index = random.nextInt(i + 1);
            temp = times[index];
            times[index] = times[i];
            times[i] = temp;
        }

        //Tree 1
        ObjectAnimator flipTree1 = ObjectAnimator.ofFloat(mTree1, "rotationY", 0f, 180f);
        flipTree1.setStartDelay(times[0]);
        flipTree1.start();

        //Fruit Tree
        ObjectAnimator flipFruitTree = ObjectAnimator.ofFloat(mFruitTree, "rotationY", 0f, 180f);
        flipFruitTree.setStartDelay(times[1]);
        flipFruitTree.start();
    }

    private void drawLandscape() {
        moveSunAndMoon();
        colourSky();
        moveCloud();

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
            mFruitTree.setVisibility(View.GONE);
        }

        if (!hasUnlockedSheep()) {
            mSheep.setVisibility(View.GONE);
        }

        if (!hasUnlockedMountain()) {
            mMountain.setVisibility(View.GONE);
        }

        if (!hasUnlockedPlant()) {
            mPlant.setVisibility(View.GONE);
        }

        if (!hasUnlockedFlowerPot()) {
            mFlowerPot.setVisibility(View.GONE);
        }

        if (!hasUnlockedPalmTree()) {
            mPalmTree.setVisibility(View.GONE);
        }

        if (!hasUnlockedFox()) {
            mFox.setVisibility(View.GONE);
        }

        if (!hasUnlockedRabbit()) {
            mRabbit.setVisibility(View.GONE);
        }

        performAnimations();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.home_fragment, container, false);

        this.mLandscape = rootView.findViewById(R.id.house_frame);

        //Find dimensions of the house frame
        ConstraintLayout layout = (ConstraintLayout) mLandscape;
        ViewTreeObserver vto = layout.getViewTreeObserver();
        vto.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                layout.getViewTreeObserver().removeOnGlobalLayoutListener(this);

                int width  = layout.getMeasuredWidth();
                int height = layout.getMeasuredHeight();
                HomeFragment.this.rootWidth = width;
                HomeFragment.this.rootHeight = height;

                drawLandscape();
            }
        });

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
        mFruitTree = rootView.findViewById(R.id.FruitTree);
        mMountain = rootView.findViewById(R.id.Mountain);
        mBigDipper = rootView.findViewById(R.id.BigDipper);
        mBigDipper.setVisibility(View.GONE);
        mCloud = rootView.findViewById(R.id.Cloud);
        mPlant = rootView.findViewById(R.id.Plant1);
        mFlowerPot = rootView.findViewById(R.id.FlowerPot);
        mPalmTree = rootView.findViewById(R.id.PalmTree);
        mFox = rootView.findViewById(R.id.Fox);
        mRabbit = rootView.findViewById(R.id.Rabbit);

        //Finding the time
        Date date = new Date();
        this.cal = Calendar.getInstance();
        cal.setTime(date);
//        drawLandscape();

        // Inflate the layout for this fragment
        return rootView;
    }
}
