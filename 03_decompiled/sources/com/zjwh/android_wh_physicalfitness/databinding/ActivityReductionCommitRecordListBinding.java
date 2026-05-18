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
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.bar.TitleBar;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityReductionCommitRecordListBinding implements ViewBinding {

    @NonNull
    public final LinearLayout hintParent;

    @NonNull
    public final ImageView ivRvEmpty;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final RecyclerView rvList;

    @NonNull
    public final SmartRefreshLayout srl;

    @NonNull
    public final TitleBar toolBar;

    @NonNull
    public final TextView tvEndOfSemester;

    @NonNull
    public final TextView tvRvEmpty;

    @NonNull
    public final TextView tvUnSelectTeacher;

    @NonNull
    public final TextView tvUnderReview;

    private ActivityReductionCommitRecordListBinding(@NonNull ConstraintLayout rootView, @NonNull LinearLayout hintParent, @NonNull ImageView ivRvEmpty, @NonNull RecyclerView rvList, @NonNull SmartRefreshLayout srl, @NonNull TitleBar toolBar, @NonNull TextView tvEndOfSemester, @NonNull TextView tvRvEmpty, @NonNull TextView tvUnSelectTeacher, @NonNull TextView tvUnderReview) {
        this.rootView = rootView;
        this.hintParent = hintParent;
        this.ivRvEmpty = ivRvEmpty;
        this.rvList = rvList;
        this.srl = srl;
        this.toolBar = toolBar;
        this.tvEndOfSemester = tvEndOfSemester;
        this.tvRvEmpty = tvRvEmpty;
        this.tvUnSelectTeacher = tvUnSelectTeacher;
        this.tvUnderReview = tvUnderReview;
    }

    @NonNull
    public static ActivityReductionCommitRecordListBinding bind(@NonNull View rootView) {
        int i = R.id.hintParent;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.ivRvEmpty;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.rvList;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                if (recyclerView != null) {
                    i = R.id.srl;
                    SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) ViewBindings.findChildViewById(rootView, i);
                    if (smartRefreshLayout != null) {
                        i = R.id.tool_bar;
                        TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                        if (titleBar != null) {
                            i = R.id.tvEndOfSemester;
                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView != null) {
                                i = R.id.tvRvEmpty;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView2 != null) {
                                    i = R.id.tvUnSelectTeacher;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView3 != null) {
                                        i = R.id.tvUnderReview;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView4 != null) {
                                            return new ActivityReductionCommitRecordListBinding((ConstraintLayout) rootView, linearLayout, imageView, recyclerView, smartRefreshLayout, titleBar, textView, textView2, textView3, textView4);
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
    public static ActivityReductionCommitRecordListBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityReductionCommitRecordListBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_reduction_commit_record_list, parent, false);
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
