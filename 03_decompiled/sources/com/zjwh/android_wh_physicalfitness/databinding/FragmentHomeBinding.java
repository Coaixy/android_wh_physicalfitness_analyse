package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.youth.banner.Banner;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.AdDragFrameLayout;
import com.zjwh.android_wh_physicalfitness.view.TextViewDrawable;
import com.zjwh.android_wh_physicalfitness.view.progress.HorizontalProgressBarView;
import com.zjwh.android_wh_physicalfitness.view.progress.RingStatisticsView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class FragmentHomeBinding implements ViewBinding {

    @NonNull
    public final TextView calendarExtraInfo;

    @NonNull
    public final HorizontalProgressBarView calendarProgressLayout;

    @NonNull
    public final ImageView calendarStatusArrow;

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
    public final TextView calendarTipIcon;

    @NonNull
    public final ConstraintLayout calendarTipLayout;

    @NonNull
    public final TextView calendarTipTitle;

    @NonNull
    public final FrameLayout flHomeSegmentedControl;

    @NonNull
    public final CardView flNative;

    @NonNull
    public final Group groupCalender;

    @NonNull
    public final Group groupNoCalender;

    @NonNull
    public final AdDragFrameLayout homeAd;

    @NonNull
    public final Banner homeBanner;

    @NonNull
    public final RecyclerView homeCalendarRecycler;

    @NonNull
    public final TextView homeCalenderTitle;

    @NonNull
    public final TextViewDrawable homeNoCalenderTitle;

    @NonNull
    public final RecyclerView homeNoticeRecycler;

    @NonNull
    public final FrameLayout homeSegmentedControlLayout;

    @NonNull
    public final SmartRefreshLayout homeSmart;

    @NonNull
    public final TextView homeSportCalorieValue;

    @NonNull
    public final TextView homeSportCumulativeMileage;

    @NonNull
    public final ConstraintLayout homeSportDataLayout;

    @NonNull
    public final TextView homeSportDataNo;

    @NonNull
    public final RingStatisticsView homeSportRing;

    @NonNull
    public final ConstraintLayout homeSportRingTitle;

    @NonNull
    public final View homeSportRule;

    @NonNull
    public final TextView homeSportTarget;

    @NonNull
    public final TextView homeSportTargetProgress;

    @NonNull
    public final TextViewDrawable homeSportTitle;

    @NonNull
    public final TextView homeSportWeekTitle;

    @NonNull
    public final TextView homeSportWeekValue;

    @NonNull
    public final TextView homeStartCalender;

    @NonNull
    public final View homeTopLine;

    @NonNull
    public final TextView homeUpdateCalender;

    @NonNull
    public final ConstraintLayout layoutRunPlan;

    @NonNull
    public final View layoutStateTip;

    @NonNull
    public final LinearLayout llTabs;

    @NonNull
    public final LinearLayout recordsContainer;

    @NonNull
    private final SmartRefreshLayout rootView;

    @NonNull
    public final View titleBar;

    @NonNull
    public final TextViewDrawable tvAllCalender;

    @NonNull
    public final TextView tvRecorder1;

    @NonNull
    public final TextView tvRecorder1Tip;

    @NonNull
    public final TextView tvRecorder2;

    @NonNull
    public final TextView tvRecorder3;

    @NonNull
    public final TextView tvSportNameDes;

    @NonNull
    public final TextView tvToMonth;

    @NonNull
    public final TextView tvToWeek;

    @NonNull
    public final View vSlidingIndicator;

    private FragmentHomeBinding(@NonNull SmartRefreshLayout rootView, @NonNull TextView calendarExtraInfo, @NonNull HorizontalProgressBarView calendarProgressLayout, @NonNull ImageView calendarStatusArrow, @NonNull TextView calendarStatusCalories, @NonNull LinearLayout calendarStatusCard, @NonNull TextView calendarStatusIcon, @NonNull ConstraintLayout calendarStatusLayout, @NonNull TextView calendarStatusTitle, @NonNull TextView calendarTipIcon, @NonNull ConstraintLayout calendarTipLayout, @NonNull TextView calendarTipTitle, @NonNull FrameLayout flHomeSegmentedControl, @NonNull CardView flNative, @NonNull Group groupCalender, @NonNull Group groupNoCalender, @NonNull AdDragFrameLayout homeAd, @NonNull Banner homeBanner, @NonNull RecyclerView homeCalendarRecycler, @NonNull TextView homeCalenderTitle, @NonNull TextViewDrawable homeNoCalenderTitle, @NonNull RecyclerView homeNoticeRecycler, @NonNull FrameLayout homeSegmentedControlLayout, @NonNull SmartRefreshLayout homeSmart, @NonNull TextView homeSportCalorieValue, @NonNull TextView homeSportCumulativeMileage, @NonNull ConstraintLayout homeSportDataLayout, @NonNull TextView homeSportDataNo, @NonNull RingStatisticsView homeSportRing, @NonNull ConstraintLayout homeSportRingTitle, @NonNull View homeSportRule, @NonNull TextView homeSportTarget, @NonNull TextView homeSportTargetProgress, @NonNull TextViewDrawable homeSportTitle, @NonNull TextView homeSportWeekTitle, @NonNull TextView homeSportWeekValue, @NonNull TextView homeStartCalender, @NonNull View homeTopLine, @NonNull TextView homeUpdateCalender, @NonNull ConstraintLayout layoutRunPlan, @NonNull View layoutStateTip, @NonNull LinearLayout llTabs, @NonNull LinearLayout recordsContainer, @NonNull View titleBar, @NonNull TextViewDrawable tvAllCalender, @NonNull TextView tvRecorder1, @NonNull TextView tvRecorder1Tip, @NonNull TextView tvRecorder2, @NonNull TextView tvRecorder3, @NonNull TextView tvSportNameDes, @NonNull TextView tvToMonth, @NonNull TextView tvToWeek, @NonNull View vSlidingIndicator) {
        this.rootView = rootView;
        this.calendarExtraInfo = calendarExtraInfo;
        this.calendarProgressLayout = calendarProgressLayout;
        this.calendarStatusArrow = calendarStatusArrow;
        this.calendarStatusCalories = calendarStatusCalories;
        this.calendarStatusCard = calendarStatusCard;
        this.calendarStatusIcon = calendarStatusIcon;
        this.calendarStatusLayout = calendarStatusLayout;
        this.calendarStatusTitle = calendarStatusTitle;
        this.calendarTipIcon = calendarTipIcon;
        this.calendarTipLayout = calendarTipLayout;
        this.calendarTipTitle = calendarTipTitle;
        this.flHomeSegmentedControl = flHomeSegmentedControl;
        this.flNative = flNative;
        this.groupCalender = groupCalender;
        this.groupNoCalender = groupNoCalender;
        this.homeAd = homeAd;
        this.homeBanner = homeBanner;
        this.homeCalendarRecycler = homeCalendarRecycler;
        this.homeCalenderTitle = homeCalenderTitle;
        this.homeNoCalenderTitle = homeNoCalenderTitle;
        this.homeNoticeRecycler = homeNoticeRecycler;
        this.homeSegmentedControlLayout = homeSegmentedControlLayout;
        this.homeSmart = homeSmart;
        this.homeSportCalorieValue = homeSportCalorieValue;
        this.homeSportCumulativeMileage = homeSportCumulativeMileage;
        this.homeSportDataLayout = homeSportDataLayout;
        this.homeSportDataNo = homeSportDataNo;
        this.homeSportRing = homeSportRing;
        this.homeSportRingTitle = homeSportRingTitle;
        this.homeSportRule = homeSportRule;
        this.homeSportTarget = homeSportTarget;
        this.homeSportTargetProgress = homeSportTargetProgress;
        this.homeSportTitle = homeSportTitle;
        this.homeSportWeekTitle = homeSportWeekTitle;
        this.homeSportWeekValue = homeSportWeekValue;
        this.homeStartCalender = homeStartCalender;
        this.homeTopLine = homeTopLine;
        this.homeUpdateCalender = homeUpdateCalender;
        this.layoutRunPlan = layoutRunPlan;
        this.layoutStateTip = layoutStateTip;
        this.llTabs = llTabs;
        this.recordsContainer = recordsContainer;
        this.titleBar = titleBar;
        this.tvAllCalender = tvAllCalender;
        this.tvRecorder1 = tvRecorder1;
        this.tvRecorder1Tip = tvRecorder1Tip;
        this.tvRecorder2 = tvRecorder2;
        this.tvRecorder3 = tvRecorder3;
        this.tvSportNameDes = tvSportNameDes;
        this.tvToMonth = tvToMonth;
        this.tvToWeek = tvToWeek;
        this.vSlidingIndicator = vSlidingIndicator;
    }

    @NonNull
    public static FragmentHomeBinding bind(@NonNull View rootView) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        View findChildViewById4;
        View findChildViewById5;
        int i = R.id.calendar_extra_info;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.calendar_progress_layout;
            HorizontalProgressBarView horizontalProgressBarView = (HorizontalProgressBarView) ViewBindings.findChildViewById(rootView, i);
            if (horizontalProgressBarView != null) {
                i = R.id.calendar_status_arrow;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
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
                                        i = R.id.calendar_tip_icon;
                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView5 != null) {
                                            i = R.id.calendar_tip_layout;
                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                            if (constraintLayout2 != null) {
                                                i = R.id.calendar_tip_title;
                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView6 != null) {
                                                    i = R.id.fl_home_segmented_control;
                                                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                                                    if (frameLayout != null) {
                                                        i = R.id.fl_native;
                                                        CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, i);
                                                        if (cardView != null) {
                                                            i = R.id.group_calender;
                                                            Group group = (Group) ViewBindings.findChildViewById(rootView, i);
                                                            if (group != null) {
                                                                i = R.id.group_no_calender;
                                                                Group group2 = (Group) ViewBindings.findChildViewById(rootView, i);
                                                                if (group2 != null) {
                                                                    i = R.id.home_ad;
                                                                    AdDragFrameLayout adDragFrameLayout = (AdDragFrameLayout) ViewBindings.findChildViewById(rootView, i);
                                                                    if (adDragFrameLayout != null) {
                                                                        i = R.id.home_banner;
                                                                        Banner banner = (Banner) ViewBindings.findChildViewById(rootView, i);
                                                                        if (banner != null) {
                                                                            i = R.id.home_calendar_recycler;
                                                                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                                                            if (recyclerView != null) {
                                                                                i = R.id.home_calender_title;
                                                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                if (textView7 != null) {
                                                                                    i = R.id.home_no_calender_title;
                                                                                    TextViewDrawable textViewDrawable = (TextViewDrawable) ViewBindings.findChildViewById(rootView, i);
                                                                                    if (textViewDrawable != null) {
                                                                                        i = R.id.home_notice_recycler;
                                                                                        RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                                                                        if (recyclerView2 != null) {
                                                                                            i = R.id.home_segmented_control_layout;
                                                                                            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                            if (frameLayout2 != null) {
                                                                                                SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) rootView;
                                                                                                i = R.id.home_sport_calorie_value;
                                                                                                TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                if (textView8 != null) {
                                                                                                    i = R.id.home_sport_cumulative_mileage;
                                                                                                    TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                    if (textView9 != null) {
                                                                                                        i = R.id.home_sport_data_layout;
                                                                                                        ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                                        if (constraintLayout3 != null) {
                                                                                                            i = R.id.home_sport_data_no;
                                                                                                            TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                            if (textView10 != null) {
                                                                                                                i = R.id.home_sport_ring;
                                                                                                                RingStatisticsView ringStatisticsView = (RingStatisticsView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                if (ringStatisticsView != null) {
                                                                                                                    i = R.id.home_sport_ring_title;
                                                                                                                    ConstraintLayout constraintLayout4 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                                                    if (constraintLayout4 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.home_sport_rule))) != null) {
                                                                                                                        i = R.id.home_sport_target;
                                                                                                                        TextView textView11 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                        if (textView11 != null) {
                                                                                                                            i = R.id.home_sport_target_progress;
                                                                                                                            TextView textView12 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                            if (textView12 != null) {
                                                                                                                                i = R.id.home_sport_title;
                                                                                                                                TextViewDrawable textViewDrawable2 = (TextViewDrawable) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                if (textViewDrawable2 != null) {
                                                                                                                                    i = R.id.home_sport_week_title;
                                                                                                                                    TextView textView13 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                    if (textView13 != null) {
                                                                                                                                        i = R.id.home_sport_week_value;
                                                                                                                                        TextView textView14 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                        if (textView14 != null) {
                                                                                                                                            i = R.id.home_start_calender;
                                                                                                                                            TextView textView15 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                            if (textView15 != null && (findChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.home_top_line))) != null) {
                                                                                                                                                i = R.id.home_update_calender;
                                                                                                                                                TextView textView16 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                if (textView16 != null) {
                                                                                                                                                    i = R.id.layout_run_plan;
                                                                                                                                                    ConstraintLayout constraintLayout5 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                    if (constraintLayout5 != null && (findChildViewById3 = ViewBindings.findChildViewById(rootView, (i = R.id.layout_state_tip))) != null) {
                                                                                                                                                        i = R.id.ll_tabs;
                                                                                                                                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                        if (linearLayout2 != null) {
                                                                                                                                                            i = R.id.records_container;
                                                                                                                                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                            if (linearLayout3 != null && (findChildViewById4 = ViewBindings.findChildViewById(rootView, (i = R.id.title_bar))) != null) {
                                                                                                                                                                i = R.id.tv_all_calender;
                                                                                                                                                                TextViewDrawable textViewDrawable3 = (TextViewDrawable) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                if (textViewDrawable3 != null) {
                                                                                                                                                                    i = R.id.tvRecorder1;
                                                                                                                                                                    TextView textView17 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                    if (textView17 != null) {
                                                                                                                                                                        i = R.id.tvRecorder1Tip;
                                                                                                                                                                        TextView textView18 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                        if (textView18 != null) {
                                                                                                                                                                            i = R.id.tvRecorder2;
                                                                                                                                                                            TextView textView19 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                            if (textView19 != null) {
                                                                                                                                                                                i = R.id.tvRecorder3;
                                                                                                                                                                                TextView textView20 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                if (textView20 != null) {
                                                                                                                                                                                    i = R.id.tvSportNameDes;
                                                                                                                                                                                    TextView textView21 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                    if (textView21 != null) {
                                                                                                                                                                                        i = R.id.tv_to_month;
                                                                                                                                                                                        TextView textView22 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                        if (textView22 != null) {
                                                                                                                                                                                            i = R.id.tv_to_week;
                                                                                                                                                                                            TextView textView23 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                            if (textView23 != null && (findChildViewById5 = ViewBindings.findChildViewById(rootView, (i = R.id.v_sliding_indicator))) != null) {
                                                                                                                                                                                                return new FragmentHomeBinding(smartRefreshLayout, textView, horizontalProgressBarView, imageView, textView2, linearLayout, textView3, constraintLayout, textView4, textView5, constraintLayout2, textView6, frameLayout, cardView, group, group2, adDragFrameLayout, banner, recyclerView, textView7, textViewDrawable, recyclerView2, frameLayout2, smartRefreshLayout, textView8, textView9, constraintLayout3, textView10, ringStatisticsView, constraintLayout4, findChildViewById, textView11, textView12, textViewDrawable2, textView13, textView14, textView15, findChildViewById2, textView16, constraintLayout5, findChildViewById3, linearLayout2, linearLayout3, findChildViewById4, textViewDrawable3, textView17, textView18, textView19, textView20, textView21, textView22, textView23, findChildViewById5);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static FragmentHomeBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static FragmentHomeBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_home, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public SmartRefreshLayout getRoot() {
        return this.rootView;
    }
}
