package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.SettingBar;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityCardBinding implements ViewBinding {

    @NonNull
    public final SettingBar cardName;

    @NonNull
    public final SettingBar cardUserName;

    @NonNull
    public final RelativeLayout headLayout;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TitleBar titleCard;

    @NonNull
    public final TextView unBind;

    @NonNull
    public final TextView unBindTip;

    private ActivityCardBinding(@NonNull ConstraintLayout rootView, @NonNull SettingBar cardName, @NonNull SettingBar cardUserName, @NonNull RelativeLayout headLayout, @NonNull TitleBar titleCard, @NonNull TextView unBind, @NonNull TextView unBindTip) {
        this.rootView = rootView;
        this.cardName = cardName;
        this.cardUserName = cardUserName;
        this.headLayout = headLayout;
        this.titleCard = titleCard;
        this.unBind = unBind;
        this.unBindTip = unBindTip;
    }

    @NonNull
    public static ActivityCardBinding bind(@NonNull View rootView) {
        int i = R.id.card_name;
        SettingBar settingBar = (SettingBar) ViewBindings.findChildViewById(rootView, i);
        if (settingBar != null) {
            i = R.id.card_user_name;
            SettingBar settingBar2 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
            if (settingBar2 != null) {
                i = R.id.head_layout;
                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
                if (relativeLayout != null) {
                    i = R.id.title_card;
                    TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                    if (titleBar != null) {
                        i = R.id.un_bind;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView != null) {
                            i = R.id.un_bind_tip;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                return new ActivityCardBinding((ConstraintLayout) rootView, settingBar, settingBar2, relativeLayout, titleBar, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityCardBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityCardBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_card, parent, false);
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
