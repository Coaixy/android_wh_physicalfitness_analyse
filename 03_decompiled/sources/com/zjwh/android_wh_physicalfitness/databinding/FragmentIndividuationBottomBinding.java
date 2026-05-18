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
public final class FragmentIndividuationBottomBinding implements ViewBinding {

    @NonNull
    public final LinearLayout individuationBottomAdd;

    @NonNull
    public final TextView individuationBottomAddTv;

    @NonNull
    public final RecyclerView individuationBottomRecyclerview;

    @NonNull
    private final ConstraintLayout rootView;

    private FragmentIndividuationBottomBinding(@NonNull ConstraintLayout rootView, @NonNull LinearLayout individuationBottomAdd, @NonNull TextView individuationBottomAddTv, @NonNull RecyclerView individuationBottomRecyclerview) {
        this.rootView = rootView;
        this.individuationBottomAdd = individuationBottomAdd;
        this.individuationBottomAddTv = individuationBottomAddTv;
        this.individuationBottomRecyclerview = individuationBottomRecyclerview;
    }

    @NonNull
    public static FragmentIndividuationBottomBinding bind(@NonNull View rootView) {
        int i = R.id.individuation_bottom_add;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.individuation_bottom_add_tv;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.individuation_bottom_recyclerview;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                if (recyclerView != null) {
                    return new FragmentIndividuationBottomBinding((ConstraintLayout) rootView, linearLayout, textView, recyclerView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static FragmentIndividuationBottomBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static FragmentIndividuationBottomBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_individuation_bottom, parent, false);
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
