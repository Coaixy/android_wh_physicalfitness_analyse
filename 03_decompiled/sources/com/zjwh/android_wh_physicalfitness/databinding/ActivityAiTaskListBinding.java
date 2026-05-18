package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.angcyo.tablayout.DslTabLayout;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.NestedViewPager;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityAiTaskListBinding implements ViewBinding {

    @NonNull
    public final DslTabLayout aiListDslTabLayout;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TitleBar titleParent;

    @NonNull
    public final NestedViewPager vpAiPager;

    private ActivityAiTaskListBinding(@NonNull ConstraintLayout rootView, @NonNull DslTabLayout aiListDslTabLayout, @NonNull TitleBar titleParent, @NonNull NestedViewPager vpAiPager) {
        this.rootView = rootView;
        this.aiListDslTabLayout = aiListDslTabLayout;
        this.titleParent = titleParent;
        this.vpAiPager = vpAiPager;
    }

    @NonNull
    public static ActivityAiTaskListBinding bind(@NonNull View rootView) {
        int i = R.id.ai_list_dsl_tab_layout;
        DslTabLayout dslTabLayout = (DslTabLayout) ViewBindings.findChildViewById(rootView, i);
        if (dslTabLayout != null) {
            i = R.id.titleParent;
            TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
            if (titleBar != null) {
                i = R.id.vp_ai_pager;
                NestedViewPager nestedViewPager = (NestedViewPager) ViewBindings.findChildViewById(rootView, i);
                if (nestedViewPager != null) {
                    return new ActivityAiTaskListBinding((ConstraintLayout) rootView, dslTabLayout, titleBar, nestedViewPager);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityAiTaskListBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityAiTaskListBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_ai_task_list, parent, false);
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
