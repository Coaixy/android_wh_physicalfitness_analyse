package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class SchoolAndCampusTitleLayoutBinding implements ViewBinding {

    @NonNull
    private final RelativeLayout rootView;

    private SchoolAndCampusTitleLayoutBinding(@NonNull RelativeLayout rootView) {
        this.rootView = rootView;
    }

    @NonNull
    public static SchoolAndCampusTitleLayoutBinding bind(@NonNull View rootView) {
        if (rootView != null) {
            return new SchoolAndCampusTitleLayoutBinding((RelativeLayout) rootView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static SchoolAndCampusTitleLayoutBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static SchoolAndCampusTitleLayoutBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.school_and_campus_title_layout, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
