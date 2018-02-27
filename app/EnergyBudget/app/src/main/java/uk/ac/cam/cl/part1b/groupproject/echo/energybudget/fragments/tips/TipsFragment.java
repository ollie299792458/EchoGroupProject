package uk.ac.cam.cl.part1b.groupproject.echo.energybudget.fragments.tips;

import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.design.widget.TabLayout;
import android.support.v4.app.Fragment;
import android.support.v4.widget.SwipeRefreshLayout;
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
import uk.ac.cam.cl.part1b.groupproject.echo.energybudget.UserData;

public class TipsFragment extends Fragment {

    private static final String TIPS_DATABASE = "tips_database";
    private CustomListAdapterTip listAdapter;
    private SwipeRefreshLayout swipeRefreshLayout;

    private TipDatabase tipDatabase;
    private List<Tip> tipsDisplayed;
    private TipType tabSelected = TipType.UPGRADE;
    private Analytics analytics;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        //todo add tips to saved instance state
        super.onCreate(savedInstanceState);
        
        if ( tipDatabase == null ){
            tipDatabase = TipDatabase.getInstance(getContext());
        }

        tipDatabase.addTip(new Tip("Some Advice", "Ignore henry", true, false, 1, TipType.ADVICE),getContext());

        tipDatabase.addTip(new Tip("An upgrade", "Get a new henry", false, true, 1, TipType.UPGRADE), getContext());

        tipsDisplayed = new ArrayList<>();
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.tips_fragment, container, false);

        //initialise objects
        ListView listView = view.findViewById(R.id.tips_listview);
        listAdapter = new CustomListAdapterTip(tipsDisplayed, getContext());
        listView.setAdapter(listAdapter);
        UserData.getUser(userData ->{
            analytics = new Analytics(userData);
        });

        swipeRefreshLayout = view.findViewById(R.id.tipsswiperefresh);
        swipeRefreshLayout.setOnRefreshListener(this::refresh);

        TabLayout tabLayout = view.findViewById(R.id.tips_tabs);
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                //if upgrades
                if (tab.getPosition() == 0) {
                    tabSelected = TipType.UPGRADE;
                    refresh();
                }

                //if advice
                if (tab.getPosition() == 1) {
                    tabSelected = TipType.ADVICE;
                    refresh();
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
    public void onResume() {

        refresh();

        super.onResume();
    }

    private void refresh() {
        analytics.generateAdviceTips(tips -> {tipDatabase.setAdviceTips(tips,getContext());finishRefresh(TipType.ADVICE);});
        analytics.generateUpgradeTips(tips -> {tipDatabase.setUpgradeTips(tips,getContext());finishRefresh(TipType.UPGRADE);});

        tipDatabase.addTip(new Tip("An upgrade", "Get a better refresh", true, 1, TipType.UPGRADE), getContext());

    }

    private void finishRefresh(TipType type) {
        if (tabSelected == type) {
            tipsDisplayed.clear();
            if (tabSelected == TipType.UPGRADE) {
                tipsDisplayed.addAll(tipDatabase.getUpgrades());
            } else if (tabSelected == TipType.ADVICE) {
                tipsDisplayed.addAll(tipDatabase.getAdvice());
            }
            listAdapter.notifyDataSetChanged();
        }
        swipeRefreshLayout.setRefreshing(false);
    }
}
