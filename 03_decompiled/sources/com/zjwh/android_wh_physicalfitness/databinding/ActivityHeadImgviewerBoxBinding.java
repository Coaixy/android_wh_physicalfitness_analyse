package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager.widget.ViewPager;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.ImageBoxView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityHeadImgviewerBoxBinding implements ViewBinding {

    @NonNull
    public final FrameLayout flSegmentedContainer;

    @NonNull
    public final ImageBoxView imageBox;

    @NonNull
    public final LinearLayout llTabs;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView themeItemTypeHeadTv;

    @NonNull
    public final TextView themeItemTypeThemeTv;

    @NonNull
    public final ViewPager themeView;

    @NonNull
    public final TitleBar titleToolbar;

    @NonNull
    public final CardView tvChangeImg;

    @NonNull
    public final View vSlidingIndicator;

    private ActivityHeadImgviewerBoxBinding(@NonNull ConstraintLayout rootView, @NonNull FrameLayout flSegmentedContainer, @NonNull ImageBoxView imageBox, @NonNull LinearLayout llTabs, @NonNull TextView themeItemTypeHeadTv, @NonNull TextView themeItemTypeThemeTv, @NonNull ViewPager themeView, @NonNull TitleBar titleToolbar, @NonNull CardView tvChangeImg, @NonNull View vSlidingIndicator) {
        this.rootView = rootView;
        this.flSegmentedContainer = flSegmentedContainer;
        this.imageBox = imageBox;
        this.llTabs = llTabs;
        this.themeItemTypeHeadTv = themeItemTypeHeadTv;
        this.themeItemTypeThemeTv = themeItemTypeThemeTv;
        this.themeView = themeView;
        this.titleToolbar = titleToolbar;
        this.tvChangeImg = tvChangeImg;
        this.vSlidingIndicator = vSlidingIndicator;
    }

    @NonNull
    public static ActivityHeadImgviewerBoxBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.fl_segmented_container;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
        if (frameLayout != null) {
            i = R.id.image_box;
            ImageBoxView imageBoxView = (ImageBoxView) ViewBindings.findChildViewById(rootView, i);
            if (imageBoxView != null) {
                i = R.id.ll_tabs;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout != null) {
                    i = R.id.theme_item_type_head_tv;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.theme_item_type_theme_tv;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView2 != null) {
                            i = R.id.theme_view;
                            ViewPager viewPager = (ViewPager) ViewBindings.findChildViewById(rootView, i);
                            if (viewPager != null) {
                                i = R.id.title_toolbar;
                                TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                                if (titleBar != null) {
                                    i = R.id.tvChangeImg;
                                    CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, i);
                                    if (cardView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.v_sliding_indicator))) != null) {
                                        return new ActivityHeadImgviewerBoxBinding((ConstraintLayout) rootView, frameLayout, imageBoxView, linearLayout, textView, textView2, viewPager, titleBar, cardView, findChildViewById);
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
    public static ActivityHeadImgviewerBoxBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityHeadImgviewerBoxBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_head_imgviewer_box, parent, false);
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
