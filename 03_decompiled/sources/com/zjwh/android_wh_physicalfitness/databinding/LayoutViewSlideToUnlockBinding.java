package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class LayoutViewSlideToUnlockBinding implements ViewBinding {

    @NonNull
    public final ImageView ivSlide;

    @NonNull
    public final RelativeLayout rlRoot;

    @NonNull
    public final RelativeLayout rlSlide;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final TextView tvHint;

    private LayoutViewSlideToUnlockBinding(@NonNull RelativeLayout rootView, @NonNull ImageView ivSlide, @NonNull RelativeLayout rlRoot, @NonNull RelativeLayout rlSlide, @NonNull TextView tvHint) {
        this.rootView = rootView;
        this.ivSlide = ivSlide;
        this.rlRoot = rlRoot;
        this.rlSlide = rlSlide;
        this.tvHint = tvHint;
    }

    @NonNull
    public static LayoutViewSlideToUnlockBinding bind(@NonNull View rootView) {
        int i = R.id.iv_slide;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.rl_root;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
            if (relativeLayout != null) {
                i = R.id.rl_slide;
                RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
                if (relativeLayout2 != null) {
                    i = R.id.tv_hint;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView != null) {
                        return new LayoutViewSlideToUnlockBinding((RelativeLayout) rootView, imageView, relativeLayout, relativeLayout2, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static LayoutViewSlideToUnlockBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static LayoutViewSlideToUnlockBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.layout_view_slide_to_unlock, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
