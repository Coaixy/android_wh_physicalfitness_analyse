package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ItemGiftCouponBinding implements ViewBinding {

    @NonNull
    public final ImageView itemVipCheck;

    @NonNull
    public final ImageView itemVipIcon;

    @NonNull
    public final TextView itemVipTipTv;

    @NonNull
    public final TextView itemVipUserDateTv;

    @NonNull
    private final ConstraintLayout rootView;

    private ItemGiftCouponBinding(@NonNull ConstraintLayout rootView, @NonNull ImageView itemVipCheck, @NonNull ImageView itemVipIcon, @NonNull TextView itemVipTipTv, @NonNull TextView itemVipUserDateTv) {
        this.rootView = rootView;
        this.itemVipCheck = itemVipCheck;
        this.itemVipIcon = itemVipIcon;
        this.itemVipTipTv = itemVipTipTv;
        this.itemVipUserDateTv = itemVipUserDateTv;
    }

    @NonNull
    public static ItemGiftCouponBinding bind(@NonNull View rootView) {
        int i = R.id.item_vip_check;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.item_vip_icon;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView2 != null) {
                i = R.id.item_vip_tip_tv;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.item_vip_user_date_tv;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        return new ItemGiftCouponBinding((ConstraintLayout) rootView, imageView, imageView2, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemGiftCouponBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemGiftCouponBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_gift_coupon, parent, false);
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
