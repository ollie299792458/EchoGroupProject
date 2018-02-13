package uk.ac.cam.cl.part1b.groupproject.echo.energybudget;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;

public class BadgesFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.badges_fragment, container, false);

        GridView gridview = view.findViewById(R.id.badges_grid);
        gridview.setAdapter(new BadgeAdapter(getContext()));
        return view;
    }
}
