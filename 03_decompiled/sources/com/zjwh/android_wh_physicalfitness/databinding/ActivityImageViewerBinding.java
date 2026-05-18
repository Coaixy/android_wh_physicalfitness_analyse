package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.photoview.PhotoViewPager;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityImageViewerBinding implements ViewBinding {

    @NonNull
    public final LinearLayout indicatorLayout;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final PhotoViewPager viewPager;

    private ActivityImageViewerBinding(@NonNull ConstraintLayout rootView, @NonNull LinearLayout indicatorLayout, @NonNull PhotoViewPager viewPager) {
        this.rootView = rootView;
        this.indicatorLayout = indicatorLayout;
        this.viewPager = viewPager;
    }

    @NonNull
    public static ActivityImageViewerBinding bind(@NonNull View rootView) {
        int i = R.id.indicatorLayout;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.viewPager;
            PhotoViewPager photoViewPager = (PhotoViewPager) ViewBindings.findChildViewById(rootView, i);
            if (photoViewPager != null) {
                return new ActivityImageViewerBinding((ConstraintLayout) rootView, linearLayout, photoViewPager);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityImageViewerBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityImageViewerBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_image_viewer, parent, false);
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
