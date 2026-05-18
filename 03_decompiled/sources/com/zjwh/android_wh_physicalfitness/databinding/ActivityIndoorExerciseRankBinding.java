package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager.widget.ViewPager;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.PagerSlidingTabStrip;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityIndoorExerciseRankBinding implements ViewBinding {

    @NonNull
    public final TitleBar layoutTitle;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final View shadow;

    @NonNull
    public final PagerSlidingTabStrip tabLayout;

    @NonNull
    public final ViewPager viewPager;

    private ActivityIndoorExerciseRankBinding(@NonNull RelativeLayout rootView, @NonNull TitleBar layoutTitle, @NonNull View shadow, @NonNull PagerSlidingTabStrip tabLayout, @NonNull ViewPager viewPager) {
        this.rootView = rootView;
        this.layoutTitle = layoutTitle;
        this.shadow = shadow;
        this.tabLayout = tabLayout;
        this.viewPager = viewPager;
    }

    @NonNull
    public static ActivityIndoorExerciseRankBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.layout_title;
        TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
        if (titleBar != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.shadow))) != null) {
            i = R.id.tabLayout;
            PagerSlidingTabStrip pagerSlidingTabStrip = (PagerSlidingTabStrip) ViewBindings.findChildViewById(rootView, i);
            if (pagerSlidingTabStrip != null) {
                i = R.id.viewPager;
                ViewPager viewPager = (ViewPager) ViewBindings.findChildViewById(rootView, i);
                if (viewPager != null) {
                    return new ActivityIndoorExerciseRankBinding((RelativeLayout) rootView, titleBar, findChildViewById, pagerSlidingTabStrip, viewPager);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityIndoorExerciseRankBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityIndoorExerciseRankBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_indoor_exercise_rank, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
