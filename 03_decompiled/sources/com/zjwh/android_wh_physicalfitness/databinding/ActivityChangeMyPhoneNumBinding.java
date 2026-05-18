package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.LeapInputField;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityChangeMyPhoneNumBinding implements ViewBinding {

    @NonNull
    public final TextView btnNext;

    @NonNull
    public final LeapInputField etPhoneNum;

    @NonNull
    public final LeapInputField inputVerifyCode;

    @NonNull
    private final LinearLayout rootView;

    private ActivityChangeMyPhoneNumBinding(@NonNull LinearLayout rootView, @NonNull TextView btnNext, @NonNull LeapInputField etPhoneNum, @NonNull LeapInputField inputVerifyCode) {
        this.rootView = rootView;
        this.btnNext = btnNext;
        this.etPhoneNum = etPhoneNum;
        this.inputVerifyCode = inputVerifyCode;
    }

    @NonNull
    public static ActivityChangeMyPhoneNumBinding bind(@NonNull View rootView) {
        int i = R.id.btn_next;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.et_phone_num;
            LeapInputField leapInputField = (LeapInputField) ViewBindings.findChildViewById(rootView, i);
            if (leapInputField != null) {
                i = R.id.input_verify_code;
                LeapInputField leapInputField2 = (LeapInputField) ViewBindings.findChildViewById(rootView, i);
                if (leapInputField2 != null) {
                    return new ActivityChangeMyPhoneNumBinding((LinearLayout) rootView, textView, leapInputField, leapInputField2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityChangeMyPhoneNumBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityChangeMyPhoneNumBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_change_my_phone_num, parent, false);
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
