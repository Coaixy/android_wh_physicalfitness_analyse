package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityInterestLabelBinding implements ViewBinding {

    @NonNull
    public final LinearLayout flBottom;

    @NonNull
    public final View interLabelTitle;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final RecyclerView rvContent;

    @NonNull
    public final TextView tvSkip;

    @NonNull
    public final TextView tvStart;

    @NonNull
    public final TextView tvTitle;

    @NonNull
    public final TextView tvTitle01;

    private ActivityInterestLabelBinding(@NonNull ConstraintLayout rootView, @NonNull LinearLayout flBottom, @NonNull View interLabelTitle, @NonNull RecyclerView rvContent, @NonNull TextView tvSkip, @NonNull TextView tvStart, @NonNull TextView tvTitle, @NonNull TextView tvTitle01) {
        this.rootView = rootView;
        this.flBottom = flBottom;
        this.interLabelTitle = interLabelTitle;
        this.rvContent = rvContent;
        this.tvSkip = tvSkip;
        this.tvStart = tvStart;
        this.tvTitle = tvTitle;
        this.tvTitle01 = tvTitle01;
    }

    @NonNull
    public static ActivityInterestLabelBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.fl_bottom;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.inter_label_title))) != null) {
            i = R.id.rv_content;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
            if (recyclerView != null) {
                i = R.id.tv_skip;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.tv_start;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.tv_title;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            i = R.id.tv_title01;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView4 != null) {
                                return new ActivityInterestLabelBinding((ConstraintLayout) rootView, linearLayout, findChildViewById, recyclerView, textView, textView2, textView3, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityInterestLabelBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityInterestLabelBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_interest_label, parent, false);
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
