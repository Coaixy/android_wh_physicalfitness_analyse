package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ResProgressDragBinding implements ViewBinding {

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final View vLine;

    @NonNull
    public final View vSport;

    private ResProgressDragBinding(@NonNull FrameLayout rootView, @NonNull View vLine, @NonNull View vSport) {
        this.rootView = rootView;
        this.vLine = vLine;
        this.vSport = vSport;
    }

    @NonNull
    public static ResProgressDragBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.vLine;
        View findChildViewById2 = ViewBindings.findChildViewById(rootView, i);
        if (findChildViewById2 == null || (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.vSport))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
        }
        return new ResProgressDragBinding((FrameLayout) rootView, findChildViewById2, findChildViewById);
    }

    @NonNull
    public static ResProgressDragBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ResProgressDragBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.res_progress_drag, parent, false);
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
