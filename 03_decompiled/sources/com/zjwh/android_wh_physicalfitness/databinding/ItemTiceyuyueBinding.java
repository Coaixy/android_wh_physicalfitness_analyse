package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ItemTiceyuyueBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout clContainer;

    @NonNull
    public final View gl;

    @NonNull
    public final AppCompatImageView ivArrow;

    @NonNull
    public final AppCompatImageView ivBottom;

    @NonNull
    public final AppCompatImageView ivTop;

    @NonNull
    private final CardView rootView;

    @NonNull
    public final AppCompatTextView tvBottom;

    @NonNull
    public final AppCompatTextView tvTop;

    private ItemTiceyuyueBinding(@NonNull CardView rootView, @NonNull ConstraintLayout clContainer, @NonNull View gl, @NonNull AppCompatImageView ivArrow, @NonNull AppCompatImageView ivBottom, @NonNull AppCompatImageView ivTop, @NonNull AppCompatTextView tvBottom, @NonNull AppCompatTextView tvTop) {
        this.rootView = rootView;
        this.clContainer = clContainer;
        this.gl = gl;
        this.ivArrow = ivArrow;
        this.ivBottom = ivBottom;
        this.ivTop = ivTop;
        this.tvBottom = tvBottom;
        this.tvTop = tvTop;
    }

    @NonNull
    public static ItemTiceyuyueBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.clContainer;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
        if (constraintLayout != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.gl))) != null) {
            i = R.id.ivArrow;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
            if (appCompatImageView != null) {
                i = R.id.ivBottom;
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                if (appCompatImageView2 != null) {
                    i = R.id.ivTop;
                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                    if (appCompatImageView3 != null) {
                        i = R.id.tvBottom;
                        AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                        if (appCompatTextView != null) {
                            i = R.id.tvTop;
                            AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                            if (appCompatTextView2 != null) {
                                return new ItemTiceyuyueBinding((CardView) rootView, constraintLayout, findChildViewById, appCompatImageView, appCompatImageView2, appCompatImageView3, appCompatTextView, appCompatTextView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemTiceyuyueBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemTiceyuyueBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_ticeyuyue, parent, false);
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
