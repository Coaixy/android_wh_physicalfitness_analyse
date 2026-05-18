package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityRankingListBinding implements ViewBinding {

    @NonNull
    public final ImageButton leftImage;

    @NonNull
    public final TextView leftText;

    @NonNull
    public final TabLayout rankingTabLayout;

    @NonNull
    public final RelativeLayout rankingTitle;

    @NonNull
    public final ViewPager rankingVpContent;

    @NonNull
    public final TextView rightText;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final ImageView tvTitle;

    private ActivityRankingListBinding(@NonNull ConstraintLayout rootView, @NonNull ImageButton leftImage, @NonNull TextView leftText, @NonNull TabLayout rankingTabLayout, @NonNull RelativeLayout rankingTitle, @NonNull ViewPager rankingVpContent, @NonNull TextView rightText, @NonNull ImageView tvTitle) {
        this.rootView = rootView;
        this.leftImage = leftImage;
        this.leftText = leftText;
        this.rankingTabLayout = rankingTabLayout;
        this.rankingTitle = rankingTitle;
        this.rankingVpContent = rankingVpContent;
        this.rightText = rightText;
        this.tvTitle = tvTitle;
    }

    @NonNull
    public static ActivityRankingListBinding bind(@NonNull View rootView) {
        int i = R.id.left_image;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, i);
        if (imageButton != null) {
            i = R.id.left_text;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.ranking_tab_layout;
                TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(rootView, i);
                if (tabLayout != null) {
                    i = R.id.ranking_title;
                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
                    if (relativeLayout != null) {
                        i = R.id.ranking_vp_content;
                        ViewPager viewPager = (ViewPager) ViewBindings.findChildViewById(rootView, i);
                        if (viewPager != null) {
                            i = R.id.right_text;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                i = R.id.tvTitle;
                                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                if (imageView != null) {
                                    return new ActivityRankingListBinding((ConstraintLayout) rootView, imageButton, textView, tabLayout, relativeLayout, viewPager, textView2, imageView);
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
    public static ActivityRankingListBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityRankingListBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_ranking_list, parent, false);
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
