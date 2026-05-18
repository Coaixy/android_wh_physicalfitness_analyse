package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class DialogGymTrainingUnqualifiedBinding implements ViewBinding {

    @NonNull
    public final TextView btnKnow;

    @NonNull
    public final ImageView ivClose;

    @NonNull
    public final LinearLayout llImageText;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tvTip;

    @NonNull
    public final TextView tvTitle;

    @NonNull
    public final TextView tvUnqualifiedReason;

    @NonNull
    public final TextView tvUnqualifiedTip;

    private DialogGymTrainingUnqualifiedBinding(@NonNull ConstraintLayout rootView, @NonNull TextView btnKnow, @NonNull ImageView ivClose, @NonNull LinearLayout llImageText, @NonNull TextView tvTip, @NonNull TextView tvTitle, @NonNull TextView tvUnqualifiedReason, @NonNull TextView tvUnqualifiedTip) {
        this.rootView = rootView;
        this.btnKnow = btnKnow;
        this.ivClose = ivClose;
        this.llImageText = llImageText;
        this.tvTip = tvTip;
        this.tvTitle = tvTitle;
        this.tvUnqualifiedReason = tvUnqualifiedReason;
        this.tvUnqualifiedTip = tvUnqualifiedTip;
    }

    @NonNull
    public static DialogGymTrainingUnqualifiedBinding bind(@NonNull View rootView) {
        int i = R.id.btnKnow;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.ivClose;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.llImageText;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout != null) {
                    i = R.id.tvTip;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.tvTitle;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            i = R.id.tvUnqualifiedReason;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView4 != null) {
                                i = R.id.tvUnqualifiedTip;
                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView5 != null) {
                                    return new DialogGymTrainingUnqualifiedBinding((ConstraintLayout) rootView, textView, imageView, linearLayout, textView2, textView3, textView4, textView5);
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
    public static DialogGymTrainingUnqualifiedBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static DialogGymTrainingUnqualifiedBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_gym_training_unqualified, parent, false);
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
