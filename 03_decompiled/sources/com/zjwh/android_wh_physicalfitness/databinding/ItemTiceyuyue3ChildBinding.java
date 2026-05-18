package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ItemTiceyuyue3ChildBinding implements ViewBinding {

    @NonNull
    public final AppCompatImageView iv;

    @NonNull
    public final AppCompatImageView ivEndIcon;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tvCancel;

    @NonNull
    public final TextView tvEndTitle;

    @NonNull
    public final TextView tvGender;

    @NonNull
    public final TextView tvGrade;

    @NonNull
    public final TextView tvName;

    @NonNull
    public final TextView tvTime;

    @NonNull
    public final View v;

    private ItemTiceyuyue3ChildBinding(@NonNull ConstraintLayout rootView, @NonNull AppCompatImageView iv, @NonNull AppCompatImageView ivEndIcon, @NonNull TextView tvCancel, @NonNull TextView tvEndTitle, @NonNull TextView tvGender, @NonNull TextView tvGrade, @NonNull TextView tvName, @NonNull TextView tvTime, @NonNull View v) {
        this.rootView = rootView;
        this.iv = iv;
        this.ivEndIcon = ivEndIcon;
        this.tvCancel = tvCancel;
        this.tvEndTitle = tvEndTitle;
        this.tvGender = tvGender;
        this.tvGrade = tvGrade;
        this.tvName = tvName;
        this.tvTime = tvTime;
        this.v = v;
    }

    @NonNull
    public static ItemTiceyuyue3ChildBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.iv;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
        if (appCompatImageView != null) {
            i = R.id.ivEndIcon;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
            if (appCompatImageView2 != null) {
                i = R.id.tvCancel;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.tvEndTitle;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.tvGender;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            i = R.id.tvGrade;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView4 != null) {
                                i = R.id.tvName;
                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView5 != null) {
                                    i = R.id.tvTime;
                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView6 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.v))) != null) {
                                        return new ItemTiceyuyue3ChildBinding((ConstraintLayout) rootView, appCompatImageView, appCompatImageView2, textView, textView2, textView3, textView4, textView5, textView6, findChildViewById);
                                    }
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
    public static ItemTiceyuyue3ChildBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemTiceyuyue3ChildBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_ticeyuyue3_child, parent, false);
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
