package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.HeadersAnimView;
import com.zjwh.android_wh_physicalfitness.view.progress.CircleProgressBar;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityRunPlanDetailBinding implements ViewBinding {

    @NonNull
    public final ImageView btnClose;

    @NonNull
    public final ImageView btnMore;

    @NonNull
    public final HeadersAnimView hav;

    @NonNull
    public final ImageView ivSemesterBg;

    @NonNull
    public final CircleProgressBar pbCircular;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final ConstraintLayout runPlanNoData;

    @NonNull
    public final RecyclerView rvCalendar;

    @NonNull
    public final RecyclerView rvWeeks;

    @NonNull
    public final TextView textView2;

    @NonNull
    public final LinearLayout titleLayout;

    @NonNull
    public final TextView tvBmiCategory;

    @NonNull
    public final TextView tvBmiValue;

    @NonNull
    public final TextView tvCompletedDistance;

    @NonNull
    public final TextView tvDailyDistance;

    @NonNull
    public final TextView tvNoContent;

    @NonNull
    public final TextView tvProgressPercent;

    @NonNull
    public final TextView tvRunningTime;

    @NonNull
    public final LinearLayout tvRunningTimeLayout;

    @NonNull
    public final TextView tvSemesterDate;

    @NonNull
    public final TextView tvSemesterTitle;

    @NonNull
    public final TextView tvTotalDistance;

    @NonNull
    public final TextView tvWeeklyFrequency;

    @NonNull
    public final LinearLayout userBmi;

    @NonNull
    public final TextView userName;

    @NonNull
    public final TextView userTitle;

    @NonNull
    public final TextView userTitle2;

    @NonNull
    public final ImageView vNoContent;

    private ActivityRunPlanDetailBinding(@NonNull LinearLayout rootView, @NonNull ImageView btnClose, @NonNull ImageView btnMore, @NonNull HeadersAnimView hav, @NonNull ImageView ivSemesterBg, @NonNull CircleProgressBar pbCircular, @NonNull ConstraintLayout runPlanNoData, @NonNull RecyclerView rvCalendar, @NonNull RecyclerView rvWeeks, @NonNull TextView textView2, @NonNull LinearLayout titleLayout, @NonNull TextView tvBmiCategory, @NonNull TextView tvBmiValue, @NonNull TextView tvCompletedDistance, @NonNull TextView tvDailyDistance, @NonNull TextView tvNoContent, @NonNull TextView tvProgressPercent, @NonNull TextView tvRunningTime, @NonNull LinearLayout tvRunningTimeLayout, @NonNull TextView tvSemesterDate, @NonNull TextView tvSemesterTitle, @NonNull TextView tvTotalDistance, @NonNull TextView tvWeeklyFrequency, @NonNull LinearLayout userBmi, @NonNull TextView userName, @NonNull TextView userTitle, @NonNull TextView userTitle2, @NonNull ImageView vNoContent) {
        this.rootView = rootView;
        this.btnClose = btnClose;
        this.btnMore = btnMore;
        this.hav = hav;
        this.ivSemesterBg = ivSemesterBg;
        this.pbCircular = pbCircular;
        this.runPlanNoData = runPlanNoData;
        this.rvCalendar = rvCalendar;
        this.rvWeeks = rvWeeks;
        this.textView2 = textView2;
        this.titleLayout = titleLayout;
        this.tvBmiCategory = tvBmiCategory;
        this.tvBmiValue = tvBmiValue;
        this.tvCompletedDistance = tvCompletedDistance;
        this.tvDailyDistance = tvDailyDistance;
        this.tvNoContent = tvNoContent;
        this.tvProgressPercent = tvProgressPercent;
        this.tvRunningTime = tvRunningTime;
        this.tvRunningTimeLayout = tvRunningTimeLayout;
        this.tvSemesterDate = tvSemesterDate;
        this.tvSemesterTitle = tvSemesterTitle;
        this.tvTotalDistance = tvTotalDistance;
        this.tvWeeklyFrequency = tvWeeklyFrequency;
        this.userBmi = userBmi;
        this.userName = userName;
        this.userTitle = userTitle;
        this.userTitle2 = userTitle2;
        this.vNoContent = vNoContent;
    }

    @NonNull
    public static ActivityRunPlanDetailBinding bind(@NonNull View rootView) {
        int i = R.id.btn_close;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.btn_more;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView2 != null) {
                i = R.id.hav;
                HeadersAnimView headersAnimView = (HeadersAnimView) ViewBindings.findChildViewById(rootView, i);
                if (headersAnimView != null) {
                    i = R.id.iv_semester_bg;
                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView3 != null) {
                        i = R.id.pb_circular;
                        CircleProgressBar circleProgressBar = (CircleProgressBar) ViewBindings.findChildViewById(rootView, i);
                        if (circleProgressBar != null) {
                            i = R.id.run_plan_no_data;
                            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                            if (constraintLayout != null) {
                                i = R.id.rvCalendar;
                                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                if (recyclerView != null) {
                                    i = R.id.rvWeeks;
                                    RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                    if (recyclerView2 != null) {
                                        i = R.id.textView2;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView != null) {
                                            i = R.id.title_layout;
                                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                            if (linearLayout != null) {
                                                i = R.id.tv_bmi_category;
                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView2 != null) {
                                                    i = R.id.tv_bmi_value;
                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView3 != null) {
                                                        i = R.id.tv_completed_distance;
                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView4 != null) {
                                                            i = R.id.tv_daily_distance;
                                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView5 != null) {
                                                                i = R.id.tvNoContent;
                                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                if (textView6 != null) {
                                                                    i = R.id.tv_progress_percent;
                                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (textView7 != null) {
                                                                        i = R.id.tv_running_time;
                                                                        TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                        if (textView8 != null) {
                                                                            i = R.id.tv_running_time_layout;
                                                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                                            if (linearLayout2 != null) {
                                                                                i = R.id.tv_semester_date;
                                                                                TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                if (textView9 != null) {
                                                                                    i = R.id.tv_semester_title;
                                                                                    TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                    if (textView10 != null) {
                                                                                        i = R.id.tv_total_distance;
                                                                                        TextView textView11 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                        if (textView11 != null) {
                                                                                            i = R.id.tv_weekly_frequency;
                                                                                            TextView textView12 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                            if (textView12 != null) {
                                                                                                i = R.id.user_bmi;
                                                                                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                                if (linearLayout3 != null) {
                                                                                                    i = R.id.user_name;
                                                                                                    TextView textView13 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                    if (textView13 != null) {
                                                                                                        i = R.id.user_title;
                                                                                                        TextView textView14 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                        if (textView14 != null) {
                                                                                                            i = R.id.user_title2;
                                                                                                            TextView textView15 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                            if (textView15 != null) {
                                                                                                                i = R.id.vNoContent;
                                                                                                                ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                if (imageView4 != null) {
                                                                                                                    return new ActivityRunPlanDetailBinding((LinearLayout) rootView, imageView, imageView2, headersAnimView, imageView3, circleProgressBar, constraintLayout, recyclerView, recyclerView2, textView, linearLayout, textView2, textView3, textView4, textView5, textView6, textView7, textView8, linearLayout2, textView9, textView10, textView11, textView12, linearLayout3, textView13, textView14, textView15, imageView4);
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
    public static ActivityRunPlanDetailBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityRunPlanDetailBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_run_plan_detail, parent, false);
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
