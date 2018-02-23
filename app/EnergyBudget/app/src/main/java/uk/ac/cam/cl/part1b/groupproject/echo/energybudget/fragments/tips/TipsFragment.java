package uk.ac.cam.cl.part1b.groupproject.echo.energybudget.fragments.tips;

import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import uk.ac.cam.cl.part1b.groupproject.echo.energybudget.R;

public class TipsFragment extends Fragment {

    private ListView listView;
    private CustomListAdapterTip listAdapter;

    private TipDatabase tipDatabase;
    private List<Tip> tips;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        //todo add tips to saved instance state
        super.onCreate(savedInstanceState);

        if ( tipDatabase == null ){
            tipDatabase = TipDatabase.getInstance( getContext() );
        }

        tips = new ArrayList<>();
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.tips_fragment, container, false);

        //initialise objects
        listView = view.findViewById(R.id.tips_listview);

        listAdapter = new CustomListAdapterTip(tips, getContext());

        listView.setAdapter(listAdapter);

        return view;
    }

    @Override
    public void onStart() {
        try {
            tipDatabase.readInstanceFromDisk();
        } catch (IOException e) {
            Log.w("TipsFragment","Failed to read tips from disk");
        } catch (ClassNotFoundException e) {
            Log.e("TipsFragment","Tips file on disk is corrupt");
        }

        tips.addAll(tipDatabase.getAllTips());

        //debug code
        //if (tips.size() == 0) {
            tips.add(new Tip("First tip","Hello world",true,false, 5));
            tips.add(new Tip("Second tip", "Henry sucks", false, false, 1));

        //}

        listAdapter.notifyDataSetChanged();

        super.onStart();
    }

    @Override
    public void onStop() {
        try {
            tipDatabase.writeInstanceToDisk();
        } catch (IOException e) {
            Log.w("TipsFragment","Failed to write tips to disk");
        }
        super.onStop();
    }
}
