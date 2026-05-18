package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class DialogGymRuleBinding implements ViewBinding {

    @NonNull
    public final ImageView ivClose;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final RecyclerView rvGymTimes;

    @NonNull
    public final RecyclerView rvScoreRules;

    @NonNull
    public final TextView tvTaskRequirement;

    @NonNull
    public final TextView tvTaskTime;

    private DialogGymRuleBinding(@NonNull LinearLayout rootView, @NonNull ImageView ivClose, @NonNull RecyclerView rvGymTimes, @NonNull RecyclerView rvScoreRules, @NonNull TextView tvTaskRequirement, @NonNull TextView tvTaskTime) {
        this.rootView = rootView;
        this.ivClose = ivClose;
        this.rvGymTimes = rvGymTimes;
        this.rvScoreRules = rvScoreRules;
        this.tvTaskRequirement = tvTaskRequirement;
        this.tvTaskTime = tvTaskTime;
    }

    @NonNull
    public static DialogGymRuleBinding bind(@NonNull View rootView) {
        int i = R.id.ivClose;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.rvGymTimes;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
            if (recyclerView != null) {
                i = R.id.rvScoreRules;
                RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                if (recyclerView2 != null) {
                    i = R.id.tvTaskRequirement;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.tvTaskTime;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView2 != null) {
                            return new DialogGymRuleBinding((LinearLayout) rootView, imageView, recyclerView, recyclerView2, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogGymRuleBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static DialogGymRuleBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_gym_rule, parent, false);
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
