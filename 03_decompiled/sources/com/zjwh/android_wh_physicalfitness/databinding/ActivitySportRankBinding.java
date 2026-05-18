package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivitySportRankBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout clHealthyRun;

    @NonNull
    public final ConstraintLayout clIndoorExercise;

    @NonNull
    public final TitleBar layoutTitle;

    @NonNull
    private final ConstraintLayout rootView;

    private ActivitySportRankBinding(@NonNull ConstraintLayout rootView, @NonNull ConstraintLayout clHealthyRun, @NonNull ConstraintLayout clIndoorExercise, @NonNull TitleBar layoutTitle) {
        this.rootView = rootView;
        this.clHealthyRun = clHealthyRun;
        this.clIndoorExercise = clIndoorExercise;
        this.layoutTitle = layoutTitle;
    }

    @NonNull
    public static ActivitySportRankBinding bind(@NonNull View rootView) {
        int i = R.id.clHealthyRun;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
        if (constraintLayout != null) {
            i = R.id.clIndoorExercise;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
            if (constraintLayout2 != null) {
                i = R.id.layout_title;
                TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                if (titleBar != null) {
                    return new ActivitySportRankBinding((ConstraintLayout) rootView, constraintLayout, constraintLayout2, titleBar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivitySportRankBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivitySportRankBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_sport_rank, parent, false);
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
