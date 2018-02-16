package uk.ac.cam.cl.part1b.groupproject.echo.energybudget.fragments.tips;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import java.util.List;

import uk.ac.cam.cl.part1b.groupproject.echo.energybudget.R;

public class TipsFragment extends Fragment {
    private List<Tip> tips;
    private ListView listView;
    private CustomListAdapterTip listAdapterTip;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.tips_fragment, container, false);
    }

    @Override
    public void onStart() {
        super.onStart();
    }

    @Override
    public void onStop() {
        super.onStop();
    }
}
