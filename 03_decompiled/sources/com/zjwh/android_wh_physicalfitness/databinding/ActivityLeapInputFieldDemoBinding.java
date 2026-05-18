package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.LeapInputField;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityLeapInputFieldDemoBinding implements ViewBinding {

    @NonNull
    public final LeapInputField inputDefault;

    @NonNull
    public final LeapInputField inputDisabled;

    @NonNull
    public final LeapInputField inputError;

    @NonNull
    public final LeapInputField inputPassword;

    @NonNull
    public final LeapInputField inputSelector;

    @NonNull
    public final LeapInputField inputVerifyCode;

    @NonNull
    private final ScrollView rootView;

    private ActivityLeapInputFieldDemoBinding(@NonNull ScrollView rootView, @NonNull LeapInputField inputDefault, @NonNull LeapInputField inputDisabled, @NonNull LeapInputField inputError, @NonNull LeapInputField inputPassword, @NonNull LeapInputField inputSelector, @NonNull LeapInputField inputVerifyCode) {
        this.rootView = rootView;
        this.inputDefault = inputDefault;
        this.inputDisabled = inputDisabled;
        this.inputError = inputError;
        this.inputPassword = inputPassword;
        this.inputSelector = inputSelector;
        this.inputVerifyCode = inputVerifyCode;
    }

    @NonNull
    public static ActivityLeapInputFieldDemoBinding bind(@NonNull View rootView) {
        int i = R.id.input_default;
        LeapInputField leapInputField = (LeapInputField) ViewBindings.findChildViewById(rootView, i);
        if (leapInputField != null) {
            i = R.id.input_disabled;
            LeapInputField leapInputField2 = (LeapInputField) ViewBindings.findChildViewById(rootView, i);
            if (leapInputField2 != null) {
                i = R.id.input_error;
                LeapInputField leapInputField3 = (LeapInputField) ViewBindings.findChildViewById(rootView, i);
                if (leapInputField3 != null) {
                    i = R.id.input_password;
                    LeapInputField leapInputField4 = (LeapInputField) ViewBindings.findChildViewById(rootView, i);
                    if (leapInputField4 != null) {
                        i = R.id.input_selector;
                        LeapInputField leapInputField5 = (LeapInputField) ViewBindings.findChildViewById(rootView, i);
                        if (leapInputField5 != null) {
                            i = R.id.input_verify_code;
                            LeapInputField leapInputField6 = (LeapInputField) ViewBindings.findChildViewById(rootView, i);
                            if (leapInputField6 != null) {
                                return new ActivityLeapInputFieldDemoBinding((ScrollView) rootView, leapInputField, leapInputField2, leapInputField3, leapInputField4, leapInputField5, leapInputField6);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityLeapInputFieldDemoBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityLeapInputFieldDemoBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_leap_input_field_demo, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ScrollView getRoot() {
        return this.rootView;
    }
}
