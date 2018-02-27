package uk.ac.cam.cl.part1b.groupproject.echo.energybudget.fragments.tips;

import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.design.widget.TabLayout;
import android.support.v4.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import uk.ac.cam.cl.part1b.groupproject.echo.energybudget.Analytics;
import uk.ac.cam.cl.part1b.groupproject.echo.energybudget.R;

public class TipsFragment extends Fragment {

    private static final String TIPS_DATABASE = "tips_database";
    private ListView listView;
    private CustomListAdapterTip listAdapter;
    private TabLayout tabLayout;

    public static TipDatabase tipDatabase;
    private List<Tip> tipsDisplayed;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        //todo add tips to saved instance state
        super.onCreate(savedInstanceState);
        
        if ( tipDatabase == null ){
            tipDatabase = TipDatabase.getInstance( getContext() );
        }

        tipDatabase.addTip(new Tip("Some Advice", "Ignore henry", true, false, 1, TipType.ADVICE));

        tipDatabase.addTip(new Tip("An upgrade", "Get a new henry", false, true, 1, TipType.UPGRADE));

        tipsDisplayed = new ArrayList<>();
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.tips_fragment, container, false);

        //initialise objects
        listView = view.findViewById(R.id.tips_listview);

        listAdapter = new CustomListAdapterTip(tipsDisplayed, getContext());

        listView.setAdapter(listAdapter);

        tabLayout = view.findViewById(R.id.tips_tabs);

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                //if upgrades
                if (tab.getPosition() == 0) {
                    tipsDisplayed.addAll(tipDatabase.getUpgrades());
                    listAdapter.notifyDataSetChanged();
                }

                //if advice
                if (tab.getPosition() == 1) {
                    tipsDisplayed.addAll(tipDatabase.getAdvice());
                    listAdapter.notifyDataSetChanged();
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
                //todo do more efficiently with two listViews
                tipsDisplayed.clear();
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
                //unused, maybe set scroll position to top, or return to list if tip expanded
            }
        });

        return view;
    }

    @Override
    public void onStart() {
        try {
            tipDatabase.readInstanceFromDisk(getContext());
        } catch (IOException e) {
            Log.w("TipsFragment","Failed to read tips from disk");
        } catch (ClassNotFoundException e) {
            Log.e("TipsFragment","Tips file on disk is corrupt");
        }

        //initialise advice
        tipsDisplayed.clear();
        tipsDisplayed.addAll(tipDatabase.getUpgrades());
        listAdapter.notifyDataSetChanged();

        super.onStart();
    }

    @Override
    public void onStop() {
        //may want to add more frequent writebacks, in the event of a crash this really won't work.
        try {
            tipDatabase.writeInstanceToDisk(getContext());
        } catch (IOException e) {
            Log.w("TipsFragment","Failed to write tips to disk");
        }
        super.onStop();
    }
}
