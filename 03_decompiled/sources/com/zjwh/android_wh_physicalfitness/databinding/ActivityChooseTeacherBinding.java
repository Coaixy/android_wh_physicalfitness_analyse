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
import com.zjwh.android_wh_physicalfitness.view.ClearEditText;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityChooseTeacherBinding implements ViewBinding {

    @NonNull
    public final ClearEditText etSearch;

    @NonNull
    public final LinearLayout llSearch;

    @NonNull
    public final StatusLayout mLoadingEmptyLayout;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final RecyclerView rvTeacher;

    @NonNull
    public final TextView tvSelectCourseTimeRange;

    private ActivityChooseTeacherBinding(@NonNull LinearLayout rootView, @NonNull ClearEditText etSearch, @NonNull LinearLayout llSearch, @NonNull StatusLayout mLoadingEmptyLayout, @NonNull RecyclerView rvTeacher, @NonNull TextView tvSelectCourseTimeRange) {
        this.rootView = rootView;
        this.etSearch = etSearch;
        this.llSearch = llSearch;
        this.mLoadingEmptyLayout = mLoadingEmptyLayout;
        this.rvTeacher = rvTeacher;
        this.tvSelectCourseTimeRange = tvSelectCourseTimeRange;
    }

    @NonNull
    public static ActivityChooseTeacherBinding bind(@NonNull View rootView) {
        int i = R.id.etSearch;
        ClearEditText clearEditText = (ClearEditText) ViewBindings.findChildViewById(rootView, i);
        if (clearEditText != null) {
            i = R.id.llSearch;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
            if (linearLayout != null) {
                i = R.id.mLoadingEmptyLayout;
                StatusLayout statusLayout = (StatusLayout) ViewBindings.findChildViewById(rootView, i);
                if (statusLayout != null) {
                    i = R.id.rvTeacher;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                    if (recyclerView != null) {
                        i = R.id.tvSelectCourseTimeRange;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView != null) {
                            return new ActivityChooseTeacherBinding((LinearLayout) rootView, clearEditText, linearLayout, statusLayout, recyclerView, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityChooseTeacherBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityChooseTeacherBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_choose_teacher, parent, false);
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
