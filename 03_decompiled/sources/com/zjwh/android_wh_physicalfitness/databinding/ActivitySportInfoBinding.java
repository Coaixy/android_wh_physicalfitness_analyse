package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivitySportInfoBinding implements ViewBinding {

    @NonNull
    public final TextView CustomizationData;

    @NonNull
    public final ConstraintLayout CustomizationTopParent;

    @NonNull
    public final TextView CustomizationTv;

    @NonNull
    public final View MorningProgress;

    @NonNull
    public final ConstraintLayout MorningTopParent;

    @NonNull
    public final TextView MorningTv;

    @NonNull
    public final TextView aiTask;

    @NonNull
    public final View customizationProgress;

    @NonNull
    public final CardView customizationProgressParent;

    @NonNull
    public final View customizationRun1;

    @NonNull
    public final TitleBar layoutTitle;

    @NonNull
    public final LinearLayout linearLayout;

    @NonNull
    public final LinearLayout linearLayout2;

    @NonNull
    public final LinearLayout llRunScore;

    @NonNull
    public final View llRunScoreView;

    @NonNull
    public final CardView morningProgressParent;

    @NonNull
    public final View morningRun1;

    @NonNull
    public final View progress;

    @NonNull
    public final CardView progressParent;

    @NonNull
    public final CardView rlCustomizationParent;

    @NonNull
    public final CardView rlMorningRunParent;

    @NonNull
    public final CardView rlRunParent;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final View run1;

    @NonNull
    public final SwipeRefreshLayout swipeLayout;

    @NonNull
    public final ConstraintLayout topParent;

    @NonNull
    public final TextView tvCustomizationValidDis;

    @NonNull
    public final TextView tvDisLabelMr;

    @NonNull
    public final TextView tvFinishDis;

    @NonNull
    public final TextView tvMorningRunTitle;

    @NonNull
    public final TextView tvResidueDis;

    @NonNull
    public final TextView tvResidueDisMr;

    @NonNull
    public final TextView tvResidueDisTr;

    @NonNull
    public final TextView tvRunScore;

    @NonNull
    public final TextView tvRunTitle;

    @NonNull
    public final TextView tvSemesterDay;

    @NonNull
    public final TextView tvTargetDis;

    @NonNull
    public final TextView tvTargetDisMr;

    @NonNull
    public final TextView tvValidDis;

    @NonNull
    public final TextView txtFinishDis;

    private ActivitySportInfoBinding(@NonNull ConstraintLayout rootView, @NonNull TextView CustomizationData, @NonNull ConstraintLayout CustomizationTopParent, @NonNull TextView CustomizationTv, @NonNull View MorningProgress, @NonNull ConstraintLayout MorningTopParent, @NonNull TextView MorningTv, @NonNull TextView aiTask, @NonNull View customizationProgress, @NonNull CardView customizationProgressParent, @NonNull View customizationRun1, @NonNull TitleBar layoutTitle, @NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull LinearLayout llRunScore, @NonNull View llRunScoreView, @NonNull CardView morningProgressParent, @NonNull View morningRun1, @NonNull View progress, @NonNull CardView progressParent, @NonNull CardView rlCustomizationParent, @NonNull CardView rlMorningRunParent, @NonNull CardView rlRunParent, @NonNull View run1, @NonNull SwipeRefreshLayout swipeLayout, @NonNull ConstraintLayout topParent, @NonNull TextView tvCustomizationValidDis, @NonNull TextView tvDisLabelMr, @NonNull TextView tvFinishDis, @NonNull TextView tvMorningRunTitle, @NonNull TextView tvResidueDis, @NonNull TextView tvResidueDisMr, @NonNull TextView tvResidueDisTr, @NonNull TextView tvRunScore, @NonNull TextView tvRunTitle, @NonNull TextView tvSemesterDay, @NonNull TextView tvTargetDis, @NonNull TextView tvTargetDisMr, @NonNull TextView tvValidDis, @NonNull TextView txtFinishDis) {
        this.rootView = rootView;
        this.CustomizationData = CustomizationData;
        this.CustomizationTopParent = CustomizationTopParent;
        this.CustomizationTv = CustomizationTv;
        this.MorningProgress = MorningProgress;
        this.MorningTopParent = MorningTopParent;
        this.MorningTv = MorningTv;
        this.aiTask = aiTask;
        this.customizationProgress = customizationProgress;
        this.customizationProgressParent = customizationProgressParent;
        this.customizationRun1 = customizationRun1;
        this.layoutTitle = layoutTitle;
        this.linearLayout = linearLayout;
        this.linearLayout2 = linearLayout2;
        this.llRunScore = llRunScore;
        this.llRunScoreView = llRunScoreView;
        this.morningProgressParent = morningProgressParent;
        this.morningRun1 = morningRun1;
        this.progress = progress;
        this.progressParent = progressParent;
        this.rlCustomizationParent = rlCustomizationParent;
        this.rlMorningRunParent = rlMorningRunParent;
        this.rlRunParent = rlRunParent;
        this.run1 = run1;
        this.swipeLayout = swipeLayout;
        this.topParent = topParent;
        this.tvCustomizationValidDis = tvCustomizationValidDis;
        this.tvDisLabelMr = tvDisLabelMr;
        this.tvFinishDis = tvFinishDis;
        this.tvMorningRunTitle = tvMorningRunTitle;
        this.tvResidueDis = tvResidueDis;
        this.tvResidueDisMr = tvResidueDisMr;
        this.tvResidueDisTr = tvResidueDisTr;
        this.tvRunScore = tvRunScore;
        this.tvRunTitle = tvRunTitle;
        this.tvSemesterDay = tvSemesterDay;
        this.tvTargetDis = tvTargetDis;
        this.tvTargetDisMr = tvTargetDisMr;
        this.tvValidDis = tvValidDis;
        this.txtFinishDis = txtFinishDis;
    }

    @NonNull
    public static ActivitySportInfoBinding bind(@NonNull View rootView) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        View findChildViewById4;
        View findChildViewById5;
        View findChildViewById6;
        View findChildViewById7;
        int i = R.id.CustomizationData;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.CustomizationTopParent;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
            if (constraintLayout != null) {
                i = R.id.CustomizationTv;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.MorningProgress))) != null) {
                    i = R.id.MorningTopParent;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                    if (constraintLayout2 != null) {
                        i = R.id.MorningTv;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            i = R.id.aiTask;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView4 != null && (findChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.customization_progress))) != null) {
                                i = R.id.customization_progressParent;
                                CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, i);
                                if (cardView != null && (findChildViewById3 = ViewBindings.findChildViewById(rootView, (i = R.id.customization_run1))) != null) {
                                    i = R.id.layout_title;
                                    TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                                    if (titleBar != null) {
                                        i = R.id.linearLayout;
                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                        if (linearLayout != null) {
                                            i = R.id.linearLayout2;
                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                            if (linearLayout2 != null) {
                                                i = R.id.llRunScore;
                                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                if (linearLayout3 != null && (findChildViewById4 = ViewBindings.findChildViewById(rootView, (i = R.id.llRunScoreView))) != null) {
                                                    i = R.id.morning_progressParent;
                                                    CardView cardView2 = (CardView) ViewBindings.findChildViewById(rootView, i);
                                                    if (cardView2 != null && (findChildViewById5 = ViewBindings.findChildViewById(rootView, (i = R.id.morning_run1))) != null && (findChildViewById6 = ViewBindings.findChildViewById(rootView, (i = R.id.progress))) != null) {
                                                        i = R.id.progressParent;
                                                        CardView cardView3 = (CardView) ViewBindings.findChildViewById(rootView, i);
                                                        if (cardView3 != null) {
                                                            i = R.id.rlCustomizationParent;
                                                            CardView cardView4 = (CardView) ViewBindings.findChildViewById(rootView, i);
                                                            if (cardView4 != null) {
                                                                i = R.id.rlMorningRunParent;
                                                                CardView cardView5 = (CardView) ViewBindings.findChildViewById(rootView, i);
                                                                if (cardView5 != null) {
                                                                    i = R.id.rlRunParent;
                                                                    CardView cardView6 = (CardView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (cardView6 != null && (findChildViewById7 = ViewBindings.findChildViewById(rootView, (i = R.id.run1))) != null) {
                                                                        i = R.id.swipeLayout;
                                                                        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) ViewBindings.findChildViewById(rootView, i);
                                                                        if (swipeRefreshLayout != null) {
                                                                            i = R.id.topParent;
                                                                            ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                                            if (constraintLayout3 != null) {
                                                                                i = R.id.tvCustomizationValidDis;
                                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                if (textView5 != null) {
                                                                                    i = R.id.tvDisLabelMr;
                                                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                    if (textView6 != null) {
                                                                                        i = R.id.tvFinishDis;
                                                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                        if (textView7 != null) {
                                                                                            i = R.id.tvMorningRunTitle;
                                                                                            TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                            if (textView8 != null) {
                                                                                                i = R.id.tvResidueDis;
                                                                                                TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                if (textView9 != null) {
                                                                                                    i = R.id.tvResidueDisMr;
                                                                                                    TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                    if (textView10 != null) {
                                                                                                        i = R.id.tvResidueDisTr;
                                                                                                        TextView textView11 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                        if (textView11 != null) {
                                                                                                            i = R.id.tvRunScore;
                                                                                                            TextView textView12 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                            if (textView12 != null) {
                                                                                                                i = R.id.tvRunTitle;
                                                                                                                TextView textView13 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                if (textView13 != null) {
                                                                                                                    i = R.id.tvSemesterDay;
                                                                                                                    TextView textView14 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                    if (textView14 != null) {
                                                                                                                        i = R.id.tvTargetDis;
                                                                                                                        TextView textView15 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                        if (textView15 != null) {
                                                                                                                            i = R.id.tvTargetDisMr;
                                                                                                                            TextView textView16 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                            if (textView16 != null) {
                                                                                                                                i = R.id.tvValidDis;
                                                                                                                                TextView textView17 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                if (textView17 != null) {
                                                                                                                                    i = R.id.txtFinishDis;
                                                                                                                                    TextView textView18 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                    if (textView18 != null) {
                                                                                                                                        return new ActivitySportInfoBinding((ConstraintLayout) rootView, textView, constraintLayout, textView2, findChildViewById, constraintLayout2, textView3, textView4, findChildViewById2, cardView, findChildViewById3, titleBar, linearLayout, linearLayout2, linearLayout3, findChildViewById4, cardView2, findChildViewById5, findChildViewById6, cardView3, cardView4, cardView5, cardView6, findChildViewById7, swipeRefreshLayout, constraintLayout3, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, textView15, textView16, textView17, textView18);
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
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
    public static ActivitySportInfoBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivitySportInfoBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_sport_info, parent, false);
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
