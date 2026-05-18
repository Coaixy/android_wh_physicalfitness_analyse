package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.viewpage.NoScrollViewPager;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityHomeBinding implements ViewBinding {

    @NonNull
    public final ImageView ivHomeNavigationBg;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final RecyclerView rvHomeNavigation;

    @NonNull
    public final NoScrollViewPager vpHomePager;

    private ActivityHomeBinding(@NonNull LinearLayout rootView, @NonNull ImageView ivHomeNavigationBg, @NonNull RecyclerView rvHomeNavigation, @NonNull NoScrollViewPager vpHomePager) {
        this.rootView = rootView;
        this.ivHomeNavigationBg = ivHomeNavigationBg;
        this.rvHomeNavigation = rvHomeNavigation;
        this.vpHomePager = vpHomePager;
    }

    @NonNull
    public static ActivityHomeBinding bind(@NonNull View rootView) {
        int i = R.id.iv_home_navigation_bg;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.rv_home_navigation;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
            if (recyclerView != null) {
                i = R.id.vp_home_pager;
                NoScrollViewPager noScrollViewPager = (NoScrollViewPager) ViewBindings.findChildViewById(rootView, i);
                if (noScrollViewPager != null) {
                    return new ActivityHomeBinding((LinearLayout) rootView, imageView, recyclerView, noScrollViewPager);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityHomeBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityHomeBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_home, parent, false);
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
