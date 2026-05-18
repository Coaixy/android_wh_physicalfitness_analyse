package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ItemAiCompleteProgressBinding implements ViewBinding {

    @NonNull
    public final TextView completeStatus;

    @NonNull
    public final ImageView ivIcon;

    @NonNull
    public final TextView name;

    @NonNull
    public final View progress;

    @NonNull
    public final CardView progressParent;

    @NonNull
    public final LinearLayout rightContainer;

    @NonNull
    public final ConstraintLayout rootView;

    @NonNull
    private final ConstraintLayout rootView_;

    @NonNull
    public final TextView tvProgress;

    private ItemAiCompleteProgressBinding(@NonNull ConstraintLayout rootView_, @NonNull TextView completeStatus, @NonNull ImageView ivIcon, @NonNull TextView name, @NonNull View progress, @NonNull CardView progressParent, @NonNull LinearLayout rightContainer, @NonNull ConstraintLayout rootView, @NonNull TextView tvProgress) {
        this.rootView_ = rootView_;
        this.completeStatus = completeStatus;
        this.ivIcon = ivIcon;
        this.name = name;
        this.progress = progress;
        this.progressParent = progressParent;
        this.rightContainer = rightContainer;
        this.rootView = rootView;
        this.tvProgress = tvProgress;
    }

    @NonNull
    public static ItemAiCompleteProgressBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.completeStatus;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.ivIcon;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.name;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.progress))) != null) {
                    i = R.id.progressParent;
                    CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, i);
                    if (cardView != null) {
                        i = R.id.rightContainer;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                        if (linearLayout != null) {
                            ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
                            i = R.id.tvProgress;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView3 != null) {
                                return new ItemAiCompleteProgressBinding(constraintLayout, textView, imageView, textView2, findChildViewById, cardView, linearLayout, constraintLayout, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemAiCompleteProgressBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemAiCompleteProgressBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_ai_complete_progress, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView_;
    }
}
