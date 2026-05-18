package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ViewLeapInputFieldBinding implements ViewBinding {

    @NonNull
    public final EditText etInput;

    @NonNull
    public final ConstraintLayout etLayout;

    @NonNull
    public final ImageView ivClear;

    @NonNull
    public final ImageView ivRightIcon;

    @NonNull
    public final LinearLayout llRightContainer;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView tvError;

    @NonNull
    public final TextView tvRightText;

    private ViewLeapInputFieldBinding(@NonNull LinearLayout rootView, @NonNull EditText etInput, @NonNull ConstraintLayout etLayout, @NonNull ImageView ivClear, @NonNull ImageView ivRightIcon, @NonNull LinearLayout llRightContainer, @NonNull TextView tvError, @NonNull TextView tvRightText) {
        this.rootView = rootView;
        this.etInput = etInput;
        this.etLayout = etLayout;
        this.ivClear = ivClear;
        this.ivRightIcon = ivRightIcon;
        this.llRightContainer = llRightContainer;
        this.tvError = tvError;
        this.tvRightText = tvRightText;
    }

    @NonNull
    public static ViewLeapInputFieldBinding bind(@NonNull View rootView) {
        int i = R.id.et_input;
        EditText editText = (EditText) ViewBindings.findChildViewById(rootView, i);
        if (editText != null) {
            i = R.id.et_layout;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
            if (constraintLayout != null) {
                i = R.id.iv_clear;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.iv_right_icon;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView2 != null) {
                        i = R.id.ll_right_container;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                        if (linearLayout != null) {
                            i = R.id.tv_error;
                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView != null) {
                                i = R.id.tv_right_text;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView2 != null) {
                                    return new ViewLeapInputFieldBinding((LinearLayout) rootView, editText, constraintLayout, imageView, imageView2, linearLayout, textView, textView2);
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
    public static ViewLeapInputFieldBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ViewLeapInputFieldBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_leap_input_field, parent, false);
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
