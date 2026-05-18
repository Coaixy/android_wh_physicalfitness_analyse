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
public final class FragmentDianaReportRecorderListBinding implements ViewBinding {

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final RecyclerView rvSportRecord;

    @NonNull
    public final SmartRefreshLayout smartRefresh;

    @NonNull
    public final TitleBar titleBar;

    @NonNull
    public final TextView vEmptyDes;

    @NonNull
    public final View vEmptyIcon;

    private FragmentDianaReportRecorderListBinding(@NonNull ConstraintLayout rootView, @NonNull RecyclerView rvSportRecord, @NonNull SmartRefreshLayout smartRefresh, @NonNull TitleBar titleBar, @NonNull TextView vEmptyDes, @NonNull View vEmptyIcon) {
        this.rootView = rootView;
        this.rvSportRecord = rvSportRecord;
        this.smartRefresh = smartRefresh;
        this.titleBar = titleBar;
        this.vEmptyDes = vEmptyDes;
        this.vEmptyIcon = vEmptyIcon;
    }

    @NonNull
    public static FragmentDianaReportRecorderListBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.rv_sport_record;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
        if (recyclerView != null) {
            i = R.id.smart_refresh;
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) ViewBindings.findChildViewById(rootView, i);
            if (smartRefreshLayout != null) {
                i = R.id.title_bar;
                TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                if (titleBar != null) {
                    i = R.id.vEmptyDes;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.vEmptyIcon))) != null) {
                        return new FragmentDianaReportRecorderListBinding((ConstraintLayout) rootView, recyclerView, smartRefreshLayout, titleBar, textView, findChildViewById);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static FragmentDianaReportRecorderListBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static FragmentDianaReportRecorderListBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_diana_report_recorder_list, parent, false);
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
