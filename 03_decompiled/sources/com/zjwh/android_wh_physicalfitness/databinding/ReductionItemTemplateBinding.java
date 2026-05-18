package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ReductionItemTemplateBinding implements ViewBinding {

    @NonNull
    public final ImageView ivGree;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tvApplicationDate;

    @NonNull
    public final TextView tvContent1;

    @NonNull
    public final TextView tvIndoorRun;

    @NonNull
    public final TextView tvKewaiRun;

    @NonNull
    public final TextView tvMorningRun;

    @NonNull
    public final TextView tvSemester;

    private ReductionItemTemplateBinding(@NonNull ConstraintLayout rootView, @NonNull ImageView ivGree, @NonNull TextView tvApplicationDate, @NonNull TextView tvContent1, @NonNull TextView tvIndoorRun, @NonNull TextView tvKewaiRun, @NonNull TextView tvMorningRun, @NonNull TextView tvSemester) {
        this.rootView = rootView;
        this.ivGree = ivGree;
        this.tvApplicationDate = tvApplicationDate;
        this.tvContent1 = tvContent1;
        this.tvIndoorRun = tvIndoorRun;
        this.tvKewaiRun = tvKewaiRun;
        this.tvMorningRun = tvMorningRun;
        this.tvSemester = tvSemester;
    }

    @NonNull
    public static ReductionItemTemplateBinding bind(@NonNull View rootView) {
        int i = R.id.ivGree;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.tvApplicationDate;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.tvContent1;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.tvIndoorRun;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        i = R.id.tvKewaiRun;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView4 != null) {
                            i = R.id.tvMorningRun;
                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView5 != null) {
                                i = R.id.tvSemester;
                                TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView6 != null) {
                                    return new ReductionItemTemplateBinding((ConstraintLayout) rootView, imageView, textView, textView2, textView3, textView4, textView5, textView6);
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
    public static ReductionItemTemplateBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ReductionItemTemplateBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.reduction_item_template, parent, false);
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
