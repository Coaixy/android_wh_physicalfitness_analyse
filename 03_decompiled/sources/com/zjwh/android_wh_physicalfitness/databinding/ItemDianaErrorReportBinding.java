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
public final class ItemDianaErrorReportBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout reportList;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tvCampusId;

    @NonNull
    public final TextView tvGender;

    @NonNull
    public final TextView tvNameSex;

    @NonNull
    public final TextView tvSportItem;

    @NonNull
    public final TextView tvState;

    @NonNull
    public final TextView tvUploadTime;

    @NonNull
    public final TextView tvUsed;

    private ItemDianaErrorReportBinding(@NonNull ConstraintLayout rootView, @NonNull ConstraintLayout reportList, @NonNull TextView tvCampusId, @NonNull TextView tvGender, @NonNull TextView tvNameSex, @NonNull TextView tvSportItem, @NonNull TextView tvState, @NonNull TextView tvUploadTime, @NonNull TextView tvUsed) {
        this.rootView = rootView;
        this.reportList = reportList;
        this.tvCampusId = tvCampusId;
        this.tvGender = tvGender;
        this.tvNameSex = tvNameSex;
        this.tvSportItem = tvSportItem;
        this.tvState = tvState;
        this.tvUploadTime = tvUploadTime;
        this.tvUsed = tvUsed;
    }

    @NonNull
    public static ItemDianaErrorReportBinding bind(@NonNull View rootView) {
        ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
        int i = R.id.tvCampusId;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.tvGender;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.tvNameSex;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView3 != null) {
                    i = R.id.tvSportItem;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView4 != null) {
                        i = R.id.tvState;
                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView5 != null) {
                            i = R.id.tvUploadTime;
                            TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView6 != null) {
                                i = R.id.tvUsed;
                                TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView7 != null) {
                                    return new ItemDianaErrorReportBinding(constraintLayout, constraintLayout, textView, textView2, textView3, textView4, textView5, textView6, textView7);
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
    public static ItemDianaErrorReportBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemDianaErrorReportBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_diana_error_report, parent, false);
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
