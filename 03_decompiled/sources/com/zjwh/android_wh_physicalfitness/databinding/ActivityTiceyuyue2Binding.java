package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.haibin.calendarview.CalendarView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityTiceyuyue2Binding implements ViewBinding {

    @NonNull
    public final CalendarView calendar;

    @NonNull
    public final ConstraintLayout cl;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final RecyclerView rvTiCe;

    @NonNull
    public final SmartRefreshLayout smartRefresh;

    /* renamed from: tv, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f12594tv;

    @NonNull
    public final AppCompatTextView tvTimes;

    @NonNull
    public final TextView tvYear;

    private ActivityTiceyuyue2Binding(@NonNull LinearLayout rootView, @NonNull CalendarView calendar, @NonNull ConstraintLayout cl, @NonNull RecyclerView rvTiCe, @NonNull SmartRefreshLayout smartRefresh, @NonNull AppCompatTextView tv2, @NonNull AppCompatTextView tvTimes, @NonNull TextView tvYear) {
        this.rootView = rootView;
        this.calendar = calendar;
        this.cl = cl;
        this.rvTiCe = rvTiCe;
        this.smartRefresh = smartRefresh;
        this.f12594tv = tv2;
        this.tvTimes = tvTimes;
        this.tvYear = tvYear;
    }

    @NonNull
    public static ActivityTiceyuyue2Binding bind(@NonNull View rootView) {
        int i = R.id.calendar;
        CalendarView calendarView = (CalendarView) ViewBindings.findChildViewById(rootView, i);
        if (calendarView != null) {
            i = R.id.cl;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
            if (constraintLayout != null) {
                i = R.id.rvTiCe;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                if (recyclerView != null) {
                    i = R.id.smartRefresh;
                    SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) ViewBindings.findChildViewById(rootView, i);
                    if (smartRefreshLayout != null) {
                        i = R.id.f12590tv;
                        AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                        if (appCompatTextView != null) {
                            i = R.id.tvTimes;
                            AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                            if (appCompatTextView2 != null) {
                                i = R.id.tvYear;
                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView != null) {
                                    return new ActivityTiceyuyue2Binding((LinearLayout) rootView, calendarView, constraintLayout, recyclerView, smartRefreshLayout, appCompatTextView, appCompatTextView2, textView);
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
    public static ActivityTiceyuyue2Binding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityTiceyuyue2Binding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_ticeyuyue2, parent, false);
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
