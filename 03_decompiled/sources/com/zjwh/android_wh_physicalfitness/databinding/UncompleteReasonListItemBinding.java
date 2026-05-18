package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.TextViewDrawable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class UncompleteReasonListItemBinding implements ViewBinding {

    @NonNull
    public final ImageView ivReasonIcon;

    @NonNull
    public final ImageView ivState;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextViewDrawable tvReason;

    private UncompleteReasonListItemBinding(@NonNull ConstraintLayout rootView, @NonNull ImageView ivReasonIcon, @NonNull ImageView ivState, @NonNull TextViewDrawable tvReason) {
        this.rootView = rootView;
        this.ivReasonIcon = ivReasonIcon;
        this.ivState = ivState;
        this.tvReason = tvReason;
    }

    @NonNull
    public static UncompleteReasonListItemBinding bind(@NonNull View rootView) {
        int i = R.id.ivReasonIcon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.ivState;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView2 != null) {
                i = R.id.tvReason;
                TextViewDrawable textViewDrawable = (TextViewDrawable) ViewBindings.findChildViewById(rootView, i);
                if (textViewDrawable != null) {
                    return new UncompleteReasonListItemBinding((ConstraintLayout) rootView, imageView, imageView2, textViewDrawable);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static UncompleteReasonListItemBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static UncompleteReasonListItemBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.uncomplete_reason_list_item, parent, false);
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
