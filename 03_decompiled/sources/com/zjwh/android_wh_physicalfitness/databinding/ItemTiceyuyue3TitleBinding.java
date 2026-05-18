package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ItemTiceyuyue3TitleBinding implements ViewBinding {

    @NonNull
    public final AppCompatImageView ivArrowUp;

    @NonNull
    public final AppCompatImageView ivTiCeTitle;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tvTime;

    private ItemTiceyuyue3TitleBinding(@NonNull ConstraintLayout rootView, @NonNull AppCompatImageView ivArrowUp, @NonNull AppCompatImageView ivTiCeTitle, @NonNull TextView tvTime) {
        this.rootView = rootView;
        this.ivArrowUp = ivArrowUp;
        this.ivTiCeTitle = ivTiCeTitle;
        this.tvTime = tvTime;
    }

    @NonNull
    public static ItemTiceyuyue3TitleBinding bind(@NonNull View rootView) {
        int i = R.id.ivArrowUp;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
        if (appCompatImageView != null) {
            i = R.id.ivTiCeTitle;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
            if (appCompatImageView2 != null) {
                i = R.id.tvTime;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    return new ItemTiceyuyue3TitleBinding((ConstraintLayout) rootView, appCompatImageView, appCompatImageView2, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemTiceyuyue3TitleBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemTiceyuyue3TitleBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_ticeyuyue3_title, parent, false);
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
