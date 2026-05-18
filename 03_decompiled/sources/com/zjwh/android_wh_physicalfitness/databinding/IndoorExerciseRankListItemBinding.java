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
import com.zjwh.android_wh_physicalfitness.view.IconView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class IndoorExerciseRankListItemBinding implements ViewBinding {

    @NonNull
    public final IconView iconView;

    @NonNull
    public final ImageView ivNumber;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView tvNumber;

    @NonNull
    public final TextView tvSubTitle;

    @NonNull
    public final TextView tvTagView;

    @NonNull
    public final TextView tvTitle;

    private IndoorExerciseRankListItemBinding(@NonNull LinearLayout rootView, @NonNull IconView iconView, @NonNull ImageView ivNumber, @NonNull TextView tvNumber, @NonNull TextView tvSubTitle, @NonNull TextView tvTagView, @NonNull TextView tvTitle) {
        this.rootView = rootView;
        this.iconView = iconView;
        this.ivNumber = ivNumber;
        this.tvNumber = tvNumber;
        this.tvSubTitle = tvSubTitle;
        this.tvTagView = tvTagView;
        this.tvTitle = tvTitle;
    }

    @NonNull
    public static IndoorExerciseRankListItemBinding bind(@NonNull View rootView) {
        int i = R.id.iconView;
        IconView iconView = (IconView) ViewBindings.findChildViewById(rootView, i);
        if (iconView != null) {
            i = R.id.ivNumber;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.tvNumber;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.tvSubTitle;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.tvTagView;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            i = R.id.tvTitle;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView4 != null) {
                                return new IndoorExerciseRankListItemBinding((LinearLayout) rootView, iconView, imageView, textView, textView2, textView3, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static IndoorExerciseRankListItemBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static IndoorExerciseRankListItemBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.indoor_exercise_rank_list_item, parent, false);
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
