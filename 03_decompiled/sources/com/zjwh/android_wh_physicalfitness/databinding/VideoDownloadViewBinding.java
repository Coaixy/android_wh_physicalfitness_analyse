package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.banner.AspectRatioView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class VideoDownloadViewBinding implements ViewBinding {

    @NonNull
    public final ImageView imageView;

    @NonNull
    public final AspectRatioView ivCover;

    @NonNull
    public final AppCompatImageView ivPlay;

    @NonNull
    public final ProgressBar progressBar;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tvDownloadProgress;

    @NonNull
    public final TextView tvVideoName;

    private VideoDownloadViewBinding(@NonNull ConstraintLayout rootView, @NonNull ImageView imageView, @NonNull AspectRatioView ivCover, @NonNull AppCompatImageView ivPlay, @NonNull ProgressBar progressBar, @NonNull TextView tvDownloadProgress, @NonNull TextView tvVideoName) {
        this.rootView = rootView;
        this.imageView = imageView;
        this.ivCover = ivCover;
        this.ivPlay = ivPlay;
        this.progressBar = progressBar;
        this.tvDownloadProgress = tvDownloadProgress;
        this.tvVideoName = tvVideoName;
    }

    @NonNull
    public static VideoDownloadViewBinding bind(@NonNull View rootView) {
        int i = R.id.imageView;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.ivCover;
            AspectRatioView aspectRatioView = (AspectRatioView) ViewBindings.findChildViewById(rootView, i);
            if (aspectRatioView != null) {
                i = R.id.ivPlay;
                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                if (appCompatImageView != null) {
                    i = R.id.progressBar;
                    ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, i);
                    if (progressBar != null) {
                        i = R.id.tvDownloadProgress;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView != null) {
                            i = R.id.tvVideoName;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                return new VideoDownloadViewBinding((ConstraintLayout) rootView, imageView, aspectRatioView, appCompatImageView, progressBar, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static VideoDownloadViewBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static VideoDownloadViewBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.video_download_view, parent, false);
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
