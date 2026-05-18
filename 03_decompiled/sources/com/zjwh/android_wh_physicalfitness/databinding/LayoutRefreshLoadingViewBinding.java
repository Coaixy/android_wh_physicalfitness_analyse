package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.refresh.MyProgressView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class LayoutRefreshLoadingViewBinding implements ViewBinding {

    @NonNull
    public final MyProgressView progress;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final TextView tvStatue;

    private LayoutRefreshLoadingViewBinding(@NonNull FrameLayout rootView, @NonNull MyProgressView progress, @NonNull TextView tvStatue) {
        this.rootView = rootView;
        this.progress = progress;
        this.tvStatue = tvStatue;
    }

    @NonNull
    public static LayoutRefreshLoadingViewBinding bind(@NonNull View rootView) {
        int i = R.id.progress;
        MyProgressView myProgressView = (MyProgressView) ViewBindings.findChildViewById(rootView, i);
        if (myProgressView != null) {
            i = R.id.tv_statue;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                return new LayoutRefreshLoadingViewBinding((FrameLayout) rootView, myProgressView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static LayoutRefreshLoadingViewBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static LayoutRefreshLoadingViewBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.layout_refresh_loading_view, parent, false);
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
