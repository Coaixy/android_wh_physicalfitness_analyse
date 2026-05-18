package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import com.zjwh.android_wh_physicalfitness.view.VpSwipeRefreshLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class FragmentRunHistoryBinding implements ViewBinding {

    @NonNull
    public final AppBarLayout appBar;

    @NonNull
    public final DrawerLayout drawerLayout;

    @NonNull
    public final FrameLayout findBanner;

    @NonNull
    public final LinearLayout llMainView;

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
    public final CollapsingToolbarLayout toolbarLayout;

    @NonNull
    public final TextView tvCount;

    @NonNull
    public final TextView tvTypeAll;

    @NonNull
    public final TextView tvTypeMonth;

    @NonNull
    public final TextView tvTypeWeek;

    private FragmentRunHistoryBinding(@NonNull DrawerLayout rootView, @NonNull AppBarLayout appBar, @NonNull DrawerLayout drawerLayout, @NonNull FrameLayout findBanner, @NonNull LinearLayout llMainView, @NonNull LinearLayout llType, @NonNull StatusLayout loadingEmptyLayout, @NonNull RecyclerView recycler, @NonNull VpSwipeRefreshLayout refresh, @NonNull CollapsingToolbarLayout toolbarLayout, @NonNull TextView tvCount, @NonNull TextView tvTypeAll, @NonNull TextView tvTypeMonth, @NonNull TextView tvTypeWeek) {
        this.rootView = rootView;
        this.appBar = appBar;
        this.drawerLayout = drawerLayout;
        this.findBanner = findBanner;
        this.llMainView = llMainView;
        this.llType = llType;
        this.loadingEmptyLayout = loadingEmptyLayout;
        this.recycler = recycler;
        this.refresh = refresh;
        this.toolbarLayout = toolbarLayout;
        this.tvCount = tvCount;
        this.tvTypeAll = tvTypeAll;
        this.tvTypeMonth = tvTypeMonth;
        this.tvTypeWeek = tvTypeWeek;
    }

    @NonNull
    public static FragmentRunHistoryBinding bind(@NonNull View rootView) {
        int i = R.id.appBar;
        AppBarLayout appBarLayout = (AppBarLayout) ViewBindings.findChildViewById(rootView, i);
        if (appBarLayout != null) {
            DrawerLayout drawerLayout = (DrawerLayout) rootView;
            i = R.id.findBanner;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
            if (frameLayout != null) {
                i = R.id.llMainView;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout != null) {
                    i = R.id.llType;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                    if (linearLayout2 != null) {
                        i = R.id.loadingEmptyLayout;
                        StatusLayout statusLayout = (StatusLayout) ViewBindings.findChildViewById(rootView, i);
                        if (statusLayout != null) {
                            i = R.id.recycler;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                            if (recyclerView != null) {
                                i = R.id.refresh;
                                VpSwipeRefreshLayout vpSwipeRefreshLayout = (VpSwipeRefreshLayout) ViewBindings.findChildViewById(rootView, i);
                                if (vpSwipeRefreshLayout != null) {
                                    i = R.id.toolbarLayout;
                                    CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) ViewBindings.findChildViewById(rootView, i);
                                    if (collapsingToolbarLayout != null) {
                                        i = R.id.tvCount;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView != null) {
                                            i = R.id.tvTypeAll;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView2 != null) {
                                                i = R.id.tvTypeMonth;
                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView3 != null) {
                                                    i = R.id.tvTypeWeek;
                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView4 != null) {
                                                        return new FragmentRunHistoryBinding(drawerLayout, appBarLayout, drawerLayout, frameLayout, linearLayout, linearLayout2, statusLayout, recyclerView, vpSwipeRefreshLayout, collapsingToolbarLayout, textView, textView2, textView3, textView4);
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
    public static FragmentRunHistoryBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static FragmentRunHistoryBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_run_history, parent, false);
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
