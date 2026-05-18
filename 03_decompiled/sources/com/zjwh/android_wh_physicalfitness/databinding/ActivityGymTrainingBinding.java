package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import com.haibin.calendarview.CalendarView;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityGymTrainingBinding implements ViewBinding {

    @NonNull
    public final CalendarView calendarView;

    @NonNull
    public final DrawerLayout drawerLayout;

    @NonNull
    public final RelativeLayout drawerLayoutTitle;

    @NonNull
    public final StatusLayout emptyView;

    @NonNull
    public final ImageButton ivCancel;

    @NonNull
    public final LinearLayout llSemesterView;

    @NonNull
    private final DrawerLayout rootView;

    @NonNull
    public final RecyclerView rvSemester;

    @NonNull
    public final RecyclerView rvTrainingRecords;

    @NonNull
    public final TitleBar titleBar;

    @NonNull
    public final TextView tvChooseRunCampus;

    @NonNull
    public final TextView tvCompletionCount;

    @NonNull
    public final TextView tvRule;

    @NonNull
    public final TextView tvScore;

    @NonNull
    public final TextView tvScoreLabel;

    @NonNull
    public final TextView tvSemesterLabel;

    @NonNull
    public final TextView tvTotalCount;

    @NonNull
    public final TextView tvYearMonth;

    private ActivityGymTrainingBinding(@NonNull DrawerLayout rootView, @NonNull CalendarView calendarView, @NonNull DrawerLayout drawerLayout, @NonNull RelativeLayout drawerLayoutTitle, @NonNull StatusLayout emptyView, @NonNull ImageButton ivCancel, @NonNull LinearLayout llSemesterView, @NonNull RecyclerView rvSemester, @NonNull RecyclerView rvTrainingRecords, @NonNull TitleBar titleBar, @NonNull TextView tvChooseRunCampus, @NonNull TextView tvCompletionCount, @NonNull TextView tvRule, @NonNull TextView tvScore, @NonNull TextView tvScoreLabel, @NonNull TextView tvSemesterLabel, @NonNull TextView tvTotalCount, @NonNull TextView tvYearMonth) {
        this.rootView = rootView;
        this.calendarView = calendarView;
        this.drawerLayout = drawerLayout;
        this.drawerLayoutTitle = drawerLayoutTitle;
        this.emptyView = emptyView;
        this.ivCancel = ivCancel;
        this.llSemesterView = llSemesterView;
        this.rvSemester = rvSemester;
        this.rvTrainingRecords = rvTrainingRecords;
        this.titleBar = titleBar;
        this.tvChooseRunCampus = tvChooseRunCampus;
        this.tvCompletionCount = tvCompletionCount;
        this.tvRule = tvRule;
        this.tvScore = tvScore;
        this.tvScoreLabel = tvScoreLabel;
        this.tvSemesterLabel = tvSemesterLabel;
        this.tvTotalCount = tvTotalCount;
        this.tvYearMonth = tvYearMonth;
    }

    @NonNull
    public static ActivityGymTrainingBinding bind(@NonNull View rootView) {
        int i = R.id.calendarView;
        CalendarView calendarView = (CalendarView) ViewBindings.findChildViewById(rootView, i);
        if (calendarView != null) {
            DrawerLayout drawerLayout = (DrawerLayout) rootView;
            i = R.id.drawerLayoutTitle;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
            if (relativeLayout != null) {
                i = R.id.emptyView;
                StatusLayout statusLayout = (StatusLayout) ViewBindings.findChildViewById(rootView, i);
                if (statusLayout != null) {
                    i = R.id.ivCancel;
                    ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, i);
                    if (imageButton != null) {
                        i = R.id.llSemesterView;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                        if (linearLayout != null) {
                            i = R.id.rvSemester;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                            if (recyclerView != null) {
                                i = R.id.rvTrainingRecords;
                                RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                if (recyclerView2 != null) {
                                    i = R.id.titleBar;
                                    TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                                    if (titleBar != null) {
                                        i = R.id.tvChooseRunCampus;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView != null) {
                                            i = R.id.tvCompletionCount;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView2 != null) {
                                                i = R.id.tvRule;
                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView3 != null) {
                                                    i = R.id.tvScore;
                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView4 != null) {
                                                        i = R.id.tvScoreLabel;
                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView5 != null) {
                                                            i = R.id.tvSemesterLabel;
                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView6 != null) {
                                                                i = R.id.tvTotalCount;
                                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                if (textView7 != null) {
                                                                    i = R.id.tvYearMonth;
                                                                    TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (textView8 != null) {
                                                                        return new ActivityGymTrainingBinding(drawerLayout, calendarView, drawerLayout, relativeLayout, statusLayout, imageButton, linearLayout, recyclerView, recyclerView2, titleBar, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8);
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
    public static ActivityGymTrainingBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityGymTrainingBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_gym_training, parent, false);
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
