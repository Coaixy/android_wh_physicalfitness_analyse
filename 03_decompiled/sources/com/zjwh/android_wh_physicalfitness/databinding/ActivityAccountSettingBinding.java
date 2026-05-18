package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.SettingBar;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityAccountSettingBinding implements ViewBinding {

    @NonNull
    public final SettingBar llMail;

    @NonNull
    public final SettingBar llQQ;

    @NonNull
    public final SettingBar llWX;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final SettingBar tvBlackList;

    @NonNull
    public final SettingBar tvPhoneNum;

    @NonNull
    public final SettingBar tvUnRegister;

    private ActivityAccountSettingBinding(@NonNull LinearLayout rootView, @NonNull SettingBar llMail, @NonNull SettingBar llQQ, @NonNull SettingBar llWX, @NonNull SettingBar tvBlackList, @NonNull SettingBar tvPhoneNum, @NonNull SettingBar tvUnRegister) {
        this.rootView = rootView;
        this.llMail = llMail;
        this.llQQ = llQQ;
        this.llWX = llWX;
        this.tvBlackList = tvBlackList;
        this.tvPhoneNum = tvPhoneNum;
        this.tvUnRegister = tvUnRegister;
    }

    @NonNull
    public static ActivityAccountSettingBinding bind(@NonNull View rootView) {
        int i = R.id.llMail;
        SettingBar settingBar = (SettingBar) ViewBindings.findChildViewById(rootView, i);
        if (settingBar != null) {
            i = R.id.llQQ;
            SettingBar settingBar2 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
            if (settingBar2 != null) {
                i = R.id.llWX;
                SettingBar settingBar3 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                if (settingBar3 != null) {
                    i = R.id.tvBlackList;
                    SettingBar settingBar4 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                    if (settingBar4 != null) {
                        i = R.id.tvPhoneNum;
                        SettingBar settingBar5 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                        if (settingBar5 != null) {
                            i = R.id.tvUnRegister;
                            SettingBar settingBar6 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                            if (settingBar6 != null) {
                                return new ActivityAccountSettingBinding((LinearLayout) rootView, settingBar, settingBar2, settingBar3, settingBar4, settingBar5, settingBar6);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityAccountSettingBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityAccountSettingBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_account_setting, parent, false);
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
