package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class FragmentAttendanceListBinding implements ViewBinding {

    @NonNull
    public final StatusLayout loadingEmptyLayout;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final RecyclerView rvAttendance;

    private FragmentAttendanceListBinding(@NonNull FrameLayout rootView, @NonNull StatusLayout loadingEmptyLayout, @NonNull RecyclerView rvAttendance) {
        this.rootView = rootView;
        this.loadingEmptyLayout = loadingEmptyLayout;
        this.rvAttendance = rvAttendance;
    }

    @NonNull
    public static FragmentAttendanceListBinding bind(@NonNull View rootView) {
        int i = R.id.loading_empty_layout;
        StatusLayout statusLayout = (StatusLayout) ViewBindings.findChildViewById(rootView, i);
        if (statusLayout != null) {
            i = R.id.rv_attendance;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
            if (recyclerView != null) {
                return new FragmentAttendanceListBinding((FrameLayout) rootView, statusLayout, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static FragmentAttendanceListBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static FragmentAttendanceListBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_attendance_list, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
