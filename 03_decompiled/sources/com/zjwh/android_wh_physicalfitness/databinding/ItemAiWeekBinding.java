package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ItemAiWeekBinding implements ViewBinding {

    @NonNull
    public final View ring1;

    @NonNull
    public final View ring2;

    @NonNull
    public final View ring3;

    @NonNull
    public final View ring4;

    @NonNull
    public final View ring5;

    @NonNull
    public final View ring6;

    @NonNull
    public final View ring7;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tv1;

    @NonNull
    public final TextView tv2;

    @NonNull
    public final TextView tv3;

    @NonNull
    public final TextView tv4;

    @NonNull
    public final TextView tv5;

    @NonNull
    public final TextView tv6;

    @NonNull
    public final TextView tv7;

    private ItemAiWeekBinding(@NonNull ConstraintLayout rootView, @NonNull View ring1, @NonNull View ring2, @NonNull View ring3, @NonNull View ring4, @NonNull View ring5, @NonNull View ring6, @NonNull View ring7, @NonNull TextView tv1, @NonNull TextView tv2, @NonNull TextView tv3, @NonNull TextView tv4, @NonNull TextView tv5, @NonNull TextView tv6, @NonNull TextView tv7) {
        this.rootView = rootView;
        this.ring1 = ring1;
        this.ring2 = ring2;
        this.ring3 = ring3;
        this.ring4 = ring4;
        this.ring5 = ring5;
        this.ring6 = ring6;
        this.ring7 = ring7;
        this.tv1 = tv1;
        this.tv2 = tv2;
        this.tv3 = tv3;
        this.tv4 = tv4;
        this.tv5 = tv5;
        this.tv6 = tv6;
        this.tv7 = tv7;
    }

    @NonNull
    public static ItemAiWeekBinding bind(@NonNull View rootView) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        View findChildViewById4;
        View findChildViewById5;
        View findChildViewById6;
        int i = R.id.ring1;
        View findChildViewById7 = ViewBindings.findChildViewById(rootView, i);
        if (findChildViewById7 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.ring2))) != null && (findChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.ring3))) != null && (findChildViewById3 = ViewBindings.findChildViewById(rootView, (i = R.id.ring4))) != null && (findChildViewById4 = ViewBindings.findChildViewById(rootView, (i = R.id.ring5))) != null && (findChildViewById5 = ViewBindings.findChildViewById(rootView, (i = R.id.ring6))) != null && (findChildViewById6 = ViewBindings.findChildViewById(rootView, (i = R.id.ring7))) != null) {
            i = R.id.tv1;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.tv2;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.tv3;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        i = R.id.tv4;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView4 != null) {
                            i = R.id.tv5;
                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView5 != null) {
                                i = R.id.tv6;
                                TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView6 != null) {
                                    i = R.id.tv7;
                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView7 != null) {
                                        return new ItemAiWeekBinding((ConstraintLayout) rootView, findChildViewById7, findChildViewById, findChildViewById2, findChildViewById3, findChildViewById4, findChildViewById5, findChildViewById6, textView, textView2, textView3, textView4, textView5, textView6, textView7);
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
    public static ItemAiWeekBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemAiWeekBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_ai_week, parent, false);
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
