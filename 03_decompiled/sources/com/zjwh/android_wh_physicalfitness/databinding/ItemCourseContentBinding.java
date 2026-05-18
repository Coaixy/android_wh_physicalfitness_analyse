package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ItemCourseContentBinding implements ViewBinding {

    @NonNull
    public final ImageView ivCourseBackground;

    @NonNull
    public final ImageView ivVipIcon;

    @NonNull
    public final LinearLayout llCourseType;

    @NonNull
    private final CardView rootView;

    @NonNull
    public final TextView tvCourseTitle;

    @NonNull
    public final TextView tvCourseType;

    @NonNull
    public final View viewGradientMask;

    private ItemCourseContentBinding(@NonNull CardView rootView, @NonNull ImageView ivCourseBackground, @NonNull ImageView ivVipIcon, @NonNull LinearLayout llCourseType, @NonNull TextView tvCourseTitle, @NonNull TextView tvCourseType, @NonNull View viewGradientMask) {
        this.rootView = rootView;
        this.ivCourseBackground = ivCourseBackground;
        this.ivVipIcon = ivVipIcon;
        this.llCourseType = llCourseType;
        this.tvCourseTitle = tvCourseTitle;
        this.tvCourseType = tvCourseType;
        this.viewGradientMask = viewGradientMask;
    }

    @NonNull
    public static ItemCourseContentBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.iv_course_background;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.iv_vip_icon;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView2 != null) {
                i = R.id.ll_course_type;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout != null) {
                    i = R.id.tv_course_title;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.tv_course_type;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView2 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.view_gradient_mask))) != null) {
                            return new ItemCourseContentBinding((CardView) rootView, imageView, imageView2, linearLayout, textView, textView2, findChildViewById);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemCourseContentBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemCourseContentBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_course_content, parent, false);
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
