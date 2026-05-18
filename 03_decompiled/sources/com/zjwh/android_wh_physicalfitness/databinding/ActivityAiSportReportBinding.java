package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.exoplayer2.ui.PlayerView;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityAiSportReportBinding implements ViewBinding {

    @NonNull
    public final FrameLayout dataShowContainer;

    @NonNull
    public final FrameLayout guideView;

    @NonNull
    public final ImageView ivHeader;

    @NonNull
    public final ImageView ivVideoLose;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final Space space;

    @NonNull
    public final TitleBar toolBar;

    @NonNull
    public final TextView tvDes;

    @NonNull
    public final TextView tvName;

    @NonNull
    public final TextView tvShare;

    @NonNull
    public final TextView tvState;

    @NonNull
    public final TextView tvTime;

    @NonNull
    public final PlayerView videoPlay;

    private ActivityAiSportReportBinding(@NonNull ConstraintLayout rootView, @NonNull FrameLayout dataShowContainer, @NonNull FrameLayout guideView, @NonNull ImageView ivHeader, @NonNull ImageView ivVideoLose, @NonNull Space space, @NonNull TitleBar toolBar, @NonNull TextView tvDes, @NonNull TextView tvName, @NonNull TextView tvShare, @NonNull TextView tvState, @NonNull TextView tvTime, @NonNull PlayerView videoPlay) {
        this.rootView = rootView;
        this.dataShowContainer = dataShowContainer;
        this.guideView = guideView;
        this.ivHeader = ivHeader;
        this.ivVideoLose = ivVideoLose;
        this.space = space;
        this.toolBar = toolBar;
        this.tvDes = tvDes;
        this.tvName = tvName;
        this.tvShare = tvShare;
        this.tvState = tvState;
        this.tvTime = tvTime;
        this.videoPlay = videoPlay;
    }

    @NonNull
    public static ActivityAiSportReportBinding bind(@NonNull View rootView) {
        int i = R.id.dataShowContainer;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
        if (frameLayout != null) {
            i = R.id.guideView;
            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
            if (frameLayout2 != null) {
                i = R.id.ivHeader;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.ivVideoLose;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView2 != null) {
                        i = R.id.space;
                        Space space = (Space) ViewBindings.findChildViewById(rootView, i);
                        if (space != null) {
                            i = R.id.tool_bar;
                            TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                            if (titleBar != null) {
                                i = R.id.tvDes;
                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView != null) {
                                    i = R.id.tvName;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView2 != null) {
                                        i = R.id.tv_share;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView3 != null) {
                                            i = R.id.tvState;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView4 != null) {
                                                i = R.id.tvTime;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView5 != null) {
                                                    i = R.id.videoPlay;
                                                    PlayerView playerView = (PlayerView) ViewBindings.findChildViewById(rootView, i);
                                                    if (playerView != null) {
                                                        return new ActivityAiSportReportBinding((ConstraintLayout) rootView, frameLayout, frameLayout2, imageView, imageView2, space, titleBar, textView, textView2, textView3, textView4, textView5, playerView);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityAiSportReportBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityAiSportReportBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_ai_sport_report, parent, false);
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
