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
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;

import java.util.ArrayList;
import java.util.Map;

import static android.content.ContentValues.TAG;

public class UsageFragment extends Fragment implements OnChartValueSelectedListener {
    private ListView listView;
    private LineChart lineChart;

    private UserData userData;

    private TimeUnit timeUnit = TimeUnit.HOUR;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.usage_fragment, container, false);
        // Inflate the layout for this fragment
        UserData.getUser(this::init);

        lineChart = view.findViewById(R.id.lineChart);
        lineChart.setViewPortOffsets(0, 0, 0, 0);
        lineChart.setBackgroundColor(Color.rgb(104, 241, 175));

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
        x.setEnabled(false);

        YAxis y = lineChart.getAxisLeft();

        y.setLabelCount(6, false);
        y.setTextColor(Color.WHITE);
        y.setPosition(YAxis.YAxisLabelPosition.INSIDE_CHART);
        y.setDrawGridLines(false);
        y.setAxisLineColor(Color.WHITE);

        lineChart.getAxisRight().setEnabled(false);


        //set listener
        lineChart.setOnChartValueSelectedListener(this);

        // set time radio group listener so we can change the data on click
        RadioGroup timeRadioGroup = view.findViewById(R.id.timeRadioGroup);
        timeRadioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                switch (i) {
                    case R.id.dayRadioButton:
                        // TODO: change chart data to daily usage
                        break;
                    case R.id.weekRadioButton:
                        // TODO: change chart data to weekly usage
                        break;
                    case R.id.monthRadioButton:
                        //TODO: change chart data to monthly usage
                        break;
                    default: // shouldn't happen
                        Log.i(TAG, "Invalid button provided to checked listener.");
                        break;
                }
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

        ArrayList<Entry> ys = new ArrayList<>();

        userData.getRange(timeUnit, TimeUnit.nowSec(), 48, range -> {
            for (Map.Entry<Integer, Double> entry : range.entrySet()) {
                ys.add(new Entry(entry.getKey(), entry.getValue().intValue()));
            }
            LineDataSet lineDataSet = new LineDataSet(ys, "daily");
//            lineDataSet.setMode();
            lineDataSet.setMode(LineDataSet.Mode.CUBIC_BEZIER);
            lineDataSet.setCubicIntensity(0.2f);
            lineDataSet.setDrawFilled(true);
            lineDataSet.setDrawCircles(false);
            lineDataSet.setLineWidth(1.8f);
            lineDataSet.setCircleRadius(4f);
            lineDataSet.setCircleColor(Color.WHITE);
            lineDataSet.setHighLightColor(Color.rgb(244, 117, 117));
            lineDataSet.setColor(Color.WHITE);
            lineDataSet.setFillColor(Color.WHITE);
            lineDataSet.setFillAlpha(100);
            lineDataSet.setDrawHorizontalHighlightIndicator(false);
            lineDataSet.setFillFormatter((dataSet, dataProvider) -> -10);

            LineData lineData = new LineData(lineDataSet);
//            lineData.setValueTypeface(mTfLight);
            lineData.setValueTextSize(9f);
            lineData.setDrawValues(false);

            lineChart.setData(lineData);
            lineChart.notifyDataSetChanged();
            lineChart.invalidate();
        });
//        BarDataSet barDataSet = new BarDataSet()
//        userData.getRange();
    }

    @Override
    public void onValueSelected(Entry e, Highlight h) {

    }

    @Override
    public void onNothingSelected() {

    }
}
