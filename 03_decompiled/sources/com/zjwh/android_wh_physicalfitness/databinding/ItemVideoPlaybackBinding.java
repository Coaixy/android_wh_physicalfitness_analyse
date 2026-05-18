package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.imageview.ShapeableImageView;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ItemVideoPlaybackBinding implements ViewBinding {

    @NonNull
    public final AppCompatImageView ivStatusVideoPause;

    @NonNull
    public final AppCompatImageView maskVideoPlaybackInvalid;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final ShapeableImageView sivVideoPlaybackItem;

    @NonNull
    public final AppCompatTextView tvVideoInvalidInfo;

    private ItemVideoPlaybackBinding(@NonNull ConstraintLayout rootView, @NonNull AppCompatImageView ivStatusVideoPause, @NonNull AppCompatImageView maskVideoPlaybackInvalid, @NonNull ShapeableImageView sivVideoPlaybackItem, @NonNull AppCompatTextView tvVideoInvalidInfo) {
        this.rootView = rootView;
        this.ivStatusVideoPause = ivStatusVideoPause;
        this.maskVideoPlaybackInvalid = maskVideoPlaybackInvalid;
        this.sivVideoPlaybackItem = sivVideoPlaybackItem;
        this.tvVideoInvalidInfo = tvVideoInvalidInfo;
    }

    @NonNull
    public static ItemVideoPlaybackBinding bind(@NonNull View rootView) {
        int i = R.id.iv_status_video_pause;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
        if (appCompatImageView != null) {
            i = R.id.mask_video_playback_invalid;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
            if (appCompatImageView2 != null) {
                i = R.id.siv_video_playback_item;
                ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(rootView, i);
                if (shapeableImageView != null) {
                    i = R.id.tv_video_invalid_info;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                    if (appCompatTextView != null) {
                        return new ItemVideoPlaybackBinding((ConstraintLayout) rootView, appCompatImageView, appCompatImageView2, shapeableImageView, appCompatTextView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemVideoPlaybackBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemVideoPlaybackBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_video_playback, parent, false);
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
