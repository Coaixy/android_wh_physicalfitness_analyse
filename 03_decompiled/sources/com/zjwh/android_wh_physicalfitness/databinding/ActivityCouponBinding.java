package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager.widget.ViewPager;
import com.angcyo.tablayout.DslTabLayout;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityCouponBinding implements ViewBinding {

    @NonNull
    public final DslTabLayout individuationTab;

    @NonNull
    public final FrameLayout individuationTabFl;

    @NonNull
    public final TitleBar layoutTitle;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final ViewPager vpContent;

    private ActivityCouponBinding(@NonNull ConstraintLayout rootView, @NonNull DslTabLayout individuationTab, @NonNull FrameLayout individuationTabFl, @NonNull TitleBar layoutTitle, @NonNull ViewPager vpContent) {
        this.rootView = rootView;
        this.individuationTab = individuationTab;
        this.individuationTabFl = individuationTabFl;
        this.layoutTitle = layoutTitle;
        this.vpContent = vpContent;
    }

    @NonNull
    public static ActivityCouponBinding bind(@NonNull View rootView) {
        int i = R.id.individuation_tab;
        DslTabLayout dslTabLayout = (DslTabLayout) ViewBindings.findChildViewById(rootView, i);
        if (dslTabLayout != null) {
            i = R.id.individuation_tab_fl;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
            if (frameLayout != null) {
                i = R.id.layout_title;
                TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                if (titleBar != null) {
                    i = R.id.vp_content;
                    ViewPager viewPager = (ViewPager) ViewBindings.findChildViewById(rootView, i);
                    if (viewPager != null) {
                        return new ActivityCouponBinding((ConstraintLayout) rootView, dslTabLayout, frameLayout, titleBar, viewPager);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityCouponBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityCouponBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_coupon, parent, false);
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
