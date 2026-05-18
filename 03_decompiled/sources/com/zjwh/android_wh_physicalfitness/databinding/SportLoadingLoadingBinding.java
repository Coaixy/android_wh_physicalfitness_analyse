package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class SportLoadingLoadingBinding implements ViewBinding {

    @NonNull
    public final AppCompatImageView ivLoading;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView tvLoading;

    private SportLoadingLoadingBinding(@NonNull LinearLayout rootView, @NonNull AppCompatImageView ivLoading, @NonNull TextView tvLoading) {
        this.rootView = rootView;
        this.ivLoading = ivLoading;
        this.tvLoading = tvLoading;
    }

    @NonNull
    public static SportLoadingLoadingBinding bind(@NonNull View rootView) {
        int i = R.id.ivLoading;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
        if (appCompatImageView != null) {
            i = R.id.tvLoading;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                return new SportLoadingLoadingBinding((LinearLayout) rootView, appCompatImageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static SportLoadingLoadingBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static SportLoadingLoadingBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.sport_loading_loading, parent, false);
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
