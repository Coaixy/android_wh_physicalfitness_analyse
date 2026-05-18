package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.youth.banner.Banner;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.viewpage.NoScrollViewPager;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class FragmentSportBinding implements ViewBinding {

    @NonNull
    public final NoScrollViewPager flContent;

    @NonNull
    public final FrameLayout flSegmentedContainer;

    @NonNull
    public final LinearLayout llTabs;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final Banner sportBanner;

    @NonNull
    public final View titleBar;

    @NonNull
    public final TextView tvAiSport;

    @NonNull
    public final TextView tvIndoorExercise;

    @NonNull
    public final TextView tvOutdoorRunning;

    @NonNull
    public final TextView tvScoredRunning;

    @NonNull
    public final View vSlidingIndicator;

    private FragmentSportBinding(@NonNull ConstraintLayout rootView, @NonNull NoScrollViewPager flContent, @NonNull FrameLayout flSegmentedContainer, @NonNull LinearLayout llTabs, @NonNull Banner sportBanner, @NonNull View titleBar, @NonNull TextView tvAiSport, @NonNull TextView tvIndoorExercise, @NonNull TextView tvOutdoorRunning, @NonNull TextView tvScoredRunning, @NonNull View vSlidingIndicator) {
        this.rootView = rootView;
        this.flContent = flContent;
        this.flSegmentedContainer = flSegmentedContainer;
        this.llTabs = llTabs;
        this.sportBanner = sportBanner;
        this.titleBar = titleBar;
        this.tvAiSport = tvAiSport;
        this.tvIndoorExercise = tvIndoorExercise;
        this.tvOutdoorRunning = tvOutdoorRunning;
        this.tvScoredRunning = tvScoredRunning;
        this.vSlidingIndicator = vSlidingIndicator;
    }

    @NonNull
    public static FragmentSportBinding bind(@NonNull View rootView) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.fl_content;
        NoScrollViewPager noScrollViewPager = (NoScrollViewPager) ViewBindings.findChildViewById(rootView, i);
        if (noScrollViewPager != null) {
            i = R.id.fl_segmented_container;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
            if (frameLayout != null) {
                i = R.id.ll_tabs;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout != null) {
                    i = R.id.sport_banner;
                    Banner banner = (Banner) ViewBindings.findChildViewById(rootView, i);
                    if (banner != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.title_bar))) != null) {
                        i = R.id.tv_ai_sport;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView != null) {
                            i = R.id.tv_indoor_exercise;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                i = R.id.tv_outdoor_running;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView3 != null) {
                                    i = R.id.tv_scored_running;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView4 != null && (findChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.v_sliding_indicator))) != null) {
                                        return new FragmentSportBinding((ConstraintLayout) rootView, noScrollViewPager, frameLayout, linearLayout, banner, findChildViewById, textView, textView2, textView3, textView4, findChildViewById2);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static FragmentSportBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static FragmentSportBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_sport, parent, false);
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
