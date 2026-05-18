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
public final class LayoutPosterTemplate2Binding implements ViewBinding {

    @NonNull
    public final ImageView ivQrCode;

    @NonNull
    public final ConstraintLayout llQrContainer;

    @NonNull
    public final AppCompatImageView logo;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView tvCode;

    @NonNull
    public final AppCompatTextView tvDistance;

    @NonNull
    public final TextView tvSpeed;

    @NonNull
    public final TextView tvStepAvg;

    @NonNull
    public final TextView tvTime;

    private LayoutPosterTemplate2Binding(@NonNull LinearLayout rootView, @NonNull ImageView ivQrCode, @NonNull ConstraintLayout llQrContainer, @NonNull AppCompatImageView logo, @NonNull TextView tvCode, @NonNull AppCompatTextView tvDistance, @NonNull TextView tvSpeed, @NonNull TextView tvStepAvg, @NonNull TextView tvTime) {
        this.rootView = rootView;
        this.ivQrCode = ivQrCode;
        this.llQrContainer = llQrContainer;
        this.logo = logo;
        this.tvCode = tvCode;
        this.tvDistance = tvDistance;
        this.tvSpeed = tvSpeed;
        this.tvStepAvg = tvStepAvg;
        this.tvTime = tvTime;
    }

    @NonNull
    public static LayoutPosterTemplate2Binding bind(@NonNull View rootView) {
        int i = R.id.iv_qr_code;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.ll_qr_container;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
            if (constraintLayout != null) {
                i = R.id.logo;
                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                if (appCompatImageView != null) {
                    i = R.id.tv_code;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.tvDistance;
                        AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                        if (appCompatTextView != null) {
                            i = R.id.tvSpeed;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                i = R.id.tvStepAvg;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView3 != null) {
                                    i = R.id.tv_time;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView4 != null) {
                                        return new LayoutPosterTemplate2Binding((LinearLayout) rootView, imageView, constraintLayout, appCompatImageView, textView, appCompatTextView, textView2, textView3, textView4);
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
    public static LayoutPosterTemplate2Binding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static LayoutPosterTemplate2Binding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.layout_poster_template2, parent, false);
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
