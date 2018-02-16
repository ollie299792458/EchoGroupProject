package uk.ac.cam.cl.part1b.groupproject.echo.energybudget.fragments.tips;

import android.content.Context;
import android.support.annotation.NonNull;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

import uk.ac.cam.cl.part1b.groupproject.echo.energybudget.R;

/**
 * Created by oliver on 13/02/18.
 */

public class CustomListAdapterTip extends ArrayAdapter<Tip> implements View.OnClickListener{

    private List<Tip> dataSet;
    Context mContext;

    // View lookup cache
    private static class ViewHolder {
        TextView tipTitle;
        TextView tipDescription;
        Button tipDone;
        Button tipIgnored;
    }

    public CustomListAdapterTip(List<Tip> data, Context context) {
        super(context, R.layout.tips_custom_list_item, data);
        this.dataSet = data;
        this.mContext=context;

    }

    @Override
    public void onClick(View v) {

        int position=(Integer) v.getTag();
        Tip dataModel=(Tip) getItem(position);

        switch (v.getId())
        {
            case R.id.tips_done:
                //todo fill in
                break;
            case R.id.tips_ignore:
                //todo fill in
                break;
        }
    }

    private int lastPosition = -1;

    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        // Get the data item for this position
        Tip tip = getItem(position);
        // Check if an existing view is being reused, otherwise inflate the view
        ViewHolder viewHolder; // view lookup cache stored in tag

        final View result;

        if (convertView == null) {

            viewHolder = new ViewHolder();
            LayoutInflater inflater = LayoutInflater.from(getContext());
            convertView = inflater.inflate(R.layout.tips_custom_list_item, parent, false);
            viewHolder.tipTitle = convertView.findViewById(R.id.tip_title);
            viewHolder.tipDescription = convertView.findViewById(R.id.tip_description);
            viewHolder.tipDone = convertView.findViewById(R.id.tips_done);
            viewHolder.tipIgnored = convertView.findViewById(R.id.tips_ignore);

            result=convertView;

            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
            result=convertView;
        }

        //todo maybe
        /*
        Animation animation = AnimationUtils.loadAnimation(mContext, (position > lastPosition) ? R.anim.up_from_bottom : R.anim.down_from_top);
        result.startAnimation(animation);
        lastPosition = position;*/

        viewHolder.tipTitle.setText(tip.getTitle());
        viewHolder.tipDescription.setText(tip.getDescription());
        viewHolder.tipIgnored.setOnClickListener(this);
        viewHolder.tipDone.setOnClickListener(this);
        // Return the completed view to render on screen
        return convertView;
    }
}