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
public final class DialogCustomGoalDistanceBinding implements ViewBinding {

    @NonNull
    public final TextView btnConfirm;

    @NonNull
    public final ImageView dialogClose;

    @NonNull
    public final View dialogGrabber;

    @NonNull
    public final TextView dialogTitle;

    @NonNull
    public final EditText etDecimal;

    @NonNull
    public final EditText etInteger;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tvDot;

    @NonNull
    public final TextView tvRangeHint;

    @NonNull
    public final TextView tvUnit;

    private DialogCustomGoalDistanceBinding(@NonNull ConstraintLayout rootView, @NonNull TextView btnConfirm, @NonNull ImageView dialogClose, @NonNull View dialogGrabber, @NonNull TextView dialogTitle, @NonNull EditText etDecimal, @NonNull EditText etInteger, @NonNull TextView tvDot, @NonNull TextView tvRangeHint, @NonNull TextView tvUnit) {
        this.rootView = rootView;
        this.btnConfirm = btnConfirm;
        this.dialogClose = dialogClose;
        this.dialogGrabber = dialogGrabber;
        this.dialogTitle = dialogTitle;
        this.etDecimal = etDecimal;
        this.etInteger = etInteger;
        this.tvDot = tvDot;
        this.tvRangeHint = tvRangeHint;
        this.tvUnit = tvUnit;
    }

    @NonNull
    public static DialogCustomGoalDistanceBinding bind(@NonNull View rootView) {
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
                    i = R.id.et_decimal;
                    EditText editText = (EditText) ViewBindings.findChildViewById(rootView, i);
                    if (editText != null) {
                        i = R.id.et_integer;
                        EditText editText2 = (EditText) ViewBindings.findChildViewById(rootView, i);
                        if (editText2 != null) {
                            i = R.id.tv_dot;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView3 != null) {
                                i = R.id.tv_range_hint;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView4 != null) {
                                    i = R.id.tv_unit;
                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView5 != null) {
                                        return new DialogCustomGoalDistanceBinding((ConstraintLayout) rootView, textView, imageView, findChildViewById, textView2, editText, editText2, textView3, textView4, textView5);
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
    public static DialogCustomGoalDistanceBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static DialogCustomGoalDistanceBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_custom_goal_distance, parent, false);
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
