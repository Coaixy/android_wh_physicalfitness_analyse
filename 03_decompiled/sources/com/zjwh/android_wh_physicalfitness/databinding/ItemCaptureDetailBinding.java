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
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ItemCaptureDetailBinding implements ViewBinding {

    @NonNull
    public final AppCompatImageView ivItemSunshine;

    @NonNull
    public final View lineBottomItemSunshine;

    @NonNull
    public final View lineTopItemSunshine;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final AppCompatTextView tvNameItemSunshine;

    @NonNull
    public final AppCompatTextView tvReasonItemSunshine;

    @NonNull
    public final AppCompatTextView tvTimeItemSunshine;

    private ItemCaptureDetailBinding(@NonNull ConstraintLayout rootView, @NonNull AppCompatImageView ivItemSunshine, @NonNull View lineBottomItemSunshine, @NonNull View lineTopItemSunshine, @NonNull AppCompatTextView tvNameItemSunshine, @NonNull AppCompatTextView tvReasonItemSunshine, @NonNull AppCompatTextView tvTimeItemSunshine) {
        this.rootView = rootView;
        this.ivItemSunshine = ivItemSunshine;
        this.lineBottomItemSunshine = lineBottomItemSunshine;
        this.lineTopItemSunshine = lineTopItemSunshine;
        this.tvNameItemSunshine = tvNameItemSunshine;
        this.tvReasonItemSunshine = tvReasonItemSunshine;
        this.tvTimeItemSunshine = tvTimeItemSunshine;
    }

    @NonNull
    public static ItemCaptureDetailBinding bind(@NonNull View rootView) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.iv_item_sunshine;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
        if (appCompatImageView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.line_bottom_item_sunshine))) != null && (findChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.line_top_item_sunshine))) != null) {
            i = R.id.tv_name_item_sunshine;
            AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
            if (appCompatTextView != null) {
                i = R.id.tv_reason_item_sunshine;
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                if (appCompatTextView2 != null) {
                    i = R.id.tv_time_item_sunshine;
                    AppCompatTextView appCompatTextView3 = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                    if (appCompatTextView3 != null) {
                        return new ItemCaptureDetailBinding((ConstraintLayout) rootView, appCompatImageView, findChildViewById, findChildViewById2, appCompatTextView, appCompatTextView2, appCompatTextView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemCaptureDetailBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemCaptureDetailBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_capture_detail, parent, false);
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
