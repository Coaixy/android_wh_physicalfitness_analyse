package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class RunHistoryPrizeListItemBinding implements ViewBinding {

    @NonNull
    public final ImageView ivPrizeIcon;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final View strokeLine;

    @NonNull
    public final TextView tvDate;

    @NonNull
    public final TextView tvPrizeName;

    private RunHistoryPrizeListItemBinding(@NonNull ConstraintLayout rootView, @NonNull ImageView ivPrizeIcon, @NonNull View strokeLine, @NonNull TextView tvDate, @NonNull TextView tvPrizeName) {
        this.rootView = rootView;
        this.ivPrizeIcon = ivPrizeIcon;
        this.strokeLine = strokeLine;
        this.tvDate = tvDate;
        this.tvPrizeName = tvPrizeName;
    }

    @NonNull
    public static RunHistoryPrizeListItemBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.ivPrizeIcon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.strokeLine))) != null) {
            i = R.id.tvDate;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.tvPrizeName;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    return new RunHistoryPrizeListItemBinding((ConstraintLayout) rootView, imageView, findChildViewById, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static RunHistoryPrizeListItemBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static RunHistoryPrizeListItemBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.run_history_prize_list_item, parent, false);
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
