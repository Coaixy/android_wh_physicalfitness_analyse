package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.viewpage.NoScrollViewPager;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityExerciseLogBinding implements ViewBinding {

    @NonNull
    public final DrawerLayout drawerLayout;

    @NonNull
    public final RelativeLayout drawerLayoutTitle;

    @NonNull
    public final TitleBar exerciseTitle;

    @NonNull
    public final NoScrollViewPager flContent;

    @NonNull
    public final FrameLayout flSegmentedContainer;

    @NonNull
    public final ImageButton ivCancel;

    @NonNull
    public final LinearLayout llSemesterView;

    @NonNull
    public final LinearLayout llTabs;

    @NonNull
    private final DrawerLayout rootView;

    @NonNull
    public final RecyclerView rvSemester;

    @NonNull
    public final TextView tvAiExercise;

    @NonNull
    public final TextView tvAiSport;

    @NonNull
    public final TextView tvChooseRunCampus;

    @NonNull
    public final TextView tvIndoorExercise;

    @NonNull
    public final TextView tvOutdoorRunning;

    @NonNull
    public final View vSlidingIndicator;

    private ActivityExerciseLogBinding(@NonNull DrawerLayout rootView, @NonNull DrawerLayout drawerLayout, @NonNull RelativeLayout drawerLayoutTitle, @NonNull TitleBar exerciseTitle, @NonNull NoScrollViewPager flContent, @NonNull FrameLayout flSegmentedContainer, @NonNull ImageButton ivCancel, @NonNull LinearLayout llSemesterView, @NonNull LinearLayout llTabs, @NonNull RecyclerView rvSemester, @NonNull TextView tvAiExercise, @NonNull TextView tvAiSport, @NonNull TextView tvChooseRunCampus, @NonNull TextView tvIndoorExercise, @NonNull TextView tvOutdoorRunning, @NonNull View vSlidingIndicator) {
        this.rootView = rootView;
        this.drawerLayout = drawerLayout;
        this.drawerLayoutTitle = drawerLayoutTitle;
        this.exerciseTitle = exerciseTitle;
        this.flContent = flContent;
        this.flSegmentedContainer = flSegmentedContainer;
        this.ivCancel = ivCancel;
        this.llSemesterView = llSemesterView;
        this.llTabs = llTabs;
        this.rvSemester = rvSemester;
        this.tvAiExercise = tvAiExercise;
        this.tvAiSport = tvAiSport;
        this.tvChooseRunCampus = tvChooseRunCampus;
        this.tvIndoorExercise = tvIndoorExercise;
        this.tvOutdoorRunning = tvOutdoorRunning;
        this.vSlidingIndicator = vSlidingIndicator;
    }

    @NonNull
    public static ActivityExerciseLogBinding bind(@NonNull View rootView) {
        View findChildViewById;
        DrawerLayout drawerLayout = (DrawerLayout) rootView;
        int i = R.id.drawerLayoutTitle;
        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
        if (relativeLayout != null) {
            i = R.id.exercise_title;
            TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
            if (titleBar != null) {
                i = R.id.fl_content;
                NoScrollViewPager noScrollViewPager = (NoScrollViewPager) ViewBindings.findChildViewById(rootView, i);
                if (noScrollViewPager != null) {
                    i = R.id.fl_segmented_container;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                    if (frameLayout != null) {
                        i = R.id.ivCancel;
                        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, i);
                        if (imageButton != null) {
                            i = R.id.llSemesterView;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                            if (linearLayout != null) {
                                i = R.id.ll_tabs;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                if (linearLayout2 != null) {
                                    i = R.id.rvSemester;
                                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                    if (recyclerView != null) {
                                        i = R.id.tv_ai_exercise;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView != null) {
                                            i = R.id.tv_ai_sport;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView2 != null) {
                                                i = R.id.tvChooseRunCampus;
                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView3 != null) {
                                                    i = R.id.tv_indoor_exercise;
                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView4 != null) {
                                                        i = R.id.tv_outdoor_running;
                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView5 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.v_sliding_indicator))) != null) {
                                                            return new ActivityExerciseLogBinding(drawerLayout, drawerLayout, relativeLayout, titleBar, noScrollViewPager, frameLayout, imageButton, linearLayout, linearLayout2, recyclerView, textView, textView2, textView3, textView4, textView5, findChildViewById);
                                                        }
                                                    }
                                                }
                                            }
                                        }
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
    public static ActivityExerciseLogBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityExerciseLogBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_exercise_log, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public DrawerLayout getRoot() {
        return this.rootView;
    }
}
