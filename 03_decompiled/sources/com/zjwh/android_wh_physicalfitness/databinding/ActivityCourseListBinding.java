package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.bar.TitleBar;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityCourseListBinding implements ViewBinding {

    @NonNull
    public final Guideline aiGuideline;

    @NonNull
    public final SmartRefreshLayout contentSmartRefresh;

    @NonNull
    public final RecyclerView courseMenuRecyclerview;

    @NonNull
    public final TitleBar courseTitle;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final RecyclerView rvContent;

    private ActivityCourseListBinding(@NonNull ConstraintLayout rootView, @NonNull Guideline aiGuideline, @NonNull SmartRefreshLayout contentSmartRefresh, @NonNull RecyclerView courseMenuRecyclerview, @NonNull TitleBar courseTitle, @NonNull RecyclerView rvContent) {
        this.rootView = rootView;
        this.aiGuideline = aiGuideline;
        this.contentSmartRefresh = contentSmartRefresh;
        this.courseMenuRecyclerview = courseMenuRecyclerview;
        this.courseTitle = courseTitle;
        this.rvContent = rvContent;
    }

    @NonNull
    public static ActivityCourseListBinding bind(@NonNull View rootView) {
        int i = R.id.ai_guideline;
        Guideline guideline = (Guideline) ViewBindings.findChildViewById(rootView, i);
        if (guideline != null) {
            i = R.id.content_smart_refresh;
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) ViewBindings.findChildViewById(rootView, i);
            if (smartRefreshLayout != null) {
                i = R.id.courseMenuRecyclerview;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                if (recyclerView != null) {
                    i = R.id.course_title;
                    TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                    if (titleBar != null) {
                        i = R.id.rv_content;
                        RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                        if (recyclerView2 != null) {
                            return new ActivityCourseListBinding((ConstraintLayout) rootView, guideline, smartRefreshLayout, recyclerView, titleBar, recyclerView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityCourseListBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityCourseListBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_course_list, parent, false);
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
