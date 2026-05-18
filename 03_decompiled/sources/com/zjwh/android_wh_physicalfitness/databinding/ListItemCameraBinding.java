package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.SquareFrameLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ListItemCameraBinding implements ViewBinding {

    @NonNull
    private final SquareFrameLayout rootView;

    private ListItemCameraBinding(@NonNull SquareFrameLayout rootView) {
        this.rootView = rootView;
    }

    @NonNull
    public static ListItemCameraBinding bind(@NonNull View rootView) {
        if (rootView != null) {
            return new ListItemCameraBinding((SquareFrameLayout) rootView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static ListItemCameraBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ListItemCameraBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.list_item_camera, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public SquareFrameLayout getRoot() {
        return this.rootView;
    }
}
