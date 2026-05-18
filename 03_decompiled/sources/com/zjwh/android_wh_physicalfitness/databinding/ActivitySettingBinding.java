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
import com.zjwh.android_wh_physicalfitness.view.TextViewDrawable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivitySettingBinding implements ViewBinding {

    @NonNull
    public final SettingBar rlClear;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final SettingBar tvAboutUs;

    @NonNull
    public final SettingBar tvAccountSetting;

    @NonNull
    public final SettingBar tvAppInMarket;

    @NonNull
    public final TextViewDrawable tvLogout;

    @NonNull
    public final SettingBar tvPrivacySetting;

    @NonNull
    public final SettingBar tvRoleHelp;

    private ActivitySettingBinding(@NonNull LinearLayout rootView, @NonNull SettingBar rlClear, @NonNull SettingBar tvAboutUs, @NonNull SettingBar tvAccountSetting, @NonNull SettingBar tvAppInMarket, @NonNull TextViewDrawable tvLogout, @NonNull SettingBar tvPrivacySetting, @NonNull SettingBar tvRoleHelp) {
        this.rootView = rootView;
        this.rlClear = rlClear;
        this.tvAboutUs = tvAboutUs;
        this.tvAccountSetting = tvAccountSetting;
        this.tvAppInMarket = tvAppInMarket;
        this.tvLogout = tvLogout;
        this.tvPrivacySetting = tvPrivacySetting;
        this.tvRoleHelp = tvRoleHelp;
    }

    @NonNull
    public static ActivitySettingBinding bind(@NonNull View rootView) {
        int i = R.id.rl_clear;
        SettingBar settingBar = (SettingBar) ViewBindings.findChildViewById(rootView, i);
        if (settingBar != null) {
            i = R.id.tvAboutUs;
            SettingBar settingBar2 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
            if (settingBar2 != null) {
                i = R.id.tvAccountSetting;
                SettingBar settingBar3 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                if (settingBar3 != null) {
                    i = R.id.tvAppInMarket;
                    SettingBar settingBar4 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                    if (settingBar4 != null) {
                        i = R.id.tv_logout;
                        TextViewDrawable textViewDrawable = (TextViewDrawable) ViewBindings.findChildViewById(rootView, i);
                        if (textViewDrawable != null) {
                            i = R.id.tvPrivacySetting;
                            SettingBar settingBar5 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                            if (settingBar5 != null) {
                                i = R.id.tvRoleHelp;
                                SettingBar settingBar6 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                                if (settingBar6 != null) {
                                    return new ActivitySettingBinding((LinearLayout) rootView, settingBar, settingBar2, settingBar3, settingBar4, textViewDrawable, settingBar5, settingBar6);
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
    public static ActivitySettingBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivitySettingBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_setting, parent, false);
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
