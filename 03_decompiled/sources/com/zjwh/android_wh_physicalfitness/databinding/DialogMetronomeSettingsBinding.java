package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.SettingBar;
import com.zjwh.android_wh_physicalfitness.view.SwitchButton;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class DialogMetronomeSettingsBinding implements ViewBinding {

    @NonNull
    public final ImageView dialogClose;

    @NonNull
    public final View dialogGrabber;

    @NonNull
    public final LinearLayout metronomeDetailContainer;

    @NonNull
    public final LinearLayout metronomeSettingLayout;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final SeekBar seekBarVolume;

    @NonNull
    public final SettingBar settingBeatFrequency;

    @NonNull
    public final SettingBar settingBeatStyle;

    @NonNull
    public final SettingBar settingMetronomeType;

    @NonNull
    public final SettingBar settingVoiceFemale;

    @NonNull
    public final SettingBar settingVoiceMale;

    @NonNull
    public final LinearLayout sportMusicSetting;

    @NonNull
    public final SwitchButton switchMetronomeEnable;

    @NonNull
    public final TextView tvVoiceFemaleAction;

    @NonNull
    public final TextView tvVoiceMaleAction;

    @NonNull
    public final TextView tvVolumeValue;

    private DialogMetronomeSettingsBinding(@NonNull ConstraintLayout rootView, @NonNull ImageView dialogClose, @NonNull View dialogGrabber, @NonNull LinearLayout metronomeDetailContainer, @NonNull LinearLayout metronomeSettingLayout, @NonNull SeekBar seekBarVolume, @NonNull SettingBar settingBeatFrequency, @NonNull SettingBar settingBeatStyle, @NonNull SettingBar settingMetronomeType, @NonNull SettingBar settingVoiceFemale, @NonNull SettingBar settingVoiceMale, @NonNull LinearLayout sportMusicSetting, @NonNull SwitchButton switchMetronomeEnable, @NonNull TextView tvVoiceFemaleAction, @NonNull TextView tvVoiceMaleAction, @NonNull TextView tvVolumeValue) {
        this.rootView = rootView;
        this.dialogClose = dialogClose;
        this.dialogGrabber = dialogGrabber;
        this.metronomeDetailContainer = metronomeDetailContainer;
        this.metronomeSettingLayout = metronomeSettingLayout;
        this.seekBarVolume = seekBarVolume;
        this.settingBeatFrequency = settingBeatFrequency;
        this.settingBeatStyle = settingBeatStyle;
        this.settingMetronomeType = settingMetronomeType;
        this.settingVoiceFemale = settingVoiceFemale;
        this.settingVoiceMale = settingVoiceMale;
        this.sportMusicSetting = sportMusicSetting;
        this.switchMetronomeEnable = switchMetronomeEnable;
        this.tvVoiceFemaleAction = tvVoiceFemaleAction;
        this.tvVoiceMaleAction = tvVoiceMaleAction;
        this.tvVolumeValue = tvVolumeValue;
    }

    @NonNull
    public static DialogMetronomeSettingsBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.dialog_close;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.dialog_grabber))) != null) {
            i = R.id.metronome_detail_container;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
            if (linearLayout != null) {
                i = R.id.metronome_setting_layout;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout2 != null) {
                    i = R.id.seekBarVolume;
                    SeekBar seekBar = (SeekBar) ViewBindings.findChildViewById(rootView, i);
                    if (seekBar != null) {
                        i = R.id.settingBeatFrequency;
                        SettingBar settingBar = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                        if (settingBar != null) {
                            i = R.id.settingBeatStyle;
                            SettingBar settingBar2 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                            if (settingBar2 != null) {
                                i = R.id.settingMetronomeType;
                                SettingBar settingBar3 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                                if (settingBar3 != null) {
                                    i = R.id.settingVoiceFemale;
                                    SettingBar settingBar4 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                                    if (settingBar4 != null) {
                                        i = R.id.settingVoiceMale;
                                        SettingBar settingBar5 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                                        if (settingBar5 != null) {
                                            i = R.id.sport_music_setting;
                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                            if (linearLayout3 != null) {
                                                i = R.id.switchMetronomeEnable;
                                                SwitchButton switchButton = (SwitchButton) ViewBindings.findChildViewById(rootView, i);
                                                if (switchButton != null) {
                                                    i = R.id.tvVoiceFemaleAction;
                                                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView != null) {
                                                        i = R.id.tvVoiceMaleAction;
                                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView2 != null) {
                                                            i = R.id.tvVolumeValue;
                                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView3 != null) {
                                                                return new DialogMetronomeSettingsBinding((ConstraintLayout) rootView, imageView, findChildViewById, linearLayout, linearLayout2, seekBar, settingBar, settingBar2, settingBar3, settingBar4, settingBar5, linearLayout3, switchButton, textView, textView2, textView3);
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
    public static DialogMetronomeSettingsBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static DialogMetronomeSettingsBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_metronome_settings, parent, false);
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
