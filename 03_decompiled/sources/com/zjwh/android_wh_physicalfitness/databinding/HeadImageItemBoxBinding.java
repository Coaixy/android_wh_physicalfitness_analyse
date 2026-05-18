package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class HeadImageItemBoxBinding implements ViewBinding {

    @NonNull
    public final View itemBoxBg;

    @NonNull
    public final AppCompatImageView itemIcon;

    @NonNull
    public final ImageView itemIconBox;

    @NonNull
    public final ImageView itemSuperscript;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tvName;

    private HeadImageItemBoxBinding(@NonNull ConstraintLayout rootView, @NonNull View itemBoxBg, @NonNull AppCompatImageView itemIcon, @NonNull ImageView itemIconBox, @NonNull ImageView itemSuperscript, @NonNull TextView tvName) {
        this.rootView = rootView;
        this.itemBoxBg = itemBoxBg;
        this.itemIcon = itemIcon;
        this.itemIconBox = itemIconBox;
        this.itemSuperscript = itemSuperscript;
        this.tvName = tvName;
    }

    @NonNull
    public static HeadImageItemBoxBinding bind(@NonNull View rootView) {
        int i = R.id.item_box_bg;
        View findChildViewById = ViewBindings.findChildViewById(rootView, i);
        if (findChildViewById != null) {
            i = R.id.item_icon;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
            if (appCompatImageView != null) {
                i = R.id.item_icon_box;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.item_superscript;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView2 != null) {
                        i = R.id.tv_name;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView != null) {
                            return new HeadImageItemBoxBinding((ConstraintLayout) rootView, findChildViewById, appCompatImageView, imageView, imageView2, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static HeadImageItemBoxBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static HeadImageItemBoxBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.head_image_item_box, parent, false);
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
