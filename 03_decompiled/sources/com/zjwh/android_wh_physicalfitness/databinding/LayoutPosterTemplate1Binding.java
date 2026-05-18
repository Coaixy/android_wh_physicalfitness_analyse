package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class LayoutPosterTemplate1Binding implements ViewBinding {

    @NonNull
    public final ImageView ivChartFlutter;

    @NonNull
    public final ImageView ivHead;

    @NonNull
    public final ImageView ivMap;

    @NonNull
    public final ImageView ivQrCode;

    @NonNull
    public final LinearLayout llDataContainer;

    @NonNull
    public final LinearLayout llLapsPoster;

    @NonNull
    public final LinearLayout llLapsPosterRows;

    @NonNull
    public final ConstraintLayout llQrContainer;

    @NonNull
    public final AppCompatImageView logo;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView runNumUnit2;

    @NonNull
    public final TextView tvAscent;

    @NonNull
    public final TextView tvCalorie;

    @NonNull
    public final TextView tvCode;

    @NonNull
    public final TextView tvDate;

    @NonNull
    public final TextView tvDistance;

    @NonNull
    public final TextView tvName;

    @NonNull
    public final TextView tvPower;

    @NonNull
    public final TextView tvSpeed;

    @NonNull
    public final TextView tvSpeedLabel;

    @NonNull
    public final TextView tvStep;

    @NonNull
    public final TextView tvStepAvg;

    @NonNull
    public final TextView tvStepAvgLabel;

    @NonNull
    public final TextView tvStride;

    @NonNull
    public final TextView tvValidDistance;

    private LayoutPosterTemplate1Binding(@NonNull ConstraintLayout rootView, @NonNull ImageView ivChartFlutter, @NonNull ImageView ivHead, @NonNull ImageView ivMap, @NonNull ImageView ivQrCode, @NonNull LinearLayout llDataContainer, @NonNull LinearLayout llLapsPoster, @NonNull LinearLayout llLapsPosterRows, @NonNull ConstraintLayout llQrContainer, @NonNull AppCompatImageView logo, @NonNull TextView runNumUnit2, @NonNull TextView tvAscent, @NonNull TextView tvCalorie, @NonNull TextView tvCode, @NonNull TextView tvDate, @NonNull TextView tvDistance, @NonNull TextView tvName, @NonNull TextView tvPower, @NonNull TextView tvSpeed, @NonNull TextView tvSpeedLabel, @NonNull TextView tvStep, @NonNull TextView tvStepAvg, @NonNull TextView tvStepAvgLabel, @NonNull TextView tvStride, @NonNull TextView tvValidDistance) {
        this.rootView = rootView;
        this.ivChartFlutter = ivChartFlutter;
        this.ivHead = ivHead;
        this.ivMap = ivMap;
        this.ivQrCode = ivQrCode;
        this.llDataContainer = llDataContainer;
        this.llLapsPoster = llLapsPoster;
        this.llLapsPosterRows = llLapsPosterRows;
        this.llQrContainer = llQrContainer;
        this.logo = logo;
        this.runNumUnit2 = runNumUnit2;
        this.tvAscent = tvAscent;
        this.tvCalorie = tvCalorie;
        this.tvCode = tvCode;
        this.tvDate = tvDate;
        this.tvDistance = tvDistance;
        this.tvName = tvName;
        this.tvPower = tvPower;
        this.tvSpeed = tvSpeed;
        this.tvSpeedLabel = tvSpeedLabel;
        this.tvStep = tvStep;
        this.tvStepAvg = tvStepAvg;
        this.tvStepAvgLabel = tvStepAvgLabel;
        this.tvStride = tvStride;
        this.tvValidDistance = tvValidDistance;
    }

    @NonNull
    public static LayoutPosterTemplate1Binding bind(@NonNull View rootView) {
        int i = R.id.iv_chart_flutter;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.iv_head;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView2 != null) {
                i = R.id.iv_map;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView3 != null) {
                    i = R.id.iv_qr_code;
                    ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView4 != null) {
                        i = R.id.ll_data_container;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                        if (linearLayout != null) {
                            i = R.id.ll_laps_poster;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                            if (linearLayout2 != null) {
                                i = R.id.ll_laps_poster_rows;
                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                if (linearLayout3 != null) {
                                    i = R.id.ll_qr_container;
                                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                    if (constraintLayout != null) {
                                        i = R.id.logo;
                                        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                                        if (appCompatImageView != null) {
                                            i = R.id.runNumUnit2;
                                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView != null) {
                                                i = R.id.tvAscent;
                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView2 != null) {
                                                    i = R.id.tvCalorie;
                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView3 != null) {
                                                        i = R.id.tv_code;
                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView4 != null) {
                                                            i = R.id.tv_date;
                                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView5 != null) {
                                                                i = R.id.tv_distance;
                                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                if (textView6 != null) {
                                                                    i = R.id.tv_name;
                                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (textView7 != null) {
                                                                        i = R.id.tvPower;
                                                                        TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                        if (textView8 != null) {
                                                                            i = R.id.tvSpeed;
                                                                            TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                            if (textView9 != null) {
                                                                                i = R.id.tvSpeedLabel;
                                                                                TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                if (textView10 != null) {
                                                                                    i = R.id.tvStep;
                                                                                    TextView textView11 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                    if (textView11 != null) {
                                                                                        i = R.id.tvStepAvg;
                                                                                        TextView textView12 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                        if (textView12 != null) {
                                                                                            i = R.id.tvStepAvgLabel;
                                                                                            TextView textView13 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                            if (textView13 != null) {
                                                                                                i = R.id.tvStride;
                                                                                                TextView textView14 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                if (textView14 != null) {
                                                                                                    i = R.id.tvValidDistance;
                                                                                                    TextView textView15 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                    if (textView15 != null) {
                                                                                                        return new LayoutPosterTemplate1Binding((ConstraintLayout) rootView, imageView, imageView2, imageView3, imageView4, linearLayout, linearLayout2, linearLayout3, constraintLayout, appCompatImageView, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, textView15);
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
    public static LayoutPosterTemplate1Binding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static LayoutPosterTemplate1Binding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.layout_poster_template1, parent, false);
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
