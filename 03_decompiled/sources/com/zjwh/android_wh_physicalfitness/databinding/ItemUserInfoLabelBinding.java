package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.TextViewDrawable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ItemUserInfoLabelBinding implements ViewBinding {

    @NonNull
    public final TextViewDrawable itemTag;

    @NonNull
    private final LinearLayout rootView;

    private ItemUserInfoLabelBinding(@NonNull LinearLayout rootView, @NonNull TextViewDrawable itemTag) {
        this.rootView = rootView;
        this.itemTag = itemTag;
    }

    @NonNull
    public static ItemUserInfoLabelBinding bind(@NonNull View rootView) {
        int i = R.id.item_tag;
        TextViewDrawable textViewDrawable = (TextViewDrawable) ViewBindings.findChildViewById(rootView, i);
        if (textViewDrawable != null) {
            return new ItemUserInfoLabelBinding((LinearLayout) rootView, textViewDrawable);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemUserInfoLabelBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemUserInfoLabelBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_user_info_label, parent, false);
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
