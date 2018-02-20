package uk.ac.cam.cl.part1b.groupproject.echo.energybudget.fragments.tips;

import android.app.Activity;
import android.content.Context;
import android.support.annotation.NonNull;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;

import java.util.Comparator;
import java.util.List;

import uk.ac.cam.cl.part1b.groupproject.echo.energybudget.MainActivity;
import uk.ac.cam.cl.part1b.groupproject.echo.energybudget.R;

/**
 * Created by oliver on 13/02/18.
 *
 * Standard custom list adapter for java
 */

public class CustomListAdapterTip extends ArrayAdapter<Tip> implements View.OnClickListener{

    private List<Tip> dataSet;
    Context mContext;
    private int oldDescColor;
    private int oldTitleColor;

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
            //todo add undo toast
            case R.id.tips_done:
                dataSet.get(position).setDone(!dataSet.get(position).isDone());
                this.notifyDataSetChanged();
                break;
            case R.id.tips_ignore:
                dataSet.get(position).setIgnored(!dataSet.get(position).isIgnored());
                this.notifyDataSetChanged();
                break;
        }
    }

    //todo add separators
    //todo pad tips

    /**
     * Sort data according Tip.compareTo()
     */
    private void sortDataSet() {
        dataSet.sort(Comparator.naturalOrder());
    }

    @Override
    public void notifyDataSetChanged() {
        sortDataSet();
        super.notifyDataSetChanged();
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

            oldDescColor = viewHolder.tipDescription.getCurrentTextColor();
            oldTitleColor = viewHolder.tipTitle.getCurrentTextColor();

            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }

        //TODO maybe add animation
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
        viewHolder.tipDone.setEnabled(true);
        viewHolder.tipIgnored.setEnabled(true);
        viewHolder.tipDone.setText(R.string.done);
        viewHolder.tipIgnored.setText(R.string.ignore);
        deshade(viewHolder);
        if (tip.isDone()) {
            viewHolder.tipIgnored.setEnabled(false);
            viewHolder.tipDone.setText(R.string.not_done);
            shade(viewHolder);
        }
        if (tip.isIgnored()) {
            viewHolder.tipDone.setEnabled(false);
            viewHolder.tipIgnored.setText(R.string.not_ignored);
            shade(viewHolder);
        }
        // Return the completed view to render on screen
        return convertView;
    }

    private void deshade(ViewHolder viewHolder) {
        viewHolder.tipTitle.setTextColor(oldTitleColor);
        viewHolder.tipDescription.setTextColor(oldDescColor);
    }

    private void shade(ViewHolder viewHolder) {
        viewHolder.tipTitle.setTextColor(mContext.getColor(R.color.greyed_out));
        viewHolder.tipDescription.setTextColor(mContext.getColor(R.color.greyed_out));
    }
}