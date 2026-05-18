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
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityChooseCourseBinding implements ViewBinding {

    @NonNull
    public final StatusLayout mLoadingEmptyLayout;

    @NonNull
    public final RecyclerView mRecyclerView;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView tvSelectCourseTimeRange;

    private ActivityChooseCourseBinding(@NonNull LinearLayout rootView, @NonNull StatusLayout mLoadingEmptyLayout, @NonNull RecyclerView mRecyclerView, @NonNull TextView tvSelectCourseTimeRange) {
        this.rootView = rootView;
        this.mLoadingEmptyLayout = mLoadingEmptyLayout;
        this.mRecyclerView = mRecyclerView;
        this.tvSelectCourseTimeRange = tvSelectCourseTimeRange;
    }

    @NonNull
    public static ActivityChooseCourseBinding bind(@NonNull View rootView) {
        int i = R.id.mLoadingEmptyLayout;
        StatusLayout statusLayout = (StatusLayout) ViewBindings.findChildViewById(rootView, i);
        if (statusLayout != null) {
            i = R.id.mRecyclerView;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
            if (recyclerView != null) {
                i = R.id.tvSelectCourseTimeRange;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    return new ActivityChooseCourseBinding((LinearLayout) rootView, statusLayout, recyclerView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityChooseCourseBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityChooseCourseBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_choose_course, parent, false);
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
