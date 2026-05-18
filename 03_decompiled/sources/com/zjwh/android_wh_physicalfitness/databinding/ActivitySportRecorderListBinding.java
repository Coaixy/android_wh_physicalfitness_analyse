package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.bar.TitleBar;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivitySportRecorderListBinding implements ViewBinding {

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final RecyclerView rvContent;

    @NonNull
    public final SmartRefreshLayout smartRefresh;

    @NonNull
    public final TitleBar toolBar;

    @NonNull
    public final TextView tvNoContent;

    @NonNull
    public final View vNoContent;

    private ActivitySportRecorderListBinding(@NonNull ConstraintLayout rootView, @NonNull RecyclerView rvContent, @NonNull SmartRefreshLayout smartRefresh, @NonNull TitleBar toolBar, @NonNull TextView tvNoContent, @NonNull View vNoContent) {
        this.rootView = rootView;
        this.rvContent = rvContent;
        this.smartRefresh = smartRefresh;
        this.toolBar = toolBar;
        this.tvNoContent = tvNoContent;
        this.vNoContent = vNoContent;
    }

    @NonNull
    public static ActivitySportRecorderListBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.rvContent;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
        if (recyclerView != null) {
            i = R.id.smartRefresh;
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) ViewBindings.findChildViewById(rootView, i);
            if (smartRefreshLayout != null) {
                i = R.id.tool_bar;
                TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                if (titleBar != null) {
                    i = R.id.tvNoContent;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.vNoContent))) != null) {
                        return new ActivitySportRecorderListBinding((ConstraintLayout) rootView, recyclerView, smartRefreshLayout, titleBar, textView, findChildViewById);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivitySportRecorderListBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivitySportRecorderListBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_sport_recorder_list, parent, false);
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
