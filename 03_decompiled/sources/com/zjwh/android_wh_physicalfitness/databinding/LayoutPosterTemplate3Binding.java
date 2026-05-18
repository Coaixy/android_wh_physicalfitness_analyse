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
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class LayoutPosterTemplate3Binding implements ViewBinding {

    @NonNull
    public final ImageView ivMap;

    @NonNull
    public final ImageView ivQrCode;

    @NonNull
    public final ConstraintLayout llQrContainer;

    @NonNull
    public final LinearLayout llRandomText;

    @NonNull
    public final AppCompatImageView logo;

    @NonNull
    public final CardView mapCard;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView runNumUnit2;

    @NonNull
    public final TextView tvCode;

    @NonNull
    public final AppCompatTextView tvDistance;

    @NonNull
    public final TextView tvRandomText;

    @NonNull
    public final TextView tvSpeed;

    @NonNull
    public final TextView tvSpeedLabel;

    @NonNull
    public final TextView tvStepAvg;

    @NonNull
    public final TextView tvStepAvgLabel;

    @NonNull
    public final TextView tvValidDistance;

    private LayoutPosterTemplate3Binding(@NonNull LinearLayout rootView, @NonNull ImageView ivMap, @NonNull ImageView ivQrCode, @NonNull ConstraintLayout llQrContainer, @NonNull LinearLayout llRandomText, @NonNull AppCompatImageView logo, @NonNull CardView mapCard, @NonNull TextView runNumUnit2, @NonNull TextView tvCode, @NonNull AppCompatTextView tvDistance, @NonNull TextView tvRandomText, @NonNull TextView tvSpeed, @NonNull TextView tvSpeedLabel, @NonNull TextView tvStepAvg, @NonNull TextView tvStepAvgLabel, @NonNull TextView tvValidDistance) {
        this.rootView = rootView;
        this.ivMap = ivMap;
        this.ivQrCode = ivQrCode;
        this.llQrContainer = llQrContainer;
        this.llRandomText = llRandomText;
        this.logo = logo;
        this.mapCard = mapCard;
        this.runNumUnit2 = runNumUnit2;
        this.tvCode = tvCode;
        this.tvDistance = tvDistance;
        this.tvRandomText = tvRandomText;
        this.tvSpeed = tvSpeed;
        this.tvSpeedLabel = tvSpeedLabel;
        this.tvStepAvg = tvStepAvg;
        this.tvStepAvgLabel = tvStepAvgLabel;
        this.tvValidDistance = tvValidDistance;
    }

    @NonNull
    public static LayoutPosterTemplate3Binding bind(@NonNull View rootView) {
        int i = R.id.iv_map;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.iv_qr_code;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView2 != null) {
                i = R.id.ll_qr_container;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                if (constraintLayout != null) {
                    i = R.id.ll_random_text;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                    if (linearLayout != null) {
                        i = R.id.logo;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                        if (appCompatImageView != null) {
                            i = R.id.map_card;
                            CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, i);
                            if (cardView != null) {
                                i = R.id.runNumUnit2;
                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView != null) {
                                    i = R.id.tv_code;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView2 != null) {
                                        i = R.id.tvDistance;
                                        AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                                        if (appCompatTextView != null) {
                                            i = R.id.tvRandomText;
                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView3 != null) {
                                                i = R.id.tvSpeed;
                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView4 != null) {
                                                    i = R.id.tvSpeedLabel;
                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView5 != null) {
                                                        i = R.id.tvStepAvg;
                                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView6 != null) {
                                                            i = R.id.tvStepAvgLabel;
                                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView7 != null) {
                                                                i = R.id.tvValidDistance;
                                                                TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                if (textView8 != null) {
                                                                    return new LayoutPosterTemplate3Binding((LinearLayout) rootView, imageView, imageView2, constraintLayout, linearLayout, appCompatImageView, cardView, textView, textView2, appCompatTextView, textView3, textView4, textView5, textView6, textView7, textView8);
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
    public static LayoutPosterTemplate3Binding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static LayoutPosterTemplate3Binding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.layout_poster_template3, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
