package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityLoginBinding implements ViewBinding {

    @NonNull
    public final Button btnCreateAccount;

    @NonNull
    public final LinearLayout btnLogin;

    @NonNull
    public final ConstraintLayout clPasswordContainer;

    @NonNull
    public final EditText etAccount;

    @NonNull
    public final EditText etPassword;

    @NonNull
    public final ImageView ivLoading;

    @NonNull
    public final ImageView ivPasswordToggle;

    @NonNull
    public final ImageView ivPrivacyCheck;

    @NonNull
    public final ImageView ivSocialLoginQq;

    @NonNull
    public final ImageView ivSocialLoginWx;

    @NonNull
    public final LinearLayout layoutTopBtn;

    @NonNull
    public final FrameLayout llLogoContainer;

    @NonNull
    public final LinearLayout llOtherLogin;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tvButtonText;

    @NonNull
    public final TextView tvContractUs;

    @NonNull
    public final TextView tvErrorMessage;

    @NonNull
    public final TextView tvForgotPassword;

    @NonNull
    public final TextView tvGuestLogin;

    @NonNull
    public final TextView tvPrivacyAgreement1;

    private ActivityLoginBinding(@NonNull ConstraintLayout rootView, @NonNull Button btnCreateAccount, @NonNull LinearLayout btnLogin, @NonNull ConstraintLayout clPasswordContainer, @NonNull EditText etAccount, @NonNull EditText etPassword, @NonNull ImageView ivLoading, @NonNull ImageView ivPasswordToggle, @NonNull ImageView ivPrivacyCheck, @NonNull ImageView ivSocialLoginQq, @NonNull ImageView ivSocialLoginWx, @NonNull LinearLayout layoutTopBtn, @NonNull FrameLayout llLogoContainer, @NonNull LinearLayout llOtherLogin, @NonNull TextView tvButtonText, @NonNull TextView tvContractUs, @NonNull TextView tvErrorMessage, @NonNull TextView tvForgotPassword, @NonNull TextView tvGuestLogin, @NonNull TextView tvPrivacyAgreement1) {
        this.rootView = rootView;
        this.btnCreateAccount = btnCreateAccount;
        this.btnLogin = btnLogin;
        this.clPasswordContainer = clPasswordContainer;
        this.etAccount = etAccount;
        this.etPassword = etPassword;
        this.ivLoading = ivLoading;
        this.ivPasswordToggle = ivPasswordToggle;
        this.ivPrivacyCheck = ivPrivacyCheck;
        this.ivSocialLoginQq = ivSocialLoginQq;
        this.ivSocialLoginWx = ivSocialLoginWx;
        this.layoutTopBtn = layoutTopBtn;
        this.llLogoContainer = llLogoContainer;
        this.llOtherLogin = llOtherLogin;
        this.tvButtonText = tvButtonText;
        this.tvContractUs = tvContractUs;
        this.tvErrorMessage = tvErrorMessage;
        this.tvForgotPassword = tvForgotPassword;
        this.tvGuestLogin = tvGuestLogin;
        this.tvPrivacyAgreement1 = tvPrivacyAgreement1;
    }

    @NonNull
    public static ActivityLoginBinding bind(@NonNull View rootView) {
        int i = R.id.btn_create_account;
        Button button = (Button) ViewBindings.findChildViewById(rootView, i);
        if (button != null) {
            i = R.id.btn_login;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
            if (linearLayout != null) {
                i = R.id.cl_password_container;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                if (constraintLayout != null) {
                    i = R.id.et_account;
                    EditText editText = (EditText) ViewBindings.findChildViewById(rootView, i);
                    if (editText != null) {
                        i = R.id.et_password;
                        EditText editText2 = (EditText) ViewBindings.findChildViewById(rootView, i);
                        if (editText2 != null) {
                            i = R.id.iv_loading;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                            if (imageView != null) {
                                i = R.id.iv_password_toggle;
                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                if (imageView2 != null) {
                                    i = R.id.iv_privacy_check;
                                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                    if (imageView3 != null) {
                                        i = R.id.iv_social_login_qq;
                                        ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                        if (imageView4 != null) {
                                            i = R.id.iv_social_login_wx;
                                            ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                            if (imageView5 != null) {
                                                i = R.id.layout_top_btn;
                                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                if (linearLayout2 != null) {
                                                    i = R.id.ll_logo_container;
                                                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                                                    if (frameLayout != null) {
                                                        i = R.id.ll_other_login;
                                                        LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                        if (linearLayout3 != null) {
                                                            i = R.id.tv_button_text;
                                                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView != null) {
                                                                i = R.id.tv_contract_us;
                                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                if (textView2 != null) {
                                                                    i = R.id.tv_error_message;
                                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (textView3 != null) {
                                                                        i = R.id.tv_forgot_password;
                                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                        if (textView4 != null) {
                                                                            i = R.id.tv_guest_login;
                                                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                            if (textView5 != null) {
                                                                                i = R.id.tv_privacy_agreement_1;
                                                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                if (textView6 != null) {
                                                                                    return new ActivityLoginBinding((ConstraintLayout) rootView, button, linearLayout, constraintLayout, editText, editText2, imageView, imageView2, imageView3, imageView4, imageView5, linearLayout2, frameLayout, linearLayout3, textView, textView2, textView3, textView4, textView5, textView6);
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
    public static ActivityLoginBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityLoginBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_login, parent, false);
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
