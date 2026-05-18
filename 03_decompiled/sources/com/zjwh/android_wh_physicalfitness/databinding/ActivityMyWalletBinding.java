package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.SettingBar;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityMyWalletBinding implements ViewBinding {

    @NonNull
    public final TitleBar layoutTitle;

    @NonNull
    public final RecyclerView recyclerView;

    @NonNull
    private final NestedScrollView rootView;

    @NonNull
    public final SettingBar tvCoupon;

    @NonNull
    public final SettingBar tvPrize;

    private ActivityMyWalletBinding(@NonNull NestedScrollView rootView, @NonNull TitleBar layoutTitle, @NonNull RecyclerView recyclerView, @NonNull SettingBar tvCoupon, @NonNull SettingBar tvPrize) {
        this.rootView = rootView;
        this.layoutTitle = layoutTitle;
        this.recyclerView = recyclerView;
        this.tvCoupon = tvCoupon;
        this.tvPrize = tvPrize;
    }

    @NonNull
    public static ActivityMyWalletBinding bind(@NonNull View rootView) {
        int i = R.id.layout_title;
        TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
        if (titleBar != null) {
            i = R.id.recyclerView;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
            if (recyclerView != null) {
                i = R.id.tv_coupon;
                SettingBar settingBar = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                if (settingBar != null) {
                    i = R.id.tv_prize;
                    SettingBar settingBar2 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                    if (settingBar2 != null) {
                        return new ActivityMyWalletBinding((NestedScrollView) rootView, titleBar, recyclerView, settingBar, settingBar2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityMyWalletBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityMyWalletBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_my_wallet, parent, false);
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
