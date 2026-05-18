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
import com.zjwh.android_wh_physicalfitness.view.TextViewDrawable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class RunHistoryListItemBinding implements ViewBinding {

    @NonNull
    public final TextView bottomView;

    @NonNull
    public final ConstraintLayout cllayout;

    @NonNull
    public final ImageView itemThemeImg;

    @NonNull
    public final View itemTopView;

    @NonNull
    public final ImageView ivNode;

    @NonNull
    public final ImageView ivPrize;

    @NonNull
    public final View line;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextViewDrawable tvCheckDetail;

    @NonNull
    public final TextView tvReload;

    @NonNull
    public final TextView tvRunDis;

    @NonNull
    public final TextView tvRunDisPrize;

    @NonNull
    public final TextView tvRunTime;

    @NonNull
    public final TextView tvStartTime;

    @NonNull
    public final TextView tvStatus;

    @NonNull
    public final TextView tvType;

    @NonNull
    public final TextView txtKm;

    @NonNull
    public final TextView txtRunDis;

    @NonNull
    public final TextView txtRunTime;

    private RunHistoryListItemBinding(@NonNull ConstraintLayout rootView, @NonNull TextView bottomView, @NonNull ConstraintLayout cllayout, @NonNull ImageView itemThemeImg, @NonNull View itemTopView, @NonNull ImageView ivNode, @NonNull ImageView ivPrize, @NonNull View line, @NonNull TextViewDrawable tvCheckDetail, @NonNull TextView tvReload, @NonNull TextView tvRunDis, @NonNull TextView tvRunDisPrize, @NonNull TextView tvRunTime, @NonNull TextView tvStartTime, @NonNull TextView tvStatus, @NonNull TextView tvType, @NonNull TextView txtKm, @NonNull TextView txtRunDis, @NonNull TextView txtRunTime) {
        this.rootView = rootView;
        this.bottomView = bottomView;
        this.cllayout = cllayout;
        this.itemThemeImg = itemThemeImg;
        this.itemTopView = itemTopView;
        this.ivNode = ivNode;
        this.ivPrize = ivPrize;
        this.line = line;
        this.tvCheckDetail = tvCheckDetail;
        this.tvReload = tvReload;
        this.tvRunDis = tvRunDis;
        this.tvRunDisPrize = tvRunDisPrize;
        this.tvRunTime = tvRunTime;
        this.tvStartTime = tvStartTime;
        this.tvStatus = tvStatus;
        this.tvType = tvType;
        this.txtKm = txtKm;
        this.txtRunDis = txtRunDis;
        this.txtRunTime = txtRunTime;
    }

    @NonNull
    public static RunHistoryListItemBinding bind(@NonNull View rootView) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.bottom_view;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.cllayout;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
            if (constraintLayout != null) {
                i = R.id.item_themeImg;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.item_top_view))) != null) {
                    i = R.id.iv_node;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView2 != null) {
                        i = R.id.ivPrize;
                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                        if (imageView3 != null && (findChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.line))) != null) {
                            i = R.id.tvCheckDetail;
                            TextViewDrawable textViewDrawable = (TextViewDrawable) ViewBindings.findChildViewById(rootView, i);
                            if (textViewDrawable != null) {
                                i = R.id.tvReload;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView2 != null) {
                                    i = R.id.tvRunDis;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView3 != null) {
                                        i = R.id.tvRunDisPrize;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView4 != null) {
                                            i = R.id.tvRunTime;
                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView5 != null) {
                                                i = R.id.tv_start_time;
                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView6 != null) {
                                                    i = R.id.tvStatus;
                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView7 != null) {
                                                        i = R.id.tvType;
                                                        TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView8 != null) {
                                                            i = R.id.txtKm;
                                                            TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView9 != null) {
                                                                i = R.id.txtRunDis;
                                                                TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                if (textView10 != null) {
                                                                    i = R.id.txtRunTime;
                                                                    TextView textView11 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (textView11 != null) {
                                                                        return new RunHistoryListItemBinding((ConstraintLayout) rootView, textView, constraintLayout, imageView, findChildViewById, imageView2, imageView3, findChildViewById2, textViewDrawable, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11);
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
    public static RunHistoryListItemBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static RunHistoryListItemBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.run_history_list_item, parent, false);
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
