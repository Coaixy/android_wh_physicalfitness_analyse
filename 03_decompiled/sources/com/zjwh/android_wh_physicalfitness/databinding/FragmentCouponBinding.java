package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class FragmentCouponBinding implements ViewBinding {

    @NonNull
    public final RecyclerView couponRecycler;

    @NonNull
    public final LinearLayout couponScan;

    @NonNull
    public final TextView couponScanText;

    @NonNull
    public final SmartRefreshLayout couponSmart;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final ConstraintLayout tvCoupon;

    private FragmentCouponBinding(@NonNull ConstraintLayout rootView, @NonNull RecyclerView couponRecycler, @NonNull LinearLayout couponScan, @NonNull TextView couponScanText, @NonNull SmartRefreshLayout couponSmart, @NonNull ConstraintLayout tvCoupon) {
        this.rootView = rootView;
        this.couponRecycler = couponRecycler;
        this.couponScan = couponScan;
        this.couponScanText = couponScanText;
        this.couponSmart = couponSmart;
        this.tvCoupon = tvCoupon;
    }

    @NonNull
    public static FragmentCouponBinding bind(@NonNull View rootView) {
        int i = R.id.coupon_recycler;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
        if (recyclerView != null) {
            i = R.id.coupon_scan;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
            if (linearLayout != null) {
                i = R.id.coupon_scan_text;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.coupon_smart;
                    SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) ViewBindings.findChildViewById(rootView, i);
                    if (smartRefreshLayout != null) {
                        i = R.id.tv_coupon;
                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                        if (constraintLayout != null) {
                            return new FragmentCouponBinding((ConstraintLayout) rootView, recyclerView, linearLayout, textView, smartRefreshLayout, constraintLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static FragmentCouponBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static FragmentCouponBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_coupon, parent, false);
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
