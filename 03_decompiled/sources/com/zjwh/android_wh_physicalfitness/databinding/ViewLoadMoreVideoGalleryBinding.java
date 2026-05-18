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

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ViewLoadMoreVideoGalleryBinding implements ViewBinding {

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final TextView tvLoadmoreLabel;

    @NonNull
    public final View viewHolder;

    private ViewLoadMoreVideoGalleryBinding(@NonNull FrameLayout rootView, @NonNull TextView tvLoadmoreLabel, @NonNull View viewHolder) {
        this.rootView = rootView;
        this.tvLoadmoreLabel = tvLoadmoreLabel;
        this.viewHolder = viewHolder;
    }

    @NonNull
    public static ViewLoadMoreVideoGalleryBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.tv_loadmore_label;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView == null || (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.view_holder))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
        }
        return new ViewLoadMoreVideoGalleryBinding((FrameLayout) rootView, textView, findChildViewById);
    }

    @NonNull
    public static ViewLoadMoreVideoGalleryBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ViewLoadMoreVideoGalleryBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_load_more_video_gallery, parent, false);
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
