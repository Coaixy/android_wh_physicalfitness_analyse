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
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityReductionDetailBinding implements ViewBinding {

    @NonNull
    public final LinearLayout bottomView;

    @NonNull
    public final LinearLayout feedBackContainer;

    @NonNull
    public final ImageView ivNode1;

    @NonNull
    public final ImageView ivNode2;

    @NonNull
    public final ImageView ivNode3;

    @NonNull
    public final ConstraintLayout progressParent;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final RecyclerView rvCredential;

    @NonNull
    public final TitleBar toolBar;

    @NonNull
    public final TextView tvCommit;

    @NonNull
    public final TextView tvNode1;

    @NonNull
    public final TextView tvNode2;

    @NonNull
    public final TextView tvNode3;

    @NonNull
    public final TextView tvRevertDate;

    @NonNull
    public final TextView tvTitleReason;

    @NonNull
    public final View vLine1;

    @NonNull
    public final View vLine2;

    private ActivityReductionDetailBinding(@NonNull ConstraintLayout rootView, @NonNull LinearLayout bottomView, @NonNull LinearLayout feedBackContainer, @NonNull ImageView ivNode1, @NonNull ImageView ivNode2, @NonNull ImageView ivNode3, @NonNull ConstraintLayout progressParent, @NonNull RecyclerView rvCredential, @NonNull TitleBar toolBar, @NonNull TextView tvCommit, @NonNull TextView tvNode1, @NonNull TextView tvNode2, @NonNull TextView tvNode3, @NonNull TextView tvRevertDate, @NonNull TextView tvTitleReason, @NonNull View vLine1, @NonNull View vLine2) {
        this.rootView = rootView;
        this.bottomView = bottomView;
        this.feedBackContainer = feedBackContainer;
        this.ivNode1 = ivNode1;
        this.ivNode2 = ivNode2;
        this.ivNode3 = ivNode3;
        this.progressParent = progressParent;
        this.rvCredential = rvCredential;
        this.toolBar = toolBar;
        this.tvCommit = tvCommit;
        this.tvNode1 = tvNode1;
        this.tvNode2 = tvNode2;
        this.tvNode3 = tvNode3;
        this.tvRevertDate = tvRevertDate;
        this.tvTitleReason = tvTitleReason;
        this.vLine1 = vLine1;
        this.vLine2 = vLine2;
    }

    @NonNull
    public static ActivityReductionDetailBinding bind(@NonNull View rootView) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.bottomView;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.feedBackContainer;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
            if (linearLayout2 != null) {
                i = R.id.ivNode1;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.ivNode2;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView2 != null) {
                        i = R.id.ivNode3;
                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                        if (imageView3 != null) {
                            i = R.id.progressParent;
                            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                            if (constraintLayout != null) {
                                i = R.id.rvCredential;
                                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                if (recyclerView != null) {
                                    i = R.id.tool_bar;
                                    TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                                    if (titleBar != null) {
                                        i = R.id.tvCommit;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView != null) {
                                            i = R.id.tvNode1;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView2 != null) {
                                                i = R.id.tvNode2;
                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView3 != null) {
                                                    i = R.id.tvNode3;
                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView4 != null) {
                                                        i = R.id.tvRevertDate;
                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView5 != null) {
                                                            i = R.id.tvTitleReason;
                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView6 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.vLine1))) != null && (findChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.vLine2))) != null) {
                                                                return new ActivityReductionDetailBinding((ConstraintLayout) rootView, linearLayout, linearLayout2, imageView, imageView2, imageView3, constraintLayout, recyclerView, titleBar, textView, textView2, textView3, textView4, textView5, textView6, findChildViewById, findChildViewById2);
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
    public static ActivityReductionDetailBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityReductionDetailBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_reduction_detail, parent, false);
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
