package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class LayoutItemShareIconBinding implements ViewBinding {

    @NonNull
    public final ImageView ivShareIcon;

    @NonNull
    public final View ivShareTip;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView tvShareName;

    private LayoutItemShareIconBinding(@NonNull LinearLayout rootView, @NonNull ImageView ivShareIcon, @NonNull View ivShareTip, @NonNull TextView tvShareName) {
        this.rootView = rootView;
        this.ivShareIcon = ivShareIcon;
        this.ivShareTip = ivShareTip;
        this.tvShareName = tvShareName;
    }

    @NonNull
    public static LayoutItemShareIconBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.iv_share_icon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.iv_share_tip))) != null) {
            i = R.id.tv_share_name;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                return new LayoutItemShareIconBinding((LinearLayout) rootView, imageView, findChildViewById, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static LayoutItemShareIconBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static LayoutItemShareIconBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.layout_item_share_icon, parent, false);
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
