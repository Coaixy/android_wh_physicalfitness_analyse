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
public final class ItemReductionBinding implements ViewBinding {

    @NonNull
    public final ImageView ivGuide;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final View splitLine;

    @NonNull
    public final TextView tvCommitTime;

    @NonNull
    public final TextView tvSemester;

    @NonNull
    public final TextView tvStatus;

    private ItemReductionBinding(@NonNull ConstraintLayout rootView, @NonNull ImageView ivGuide, @NonNull View splitLine, @NonNull TextView tvCommitTime, @NonNull TextView tvSemester, @NonNull TextView tvStatus) {
        this.rootView = rootView;
        this.ivGuide = ivGuide;
        this.splitLine = splitLine;
        this.tvCommitTime = tvCommitTime;
        this.tvSemester = tvSemester;
        this.tvStatus = tvStatus;
    }

    @NonNull
    public static ItemReductionBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.ivGuide;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.splitLine))) != null) {
            i = R.id.tvCommitTime;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.tvSemester;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.tvStatus;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        return new ItemReductionBinding((ConstraintLayout) rootView, imageView, findChildViewById, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemReductionBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemReductionBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_reduction, parent, false);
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
