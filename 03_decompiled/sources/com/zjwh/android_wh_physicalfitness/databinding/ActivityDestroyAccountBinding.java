package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityDestroyAccountBinding implements ViewBinding {

    @NonNull
    public final ImageView ivAgree;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TitleBar titleBar;

    @NonNull
    public final TextView tvAgree;

    @NonNull
    public final TextView tvDes;

    @NonNull
    public final TextView tvIntent;

    private ActivityDestroyAccountBinding(@NonNull ConstraintLayout rootView, @NonNull ImageView ivAgree, @NonNull TitleBar titleBar, @NonNull TextView tvAgree, @NonNull TextView tvDes, @NonNull TextView tvIntent) {
        this.rootView = rootView;
        this.ivAgree = ivAgree;
        this.titleBar = titleBar;
        this.tvAgree = tvAgree;
        this.tvDes = tvDes;
        this.tvIntent = tvIntent;
    }

    @NonNull
    public static ActivityDestroyAccountBinding bind(@NonNull View rootView) {
        int i = R.id.ivAgree;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.title_bar;
            TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
            if (titleBar != null) {
                i = R.id.tvAgree;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.tvDes;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.tvIntent;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            return new ActivityDestroyAccountBinding((ConstraintLayout) rootView, imageView, titleBar, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityDestroyAccountBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityDestroyAccountBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_destroy_account, parent, false);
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
