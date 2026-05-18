package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.SettingBar;
import com.zjwh.android_wh_physicalfitness.view.SmartTextView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class DialogPaySelectBinding implements ViewBinding {

    @NonNull
    public final TextView goPay;

    @NonNull
    public final AppCompatImageView ivPayClose;

    @NonNull
    private final ShapeLinearLayout rootView;

    @NonNull
    public final SettingBar tvAliPay;

    @NonNull
    public final SmartTextView tvPayMoney;

    @NonNull
    public final SmartTextView tvPaySubTitle;

    @NonNull
    public final SmartTextView tvPayTitle;

    @NonNull
    public final SettingBar tvWxPay;

    private DialogPaySelectBinding(@NonNull ShapeLinearLayout rootView, @NonNull TextView goPay, @NonNull AppCompatImageView ivPayClose, @NonNull SettingBar tvAliPay, @NonNull SmartTextView tvPayMoney, @NonNull SmartTextView tvPaySubTitle, @NonNull SmartTextView tvPayTitle, @NonNull SettingBar tvWxPay) {
        this.rootView = rootView;
        this.goPay = goPay;
        this.ivPayClose = ivPayClose;
        this.tvAliPay = tvAliPay;
        this.tvPayMoney = tvPayMoney;
        this.tvPaySubTitle = tvPaySubTitle;
        this.tvPayTitle = tvPayTitle;
        this.tvWxPay = tvWxPay;
    }

    @NonNull
    public static DialogPaySelectBinding bind(@NonNull View rootView) {
        int i = R.id.go_pay;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.iv_pay_close;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
            if (appCompatImageView != null) {
                i = R.id.tv_ali_pay;
                SettingBar settingBar = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                if (settingBar != null) {
                    i = R.id.tv_pay_money;
                    SmartTextView smartTextView = (SmartTextView) ViewBindings.findChildViewById(rootView, i);
                    if (smartTextView != null) {
                        i = R.id.tv_pay_sub_title;
                        SmartTextView smartTextView2 = (SmartTextView) ViewBindings.findChildViewById(rootView, i);
                        if (smartTextView2 != null) {
                            i = R.id.tv_pay_title;
                            SmartTextView smartTextView3 = (SmartTextView) ViewBindings.findChildViewById(rootView, i);
                            if (smartTextView3 != null) {
                                i = R.id.tv_wx_pay;
                                SettingBar settingBar2 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                                if (settingBar2 != null) {
                                    return new DialogPaySelectBinding((ShapeLinearLayout) rootView, textView, appCompatImageView, settingBar, smartTextView, smartTextView2, smartTextView3, settingBar2);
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
    public static DialogPaySelectBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static DialogPaySelectBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_pay_select, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ShapeLinearLayout getRoot() {
        return this.rootView;
    }
}
