package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivitySportSettingBinding implements ViewBinding {

    @NonNull
    public final LinearLayout SntLayout;

    @NonNull
    public final TextView btnBackground;

    @NonNull
    public final TextView btnIgnoreBattery;

    @NonNull
    public final TextView btnSleeping;

    @NonNull
    public final Button btnViewTutorial;

    @NonNull
    public final TextView openPermissions;

    @NonNull
    public final FrameLayout rlBtn;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final LinearLayout sportSettingTip;

    @NonNull
    public final TextView tvNoTip;

    private ActivitySportSettingBinding(@NonNull LinearLayout rootView, @NonNull LinearLayout SntLayout, @NonNull TextView btnBackground, @NonNull TextView btnIgnoreBattery, @NonNull TextView btnSleeping, @NonNull Button btnViewTutorial, @NonNull TextView openPermissions, @NonNull FrameLayout rlBtn, @NonNull LinearLayout sportSettingTip, @NonNull TextView tvNoTip) {
        this.rootView = rootView;
        this.SntLayout = SntLayout;
        this.btnBackground = btnBackground;
        this.btnIgnoreBattery = btnIgnoreBattery;
        this.btnSleeping = btnSleeping;
        this.btnViewTutorial = btnViewTutorial;
        this.openPermissions = openPermissions;
        this.rlBtn = rlBtn;
        this.sportSettingTip = sportSettingTip;
        this.tvNoTip = tvNoTip;
    }

    @NonNull
    public static ActivitySportSettingBinding bind(@NonNull View rootView) {
        int i = R.id.SntLayout;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.btnBackground;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.btnIgnoreBattery;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.btnSleeping;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        i = R.id.btnViewTutorial;
                        Button button = (Button) ViewBindings.findChildViewById(rootView, i);
                        if (button != null) {
                            i = R.id.openPermissions;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView4 != null) {
                                i = R.id.rl_btn;
                                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                                if (frameLayout != null) {
                                    i = R.id.sport_setting_tip;
                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                    if (linearLayout2 != null) {
                                        i = R.id.tv_no_tip;
                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView5 != null) {
                                            return new ActivitySportSettingBinding((LinearLayout) rootView, linearLayout, textView, textView2, textView3, button, textView4, frameLayout, linearLayout2, textView5);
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
    public static ActivitySportSettingBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivitySportSettingBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_sport_setting, parent, false);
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
