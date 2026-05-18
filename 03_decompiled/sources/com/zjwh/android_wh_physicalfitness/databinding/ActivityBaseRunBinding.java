package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityBaseRunBinding implements ViewBinding {

    @NonNull
    public final ViewStub cheatView;

    @NonNull
    private final FrameLayout rootView;

    private ActivityBaseRunBinding(@NonNull FrameLayout rootView, @NonNull ViewStub cheatView) {
        this.rootView = rootView;
        this.cheatView = cheatView;
    }

    @NonNull
    public static ActivityBaseRunBinding bind(@NonNull View rootView) {
        int i = R.id.cheatView;
        ViewStub viewStub = (ViewStub) ViewBindings.findChildViewById(rootView, i);
        if (viewStub != null) {
            return new ActivityBaseRunBinding((FrameLayout) rootView, viewStub);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityBaseRunBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityBaseRunBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_base_run, parent, false);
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
