package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.LeapInputField;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityBindPhoneBinding implements ViewBinding {

    @NonNull
    public final Button btnNext;

    @NonNull
    public final LeapInputField etPassword;

    @NonNull
    public final LeapInputField etPhone;

    @NonNull
    public final LeapInputField etVerificationCode;

    @NonNull
    public final ImageView ivAgreementCheckbox;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TitleBar titleBar;

    @NonNull
    public final TextView tvAgreementText;

    @NonNull
    public final TextView tvErrorMessage;

    @NonNull
    public final TextView tvWelcomeSubtitle;

    @NonNull
    public final TextView tvWelcomeTitle;

    private ActivityBindPhoneBinding(@NonNull LinearLayout rootView, @NonNull Button btnNext, @NonNull LeapInputField etPassword, @NonNull LeapInputField etPhone, @NonNull LeapInputField etVerificationCode, @NonNull ImageView ivAgreementCheckbox, @NonNull TitleBar titleBar, @NonNull TextView tvAgreementText, @NonNull TextView tvErrorMessage, @NonNull TextView tvWelcomeSubtitle, @NonNull TextView tvWelcomeTitle) {
        this.rootView = rootView;
        this.btnNext = btnNext;
        this.etPassword = etPassword;
        this.etPhone = etPhone;
        this.etVerificationCode = etVerificationCode;
        this.ivAgreementCheckbox = ivAgreementCheckbox;
        this.titleBar = titleBar;
        this.tvAgreementText = tvAgreementText;
        this.tvErrorMessage = tvErrorMessage;
        this.tvWelcomeSubtitle = tvWelcomeSubtitle;
        this.tvWelcomeTitle = tvWelcomeTitle;
    }

    @NonNull
    public static ActivityBindPhoneBinding bind(@NonNull View rootView) {
        int i = R.id.btn_next;
        Button button = (Button) ViewBindings.findChildViewById(rootView, i);
        if (button != null) {
            i = R.id.et_password;
            LeapInputField leapInputField = (LeapInputField) ViewBindings.findChildViewById(rootView, i);
            if (leapInputField != null) {
                i = R.id.et_phone;
                LeapInputField leapInputField2 = (LeapInputField) ViewBindings.findChildViewById(rootView, i);
                if (leapInputField2 != null) {
                    i = R.id.et_verification_code;
                    LeapInputField leapInputField3 = (LeapInputField) ViewBindings.findChildViewById(rootView, i);
                    if (leapInputField3 != null) {
                        i = R.id.iv_agreement_checkbox;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                        if (imageView != null) {
                            i = R.id.title_bar;
                            TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                            if (titleBar != null) {
                                i = R.id.tv_agreement_text;
                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView != null) {
                                    i = R.id.tv_error_message;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView2 != null) {
                                        i = R.id.tv_welcome_subtitle;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView3 != null) {
                                            i = R.id.tv_welcome_title;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView4 != null) {
                                                return new ActivityBindPhoneBinding((LinearLayout) rootView, button, leapInputField, leapInputField2, leapInputField3, imageView, titleBar, textView, textView2, textView3, textView4);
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
    public static ActivityBindPhoneBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityBindPhoneBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_bind_phone, parent, false);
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
