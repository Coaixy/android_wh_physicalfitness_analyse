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
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.SmartTextView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityGiftCouponBinding implements ViewBinding {

    @NonNull
    public final LinearLayout flexUserInfo;

    @NonNull
    public final RecyclerView giftCouponRecycler;

    @NonNull
    public final LinearLayout giftCouponScan;

    @NonNull
    public final TextView giftCouponScanText;

    @NonNull
    public final ConstraintLayout giftCouponUser;

    @NonNull
    public final ImageView giftCouponUserIcon;

    @NonNull
    public final AppCompatImageView ivSex;

    @NonNull
    public final TitleBar layoutTitle;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final RecyclerView rvUserInfoTag;

    @NonNull
    public final SmartTextView tvName;

    private ActivityGiftCouponBinding(@NonNull ConstraintLayout rootView, @NonNull LinearLayout flexUserInfo, @NonNull RecyclerView giftCouponRecycler, @NonNull LinearLayout giftCouponScan, @NonNull TextView giftCouponScanText, @NonNull ConstraintLayout giftCouponUser, @NonNull ImageView giftCouponUserIcon, @NonNull AppCompatImageView ivSex, @NonNull TitleBar layoutTitle, @NonNull RecyclerView rvUserInfoTag, @NonNull SmartTextView tvName) {
        this.rootView = rootView;
        this.flexUserInfo = flexUserInfo;
        this.giftCouponRecycler = giftCouponRecycler;
        this.giftCouponScan = giftCouponScan;
        this.giftCouponScanText = giftCouponScanText;
        this.giftCouponUser = giftCouponUser;
        this.giftCouponUserIcon = giftCouponUserIcon;
        this.ivSex = ivSex;
        this.layoutTitle = layoutTitle;
        this.rvUserInfoTag = rvUserInfoTag;
        this.tvName = tvName;
    }

    @NonNull
    public static ActivityGiftCouponBinding bind(@NonNull View rootView) {
        int i = R.id.flex_user_info;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.gift_coupon_recycler;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
            if (recyclerView != null) {
                i = R.id.gift_coupon_scan;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout2 != null) {
                    i = R.id.gift_coupon_scan_text;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.gift_coupon_user;
                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                        if (constraintLayout != null) {
                            i = R.id.gift_coupon_user_icon;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                            if (imageView != null) {
                                i = R.id.iv_sex;
                                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                                if (appCompatImageView != null) {
                                    i = R.id.layout_title;
                                    TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                                    if (titleBar != null) {
                                        i = R.id.rv_user_info_tag;
                                        RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                        if (recyclerView2 != null) {
                                            i = R.id.tvName;
                                            SmartTextView smartTextView = (SmartTextView) ViewBindings.findChildViewById(rootView, i);
                                            if (smartTextView != null) {
                                                return new ActivityGiftCouponBinding((ConstraintLayout) rootView, linearLayout, recyclerView, linearLayout2, textView, constraintLayout, imageView, appCompatImageView, titleBar, recyclerView2, smartTextView);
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
    public static ActivityGiftCouponBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityGiftCouponBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_gift_coupon, parent, false);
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
