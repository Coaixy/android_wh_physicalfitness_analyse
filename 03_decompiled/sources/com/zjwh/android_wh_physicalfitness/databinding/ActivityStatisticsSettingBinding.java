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
import com.zjwh.android_wh_physicalfitness.view.SettingBar;
import com.zjwh.android_wh_physicalfitness.view.SwitchButton;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityStatisticsSettingBinding implements ViewBinding {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final SwitchButton swBuglyService;

    @NonNull
    public final SwitchButton swMarketingService;

    @NonNull
    public final SwitchButton swNotifyService;

    @NonNull
    public final SwitchButton swPersonaliseService;

    @NonNull
    public final SwitchButton swPersonaliseService2;

    @NonNull
    public final SwitchButton swUmStatisticsServer;

    @NonNull
    public final SwitchButton swWeekReportService;

    @NonNull
    public final SettingBar tvBuglyServer;

    @NonNull
    public final SettingBar tvMarketingServer;

    @NonNull
    public final SettingBar tvNotifyServer;

    @NonNull
    public final SettingBar tvPersonaliseServer;

    @NonNull
    public final SettingBar tvPersonaliseServer2;

    @NonNull
    public final TextView tvSmsTip;

    @NonNull
    public final SettingBar tvUmServer;

    @NonNull
    public final SettingBar tvWeekReportServer;

    private ActivityStatisticsSettingBinding(@NonNull LinearLayout rootView, @NonNull SwitchButton swBuglyService, @NonNull SwitchButton swMarketingService, @NonNull SwitchButton swNotifyService, @NonNull SwitchButton swPersonaliseService, @NonNull SwitchButton swPersonaliseService2, @NonNull SwitchButton swUmStatisticsServer, @NonNull SwitchButton swWeekReportService, @NonNull SettingBar tvBuglyServer, @NonNull SettingBar tvMarketingServer, @NonNull SettingBar tvNotifyServer, @NonNull SettingBar tvPersonaliseServer, @NonNull SettingBar tvPersonaliseServer2, @NonNull TextView tvSmsTip, @NonNull SettingBar tvUmServer, @NonNull SettingBar tvWeekReportServer) {
        this.rootView = rootView;
        this.swBuglyService = swBuglyService;
        this.swMarketingService = swMarketingService;
        this.swNotifyService = swNotifyService;
        this.swPersonaliseService = swPersonaliseService;
        this.swPersonaliseService2 = swPersonaliseService2;
        this.swUmStatisticsServer = swUmStatisticsServer;
        this.swWeekReportService = swWeekReportService;
        this.tvBuglyServer = tvBuglyServer;
        this.tvMarketingServer = tvMarketingServer;
        this.tvNotifyServer = tvNotifyServer;
        this.tvPersonaliseServer = tvPersonaliseServer;
        this.tvPersonaliseServer2 = tvPersonaliseServer2;
        this.tvSmsTip = tvSmsTip;
        this.tvUmServer = tvUmServer;
        this.tvWeekReportServer = tvWeekReportServer;
    }

    @NonNull
    public static ActivityStatisticsSettingBinding bind(@NonNull View rootView) {
        int i = R.id.sw_bugly_service;
        SwitchButton switchButton = (SwitchButton) ViewBindings.findChildViewById(rootView, i);
        if (switchButton != null) {
            i = R.id.sw_marketing_service;
            SwitchButton switchButton2 = (SwitchButton) ViewBindings.findChildViewById(rootView, i);
            if (switchButton2 != null) {
                i = R.id.sw_notify_service;
                SwitchButton switchButton3 = (SwitchButton) ViewBindings.findChildViewById(rootView, i);
                if (switchButton3 != null) {
                    i = R.id.sw_personalise_service;
                    SwitchButton switchButton4 = (SwitchButton) ViewBindings.findChildViewById(rootView, i);
                    if (switchButton4 != null) {
                        i = R.id.sw_personalise_service2;
                        SwitchButton switchButton5 = (SwitchButton) ViewBindings.findChildViewById(rootView, i);
                        if (switchButton5 != null) {
                            i = R.id.sw_um_statistics_server;
                            SwitchButton switchButton6 = (SwitchButton) ViewBindings.findChildViewById(rootView, i);
                            if (switchButton6 != null) {
                                i = R.id.sw_week_report_service;
                                SwitchButton switchButton7 = (SwitchButton) ViewBindings.findChildViewById(rootView, i);
                                if (switchButton7 != null) {
                                    i = R.id.tv_bugly_server;
                                    SettingBar settingBar = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                                    if (settingBar != null) {
                                        i = R.id.tv_marketing_server;
                                        SettingBar settingBar2 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                                        if (settingBar2 != null) {
                                            i = R.id.tv_notify_server;
                                            SettingBar settingBar3 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                                            if (settingBar3 != null) {
                                                i = R.id.tv_personalise_server;
                                                SettingBar settingBar4 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                                                if (settingBar4 != null) {
                                                    i = R.id.tv_personalise_server2;
                                                    SettingBar settingBar5 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                                                    if (settingBar5 != null) {
                                                        i = R.id.tv_sms_tip;
                                                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView != null) {
                                                            i = R.id.tv_um_server;
                                                            SettingBar settingBar6 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                                                            if (settingBar6 != null) {
                                                                i = R.id.tv_week_report_server;
                                                                SettingBar settingBar7 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                                                                if (settingBar7 != null) {
                                                                    return new ActivityStatisticsSettingBinding((LinearLayout) rootView, switchButton, switchButton2, switchButton3, switchButton4, switchButton5, switchButton6, switchButton7, settingBar, settingBar2, settingBar3, settingBar4, settingBar5, textView, settingBar6, settingBar7);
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
    public static ActivityStatisticsSettingBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityStatisticsSettingBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_statistics_setting, parent, false);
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
