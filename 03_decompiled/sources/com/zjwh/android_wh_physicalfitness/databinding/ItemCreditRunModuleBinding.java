package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ItemCreditRunModuleBinding implements ViewBinding {

    @NonNull
    public final FrameLayout layoutRank;

    @NonNull
    public final FrameLayout layoutRunRule;

    @NonNull
    public final FrameLayout layoutTeacher;

    @NonNull
    public final FrameLayout layoutTutorial;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView tvTeacher;

    private ItemCreditRunModuleBinding(@NonNull LinearLayout rootView, @NonNull FrameLayout layoutRank, @NonNull FrameLayout layoutRunRule, @NonNull FrameLayout layoutTeacher, @NonNull FrameLayout layoutTutorial, @NonNull TextView tvTeacher) {
        this.rootView = rootView;
        this.layoutRank = layoutRank;
        this.layoutRunRule = layoutRunRule;
        this.layoutTeacher = layoutTeacher;
        this.layoutTutorial = layoutTutorial;
        this.tvTeacher = tvTeacher;
    }

    @NonNull
    public static ItemCreditRunModuleBinding bind(@NonNull View rootView) {
        int i = R.id.layoutRank;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
        if (frameLayout != null) {
            i = R.id.layoutRunRule;
            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
            if (frameLayout2 != null) {
                i = R.id.layoutTeacher;
                FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                if (frameLayout3 != null) {
                    i = R.id.layoutTutorial;
                    FrameLayout frameLayout4 = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                    if (frameLayout4 != null) {
                        i = R.id.tvTeacher;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView != null) {
                            return new ItemCreditRunModuleBinding((LinearLayout) rootView, frameLayout, frameLayout2, frameLayout3, frameLayout4, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemCreditRunModuleBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemCreditRunModuleBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_credit_run_module, parent, false);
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
