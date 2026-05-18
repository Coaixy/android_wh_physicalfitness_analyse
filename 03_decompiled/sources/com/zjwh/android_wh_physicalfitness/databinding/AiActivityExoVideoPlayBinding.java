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
import com.google.android.exoplayer2.ui.StyledPlayerView;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class AiActivityExoVideoPlayBinding implements ViewBinding {

    @NonNull
    public final ImageView ivBack;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final StyledPlayerView videoPlay;

    private AiActivityExoVideoPlayBinding(@NonNull ConstraintLayout rootView, @NonNull ImageView ivBack, @NonNull StyledPlayerView videoPlay) {
        this.rootView = rootView;
        this.ivBack = ivBack;
        this.videoPlay = videoPlay;
    }

    @NonNull
    public static AiActivityExoVideoPlayBinding bind(@NonNull View rootView) {
        int i = R.id.iv_back;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.video_play;
            StyledPlayerView styledPlayerView = (StyledPlayerView) ViewBindings.findChildViewById(rootView, i);
            if (styledPlayerView != null) {
                return new AiActivityExoVideoPlayBinding((ConstraintLayout) rootView, imageView, styledPlayerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static AiActivityExoVideoPlayBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static AiActivityExoVideoPlayBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.ai_activity_exo_video_play, parent, false);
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
