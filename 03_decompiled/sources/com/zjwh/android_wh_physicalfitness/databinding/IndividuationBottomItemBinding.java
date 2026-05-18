package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class IndividuationBottomItemBinding implements ViewBinding {

    @NonNull
    public final RecyclerView individuationBottomItemRecyclerview;

    @NonNull
    public final ImageView itemBg;

    @NonNull
    public final TextView itemName;

    @NonNull
    public final ImageView itemSuperscript;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final View view5;

    private IndividuationBottomItemBinding(@NonNull ConstraintLayout rootView, @NonNull RecyclerView individuationBottomItemRecyclerview, @NonNull ImageView itemBg, @NonNull TextView itemName, @NonNull ImageView itemSuperscript, @NonNull View view5) {
        this.rootView = rootView;
        this.individuationBottomItemRecyclerview = individuationBottomItemRecyclerview;
        this.itemBg = itemBg;
        this.itemName = itemName;
        this.itemSuperscript = itemSuperscript;
        this.view5 = view5;
    }

    @NonNull
    public static IndividuationBottomItemBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.individuation_bottom_item_recyclerview;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
        if (recyclerView != null) {
            i = R.id.item_bg;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.item_name;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.item_superscript;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView2 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.view5))) != null) {
                        return new IndividuationBottomItemBinding((ConstraintLayout) rootView, recyclerView, imageView, textView, imageView2, findChildViewById);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static IndividuationBottomItemBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static IndividuationBottomItemBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.individuation_bottom_item, parent, false);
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
