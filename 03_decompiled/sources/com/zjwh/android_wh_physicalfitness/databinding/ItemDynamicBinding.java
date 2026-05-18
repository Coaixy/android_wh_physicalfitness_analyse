package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ItemDynamicBinding implements ViewBinding {

    @NonNull
    public final ImageView dynamicImageBg;

    @NonNull
    public final RoundedImageView dynamicImageView;

    @NonNull
    public final LinearLayout dynamicStatus;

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
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tvContent;

    @NonNull
    public final TextView tvDynamicStatus;

    @NonNull
    public final TextView tvLikeNum;

    @NonNull
    public final TextView tvName;

    private ItemDynamicBinding(@NonNull ConstraintLayout rootView, @NonNull ImageView dynamicImageBg, @NonNull RoundedImageView dynamicImageView, @NonNull LinearLayout dynamicStatus, @NonNull ImageView imageView3, @NonNull ImageView ivAvatar, @NonNull ImageView ivDynamicStatus, @NonNull ImageView ivLike, @NonNull LottieAnimationView ivLikeAnimation, @NonNull ImageView ivTalent, @NonNull TextView tvContent, @NonNull TextView tvDynamicStatus, @NonNull TextView tvLikeNum, @NonNull TextView tvName) {
        this.rootView = rootView;
        this.dynamicImageBg = dynamicImageBg;
        this.dynamicImageView = dynamicImageView;
        this.dynamicStatus = dynamicStatus;
        this.imageView3 = imageView3;
        this.ivAvatar = ivAvatar;
        this.ivDynamicStatus = ivDynamicStatus;
        this.ivLike = ivLike;
        this.ivLikeAnimation = ivLikeAnimation;
        this.ivTalent = ivTalent;
        this.tvContent = tvContent;
        this.tvDynamicStatus = tvDynamicStatus;
        this.tvLikeNum = tvLikeNum;
        this.tvName = tvName;
    }

    @NonNull
    public static ItemDynamicBinding bind(@NonNull View rootView) {
        int i = R.id.dynamic_image_bg;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.dynamicImageView;
            RoundedImageView roundedImageView = (RoundedImageView) ViewBindings.findChildViewById(rootView, i);
            if (roundedImageView != null) {
                i = R.id.dynamicStatus;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout != null) {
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
                                                            return new ItemDynamicBinding((ConstraintLayout) rootView, imageView, roundedImageView, linearLayout, imageView2, imageView3, imageView4, imageView5, lottieAnimationView, imageView6, textView, textView2, textView3, textView4);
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
    public static ItemDynamicBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemDynamicBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_dynamic, parent, false);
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
