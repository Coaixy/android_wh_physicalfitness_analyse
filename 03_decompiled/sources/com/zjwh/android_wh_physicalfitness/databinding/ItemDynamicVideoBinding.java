package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.exoplayer2.ui.PlayerView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ItemDynamicVideoBinding implements ViewBinding {

    @NonNull
    public final RoundedImageView dynamicImageView;

    @NonNull
    public final LinearLayout dynamicStatus;

    @NonNull
    public final ImageView dynamicVideoBg;

    @NonNull
    public final FrameLayout imageLayout;

    @NonNull
    public final ImageView imageView3;

    @NonNull
    public final ImageView ivAvatar;

    @NonNull
    public final ImageView ivDynamicStatus;

    @NonNull
    public final ImageView ivLike;

    @NonNull
    public final LottieAnimationView ivLikeAnimation;

    @NonNull
    public final ImageView ivTalent;

    @NonNull
    public final ImageView ivVideo;

    @NonNull
    public final PlayerView playerView;

    @NonNull
    public final ProgressBar progress;

    @NonNull
    private final CardView rootView;

    @NonNull
    public final TextView tvContent;

    @NonNull
    public final TextView tvDynamicStatus;

    @NonNull
    public final TextView tvLikeNum;

    @NonNull
    public final TextView tvName;

    private ItemDynamicVideoBinding(@NonNull CardView rootView, @NonNull RoundedImageView dynamicImageView, @NonNull LinearLayout dynamicStatus, @NonNull ImageView dynamicVideoBg, @NonNull FrameLayout imageLayout, @NonNull ImageView imageView3, @NonNull ImageView ivAvatar, @NonNull ImageView ivDynamicStatus, @NonNull ImageView ivLike, @NonNull LottieAnimationView ivLikeAnimation, @NonNull ImageView ivTalent, @NonNull ImageView ivVideo, @NonNull PlayerView playerView, @NonNull ProgressBar progress, @NonNull TextView tvContent, @NonNull TextView tvDynamicStatus, @NonNull TextView tvLikeNum, @NonNull TextView tvName) {
        this.rootView = rootView;
        this.dynamicImageView = dynamicImageView;
        this.dynamicStatus = dynamicStatus;
        this.dynamicVideoBg = dynamicVideoBg;
        this.imageLayout = imageLayout;
        this.imageView3 = imageView3;
        this.ivAvatar = ivAvatar;
        this.ivDynamicStatus = ivDynamicStatus;
        this.ivLike = ivLike;
        this.ivLikeAnimation = ivLikeAnimation;
        this.ivTalent = ivTalent;
        this.ivVideo = ivVideo;
        this.playerView = playerView;
        this.progress = progress;
        this.tvContent = tvContent;
        this.tvDynamicStatus = tvDynamicStatus;
        this.tvLikeNum = tvLikeNum;
        this.tvName = tvName;
    }

    @NonNull
    public static ItemDynamicVideoBinding bind(@NonNull View rootView) {
        int i = R.id.dynamicImageView;
        RoundedImageView roundedImageView = (RoundedImageView) ViewBindings.findChildViewById(rootView, i);
        if (roundedImageView != null) {
            i = R.id.dynamicStatus;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
            if (linearLayout != null) {
                i = R.id.dynamic_video_bg;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.imageLayout;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                    if (frameLayout != null) {
                        i = R.id.imageView3;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                        if (imageView2 != null) {
                            i = R.id.ivAvatar;
                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                            if (imageView3 != null) {
                                i = R.id.iv_dynamicStatus;
                                ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                if (imageView4 != null) {
                                    i = R.id.ivLike;
                                    ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                    if (imageView5 != null) {
                                        i = R.id.ivLikeAnimation;
                                        LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(rootView, i);
                                        if (lottieAnimationView != null) {
                                            i = R.id.ivTalent;
                                            ImageView imageView6 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                            if (imageView6 != null) {
                                                i = R.id.ivVideo;
                                                ImageView imageView7 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                if (imageView7 != null) {
                                                    i = R.id.playerView;
                                                    PlayerView playerView = (PlayerView) ViewBindings.findChildViewById(rootView, i);
                                                    if (playerView != null) {
                                                        i = R.id.progress;
                                                        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, i);
                                                        if (progressBar != null) {
                                                            i = R.id.tvContent;
                                                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView != null) {
                                                                i = R.id.tv_dynamicStatus;
                                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                if (textView2 != null) {
                                                                    i = R.id.tvLikeNum;
                                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (textView3 != null) {
                                                                        i = R.id.tvName;
                                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                        if (textView4 != null) {
                                                                            return new ItemDynamicVideoBinding((CardView) rootView, roundedImageView, linearLayout, imageView, frameLayout, imageView2, imageView3, imageView4, imageView5, lottieAnimationView, imageView6, imageView7, playerView, progressBar, textView, textView2, textView3, textView4);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemDynamicVideoBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemDynamicVideoBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_dynamic_video, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public CardView getRoot() {
        return this.rootView;
    }
}
