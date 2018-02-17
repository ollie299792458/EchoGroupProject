package uk.ac.cam.cl.part1b.groupproject.echo.energybudget.fragments.tips;

import android.content.Context;
import android.support.annotation.NonNull;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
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

        switch (v.getId())
        {
            case R.id.tips_done:
                dataSet.get(position).setDone(true);
                this.notifyDataSetChanged();
                break;
            case R.id.tips_ignore:
                dataSet.get(position).setIgnored(true);
                this.notifyDataSetChanged();
                break;
        }
    }

    //todo if done don't show done, if ignored don't show ignore
    //todo add seperators
    //todo shade done and ignored
    //todo pad tips

    public void sortDataSet() {
        dataSet.sort((tip1, tip2) -> {
            int less = 1;
            int more = -1;
            if (tip1.isDone() && !tip2.isDone()) {
                return less;
            }
            if (!tip1.isDone() && tip2.isDone()) {
                return more;
            }
            if (tip1.isIgnored() && !tip2.isIgnored()) {
                return less;
            }
            if (!tip1.isIgnored() && tip2.isIgnored()) {
                return more;
            }
            if (tip1.isDone() && tip2.isIgnored()) {
                return less;
            }
            if (tip1.isIgnored() && tip2.isDone()) {
                return more;
            }
            if (tip1.getImportance() > tip2.getImportance()) {
                return more;
            }
            if (tip2.getImportance() > tip1.getImportance()) {
                return less;
            }
            return tip1.getTitle().compareTo(tip2.getTitle());
        });
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        // Get the data item for this position
        Tip tip = getItem(position);
        // Check if an existing view is being reused, otherwise inflate the view
        ViewHolder viewHolder; // view lookup cache stored in tag

        //sort dataset
        sortDataSet();

        if (convertView == null) {

            viewHolder = new ViewHolder();
            LayoutInflater inflater = LayoutInflater.from(mContext);
            convertView = inflater.inflate(R.layout.tips_custom_list_item, parent, false);
            viewHolder.tipTitle = convertView.findViewById(R.id.tip_title);
            viewHolder.tipDescription = convertView.findViewById(R.id.tip_description);
            viewHolder.tipDone = convertView.findViewById(R.id.tips_done);
            viewHolder.tipIgnored = convertView.findViewById(R.id.tips_ignore);

            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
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
        viewHolder.tipIgnored.setTag(position);
        viewHolder.tipDone.setTag(position);
        // Return the completed view to render on screen
        return convertView;
    }
}