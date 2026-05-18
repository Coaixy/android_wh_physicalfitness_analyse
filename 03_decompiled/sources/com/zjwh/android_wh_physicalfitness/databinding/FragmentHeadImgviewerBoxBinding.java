package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class FragmentHeadImgviewerBoxBinding implements ViewBinding {

    @NonNull
    public final RecyclerView boxRecycler;

    @NonNull
    public final LinearLayout headImageItemAdd;

    @NonNull
    public final TextView headImageItemAddText;

    @NonNull
    private final ConstraintLayout rootView;

    private FragmentHeadImgviewerBoxBinding(@NonNull ConstraintLayout rootView, @NonNull RecyclerView boxRecycler, @NonNull LinearLayout headImageItemAdd, @NonNull TextView headImageItemAddText) {
        this.rootView = rootView;
        this.boxRecycler = boxRecycler;
        this.headImageItemAdd = headImageItemAdd;
        this.headImageItemAddText = headImageItemAddText;
    }

    @NonNull
    public static FragmentHeadImgviewerBoxBinding bind(@NonNull View rootView) {
        int i = R.id.box_recycler;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
        if (recyclerView != null) {
            i = R.id.head_image_item_add;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
            if (linearLayout != null) {
                i = R.id.head_image_item_add_text;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    return new FragmentHeadImgviewerBoxBinding((ConstraintLayout) rootView, recyclerView, linearLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static FragmentHeadImgviewerBoxBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static FragmentHeadImgviewerBoxBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_head_imgviewer_box, parent, false);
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
