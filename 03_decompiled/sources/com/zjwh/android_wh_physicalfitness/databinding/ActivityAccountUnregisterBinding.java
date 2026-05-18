package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.LeapInputField;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityAccountUnregisterBinding implements ViewBinding {

    @NonNull
    public final LeapInputField etCode;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TitleBar titleBar;

    @NonNull
    public final TextView tvDes;

    @NonNull
    public final TextView tvIntent;

    private ActivityAccountUnregisterBinding(@NonNull ConstraintLayout rootView, @NonNull LeapInputField etCode, @NonNull TitleBar titleBar, @NonNull TextView tvDes, @NonNull TextView tvIntent) {
        this.rootView = rootView;
        this.etCode = etCode;
        this.titleBar = titleBar;
        this.tvDes = tvDes;
        this.tvIntent = tvIntent;
    }

    @NonNull
    public static ActivityAccountUnregisterBinding bind(@NonNull View rootView) {
        int i = R.id.etCode;
        LeapInputField leapInputField = (LeapInputField) ViewBindings.findChildViewById(rootView, i);
        if (leapInputField != null) {
            i = R.id.title_bar;
            TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
            if (titleBar != null) {
                i = R.id.tvDes;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.tvIntent;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        return new ActivityAccountUnregisterBinding((ConstraintLayout) rootView, leapInputField, titleBar, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityAccountUnregisterBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityAccountUnregisterBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_account_unregister, parent, false);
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
