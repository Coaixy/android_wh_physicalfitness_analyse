package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivitySportCourseDetailBinding implements ViewBinding {

    @NonNull
    public final TitleBar courseTitle;

    @NonNull
    public final ImageView ivCourseBackground;

    @NonNull
    public final AppCompatImageView ivPlay;

    @NonNull
    public final ImageView ivVipIcon;

    @NonNull
    public final LinearLayout llCourseType;

    @NonNull
    private final NestedScrollView rootView;

    @NonNull
    public final TextView tvCourseContent;

    @NonNull
    public final TextView tvCourseTitle;

    @NonNull
    public final TextView tvCourseType;

    @NonNull
    public final TextView tvExerciseDurationSec;

    @NonNull
    public final TextView tvTargetBodyParts;

    @NonNull
    public final TextView tvTargetPeople;

    @NonNull
    public final View viewGradientMask;

    private ActivitySportCourseDetailBinding(@NonNull NestedScrollView rootView, @NonNull TitleBar courseTitle, @NonNull ImageView ivCourseBackground, @NonNull AppCompatImageView ivPlay, @NonNull ImageView ivVipIcon, @NonNull LinearLayout llCourseType, @NonNull TextView tvCourseContent, @NonNull TextView tvCourseTitle, @NonNull TextView tvCourseType, @NonNull TextView tvExerciseDurationSec, @NonNull TextView tvTargetBodyParts, @NonNull TextView tvTargetPeople, @NonNull View viewGradientMask) {
        this.rootView = rootView;
        this.courseTitle = courseTitle;
        this.ivCourseBackground = ivCourseBackground;
        this.ivPlay = ivPlay;
        this.ivVipIcon = ivVipIcon;
        this.llCourseType = llCourseType;
        this.tvCourseContent = tvCourseContent;
        this.tvCourseTitle = tvCourseTitle;
        this.tvCourseType = tvCourseType;
        this.tvExerciseDurationSec = tvExerciseDurationSec;
        this.tvTargetBodyParts = tvTargetBodyParts;
        this.tvTargetPeople = tvTargetPeople;
        this.viewGradientMask = viewGradientMask;
    }

    @NonNull
    public static ActivitySportCourseDetailBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.course_title;
        TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
        if (titleBar != null) {
            i = R.id.iv_course_background;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.iv_play;
                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                if (appCompatImageView != null) {
                    i = R.id.iv_vip_icon;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView2 != null) {
                        i = R.id.ll_course_type;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                        if (linearLayout != null) {
                            i = R.id.tv_course_content;
                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView != null) {
                                i = R.id.tv_course_title;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView2 != null) {
                                    i = R.id.tv_course_type;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView3 != null) {
                                        i = R.id.tv_exerciseDurationSec;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView4 != null) {
                                            i = R.id.tv_targetBodyParts;
                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView5 != null) {
                                                i = R.id.tv_targetPeople;
                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView6 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.view_gradient_mask))) != null) {
                                                    return new ActivitySportCourseDetailBinding((NestedScrollView) rootView, titleBar, imageView, appCompatImageView, imageView2, linearLayout, textView, textView2, textView3, textView4, textView5, textView6, findChildViewById);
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
    public static ActivitySportCourseDetailBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivitySportCourseDetailBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_sport_course_detail, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public NestedScrollView getRoot() {
        return this.rootView;
    }
}
