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
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityAttendanceListBinding implements ViewBinding {

    @NonNull
    public final DrawerLayout drawerLayout;

    @NonNull
    public final RelativeLayout drawerLayoutTitle;

    @NonNull
    public final ImageButton ivCancel;

    @NonNull
    public final TitleBar layoutTitle;

    @NonNull
    public final RelativeLayout llMainView;

    @NonNull
    public final LinearLayout llSemesterView;

    @NonNull
    public final StatusLayout loadingEmptyLayout;

    @NonNull
    public final RecyclerView recycler;

    @NonNull
    private final DrawerLayout rootView;

    @NonNull
    public final RecyclerView rvSemester;

    @NonNull
    public final LinearLayout tabLayout;

    @NonNull
    public final RelativeLayout tabLeft;

    @NonNull
    public final View tabLeftLine;

    @NonNull
    public final TextView tabLeftTv;

    @NonNull
    public final RelativeLayout tabMiddle;

    @NonNull
    public final View tabMiddleLine;

    @NonNull
    public final TextView tabMiddleTv;

    @NonNull
    public final RelativeLayout tabRight;

    @NonNull
    public final View tabRightLine;

    @NonNull
    public final TextView tabRightTv;

    @NonNull
    public final TextView tvChooseRunCampus;

    private ActivityAttendanceListBinding(@NonNull DrawerLayout rootView, @NonNull DrawerLayout drawerLayout, @NonNull RelativeLayout drawerLayoutTitle, @NonNull ImageButton ivCancel, @NonNull TitleBar layoutTitle, @NonNull RelativeLayout llMainView, @NonNull LinearLayout llSemesterView, @NonNull StatusLayout loadingEmptyLayout, @NonNull RecyclerView recycler, @NonNull RecyclerView rvSemester, @NonNull LinearLayout tabLayout, @NonNull RelativeLayout tabLeft, @NonNull View tabLeftLine, @NonNull TextView tabLeftTv, @NonNull RelativeLayout tabMiddle, @NonNull View tabMiddleLine, @NonNull TextView tabMiddleTv, @NonNull RelativeLayout tabRight, @NonNull View tabRightLine, @NonNull TextView tabRightTv, @NonNull TextView tvChooseRunCampus) {
        this.rootView = rootView;
        this.drawerLayout = drawerLayout;
        this.drawerLayoutTitle = drawerLayoutTitle;
        this.ivCancel = ivCancel;
        this.layoutTitle = layoutTitle;
        this.llMainView = llMainView;
        this.llSemesterView = llSemesterView;
        this.loadingEmptyLayout = loadingEmptyLayout;
        this.recycler = recycler;
        this.rvSemester = rvSemester;
        this.tabLayout = tabLayout;
        this.tabLeft = tabLeft;
        this.tabLeftLine = tabLeftLine;
        this.tabLeftTv = tabLeftTv;
        this.tabMiddle = tabMiddle;
        this.tabMiddleLine = tabMiddleLine;
        this.tabMiddleTv = tabMiddleTv;
        this.tabRight = tabRight;
        this.tabRightLine = tabRightLine;
        this.tabRightTv = tabRightTv;
        this.tvChooseRunCampus = tvChooseRunCampus;
    }

    @NonNull
    public static ActivityAttendanceListBinding bind(@NonNull View rootView) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        DrawerLayout drawerLayout = (DrawerLayout) rootView;
        int i = R.id.drawerLayoutTitle;
        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
        if (relativeLayout != null) {
            i = R.id.iv_cancel;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, i);
            if (imageButton != null) {
                i = R.id.layout_title;
                TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                if (titleBar != null) {
                    i = R.id.ll_main_view;
                    RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
                    if (relativeLayout2 != null) {
                        i = R.id.ll_semester_view;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                        if (linearLayout != null) {
                            i = R.id.loading_empty_layout;
                            StatusLayout statusLayout = (StatusLayout) ViewBindings.findChildViewById(rootView, i);
                            if (statusLayout != null) {
                                i = R.id.recycler;
                                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                if (recyclerView != null) {
                                    i = R.id.rv_semester;
                                    RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                    if (recyclerView2 != null) {
                                        i = R.id.tabLayout;
                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                        if (linearLayout2 != null) {
                                            i = R.id.tab_left;
                                            RelativeLayout relativeLayout3 = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
                                            if (relativeLayout3 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.tab_left_line))) != null) {
                                                i = R.id.tab_left_tv;
                                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView != null) {
                                                    i = R.id.tab_middle;
                                                    RelativeLayout relativeLayout4 = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
                                                    if (relativeLayout4 != null && (findChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.tab_middle_line))) != null) {
                                                        i = R.id.tab_middle_tv;
                                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView2 != null) {
                                                            i = R.id.tab_right;
                                                            RelativeLayout relativeLayout5 = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
                                                            if (relativeLayout5 != null && (findChildViewById3 = ViewBindings.findChildViewById(rootView, (i = R.id.tab_right_line))) != null) {
                                                                i = R.id.tab_right_tv;
                                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                if (textView3 != null) {
                                                                    i = R.id.tv_choose_run_campus;
                                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (textView4 != null) {
                                                                        return new ActivityAttendanceListBinding(drawerLayout, drawerLayout, relativeLayout, imageButton, titleBar, relativeLayout2, linearLayout, statusLayout, recyclerView, recyclerView2, linearLayout2, relativeLayout3, findChildViewById, textView, relativeLayout4, findChildViewById2, textView2, relativeLayout5, findChildViewById3, textView3, textView4);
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
    public static ActivityAttendanceListBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityAttendanceListBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_attendance_list, parent, false);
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
