package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.hjq.shape.view.ShapeButton;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.NestedLinearLayout;
import com.zjwh.android_wh_physicalfitness.view.SmartTextView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class WidgetStatusLayoutBinding implements ViewBinding {

    @NonNull
    public final LottieAnimationView ivStatusIcon;

    @NonNull
    public final ShapeButton ivStatusRetry;

    @NonNull
    public final SmartTextView ivStatusText;

    @NonNull
    private final NestedLinearLayout rootView;

    private WidgetStatusLayoutBinding(@NonNull NestedLinearLayout rootView, @NonNull LottieAnimationView ivStatusIcon, @NonNull ShapeButton ivStatusRetry, @NonNull SmartTextView ivStatusText) {
        this.rootView = rootView;
        this.ivStatusIcon = ivStatusIcon;
        this.ivStatusRetry = ivStatusRetry;
        this.ivStatusText = ivStatusText;
    }

    @NonNull
    public static WidgetStatusLayoutBinding bind(@NonNull View rootView) {
        int i = R.id.iv_status_icon;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(rootView, i);
        if (lottieAnimationView != null) {
            i = R.id.iv_status_retry;
            ShapeButton shapeButton = (ShapeButton) ViewBindings.findChildViewById(rootView, i);
            if (shapeButton != null) {
                i = R.id.iv_status_text;
                SmartTextView smartTextView = (SmartTextView) ViewBindings.findChildViewById(rootView, i);
                if (smartTextView != null) {
                    return new WidgetStatusLayoutBinding((NestedLinearLayout) rootView, lottieAnimationView, shapeButton, smartTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static WidgetStatusLayoutBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static WidgetStatusLayoutBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.widget_status_layout, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public NestedLinearLayout getRoot() {
        return this.rootView;
    }
}
