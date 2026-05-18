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
import com.zjwh.android_wh_physicalfitness.view.TextViewDrawable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ItemDianaReportRecordBinding implements ViewBinding {

    @NonNull
    public final View guideView;

    @NonNull
    public final ImageView ivSportType;

    @NonNull
    public final ConstraintLayout layoutContent;

    @NonNull
    public final View line;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView sportName;

    @NonNull
    public final TextViewDrawable tvDay;

    @NonNull
    public final TextView tvGrade;

    @NonNull
    public final TextView tvMin;

    @NonNull
    public final TextView tvScore;

    @NonNull
    public final TextView tvScoreState;

    private ItemDianaReportRecordBinding(@NonNull ConstraintLayout rootView, @NonNull View guideView, @NonNull ImageView ivSportType, @NonNull ConstraintLayout layoutContent, @NonNull View line, @NonNull TextView sportName, @NonNull TextViewDrawable tvDay, @NonNull TextView tvGrade, @NonNull TextView tvMin, @NonNull TextView tvScore, @NonNull TextView tvScoreState) {
        this.rootView = rootView;
        this.guideView = guideView;
        this.ivSportType = ivSportType;
        this.layoutContent = layoutContent;
        this.line = line;
        this.sportName = sportName;
        this.tvDay = tvDay;
        this.tvGrade = tvGrade;
        this.tvMin = tvMin;
        this.tvScore = tvScore;
        this.tvScoreState = tvScoreState;
    }

    @NonNull
    public static ItemDianaReportRecordBinding bind(@NonNull View rootView) {
        int i = R.id.guideView;
        View findChildViewById = ViewBindings.findChildViewById(rootView, i);
        if (findChildViewById != null) {
            i = R.id.iv_sport_type;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
                i = R.id.line;
                View findChildViewById2 = ViewBindings.findChildViewById(rootView, i);
                if (findChildViewById2 != null) {
                    i = R.id.sportName;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.tvDay;
                        TextViewDrawable textViewDrawable = (TextViewDrawable) ViewBindings.findChildViewById(rootView, i);
                        if (textViewDrawable != null) {
                            i = R.id.tvGrade;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                i = R.id.tvMin;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView3 != null) {
                                    i = R.id.tvScore;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView4 != null) {
                                        i = R.id.tvScoreState;
                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView5 != null) {
                                            return new ItemDianaReportRecordBinding(constraintLayout, findChildViewById, imageView, constraintLayout, findChildViewById2, textView, textViewDrawable, textView2, textView3, textView4, textView5);
                                        }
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
    public static ItemDianaReportRecordBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemDianaReportRecordBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_diana_report_record, parent, false);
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
