package uk.ac.cam.cl.part1b.groupproject.echo.energybudget.fragments.tips;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import java.util.ArrayList;
import java.util.List;

import uk.ac.cam.cl.part1b.groupproject.echo.energybudget.R;

public class TipsFragment extends Fragment {
    private List<Tip> tips;
    private ListView listView;
    private CustomListAdapterTip listAdapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.tips_fragment, container, false);

        listView = view.findViewById(R.id.tips_listview);

        //todo initialise database
        tips = new ArrayList<>();

        listAdapter = new CustomListAdapterTip(tips, getContext());

        listView.setAdapter(listAdapter);

        return view;
    }

    @Override
    public void onStart() {
        tips.add(new Tip("First tip","Hello world",true,false, 5));
        tips.add(new Tip("Second tip", "Henry sucks", false, false, 1));

        listAdapter.sortDataSet();
        listAdapter.notifyDataSetChanged();

        //todo populate listview from database - order list
        super.onStart();
    }

    @Override
    public void onStop() {
        //todo write back listview
        super.onStop();
    }
}
