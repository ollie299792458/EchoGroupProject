package uk.ac.cam.cl.part1b.groupproject.echo.energybudget;

import android.animation.ObjectAnimator;
import android.graphics.Color;
import android.os.Bundle;
import android.support.constraint.ConstraintLayout;
import android.support.v4.app.Fragment;
import android.support.v4.content.ContextCompat;
import android.support.v4.content.res.ResourcesCompat;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RadioGroup;
import android.widget.TextView;

import java.text.DecimalFormat;

import java.util.Date;
import java.util.Calendar;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;

import uk.ac.cam.cl.part1b.groupproject.echo.energybudget.fragments.tips.Tip;
import uk.ac.cam.cl.part1b.groupproject.echo.energybudget.fragments.tips.TipDatabase;

import static android.content.ContentValues.TAG;

public class HomeFragment extends Fragment {

    private Analytics analytics;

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
    private ImageView mRedFlower1;
    private ImageView mRedFlower2;
    private ImageView mYellowFlower1;
    private ImageView mYellowFlower2;
    private ImageView mPinkFlower1;
    private ImageView mPinkFlower2;

    private TextView mEnergyText;
    private TextView mCostText;
    private TextView mCoalText;

    private TextView mTipBody;

    private double rootWidth;
    private double rootHeight;

    private Calendar cal;

    private final static String tree = "tree";
    private final static String flower = "flower";
    private final static String animal = "animal";
    private final static String mountain = "mountain";
    private static final String kitchen = "kitchen";
    private static final String bathroom = "bathroom";
    private static final String entertainment = "entertainment";
    private static final String heating = "heating";
    private static final String light = "light";

    private static final double POWER_BUDGET = 2000.0;

    private boolean tipDisplayed = false;

    private int RedColor;
    private int GreenColor;

    UserData user;
    TimeUnit timeUnit = TimeUnit.DAY;
    ProgressBar progressBar;
    TextView progressPercentage;
    TextView progressText;
    RadioGroup timeRadioGroup;
    //Given kWh of electricity, outputs equivalent KG of coal
    public static double findKGofCoal(double kWh) {
        return kWh/2.46;
    }

    //Given kWh of electricity, outputs cost in pounds
    public static double findMoney (double kWh) {
        return kWh*0.13;
    }

    //Given kWh of energy, gives the equivalent energy as meters climbed
    public static double metersClimbed (double kWh) {
        return (3600000 * kWh)/(9.8*75);
    }

    //Gets the colour that corresponds to the current time of day (given in minutes)
    public static int getTimeColour(double time) {
        if (time < 310 || time > 1265) {
            return R.color.night;
        }
        else if (time >= 310 && time < 355 || time <= 1265 && time >1220) {
            return R.color.astronomical_twilight;
        }
        else if (time >= 355 && time < 395 || time <= 1220 && time >1180) {
            return R.color.nautical_twilight;
        }
        else if (time >= 395 && time < 420 || time <= 1180 && time >1140) {
            return R.color.civil_twilight;
        }
        else {
            return R.color.daylight;
        }
    }

    // UNLOCKS

    private void hasUnlockedTree(Consumer<Boolean> callback) {

        analytics.checkBadge(tree, level ->{
            callback.accept(level>0);
        });
    }

    private void hasUnlockedFruitTree(Consumer<Boolean> callback) {
        analytics.checkBadge(tree, level ->{
            callback.accept(level>1);
        });
    }

    private void hasUnlockedPalmTree(Consumer<Boolean> callback) {
        analytics.checkBadge(tree, level ->{
            callback.accept(level>2);
        });
    }

    private void getFlowerLevel(Consumer<Integer> callback) {
        analytics.checkBadge(flower, callback);
    }

    private void getAnimalLevel(Consumer<Integer> callback) {
        analytics.checkBadge(animal, callback);
    }

