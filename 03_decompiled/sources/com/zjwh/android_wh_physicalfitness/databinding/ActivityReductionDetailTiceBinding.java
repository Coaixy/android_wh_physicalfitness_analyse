package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityReductionDetailTiceBinding implements ViewBinding {

    @NonNull
    public final LinearLayout bottomView;

    @NonNull
    public final ConstraintLayout feedBackContainer;

    @NonNull
    public final AppCompatImageView ivNode1;

    @NonNull
    public final AppCompatImageView ivNode2;

    @NonNull
    public final ConstraintLayout progressParent;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final RecyclerView rvCredential;

    @NonNull
    public final TitleBar toolBar;

    @NonNull
    public final TextView tvApplicationDate;

    @NonNull
    public final TextView tvCommit;

    @NonNull
    public final TextView tvContent1;

    @NonNull
    public final TextView tvContent2;

    @NonNull
    public final TextView tvNode1;

    @NonNull
    public final TextView tvNode2;

    @NonNull
    public final TextView tvRevertDate;

    @NonNull
    public final TextView tvStatus;

    @NonNull
    public final TextView tvTitle;

    @NonNull
    public final TextView tvTitleReason;

    @NonNull
    public final View vLine1;

    private ActivityReductionDetailTiceBinding(@NonNull ConstraintLayout rootView, @NonNull LinearLayout bottomView, @NonNull ConstraintLayout feedBackContainer, @NonNull AppCompatImageView ivNode1, @NonNull AppCompatImageView ivNode2, @NonNull ConstraintLayout progressParent, @NonNull RecyclerView rvCredential, @NonNull TitleBar toolBar, @NonNull TextView tvApplicationDate, @NonNull TextView tvCommit, @NonNull TextView tvContent1, @NonNull TextView tvContent2, @NonNull TextView tvNode1, @NonNull TextView tvNode2, @NonNull TextView tvRevertDate, @NonNull TextView tvStatus, @NonNull TextView tvTitle, @NonNull TextView tvTitleReason, @NonNull View vLine1) {
        this.rootView = rootView;
        this.bottomView = bottomView;
        this.feedBackContainer = feedBackContainer;
        this.ivNode1 = ivNode1;
        this.ivNode2 = ivNode2;
        this.progressParent = progressParent;
        this.rvCredential = rvCredential;
        this.toolBar = toolBar;
        this.tvApplicationDate = tvApplicationDate;
        this.tvCommit = tvCommit;
        this.tvContent1 = tvContent1;
        this.tvContent2 = tvContent2;
        this.tvNode1 = tvNode1;
        this.tvNode2 = tvNode2;
        this.tvRevertDate = tvRevertDate;
        this.tvStatus = tvStatus;
        this.tvTitle = tvTitle;
        this.tvTitleReason = tvTitleReason;
        this.vLine1 = vLine1;
    }

    @NonNull
    public static ActivityReductionDetailTiceBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.bottomView;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.feedBackContainer;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
            if (constraintLayout != null) {
                i = R.id.ivNode1;
                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                if (appCompatImageView != null) {
                    i = R.id.ivNode2;
                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                    if (appCompatImageView2 != null) {
                        i = R.id.progressParent;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                        if (constraintLayout2 != null) {
                            i = R.id.rvCredential;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                            if (recyclerView != null) {
                                i = R.id.tool_bar;
                                TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                                if (titleBar != null) {
                                    i = R.id.tvApplicationDate;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView != null) {
                                        i = R.id.tvCommit;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView2 != null) {
                                            i = R.id.tvContent1;
                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView3 != null) {
                                                i = R.id.tvContent2;
                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView4 != null) {
                                                    i = R.id.tvNode1;
                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView5 != null) {
                                                        i = R.id.tvNode2;
                                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView6 != null) {
                                                            i = R.id.tvRevertDate;
                                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView7 != null) {
                                                                i = R.id.tvStatus;
                                                                TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                if (textView8 != null) {
                                                                    i = R.id.tvTitle;
                                                                    TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (textView9 != null) {
                                                                        i = R.id.tvTitleReason;
                                                                        TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                        if (textView10 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.vLine1))) != null) {
                                                                            return new ActivityReductionDetailTiceBinding((ConstraintLayout) rootView, linearLayout, constraintLayout, appCompatImageView, appCompatImageView2, constraintLayout2, recyclerView, titleBar, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, findChildViewById);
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
    public static ActivityReductionDetailTiceBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityReductionDetailTiceBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_reduction_detail_tice, parent, false);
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
