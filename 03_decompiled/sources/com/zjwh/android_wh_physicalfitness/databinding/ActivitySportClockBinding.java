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
import androidx.legacy.widget.Space;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivitySportClockBinding implements ViewBinding {

    @NonNull
    public final FrameLayout clockContainer;

    @NonNull
    public final FrameLayout flBottomContainer;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final Space s1;

    @NonNull
    public final TextView sportStatus;

    @NonNull
    public final TextView surplus;

    @NonNull
    public final TextView surplus1;

    @NonNull
    public final RecyclerView taskRv;

    @NonNull
    public final TitleBar titleParent;

    @NonNull
    public final TextView tvComplete;

    @NonNull
    public final TextView tvMonthBetween;

    @NonNull
    public final TextView tvNeedCompleteToday;

    @NonNull
    public final TextView tvSurplus;

    @NonNull
    public final ViewPager2 vp2;

    @NonNull
    public final LinearLayout weekIndicator;

    private ActivitySportClockBinding(@NonNull ConstraintLayout rootView, @NonNull FrameLayout clockContainer, @NonNull FrameLayout flBottomContainer, @NonNull Space s1, @NonNull TextView sportStatus, @NonNull TextView surplus, @NonNull TextView surplus1, @NonNull RecyclerView taskRv, @NonNull TitleBar titleParent, @NonNull TextView tvComplete, @NonNull TextView tvMonthBetween, @NonNull TextView tvNeedCompleteToday, @NonNull TextView tvSurplus, @NonNull ViewPager2 vp2, @NonNull LinearLayout weekIndicator) {
        this.rootView = rootView;
        this.clockContainer = clockContainer;
        this.flBottomContainer = flBottomContainer;
        this.s1 = s1;
        this.sportStatus = sportStatus;
        this.surplus = surplus;
        this.surplus1 = surplus1;
        this.taskRv = taskRv;
        this.titleParent = titleParent;
        this.tvComplete = tvComplete;
        this.tvMonthBetween = tvMonthBetween;
        this.tvNeedCompleteToday = tvNeedCompleteToday;
        this.tvSurplus = tvSurplus;
        this.vp2 = vp2;
        this.weekIndicator = weekIndicator;
    }

    @NonNull
    public static ActivitySportClockBinding bind(@NonNull View rootView) {
        int i = R.id.clockContainer;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
        if (frameLayout != null) {
            i = R.id.flBottomContainer;
            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
            if (frameLayout2 != null) {
                i = R.id.s1;
                Space space = (Space) ViewBindings.findChildViewById(rootView, i);
                if (space != null) {
                    i = R.id.sportStatus;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.surplus;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView2 != null) {
                            i = R.id.surplus1;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView3 != null) {
                                i = R.id.taskRv;
                                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                if (recyclerView != null) {
                                    i = R.id.titleParent;
                                    TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                                    if (titleBar != null) {
                                        i = R.id.tvComplete;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView4 != null) {
                                            i = R.id.tvMonthBetween;
                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView5 != null) {
                                                i = R.id.tvNeedCompleteToday;
                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView6 != null) {
                                                    i = R.id.tvSurplus;
                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView7 != null) {
                                                        i = R.id.vp2;
                                                        ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(rootView, i);
                                                        if (viewPager2 != null) {
                                                            i = R.id.weekIndicator;
                                                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                            if (linearLayout != null) {
                                                                return new ActivitySportClockBinding((ConstraintLayout) rootView, frameLayout, frameLayout2, space, textView, textView2, textView3, recyclerView, titleBar, textView4, textView5, textView6, textView7, viewPager2, linearLayout);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivitySportClockBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivitySportClockBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_sport_clock, parent, false);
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
