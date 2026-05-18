package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.AnimatedMarqueeTextView;
import com.zjwh.android_wh_physicalfitness.view.SmartTextView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ItemHomeNotificationBinding implements ViewBinding {

    @NonNull
    public final AppCompatImageView itemArrow;

    @NonNull
    public final AnimatedMarqueeTextView itemContent;

    @NonNull
    public final SmartTextView itemTitle;

    @NonNull
    private final CardView rootView;

    private ItemHomeNotificationBinding(@NonNull CardView rootView, @NonNull AppCompatImageView itemArrow, @NonNull AnimatedMarqueeTextView itemContent, @NonNull SmartTextView itemTitle) {
        this.rootView = rootView;
        this.itemArrow = itemArrow;
        this.itemContent = itemContent;
        this.itemTitle = itemTitle;
    }

    @NonNull
    public static ItemHomeNotificationBinding bind(@NonNull View rootView) {
        int i = R.id.item_arrow;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
        if (appCompatImageView != null) {
            i = R.id.item_content;
            AnimatedMarqueeTextView animatedMarqueeTextView = (AnimatedMarqueeTextView) ViewBindings.findChildViewById(rootView, i);
            if (animatedMarqueeTextView != null) {
                i = R.id.item_title;
                SmartTextView smartTextView = (SmartTextView) ViewBindings.findChildViewById(rootView, i);
                if (smartTextView != null) {
                    return new ItemHomeNotificationBinding((CardView) rootView, appCompatImageView, animatedMarqueeTextView, smartTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemHomeNotificationBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemHomeNotificationBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_home_notification, parent, false);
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
