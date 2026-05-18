package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class DialogCustomGoalDurationBinding implements ViewBinding {

    @NonNull
    public final TextView btnConfirm;

    @NonNull
    public final ImageView dialogClose;

    @NonNull
    public final View dialogGrabber;

    @NonNull
    public final TextView dialogTitle;

    @NonNull
    public final EditText etHour;

    @NonNull
    public final EditText etMinute;

    @NonNull
    public final EditText etSecond;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tvColon1;

    @NonNull
    public final TextView tvColon2;

    @NonNull
    public final TextView tvRangeHint;

    @NonNull
    public final TextView tvUnit;

    private DialogCustomGoalDurationBinding(@NonNull ConstraintLayout rootView, @NonNull TextView btnConfirm, @NonNull ImageView dialogClose, @NonNull View dialogGrabber, @NonNull TextView dialogTitle, @NonNull EditText etHour, @NonNull EditText etMinute, @NonNull EditText etSecond, @NonNull TextView tvColon1, @NonNull TextView tvColon2, @NonNull TextView tvRangeHint, @NonNull TextView tvUnit) {
        this.rootView = rootView;
        this.btnConfirm = btnConfirm;
        this.dialogClose = dialogClose;
        this.dialogGrabber = dialogGrabber;
        this.dialogTitle = dialogTitle;
        this.etHour = etHour;
        this.etMinute = etMinute;
        this.etSecond = etSecond;
        this.tvColon1 = tvColon1;
        this.tvColon2 = tvColon2;
        this.tvRangeHint = tvRangeHint;
        this.tvUnit = tvUnit;
    }

    @NonNull
    public static DialogCustomGoalDurationBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.btn_confirm;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.dialog_close;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.dialog_grabber))) != null) {
                i = R.id.dialog_title;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.et_hour;
                    EditText editText = (EditText) ViewBindings.findChildViewById(rootView, i);
                    if (editText != null) {
                        i = R.id.et_minute;
                        EditText editText2 = (EditText) ViewBindings.findChildViewById(rootView, i);
                        if (editText2 != null) {
                            i = R.id.et_second;
                            EditText editText3 = (EditText) ViewBindings.findChildViewById(rootView, i);
                            if (editText3 != null) {
                                i = R.id.tv_colon1;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView3 != null) {
                                    i = R.id.tv_colon2;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView4 != null) {
                                        i = R.id.tv_range_hint;
                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView5 != null) {
                                            i = R.id.tv_unit;
                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView6 != null) {
                                                return new DialogCustomGoalDurationBinding((ConstraintLayout) rootView, textView, imageView, findChildViewById, textView2, editText, editText2, editText3, textView3, textView4, textView5, textView6);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogCustomGoalDurationBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static DialogCustomGoalDurationBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_custom_goal_duration, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
