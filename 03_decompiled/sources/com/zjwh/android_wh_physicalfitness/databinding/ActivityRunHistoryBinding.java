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
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import com.zjwh.android_wh_physicalfitness.view.VpSwipeRefreshLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityRunHistoryBinding implements ViewBinding {

    @NonNull
    public final AppBarLayout appBar;

    @NonNull
    public final DrawerLayout drawerLayout;

    @NonNull
    public final RelativeLayout drawerLayoutTitle;

    @NonNull
    public final TitleBar exerciseTitle;

    @NonNull
    public final FrameLayout findBanner;

    @NonNull
    public final ImageButton ivCancel;

    @NonNull
    public final LinearLayout llMainView;

    @NonNull
    public final LinearLayout llSemesterView;

    @NonNull
    public final LinearLayout llType;

    @NonNull
    public final StatusLayout loadingEmptyLayout;

    @NonNull
    public final RecyclerView recycler;

    @NonNull
    public final VpSwipeRefreshLayout refresh;

    @NonNull
    private final DrawerLayout rootView;

    @NonNull
    public final RecyclerView rvSemester;

    @NonNull
    public final CollapsingToolbarLayout toolbarLayout;

    @NonNull
    public final TextView tvChooseRunCampus;

    @NonNull
    public final TextView tvCount;

    @NonNull
    public final TextView tvTypeAll;

    @NonNull
    public final TextView tvTypeMonth;

    @NonNull
    public final TextView tvTypeWeek;

    private ActivityRunHistoryBinding(@NonNull DrawerLayout rootView, @NonNull AppBarLayout appBar, @NonNull DrawerLayout drawerLayout, @NonNull RelativeLayout drawerLayoutTitle, @NonNull TitleBar exerciseTitle, @NonNull FrameLayout findBanner, @NonNull ImageButton ivCancel, @NonNull LinearLayout llMainView, @NonNull LinearLayout llSemesterView, @NonNull LinearLayout llType, @NonNull StatusLayout loadingEmptyLayout, @NonNull RecyclerView recycler, @NonNull VpSwipeRefreshLayout refresh, @NonNull RecyclerView rvSemester, @NonNull CollapsingToolbarLayout toolbarLayout, @NonNull TextView tvChooseRunCampus, @NonNull TextView tvCount, @NonNull TextView tvTypeAll, @NonNull TextView tvTypeMonth, @NonNull TextView tvTypeWeek) {
        this.rootView = rootView;
        this.appBar = appBar;
        this.drawerLayout = drawerLayout;
        this.drawerLayoutTitle = drawerLayoutTitle;
        this.exerciseTitle = exerciseTitle;
        this.findBanner = findBanner;
        this.ivCancel = ivCancel;
        this.llMainView = llMainView;
        this.llSemesterView = llSemesterView;
        this.llType = llType;
        this.loadingEmptyLayout = loadingEmptyLayout;
        this.recycler = recycler;
        this.refresh = refresh;
        this.rvSemester = rvSemester;
        this.toolbarLayout = toolbarLayout;
        this.tvChooseRunCampus = tvChooseRunCampus;
        this.tvCount = tvCount;
        this.tvTypeAll = tvTypeAll;
        this.tvTypeMonth = tvTypeMonth;
        this.tvTypeWeek = tvTypeWeek;
    }

    @NonNull
    public static ActivityRunHistoryBinding bind(@NonNull View rootView) {
        int i = R.id.appBar;
        AppBarLayout appBarLayout = (AppBarLayout) ViewBindings.findChildViewById(rootView, i);
        if (appBarLayout != null) {
            DrawerLayout drawerLayout = (DrawerLayout) rootView;
            i = R.id.drawerLayoutTitle;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
            if (relativeLayout != null) {
                i = R.id.exercise_title;
                TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                if (titleBar != null) {
                    i = R.id.findBanner;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                    if (frameLayout != null) {
                        i = R.id.ivCancel;
                        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, i);
                        if (imageButton != null) {
                            i = R.id.llMainView;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                            if (linearLayout != null) {
                                i = R.id.llSemesterView;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                if (linearLayout2 != null) {
                                    i = R.id.llType;
                                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                    if (linearLayout3 != null) {
                                        i = R.id.loadingEmptyLayout;
                                        StatusLayout statusLayout = (StatusLayout) ViewBindings.findChildViewById(rootView, i);
                                        if (statusLayout != null) {
                                            i = R.id.recycler;
                                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                            if (recyclerView != null) {
                                                i = R.id.refresh;
                                                VpSwipeRefreshLayout vpSwipeRefreshLayout = (VpSwipeRefreshLayout) ViewBindings.findChildViewById(rootView, i);
                                                if (vpSwipeRefreshLayout != null) {
                                                    i = R.id.rvSemester;
                                                    RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                                    if (recyclerView2 != null) {
                                                        i = R.id.toolbarLayout;
                                                        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) ViewBindings.findChildViewById(rootView, i);
                                                        if (collapsingToolbarLayout != null) {
                                                            i = R.id.tvChooseRunCampus;
                                                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView != null) {
                                                                i = R.id.tvCount;
                                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                if (textView2 != null) {
                                                                    i = R.id.tvTypeAll;
                                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (textView3 != null) {
                                                                        i = R.id.tvTypeMonth;
                                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                        if (textView4 != null) {
                                                                            i = R.id.tvTypeWeek;
                                                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                            if (textView5 != null) {
                                                                                return new ActivityRunHistoryBinding(drawerLayout, appBarLayout, drawerLayout, relativeLayout, titleBar, frameLayout, imageButton, linearLayout, linearLayout2, linearLayout3, statusLayout, recyclerView, vpSwipeRefreshLayout, recyclerView2, collapsingToolbarLayout, textView, textView2, textView3, textView4, textView5);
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
    public static ActivityRunHistoryBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityRunHistoryBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_run_history, parent, false);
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
