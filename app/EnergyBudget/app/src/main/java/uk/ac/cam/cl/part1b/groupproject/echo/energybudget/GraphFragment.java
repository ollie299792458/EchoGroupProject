package uk.ac.cam.cl.part1b.groupproject.echo.energybudget;

import android.graphics.Color;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentTransaction;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.BounceInterpolator;
import android.widget.FrameLayout;

import com.github.mikephil.charting.animation.Easing;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;

import java.util.ArrayList;
import java.util.List;

public class GraphFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.graph_fragment, container, false);

        LineChart lineChart = view.findViewById(R.id.lineChart);

        lineChart.setTouchEnabled(false);
        lineChart.getXAxis().setEnabled(false);
        lineChart.getAxisLeft().setEnabled(false);
        lineChart.getAxisRight().setEnabled(false);

        // Fill chart with some random data
        List<Entry> entries = new ArrayList<Entry>();
        for (int i = 0; i < 100; i++) {
            entries.add(new Entry((float) i, (float) Math.random()));
        }

        LineDataSet dataSet = new LineDataSet(entries, "Nice");
        dataSet.setColors(Color.BLUE);
        LineData lineData = new LineData(dataSet);
        lineChart.setData(lineData);

        lineChart.animateX(2000, Easing.EasingOption.EaseInSine);

        // Inflate the layout for this fragment
        return view;
    }
}
