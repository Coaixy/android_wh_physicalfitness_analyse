package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.SquareFrameLayout;
import com.zjwh.android_wh_physicalfitness.view.SquaredImageView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ListItemImageBinding implements ViewBinding {

    @NonNull
    public final ImageView checkmark;

    @NonNull
    public final SquaredImageView image;

    @NonNull
    public final View mask;

    @NonNull
    private final SquareFrameLayout rootView;

    private ListItemImageBinding(@NonNull SquareFrameLayout rootView, @NonNull ImageView checkmark, @NonNull SquaredImageView image, @NonNull View mask) {
        this.rootView = rootView;
        this.checkmark = checkmark;
        this.image = image;
        this.mask = mask;
    }

    @NonNull
    public static ListItemImageBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.checkmark;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.image;
            SquaredImageView squaredImageView = (SquaredImageView) ViewBindings.findChildViewById(rootView, i);
            if (squaredImageView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.mask))) != null) {
                return new ListItemImageBinding((SquareFrameLayout) rootView, imageView, squaredImageView, findChildViewById);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ListItemImageBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ListItemImageBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.list_item_image, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public SquareFrameLayout getRoot() {
        return this.rootView;
    }
}
