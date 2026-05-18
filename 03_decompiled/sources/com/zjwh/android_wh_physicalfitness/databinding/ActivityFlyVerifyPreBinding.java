package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityFlyVerifyPreBinding implements ViewBinding {

    @NonNull
    public final Button btnNext;

    @NonNull
    public final TextView flySecurityPhone;

    @NonNull
    public final TitleBar flyTitle;

    @NonNull
    public final ImageView ivPrivacyCheck;

    @NonNull
    public final FrameLayout llLogoContainer;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView switchPhone;

    @NonNull
    public final TextView tvPrivacyAgreement1;

    private ActivityFlyVerifyPreBinding(@NonNull ConstraintLayout rootView, @NonNull Button btnNext, @NonNull TextView flySecurityPhone, @NonNull TitleBar flyTitle, @NonNull ImageView ivPrivacyCheck, @NonNull FrameLayout llLogoContainer, @NonNull TextView switchPhone, @NonNull TextView tvPrivacyAgreement1) {
        this.rootView = rootView;
        this.btnNext = btnNext;
        this.flySecurityPhone = flySecurityPhone;
        this.flyTitle = flyTitle;
        this.ivPrivacyCheck = ivPrivacyCheck;
        this.llLogoContainer = llLogoContainer;
        this.switchPhone = switchPhone;
        this.tvPrivacyAgreement1 = tvPrivacyAgreement1;
    }

    @NonNull
    public static ActivityFlyVerifyPreBinding bind(@NonNull View rootView) {
        int i = R.id.btn_next;
        Button button = (Button) ViewBindings.findChildViewById(rootView, i);
        if (button != null) {
            i = R.id.fly_securityPhone;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.fly_title;
                TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                if (titleBar != null) {
                    i = R.id.iv_privacy_check;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView != null) {
                        i = R.id.ll_logo_container;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                        if (frameLayout != null) {
                            i = R.id.switch_phone;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                i = R.id.tv_privacy_agreement_1;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView3 != null) {
                                    return new ActivityFlyVerifyPreBinding((ConstraintLayout) rootView, button, textView, titleBar, imageView, frameLayout, textView2, textView3);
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
    public static ActivityFlyVerifyPreBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityFlyVerifyPreBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_fly_verify_pre, parent, false);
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
