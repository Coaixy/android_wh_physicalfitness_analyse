package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class RollCallRecordItemBinding implements ViewBinding {

    @NonNull
    public final Guideline guideLineLeft;

    @NonNull
    public final Guideline guideLineRight;

    @NonNull
    public final View line;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tvRecordDate;

    @NonNull
    public final TextView tvSignInTime;

    @NonNull
    public final TextView tvStatus;

    private RollCallRecordItemBinding(@NonNull ConstraintLayout rootView, @NonNull Guideline guideLineLeft, @NonNull Guideline guideLineRight, @NonNull View line, @NonNull TextView tvRecordDate, @NonNull TextView tvSignInTime, @NonNull TextView tvStatus) {
        this.rootView = rootView;
        this.guideLineLeft = guideLineLeft;
        this.guideLineRight = guideLineRight;
        this.line = line;
        this.tvRecordDate = tvRecordDate;
        this.tvSignInTime = tvSignInTime;
        this.tvStatus = tvStatus;
    }

    @NonNull
    public static RollCallRecordItemBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.guideLineLeft;
        Guideline guideline = (Guideline) ViewBindings.findChildViewById(rootView, i);
        if (guideline != null) {
            i = R.id.guideLineRight;
            Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(rootView, i);
            if (guideline2 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.line))) != null) {
                i = R.id.tvRecordDate;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.tvSignInTime;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.tvStatus;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            return new RollCallRecordItemBinding((ConstraintLayout) rootView, guideline, guideline2, findChildViewById, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static RollCallRecordItemBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static RollCallRecordItemBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.roll_call_record_item, parent, false);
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