    private void hasUnlockedMountain(Consumer<Boolean> callback) {
        analytics.checkBadge(mountain, level ->{
            callback.accept(level>0);
        });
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

    int houseAreasScore;
    private void getCloudColour(Consumer<Integer> callback) {
        houseAreasScore = 0;
        analytics.checkBadge(kitchen, kitchenLevel->{
            analytics.checkBadge(bathroom, bathroomLevel->{
                analytics.checkBadge(entertainment, entertainmentLevel->{
                    analytics.checkBadge(heating, heatingLevel->{
                        analytics.checkBadge(light, lightLevel->{
                            houseAreasScore += kitchenLevel;
                            houseAreasScore += bathroomLevel;
                            houseAreasScore += entertainmentLevel;
                            houseAreasScore += heatingLevel;
                            houseAreasScore += lightLevel;
                            if (houseAreasScore < 2) {
                                callback.accept(R.color.sadCloud);
                            }
                            else if (houseAreasScore < 4) {
                                callback.accept(R.color.okCloud);
                            } else {
                                callback.accept(R.color.happyCloud);
                            }
                        });
                    });
                });
            });
        });


    }

    private void moveCloud() {

        DevicesFragment.setIconColour(mCloud, R.color.happyCloud);
        // Colour Cloud
        getCloudColour(colour ->{
            DevicesFragment.setIconColour(mCloud,colour);}
        );


        //Finding the time
        int mins = cal.get(Calendar.MINUTE);
        double translationFactor = (mins-30)/30;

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

        //Trees
        hasUnlockedTree(bool->{
            if (bool){
                mTree1.setVisibility(View.VISIBLE);
                mFruitTree.setVisibility(View.VISIBLE);
            }
        });

        hasUnlockedFruitTree(bool->{
            if (bool){
                mFruitTree.setVisibility(View.VISIBLE);
            }
        });

        hasUnlockedPalmTree(bool->{
            if (bool){
                mPalmTree.setVisibility(View.VISIBLE);
            }
        });

        // Plants/Flower

        getFlowerLevel(flowerLevel ->{
            if (flowerLevel > 0) {
                mPlant.setVisibility(View.VISIBLE);
                mYellowFlower2.setVisibility(View.VISIBLE);
                mPinkFlower2.setVisibility(View.VISIBLE);
                if (flowerLevel >1) {
                    mYellowFlower1.setVisibility(View.VISIBLE);
                    mRedFlower1.setVisibility(View.VISIBLE);
                    if (flowerLevel > 2) {
                        mFlowerPot.setVisibility(View.VISIBLE);
                        mPinkFlower1.setVisibility(View.VISIBLE);
                        mRedFlower2.setVisibility(View.VISIBLE);
                    }
                }
            }
        } );



        // Animals
        getAnimalLevel(animalLevel ->{
            if (animalLevel > 0) {
                mSheep.setVisibility(View.VISIBLE);
                if (animalLevel > 1) {
                    mRabbit.setVisibility(View.VISIBLE);
                    if (animalLevel > 2) {
                        mFox.setVisibility(View.VISIBLE);
                    }
                }
            }
        } );


        // Mountain
        hasUnlockedMountain(bool ->{
            if(bool){
                mMountain.setVisibility(View.VISIBLE);
            }
        }
        );

        performAnimations();
    }

    // Consumption

    private void displayConsumptions(double energyAmount) {
        String energyPrefix = "Energy:  ";
        String costPrefix = "Cost:      £";
        String coalPrefix = "Coal:      ";

        String energySuffix = " kWh";
        String coalSuffix = " KG";

        // Amount of energy used in the time period in kWh
        double costAmount = findMoney(energyAmount);
        double coalAmount  = findKGofCoal(energyAmount);

        String sEnergyAmount = String.format("%.2f", energyAmount);
        String sCostAmount = String.format("%.2f", costAmount);
        String sCoalAmount = String.format("%.2f", coalAmount);

        String energyText = energyPrefix + sEnergyAmount + energySuffix;
        String costText = costPrefix + sCostAmount;
        String coalText = coalPrefix + sCoalAmount + coalSuffix;

        mEnergyText.setText(energyText);
        mCostText.setText(costText);
        mCoalText.setText(coalText);
    }

    // Tip

    private void writeTip() {
        if (!tipDisplayed) {
            String tip;
            List<Tip> advice = TipDatabase.getInstance(getContext()).getAdvice();
            if (advice.size() > 0) {
                tip = advice.get(0).getDescription();
                this.tipDisplayed = true;
            }
            else {
                List<Tip> upgrades = TipDatabase.getInstance(getContext()).getUpgrades();
                if (upgrades.size() > 0) {
                    tip = upgrades.get(0).getDescription();
                    this.tipDisplayed = true;
                }
                else {
                    tip = "You will consume less energy if you only put the amount of water you need " +
                            "in the kettle, rather than boiling a whole kettle.";
                }
            }
            mTipBody.setText(tip);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.home_fragment, container, false);

        this.mLandscape = rootView.findViewById(R.id.house_frame);

        //Finding the time
        Date date = new Date();
        this.cal = Calendar.getInstance();
        cal.setTime(date);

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

                UserData.getUser(user -> {
                    analytics = new Analytics(user);
                    drawLandscape();
                });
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
        mRedFlower1 = rootView.findViewById(R.id.RedFlower1);
        mRedFlower2 = rootView.findViewById(R.id.RedFlower2);
        mYellowFlower1 = rootView.findViewById(R.id.YellowFlower1);
        mYellowFlower2 = rootView.findViewById(R.id.YellowFlower2);
        mPinkFlower1 = rootView.findViewById(R.id.PinkFlower1);
        mPinkFlower2 = rootView.findViewById(R.id.PinkFlower2);

        mEnergyText = rootView.findViewById(R.id.EnergyAmount);
        mCostText = rootView.findViewById(R.id.CostAmount);
        mCoalText = rootView.findViewById(R.id.CoalAmount);

        mTipBody = rootView.findViewById(R.id.TipOfTheDayBody);
        writeTip();

        RedColor = ContextCompat.getColor(getContext(), R.color.flower_badge);
        GreenColor = ContextCompat.getColor(getContext(), R.color.tree_badge);

        progressBar = rootView.findViewById(R.id.progressBar);
        progressPercentage = rootView.findViewById(R.id.progressPercentage);
        progressText = rootView.findViewById(R.id.progressText);
        timeRadioGroup = rootView.findViewById(R.id.homeTimeRadioGroup);

        UserData.getUser(this::init);

        // Inflate the layout for this fragment
        return rootView;
    }

    private void init(UserData userData) {
        user = userData;
        displayUsage();

        // set time radio group listener so we can change the data on click
        timeRadioGroup.setOnCheckedChangeListener((radioGroup, i) -> {
            switch (i) {
                case R.id.dayRadioButton:
                    timeUnit = TimeUnit.DAY;
                    break;
                case R.id.weekRadioButton:
                    timeUnit = TimeUnit.WEEK;
                    break;
                case R.id.monthRadioButton:
                    timeUnit = TimeUnit.MONTH;
                    break;
                case R.id.yearRadioButton:
                    timeUnit = TimeUnit.YEAR;
                    break;
                default: // shouldn't happen
                    Log.w(TAG, "Invalid button provided to checked listener.");
            }
            displayUsage();
        });
    }

    public void displayUsage() {
        // set a day in the future to get current period
        int ets = TimeUnit.nowSec() + TimeUnit.toSec(timeUnit) - 1;
        user.getRange(timeUnit, ets, 2, range -> {
            if (range.isEmpty()) return;

            int now = TimeUnit.nowSec();
            if (now < range.firstKey()) {
                Log.w(TAG,"No usage for this period.");
                return;
            }
            int t = range.floorKey(now);

            int duration = TimeUnit.nowSec() - t;

            double power = range.get(t);

            double energy = power * ((double)duration / 3600.0);
            // :D
            double energyBudget = POWER_BUDGET * (double)TimeUnit.toSec(timeUnit) / 3600.0;
            // :D

            double energyLeft = (energyBudget - energy) / 1000.0;
            int progress = (int)(Math.min(1.0, energy / energyBudget) * 100.0);
            progressBar.setProgress(progress);

            String percentageString = progress + "%";
            progressPercentage.setText(percentageString);

            String progressString;
            if (energyLeft <= 0.0) {
                progressString = "You have used your energy budget :(";
            } else {
                String left =  new DecimalFormat("#.##").format(energyLeft);
                progressString = "You have " + left + "kWh left. ";
                if (power <= POWER_BUDGET) {
                    progressString += "You are on track! :)";
                    progressBar.getProgressDrawable().setTint(GreenColor);
                } else {
                    progressString += "You are not on track.";
                    progressBar.getProgressDrawable().setTint(RedColor);
                }
            }
            progressText.setText(progressString);

            //Finding actual kWh used
            double kWh = energy/1000;
            displayConsumptions(kWh);
        });


    }
}
