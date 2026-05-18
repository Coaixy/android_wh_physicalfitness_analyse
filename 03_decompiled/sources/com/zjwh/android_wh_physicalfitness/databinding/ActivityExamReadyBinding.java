package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityExamReadyBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout clDetail;

    @NonNull
    public final ConstraintLayout clSimulateHistory;

    @NonNull
    public final ImageView ivBack;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final RecyclerView rvContent;

    @NonNull
    public final TextView tv01;

    @NonNull
    public final TextView tv02;

    @NonNull
    public final TextView tv03;

    @NonNull
    public final TextView tv04;

    @NonNull
    public final TextView tv05;

    @NonNull
    public final TextView tvBarTitle;

    @NonNull
    public final TextView tvComponent;

    @NonNull
    public final TextView tvDate;

    @NonNull
    public final TextView tvDuration;

    @NonNull
    public final TextView tvFormalTips;

    @NonNull
    public final TextView tvName;

    @NonNull
    public final TextView tvStart;

    @NonNull
    public final TextView tvTotalScore;

    @NonNull
    public final View vHead;

    private ActivityExamReadyBinding(@NonNull ConstraintLayout rootView, @NonNull ConstraintLayout clDetail, @NonNull ConstraintLayout clSimulateHistory, @NonNull ImageView ivBack, @NonNull RecyclerView rvContent, @NonNull TextView tv01, @NonNull TextView tv02, @NonNull TextView tv03, @NonNull TextView tv04, @NonNull TextView tv05, @NonNull TextView tvBarTitle, @NonNull TextView tvComponent, @NonNull TextView tvDate, @NonNull TextView tvDuration, @NonNull TextView tvFormalTips, @NonNull TextView tvName, @NonNull TextView tvStart, @NonNull TextView tvTotalScore, @NonNull View vHead) {
        this.rootView = rootView;
        this.clDetail = clDetail;
        this.clSimulateHistory = clSimulateHistory;
        this.ivBack = ivBack;
        this.rvContent = rvContent;
        this.tv01 = tv01;
        this.tv02 = tv02;
        this.tv03 = tv03;
        this.tv04 = tv04;
        this.tv05 = tv05;
        this.tvBarTitle = tvBarTitle;
        this.tvComponent = tvComponent;
        this.tvDate = tvDate;
        this.tvDuration = tvDuration;
        this.tvFormalTips = tvFormalTips;
        this.tvName = tvName;
        this.tvStart = tvStart;
        this.tvTotalScore = tvTotalScore;
        this.vHead = vHead;
    }

    @NonNull
    public static ActivityExamReadyBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.cl_detail;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
        if (constraintLayout != null) {
            i = R.id.cl_simulate_history;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
            if (constraintLayout2 != null) {
                i = R.id.iv_back;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.rv_content;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                    if (recyclerView != null) {
                        i = R.id.tv_01;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView != null) {
                            i = R.id.tv_02;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                i = R.id.tv_03;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView3 != null) {
                                    i = R.id.tv_04;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView4 != null) {
                                        i = R.id.tv_05;
                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView5 != null) {
                                            i = R.id.tv_bar_title;
                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView6 != null) {
                                                i = R.id.tv_component;
                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView7 != null) {
                                                    i = R.id.tv_date;
                                                    TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView8 != null) {
                                                        i = R.id.tv_duration;
                                                        TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView9 != null) {
                                                            i = R.id.tv_formal_tips;
                                                            TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView10 != null) {
                                                                i = R.id.tv_name;
                                                                TextView textView11 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                if (textView11 != null) {
                                                                    i = R.id.tv_start;
                                                                    TextView textView12 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (textView12 != null) {
                                                                        i = R.id.tv_total_score;
                                                                        TextView textView13 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                        if (textView13 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.v_head))) != null) {
                                                                            return new ActivityExamReadyBinding((ConstraintLayout) rootView, constraintLayout, constraintLayout2, imageView, recyclerView, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, findChildViewById);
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
    public static ActivityExamReadyBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityExamReadyBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_exam_ready, parent, false);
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
