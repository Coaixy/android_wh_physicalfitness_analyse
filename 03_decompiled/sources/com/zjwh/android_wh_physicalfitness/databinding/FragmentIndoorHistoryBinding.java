package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class FragmentIndoorHistoryBinding implements ViewBinding {

    @NonNull
    public final LinearLayout llType;

    @NonNull
    public final StatusLayout loadingEmptyLayout;

    @NonNull
    public final RecyclerView recyclerView;

    @NonNull
    public final SmartRefreshLayout refreshLayout;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView tvTypeAll;

    @NonNull
    public final TextView tvTypeMonth;

    @NonNull
    public final TextView tvTypeWeek;

    private FragmentIndoorHistoryBinding(@NonNull LinearLayout rootView, @NonNull LinearLayout llType, @NonNull StatusLayout loadingEmptyLayout, @NonNull RecyclerView recyclerView, @NonNull SmartRefreshLayout refreshLayout, @NonNull TextView tvTypeAll, @NonNull TextView tvTypeMonth, @NonNull TextView tvTypeWeek) {
        this.rootView = rootView;
        this.llType = llType;
        this.loadingEmptyLayout = loadingEmptyLayout;
        this.recyclerView = recyclerView;
        this.refreshLayout = refreshLayout;
        this.tvTypeAll = tvTypeAll;
        this.tvTypeMonth = tvTypeMonth;
        this.tvTypeWeek = tvTypeWeek;
    }

    @NonNull
    public static FragmentIndoorHistoryBinding bind(@NonNull View rootView) {
        int i = R.id.llType;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.loadingEmptyLayout;
            StatusLayout statusLayout = (StatusLayout) ViewBindings.findChildViewById(rootView, i);
            if (statusLayout != null) {
                i = R.id.recyclerView;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                if (recyclerView != null) {
                    i = R.id.refreshLayout;
                    SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) ViewBindings.findChildViewById(rootView, i);
                    if (smartRefreshLayout != null) {
                        i = R.id.tvTypeAll;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView != null) {
                            i = R.id.tvTypeMonth;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                i = R.id.tvTypeWeek;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView3 != null) {
                                    return new FragmentIndoorHistoryBinding((LinearLayout) rootView, linearLayout, statusLayout, recyclerView, smartRefreshLayout, textView, textView2, textView3);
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
    public static FragmentIndoorHistoryBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static FragmentIndoorHistoryBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_indoor_history, parent, false);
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
