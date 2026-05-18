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
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class LayoutPosterTemplate4Binding implements ViewBinding {

    @NonNull
    public final ConstraintLayout cardData;

    @NonNull
    public final ImageView ivQrCode;

    @NonNull
    public final LinearLayout llDataRow1;

    @NonNull
    public final LinearLayout llDataRow2;

    @NonNull
    public final LinearLayout llDataRow3;

    @NonNull
    public final LinearLayout llDistance;

    @NonNull
    public final ConstraintLayout llQrContainer;

    @NonNull
    public final LinearLayout llRandomText;

    @NonNull
    public final AppCompatImageView logo;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tvAscent;

    @NonNull
    public final TextView tvCalorie;

    @NonNull
    public final TextView tvCode;

    @NonNull
    public final AppCompatTextView tvDistance;

    @NonNull
    public final TextView tvPower;

    @NonNull
    public final TextView tvRandomText;

    @NonNull
    public final TextView tvSpeed;

    @NonNull
    public final TextView tvStep;

    @NonNull
    public final TextView tvStepFreq;

    @NonNull
    public final TextView tvStride;

    @NonNull
    public final TextView tvTime;

    private LayoutPosterTemplate4Binding(@NonNull ConstraintLayout rootView, @NonNull ConstraintLayout cardData, @NonNull ImageView ivQrCode, @NonNull LinearLayout llDataRow1, @NonNull LinearLayout llDataRow2, @NonNull LinearLayout llDataRow3, @NonNull LinearLayout llDistance, @NonNull ConstraintLayout llQrContainer, @NonNull LinearLayout llRandomText, @NonNull AppCompatImageView logo, @NonNull TextView tvAscent, @NonNull TextView tvCalorie, @NonNull TextView tvCode, @NonNull AppCompatTextView tvDistance, @NonNull TextView tvPower, @NonNull TextView tvRandomText, @NonNull TextView tvSpeed, @NonNull TextView tvStep, @NonNull TextView tvStepFreq, @NonNull TextView tvStride, @NonNull TextView tvTime) {
        this.rootView = rootView;
        this.cardData = cardData;
        this.ivQrCode = ivQrCode;
        this.llDataRow1 = llDataRow1;
        this.llDataRow2 = llDataRow2;
        this.llDataRow3 = llDataRow3;
        this.llDistance = llDistance;
        this.llQrContainer = llQrContainer;
        this.llRandomText = llRandomText;
        this.logo = logo;
        this.tvAscent = tvAscent;
        this.tvCalorie = tvCalorie;
        this.tvCode = tvCode;
        this.tvDistance = tvDistance;
        this.tvPower = tvPower;
        this.tvRandomText = tvRandomText;
        this.tvSpeed = tvSpeed;
        this.tvStep = tvStep;
        this.tvStepFreq = tvStepFreq;
        this.tvStride = tvStride;
        this.tvTime = tvTime;
    }

    @NonNull
    public static LayoutPosterTemplate4Binding bind(@NonNull View rootView) {
        int i = R.id.card_data;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
        if (constraintLayout != null) {
            i = R.id.iv_qr_code;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.ll_data_row1;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout != null) {
                    i = R.id.ll_data_row2;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                    if (linearLayout2 != null) {
                        i = R.id.ll_data_row3;
                        LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                        if (linearLayout3 != null) {
                            i = R.id.ll_distance;
                            LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                            if (linearLayout4 != null) {
                                i = R.id.ll_qr_container;
                                ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                if (constraintLayout2 != null) {
                                    i = R.id.ll_random_text;
                                    LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                    if (linearLayout5 != null) {
                                        i = R.id.logo;
                                        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                                        if (appCompatImageView != null) {
                                            i = R.id.tvAscent;
                                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView != null) {
                                                i = R.id.tvCalorie;
                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView2 != null) {
                                                    i = R.id.tv_code;
                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView3 != null) {
                                                        i = R.id.tvDistance;
                                                        AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (appCompatTextView != null) {
                                                            i = R.id.tvPower;
                                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView4 != null) {
                                                                i = R.id.tvRandomText;
                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                if (textView5 != null) {
                                                                    i = R.id.tvSpeed;
                                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (textView6 != null) {
                                                                        i = R.id.tvStep;
                                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                        if (textView7 != null) {
                                                                            i = R.id.tvStepFreq;
                                                                            TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                            if (textView8 != null) {
                                                                                i = R.id.tvStride;
                                                                                TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                if (textView9 != null) {
                                                                                    i = R.id.tvTime;
                                                                                    TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                    if (textView10 != null) {
                                                                                        return new LayoutPosterTemplate4Binding((ConstraintLayout) rootView, constraintLayout, imageView, linearLayout, linearLayout2, linearLayout3, linearLayout4, constraintLayout2, linearLayout5, appCompatImageView, textView, textView2, textView3, appCompatTextView, textView4, textView5, textView6, textView7, textView8, textView9, textView10);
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
    public static LayoutPosterTemplate4Binding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static LayoutPosterTemplate4Binding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.layout_poster_template4, parent, false);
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
