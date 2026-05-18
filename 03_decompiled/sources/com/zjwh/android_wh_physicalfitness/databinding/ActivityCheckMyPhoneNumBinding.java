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
public final class ActivityCheckMyPhoneNumBinding implements ViewBinding {

    @NonNull
    public final LeapInputField etPwd;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView tvCheck;

    @NonNull
    public final TextView tvPhoneNum;

    private ActivityCheckMyPhoneNumBinding(@NonNull LinearLayout rootView, @NonNull LeapInputField etPwd, @NonNull TextView tvCheck, @NonNull TextView tvPhoneNum) {
        this.rootView = rootView;
        this.etPwd = etPwd;
        this.tvCheck = tvCheck;
        this.tvPhoneNum = tvPhoneNum;
    }

    @NonNull
    public static ActivityCheckMyPhoneNumBinding bind(@NonNull View rootView) {
        int i = R.id.et_pwd;
        LeapInputField leapInputField = (LeapInputField) ViewBindings.findChildViewById(rootView, i);
        if (leapInputField != null) {
            i = R.id.tv_check;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.tv_phone_num;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    return new ActivityCheckMyPhoneNumBinding((LinearLayout) rootView, leapInputField, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityCheckMyPhoneNumBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityCheckMyPhoneNumBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_check_my_phone_num, parent, false);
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
