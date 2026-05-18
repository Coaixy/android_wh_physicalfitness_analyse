package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.LeapInputField;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityForgetPasswordBinding implements ViewBinding {

    @NonNull
    public final Button btnConfirm;

    @NonNull
    public final LeapInputField inputNewPassword;

    @NonNull
    public final LeapInputField inputPhone;

    @NonNull
    public final LeapInputField inputVerifyCode;

    @NonNull
    private final LinearLayout rootView;

    private ActivityForgetPasswordBinding(@NonNull LinearLayout rootView, @NonNull Button btnConfirm, @NonNull LeapInputField inputNewPassword, @NonNull LeapInputField inputPhone, @NonNull LeapInputField inputVerifyCode) {
        this.rootView = rootView;
        this.btnConfirm = btnConfirm;
        this.inputNewPassword = inputNewPassword;
        this.inputPhone = inputPhone;
        this.inputVerifyCode = inputVerifyCode;
    }

    @NonNull
    public static ActivityForgetPasswordBinding bind(@NonNull View rootView) {
        int i = R.id.btn_confirm;
        Button button = (Button) ViewBindings.findChildViewById(rootView, i);
        if (button != null) {
            i = R.id.input_new_password;
            LeapInputField leapInputField = (LeapInputField) ViewBindings.findChildViewById(rootView, i);
            if (leapInputField != null) {
                i = R.id.input_phone;
                LeapInputField leapInputField2 = (LeapInputField) ViewBindings.findChildViewById(rootView, i);
                if (leapInputField2 != null) {
                    i = R.id.input_verify_code;
                    LeapInputField leapInputField3 = (LeapInputField) ViewBindings.findChildViewById(rootView, i);
                    if (leapInputField3 != null) {
                        return new ActivityForgetPasswordBinding((LinearLayout) rootView, button, leapInputField, leapInputField2, leapInputField3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityForgetPasswordBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityForgetPasswordBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_forget_password, parent, false);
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
