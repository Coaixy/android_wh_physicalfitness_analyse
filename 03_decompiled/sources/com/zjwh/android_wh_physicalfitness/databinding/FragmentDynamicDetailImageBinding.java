package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.MyViewPager;
import com.zjwh.android_wh_physicalfitness.view.banner.CircleIndicator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class FragmentDynamicDetailImageBinding implements ViewBinding {

    @NonNull
    public final TextView dynamicPublishTime;

    @NonNull
    public final TextView dynamicSummary;

    @NonNull
    public final CircleIndicator indicator;

    @NonNull
    public final LinearLayout keyboardLayout;

    @NonNull
    public final LinearLayout llMain;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TitleBar titleLayout;

    @NonNull
    public final MyViewPager viewpager;

    private FragmentDynamicDetailImageBinding(@NonNull LinearLayout rootView, @NonNull TextView dynamicPublishTime, @NonNull TextView dynamicSummary, @NonNull CircleIndicator indicator, @NonNull LinearLayout keyboardLayout, @NonNull LinearLayout llMain, @NonNull TitleBar titleLayout, @NonNull MyViewPager viewpager) {
        this.rootView = rootView;
        this.dynamicPublishTime = dynamicPublishTime;
        this.dynamicSummary = dynamicSummary;
        this.indicator = indicator;
        this.keyboardLayout = keyboardLayout;
        this.llMain = llMain;
        this.titleLayout = titleLayout;
        this.viewpager = viewpager;
    }

    @NonNull
    public static FragmentDynamicDetailImageBinding bind(@NonNull View rootView) {
        int i = R.id.dynamicPublishTime;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.dynamic_summary;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.indicator;
                CircleIndicator circleIndicator = (CircleIndicator) ViewBindings.findChildViewById(rootView, i);
                if (circleIndicator != null) {
                    LinearLayout linearLayout = (LinearLayout) rootView;
                    i = R.id.llMain;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                    if (linearLayout2 != null) {
                        i = R.id.title_layout;
                        TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                        if (titleBar != null) {
                            i = R.id.viewpager;
                            MyViewPager myViewPager = (MyViewPager) ViewBindings.findChildViewById(rootView, i);
                            if (myViewPager != null) {
                                return new FragmentDynamicDetailImageBinding(linearLayout, textView, textView2, circleIndicator, linearLayout, linearLayout2, titleBar, myViewPager);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static FragmentDynamicDetailImageBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static FragmentDynamicDetailImageBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_dynamic_detail_image, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
