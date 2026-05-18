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
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ItemAppealImageBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout addPhotoView;

    @NonNull
    public final View icon;

    @NonNull
    public final ImageView ivCover;

    @NonNull
    public final View ivDelete;

    @NonNull
    private final ConstraintLayout rootView;

    /* renamed from: tv, reason: collision with root package name */
    @NonNull
    public final TextView f12595tv;

    @NonNull
    public final View vBorder;

    private ItemAppealImageBinding(@NonNull ConstraintLayout rootView, @NonNull ConstraintLayout addPhotoView, @NonNull View icon, @NonNull ImageView ivCover, @NonNull View ivDelete, @NonNull TextView tv2, @NonNull View vBorder) {
        this.rootView = rootView;
        this.addPhotoView = addPhotoView;
        this.icon = icon;
        this.ivCover = ivCover;
        this.ivDelete = ivDelete;
        this.f12595tv = tv2;
        this.vBorder = vBorder;
    }

    @NonNull
    public static ItemAppealImageBinding bind(@NonNull View rootView) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        int i = R.id.addPhotoView;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
        if (constraintLayout != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.icon))) != null) {
            i = R.id.ivCover;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null && (findChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.ivDelete))) != null) {
                i = R.id.f12590tv;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null && (findChildViewById3 = ViewBindings.findChildViewById(rootView, (i = R.id.vBorder))) != null) {
                    return new ItemAppealImageBinding((ConstraintLayout) rootView, constraintLayout, findChildViewById, imageView, findChildViewById2, textView, findChildViewById3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemAppealImageBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemAppealImageBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_appeal_image, parent, false);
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
