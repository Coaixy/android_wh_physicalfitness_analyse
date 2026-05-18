package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class DialogSetGoalOptionsPageBinding implements ViewBinding {

    @NonNull
    public final TextView chip1;

    @NonNull
    private final TextView rootView;

    private DialogSetGoalOptionsPageBinding(@NonNull TextView rootView, @NonNull TextView chip1) {
        this.rootView = rootView;
        this.chip1 = chip1;
    }

    @NonNull
    public static DialogSetGoalOptionsPageBinding bind(@NonNull View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) rootView;
        return new DialogSetGoalOptionsPageBinding(textView, textView);
    }

    @NonNull
    public static DialogSetGoalOptionsPageBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static DialogSetGoalOptionsPageBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_set_goal_options_page, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public TextView getRoot() {
        return this.rootView;
    }
}
