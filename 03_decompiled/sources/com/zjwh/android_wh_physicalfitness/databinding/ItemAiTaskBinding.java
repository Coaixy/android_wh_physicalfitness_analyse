package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ItemAiTaskBinding implements ViewBinding {

    @NonNull
    public final TextView aiTask;

    @NonNull
    public final View icon;

    @NonNull
    public final View progress;

    @NonNull
    public final CardView progressParent;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView time;

    @NonNull
    public final ConstraintLayout topParent;

    @NonNull
    public final TextView tvDay;

    @NonNull
    public final TextView tvStatus;

    private ItemAiTaskBinding(@NonNull ConstraintLayout rootView, @NonNull TextView aiTask, @NonNull View icon, @NonNull View progress, @NonNull CardView progressParent, @NonNull TextView time, @NonNull ConstraintLayout topParent, @NonNull TextView tvDay, @NonNull TextView tvStatus) {
        this.rootView = rootView;
        this.aiTask = aiTask;
        this.icon = icon;
        this.progress = progress;
        this.progressParent = progressParent;
        this.time = time;
        this.topParent = topParent;
        this.tvDay = tvDay;
        this.tvStatus = tvStatus;
    }

    @NonNull
    public static ItemAiTaskBinding bind(@NonNull View rootView) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.aiTask;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.icon))) != null && (findChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.progress))) != null) {
            i = R.id.progressParent;
            CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, i);
            if (cardView != null) {
                i = R.id.time;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.topParent;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                    if (constraintLayout != null) {
                        i = R.id.tvDay;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            i = R.id.tvStatus;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView4 != null) {
                                return new ItemAiTaskBinding((ConstraintLayout) rootView, textView, findChildViewById, findChildViewById2, cardView, textView2, constraintLayout, textView3, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemAiTaskBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemAiTaskBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_ai_task, parent, false);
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
