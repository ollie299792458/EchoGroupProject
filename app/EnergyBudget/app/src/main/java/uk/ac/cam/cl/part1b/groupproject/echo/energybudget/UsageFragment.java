package uk.ac.cam.cl.part1b.groupproject.echo.energybudget;

import android.graphics.Color;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.RadioGroup;

import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.IAxisValueFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.TimeZone;

import static android.content.ContentValues.TAG;

public class UsageFragment extends Fragment implements OnChartValueSelectedListener {
    private ListView listView;
    private LineChart lineChart;
    RadioGroup timeRadioGroup;

    private UserData userData;

    private TimeUnit timeUnit = TimeUnit.HOUR;

    public static HashMap<TimeUnit, Integer> chartUnits = new HashMap<>();
    static {
        chartUnits.put(TimeUnit.HOUR, 24);
        chartUnits.put(TimeUnit.DAY, 31);
        chartUnits.put(TimeUnit.MONTH, 12);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.usage_fragment, container, false);

        lineChart = view.findViewById(R.id.lineChart);
        timeRadioGroup = view.findViewById(R.id.timeRadioGroup);

        // Inflate the layout for this fragment
        UserData.getUser(this::init);

        lineChart.setViewPortOffsets(100, 10, 10, 50);
        lineChart.setBackgroundColor(Color.TRANSPARENT);

        // no description text
        lineChart.getDescription().setEnabled(false);

        // enable touch gestures
        lineChart.setTouchEnabled(true);

        // enable scaling and dragging
        lineChart.setDragEnabled(true);
        lineChart.setScaleEnabled(true);

        // if disabled, scaling can be done on x- and y-axis separately
        lineChart.setPinchZoom(false);

        lineChart.setDrawGridBackground(false);
        lineChart.setMaxHighlightDistance(300);

        XAxis x = lineChart.getXAxis();
//        x.setEnabled(false);
        x.setLabelCount(6);
        x.setTextColor(Color.BLACK);
        x.setPosition(XAxis.XAxisPosition.BOTTOM);
        x.setDrawGridLines(false);

        YAxis y = lineChart.getAxisLeft();
//        y.setEnabled(false);

        lineChart.getLegend().setEnabled(false);

        y.setLabelCount(6, false);
        y.setTextColor(Color.BLACK);
        y.setPosition(YAxis.YAxisLabelPosition.OUTSIDE_CHART);
        y.setDrawGridLines(false);
        y.setAxisMinimum(0.0f);

        lineChart.getAxisRight().setEnabled(false);


        //set listener
        lineChart.setOnChartValueSelectedListener(this);

        // set time radio group listener so we can change the data on click
        timeRadioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                switch (i) {
                    case R.id.dayRadioButton:
                        timeUnit = TimeUnit.HOUR;
                        break;
                    case R.id.monthRadioButton:
                        timeUnit = TimeUnit.DAY;
                        break;
                    case R.id.yearRadioButton:
                        timeUnit = TimeUnit.MONTH;
                        break;
                    default: // shouldn't happen
                        Log.i(TAG, "Invalid button provided to checked listener.");
                        return;
                }
                displayData();
            }
        });

        // make sure it appears by bringing it to the front
        timeRadioGroup.bringToFront();

        // and with this we don't want the legend anymore
        lineChart.getLegend().setEnabled(false);

        return view;
    }

    private void init(UserData userData) {
        this.userData = userData;
        timeRadioGroup.setVisibility(View.VISIBLE);
        timeRadioGroup.setEnabled(true);

        displayData();
//        BarDataSet barDataSet = new BarDataSet()
//        userData.getRange();
    }

    private void displayData() {
        XAxis x = lineChart.getXAxis();
        x.setValueFormatter((float value, AxisBase axis) -> {
            String pattern = "";
            switch (timeUnit) {
                case HOUR:
                    pattern = "HH";
                    break;
                case DAY:
                    pattern = "dd";
                    break;
                case MONTH:
                    pattern = "MM";
                    break;
                default:
                    Log.w(TAG, "Invalid unit range set.");
            }
            SimpleDateFormat sdf = new SimpleDateFormat(pattern);
            sdf.setTimeZone(Calendar.getInstance().getTimeZone());

            return sdf.format(new Date((long)(value) * 1000));
        });

        userData.getRange(timeUnit, TimeUnit.nowSec(), chartUnits.get(timeUnit), range -> {
            ArrayList<Entry> values = new ArrayList<>();
            for (Map.Entry<Integer, Double> entry : range.entrySet()) {
                values.add(new Entry(entry.getKey(), entry.getValue().intValue()));
            }

            if (lineChart.getLineData() != null && lineChart.getLineData().getDataSetCount() > 0) {
                LineDataSet lineDataSet = (LineDataSet)lineChart.getLineData().getDataSetByIndex(0);
                lineDataSet.setValues(values);

                lineChart.getLineData().notifyDataChanged();
                lineChart.notifyDataSetChanged();
            } else {
                LineDataSet lineDataSet = new LineDataSet(values, "daily");
                lineDataSet.setMode(LineDataSet.Mode.CUBIC_BEZIER);
                lineDataSet.setCubicIntensity(0.2f);
                lineDataSet.setDrawFilled(true);
                lineDataSet.setDrawCircles(false);
                lineDataSet.setLineWidth(1.8f);
                lineDataSet.setCircleRadius(4f);
                lineDataSet.setCircleColor(Color.MAGENTA);
                lineDataSet.setHighLightColor(Color.GREEN);
                lineDataSet.setColor(Color.rgb(104, 241, 175));
                lineDataSet.setFillColor(Color.rgb(104, 241, 175));
                lineDataSet.setFillAlpha(100);
                lineDataSet.setDrawHorizontalHighlightIndicator(false);
                lineDataSet.setFillFormatter((dataSet, dataProvider) -> -10);

                LineData lineData = new LineData(lineDataSet);
                lineData.setValueTextSize(9f);
                lineData.setDrawValues(false);

                lineChart.setData(lineData);
            }
            lineChart.invalidate();


        });
    }

    @Override
    public void onValueSelected(Entry e, Highlight h) {

    }

    @Override
    public void onNothingSelected() {

    }
}
