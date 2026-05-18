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
public final class ItemCouponBinding implements ViewBinding {

    @NonNull
    public final TextView itemQuantity;

    @NonNull
    public final TextView itemUsedQuantity;

    @NonNull
    public final ImageView itemVipIcon;

    @NonNull
    public final ImageView itemVipState;

    @NonNull
    public final TextView itemVipTipTv;

    @NonNull
    public final TextView itemVipUserDateTv;

    @NonNull
    private final ConstraintLayout rootView;

    private ItemCouponBinding(@NonNull ConstraintLayout rootView, @NonNull TextView itemQuantity, @NonNull TextView itemUsedQuantity, @NonNull ImageView itemVipIcon, @NonNull ImageView itemVipState, @NonNull TextView itemVipTipTv, @NonNull TextView itemVipUserDateTv) {
        this.rootView = rootView;
        this.itemQuantity = itemQuantity;
        this.itemUsedQuantity = itemUsedQuantity;
        this.itemVipIcon = itemVipIcon;
        this.itemVipState = itemVipState;
        this.itemVipTipTv = itemVipTipTv;
        this.itemVipUserDateTv = itemVipUserDateTv;
    }

    @NonNull
    public static ItemCouponBinding bind(@NonNull View rootView) {
        int i = R.id.item_quantity;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.item_usedQuantity;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.item_vip_icon;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.item_vip_state;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView2 != null) {
                        i = R.id.item_vip_tip_tv;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            i = R.id.item_vip_user_date_tv;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView4 != null) {
                                return new ItemCouponBinding((ConstraintLayout) rootView, textView, textView2, imageView, imageView2, textView3, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemCouponBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemCouponBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_coupon, parent, false);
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
