package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.progress.HorizontalProgressBarView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ItemRunPlanDetailDayBinding implements ViewBinding {

    @NonNull
    public final TextView calendarExtraInfo;

    @NonNull
    public final HorizontalProgressBarView calendarProgressLayout;

    @NonNull
    public final TextView calendarStatusCalories;

    @NonNull
    public final LinearLayout calendarStatusCard;

    @NonNull
    public final TextView calendarStatusIcon;

    @NonNull
    public final ConstraintLayout calendarStatusLayout;

    @NonNull
    public final TextView calendarStatusTitle;

    @NonNull
    public final LinearLayout itemDay;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tvWeekLabel;

    @NonNull
    public final TextView tvWeekTime;

    private ItemRunPlanDetailDayBinding(@NonNull ConstraintLayout rootView, @NonNull TextView calendarExtraInfo, @NonNull HorizontalProgressBarView calendarProgressLayout, @NonNull TextView calendarStatusCalories, @NonNull LinearLayout calendarStatusCard, @NonNull TextView calendarStatusIcon, @NonNull ConstraintLayout calendarStatusLayout, @NonNull TextView calendarStatusTitle, @NonNull LinearLayout itemDay, @NonNull TextView tvWeekLabel, @NonNull TextView tvWeekTime) {
        this.rootView = rootView;
        this.calendarExtraInfo = calendarExtraInfo;
        this.calendarProgressLayout = calendarProgressLayout;
        this.calendarStatusCalories = calendarStatusCalories;
        this.calendarStatusCard = calendarStatusCard;
        this.calendarStatusIcon = calendarStatusIcon;
        this.calendarStatusLayout = calendarStatusLayout;
        this.calendarStatusTitle = calendarStatusTitle;
        this.itemDay = itemDay;
        this.tvWeekLabel = tvWeekLabel;
        this.tvWeekTime = tvWeekTime;
    }

    @NonNull
    public static ItemRunPlanDetailDayBinding bind(@NonNull View rootView) {
        int i = R.id.calendar_extra_info;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.calendar_progress_layout;
            HorizontalProgressBarView horizontalProgressBarView = (HorizontalProgressBarView) ViewBindings.findChildViewById(rootView, i);
            if (horizontalProgressBarView != null) {
                i = R.id.calendar_status_calories;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.calendar_status_card;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                    if (linearLayout != null) {
                        i = R.id.calendar_status_icon;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            i = R.id.calendar_status_layout;
                            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                            if (constraintLayout != null) {
                                i = R.id.calendar_status_title;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView4 != null) {
                                    i = R.id.item_day;
                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                    if (linearLayout2 != null) {
                                        i = R.id.tv_week_label;
                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView5 != null) {
                                            i = R.id.tv_week_time;
                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView6 != null) {
                                                return new ItemRunPlanDetailDayBinding((ConstraintLayout) rootView, textView, horizontalProgressBarView, textView2, linearLayout, textView3, constraintLayout, textView4, linearLayout2, textView5, textView6);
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
    public static ItemRunPlanDetailDayBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemRunPlanDetailDayBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_run_plan_detail_day, parent, false);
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
