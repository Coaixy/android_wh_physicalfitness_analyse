package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.running.RunningButtonView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class FragmentSportIndoorBinding implements ViewBinding {

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final ImageView sportTypeMap;

    @NonNull
    public final RunningButtonView sportTypeStartBtn;

    private FragmentSportIndoorBinding(@NonNull ConstraintLayout rootView, @NonNull ImageView sportTypeMap, @NonNull RunningButtonView sportTypeStartBtn) {
        this.rootView = rootView;
        this.sportTypeMap = sportTypeMap;
        this.sportTypeStartBtn = sportTypeStartBtn;
    }

    @NonNull
    public static FragmentSportIndoorBinding bind(@NonNull View rootView) {
        int i = R.id.sport_type_map;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.sport_type_start_btn;
            RunningButtonView runningButtonView = (RunningButtonView) ViewBindings.findChildViewById(rootView, i);
            if (runningButtonView != null) {
                return new FragmentSportIndoorBinding((ConstraintLayout) rootView, imageView, runningButtonView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static FragmentSportIndoorBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static FragmentSportIndoorBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_sport_indoor, parent, false);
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
