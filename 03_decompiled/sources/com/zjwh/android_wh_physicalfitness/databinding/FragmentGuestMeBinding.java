package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class FragmentGuestMeBinding implements ViewBinding {

    @NonNull
    public final TextView isLogin;

    @NonNull
    public final FrameLayout isLoginLayout;

    @NonNull
    public final ImageView rightArrow2;

    @NonNull
    public final LinearLayout rlClear;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final Switch swBuglyService;

    @NonNull
    public final Switch swNotifyService;

    @NonNull
    public final Switch swUmStatisticsServer;

    @NonNull
    public final TextView tvAboutUs;

    @NonNull
    public final TextView tvBuglyServer;

    @NonNull
    public final TextView tvCacheSize;

    @NonNull
    public final TextView tvChildPrivacy;

    @NonNull
    public final TextView tvCollectUserInfo;

    @NonNull
    public final TextView tvExpandService;

    @NonNull
    public final TextView tvNotifyServer;

    @NonNull
    public final TextView tvPrivacy;

    @NonNull
    public final TextView tvPrivacyAbstract;

    @NonNull
    public final TextView tvRoleHelp;

    @NonNull
    public final TextView tvUmStatisticsServer;

    private FragmentGuestMeBinding(@NonNull ConstraintLayout rootView, @NonNull TextView isLogin, @NonNull FrameLayout isLoginLayout, @NonNull ImageView rightArrow2, @NonNull LinearLayout rlClear, @NonNull Switch swBuglyService, @NonNull Switch swNotifyService, @NonNull Switch swUmStatisticsServer, @NonNull TextView tvAboutUs, @NonNull TextView tvBuglyServer, @NonNull TextView tvCacheSize, @NonNull TextView tvChildPrivacy, @NonNull TextView tvCollectUserInfo, @NonNull TextView tvExpandService, @NonNull TextView tvNotifyServer, @NonNull TextView tvPrivacy, @NonNull TextView tvPrivacyAbstract, @NonNull TextView tvRoleHelp, @NonNull TextView tvUmStatisticsServer) {
        this.rootView = rootView;
        this.isLogin = isLogin;
        this.isLoginLayout = isLoginLayout;
        this.rightArrow2 = rightArrow2;
        this.rlClear = rlClear;
        this.swBuglyService = swBuglyService;
        this.swNotifyService = swNotifyService;
        this.swUmStatisticsServer = swUmStatisticsServer;
        this.tvAboutUs = tvAboutUs;
        this.tvBuglyServer = tvBuglyServer;
        this.tvCacheSize = tvCacheSize;
        this.tvChildPrivacy = tvChildPrivacy;
        this.tvCollectUserInfo = tvCollectUserInfo;
        this.tvExpandService = tvExpandService;
        this.tvNotifyServer = tvNotifyServer;
        this.tvPrivacy = tvPrivacy;
        this.tvPrivacyAbstract = tvPrivacyAbstract;
        this.tvRoleHelp = tvRoleHelp;
        this.tvUmStatisticsServer = tvUmStatisticsServer;
    }

    @NonNull
    public static FragmentGuestMeBinding bind(@NonNull View rootView) {
        int i = R.id.is_login;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.is_login_layout;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
            if (frameLayout != null) {
                i = R.id.right_arrow2;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.rl_clear;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                    if (linearLayout != null) {
                        i = R.id.sw_bugly_service;
                        Switch r9 = (Switch) ViewBindings.findChildViewById(rootView, i);
                        if (r9 != null) {
                            i = R.id.sw_notify_service;
                            Switch r10 = (Switch) ViewBindings.findChildViewById(rootView, i);
                            if (r10 != null) {
                                i = R.id.sw_um_statistics_server;
                                Switch r11 = (Switch) ViewBindings.findChildViewById(rootView, i);
                                if (r11 != null) {
                                    i = R.id.tvAboutUs;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView2 != null) {
                                        i = R.id.tv_bugly_server;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView3 != null) {
                                            i = R.id.tv_cache_size;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView4 != null) {
                                                i = R.id.tvChildPrivacy;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView5 != null) {
                                                    i = R.id.tv_collect_user_info;
                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView6 != null) {
                                                        i = R.id.tvExpandService;
                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView7 != null) {
                                                            i = R.id.tv_notify_server;
                                                            TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView8 != null) {
                                                                i = R.id.tvPrivacy;
                                                                TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                if (textView9 != null) {
                                                                    i = R.id.tvPrivacyAbstract;
                                                                    TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (textView10 != null) {
                                                                        i = R.id.tvRoleHelp;
                                                                        TextView textView11 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                        if (textView11 != null) {
                                                                            i = R.id.tv_um_statistics_server;
                                                                            TextView textView12 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                            if (textView12 != null) {
                                                                                return new FragmentGuestMeBinding((ConstraintLayout) rootView, textView, frameLayout, imageView, linearLayout, r9, r10, r11, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12);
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
    public static FragmentGuestMeBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static FragmentGuestMeBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_guest_me, parent, false);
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
