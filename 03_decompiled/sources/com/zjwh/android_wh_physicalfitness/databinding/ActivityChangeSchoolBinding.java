package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityChangeSchoolBinding implements ViewBinding {

    @NonNull
    public final LinearLayout activityChangeSchool;

    @NonNull
    public final ImageButton ivCancel;

    @NonNull
    public final RecyclerView recycler;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final View title;

    @NonNull
    public final TextView tvChooseRunCampus;

    private ActivityChangeSchoolBinding(@NonNull LinearLayout rootView, @NonNull LinearLayout activityChangeSchool, @NonNull ImageButton ivCancel, @NonNull RecyclerView recycler, @NonNull View title, @NonNull TextView tvChooseRunCampus) {
        this.rootView = rootView;
        this.activityChangeSchool = activityChangeSchool;
        this.ivCancel = ivCancel;
        this.recycler = recycler;
        this.title = title;
        this.tvChooseRunCampus = tvChooseRunCampus;
    }

    @NonNull
    public static ActivityChangeSchoolBinding bind(@NonNull View rootView) {
        View findChildViewById;
        LinearLayout linearLayout = (LinearLayout) rootView;
        int i = R.id.iv_cancel;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, i);
        if (imageButton != null) {
            i = R.id.recycler;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
            if (recyclerView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.title))) != null) {
                i = R.id.tv_choose_run_campus;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    return new ActivityChangeSchoolBinding(linearLayout, linearLayout, imageButton, recyclerView, findChildViewById, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityChangeSchoolBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityChangeSchoolBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_change_school, parent, false);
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
