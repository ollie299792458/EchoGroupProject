package uk.ac.cam.cl.part1b.groupproject.echo.energybudget;

import android.content.Context;
import android.graphics.Color;
import android.support.v4.content.ContextCompat;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.RadioButton;

/**
 * Created by Aiden on 17/02/2018.
 */

public class TimeSelectRadioButton extends android.support.v7.widget.AppCompatRadioButton {
    public TimeSelectRadioButton(Context context) {
        super(context);
        setLayoutAttrs();
    }

    public TimeSelectRadioButton(Context context, AttributeSet attrs) {
        super(context, attrs);
        setLayoutAttrs();
    }

    public TimeSelectRadioButton(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        setLayoutAttrs();
    }

    private void setLayoutAttrs() {
        setBackground(ContextCompat.getDrawable(getContext(), R.drawable.time_select_background));
        setButtonDrawable(R.color.transparent);
    }
}
