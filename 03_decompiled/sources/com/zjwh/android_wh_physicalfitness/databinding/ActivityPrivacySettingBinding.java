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
public final class ActivityPrivacySettingBinding implements ViewBinding {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final SettingBar tvChildPrivacy;

    @NonNull
    public final SettingBar tvCollectUserInfo;

    @NonNull
    public final SettingBar tvExpandService;

    @NonNull
    public final SettingBar tvPermissionsSetting;

    @NonNull
    public final SettingBar tvPrivacy;

    @NonNull
    public final SettingBar tvPrivacyAbstract;

    @NonNull
    public final SettingBar tvSportRisk;

    @NonNull
    public final SettingBar tvStatisticsSetting;

    private ActivityPrivacySettingBinding(@NonNull LinearLayout rootView, @NonNull SettingBar tvChildPrivacy, @NonNull SettingBar tvCollectUserInfo, @NonNull SettingBar tvExpandService, @NonNull SettingBar tvPermissionsSetting, @NonNull SettingBar tvPrivacy, @NonNull SettingBar tvPrivacyAbstract, @NonNull SettingBar tvSportRisk, @NonNull SettingBar tvStatisticsSetting) {
        this.rootView = rootView;
        this.tvChildPrivacy = tvChildPrivacy;
        this.tvCollectUserInfo = tvCollectUserInfo;
        this.tvExpandService = tvExpandService;
        this.tvPermissionsSetting = tvPermissionsSetting;
        this.tvPrivacy = tvPrivacy;
        this.tvPrivacyAbstract = tvPrivacyAbstract;
        this.tvSportRisk = tvSportRisk;
        this.tvStatisticsSetting = tvStatisticsSetting;
    }

    @NonNull
    public static ActivityPrivacySettingBinding bind(@NonNull View rootView) {
        int i = R.id.tvChildPrivacy;
        SettingBar settingBar = (SettingBar) ViewBindings.findChildViewById(rootView, i);
        if (settingBar != null) {
            i = R.id.tv_collect_user_info;
            SettingBar settingBar2 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
            if (settingBar2 != null) {
                i = R.id.tvExpandService;
                SettingBar settingBar3 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                if (settingBar3 != null) {
                    i = R.id.tvPermissionsSetting;
                    SettingBar settingBar4 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                    if (settingBar4 != null) {
                        i = R.id.tvPrivacy;
                        SettingBar settingBar5 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                        if (settingBar5 != null) {
                            i = R.id.tvPrivacyAbstract;
                            SettingBar settingBar6 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                            if (settingBar6 != null) {
                                i = R.id.tvSportRisk;
                                SettingBar settingBar7 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                                if (settingBar7 != null) {
                                    i = R.id.tvStatisticsSetting;
                                    SettingBar settingBar8 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                                    if (settingBar8 != null) {
                                        return new ActivityPrivacySettingBinding((LinearLayout) rootView, settingBar, settingBar2, settingBar3, settingBar4, settingBar5, settingBar6, settingBar7, settingBar8);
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
    public static ActivityPrivacySettingBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityPrivacySettingBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_privacy_setting, parent, false);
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
