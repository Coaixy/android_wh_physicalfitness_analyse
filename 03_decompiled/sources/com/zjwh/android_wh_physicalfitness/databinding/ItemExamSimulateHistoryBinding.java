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
public final class ItemExamSimulateHistoryBinding implements ViewBinding {

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tvDate;

    @NonNull
    public final TextView tvPoint;

    @NonNull
    public final TextView tvStatus;

    @NonNull
    public final View vLine;

    private ItemExamSimulateHistoryBinding(@NonNull ConstraintLayout rootView, @NonNull TextView tvDate, @NonNull TextView tvPoint, @NonNull TextView tvStatus, @NonNull View vLine) {
        this.rootView = rootView;
        this.tvDate = tvDate;
        this.tvPoint = tvPoint;
        this.tvStatus = tvStatus;
        this.vLine = vLine;
    }

    @NonNull
    public static ItemExamSimulateHistoryBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.tv_date;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.tv_point;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.tv_status;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView3 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.v_line))) != null) {
                    return new ItemExamSimulateHistoryBinding((ConstraintLayout) rootView, textView, textView2, textView3, findChildViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemExamSimulateHistoryBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemExamSimulateHistoryBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_exam_simulate_history, parent, false);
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
