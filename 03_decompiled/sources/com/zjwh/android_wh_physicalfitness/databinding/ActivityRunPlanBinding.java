package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityRunPlanBinding implements ViewBinding {

    @NonNull
    public final ImageView loadingIv;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final LottieAnimationView runPlanAssistantAnimation;

    @NonNull
    public final ConstraintLayout runPlanAssistantCard;

    @NonNull
    public final TextView runPlanAssistantDescription;

    @NonNull
    public final TextView runPlanAssistantTitle;

    @NonNull
    public final TextView runPlanBmiLabel;

    @NonNull
    public final ConstraintLayout runPlanBmiLayout;

    @NonNull
    public final TextView runPlanBmiValue;

    @NonNull
    public final LinearLayout runPlanContentLayout;

    @NonNull
    public final TextView runPlanDailyDistance;

    @NonNull
    public final View runPlanDivider;

    @NonNull
    public final AppCompatImageView runPlanEditIcon;

    @NonNull
    public final TextView runPlanGenerateButton;

    @NonNull
    public final LinearLayout runPlanGoalCompleteTask;

    @NonNull
    public final LinearLayout runPlanGoalImproveRunning;

    @NonNull
    public final LinearLayout runPlanGoalMaintainHealth;

    @NonNull
    public final LinearLayout runPlanGoalWeightLoss;

    @NonNull
    public final LinearLayout runPlanHeaderLayout;

    @NonNull
    public final RecyclerView runPlanHeightRecyclerView;

    @NonNull
    public final LinearLayout runPlanHeightWeightSelector;

    @NonNull
    public final TextView runPlanRemainingGoalLabel;

    @NonNull
    public final LinearLayout runPlanRemainingGoalLayout;

    @NonNull
    public final TextView runPlanRemainingGoalValue;

    @NonNull
    public final TextView runPlanRunCountLabel;

    @NonNull
    public final LinearLayout runPlanRunCountLayout;

    @NonNull
    public final TextView runPlanRunCountValue;

    @NonNull
    public final NestedScrollView runPlanScrollView;

    @NonNull
    public final LinearLayout runPlanStatsLayout;

    @NonNull
    public final Group runPlanStepOneDown;

    @NonNull
    public final ConstraintLayout runPlanStepOneLayout;

    @NonNull
    public final TextView runPlanStepOneNextButton;

    @NonNull
    public final TextView runPlanStepOneTitle;

    @NonNull
    public final ConstraintLayout runPlanStepThreeLayout;

    @NonNull
    public final TextView runPlanStepThreeTitle;

    @NonNull
    public final LinearLayout runPlanStepTowGoalSelector;

    @NonNull
    public final TextView runPlanStepTowIcon;

    @NonNull
    public final ConstraintLayout runPlanStepTowLayout;

    @NonNull
    public final Group runPlanStepTowRDown;

    @NonNull
    public final TextView runPlanStepTowRNextButton;

    @NonNull
    public final TextView runPlanStepTowTitle;

    @NonNull
    public final ConstraintLayout runPlanStepTowTitleLayout;

    @NonNull
    public final LinearLayout runPlanStepTowTitleLayout2;

    @NonNull
    public final TextView runPlanStepTowValue;

    @NonNull
    public final TextView runPlanSubtitleText;

    @NonNull
    public final ConstraintLayout runPlanSuggestionCard;

    @NonNull
    public final TextView runPlanSuggestionTip;

    @NonNull
    public final TextView runPlanTargetLabel;

    @NonNull
    public final LinearLayout runPlanTargetRow;

    @NonNull
    public final ImageView runPlanTipIcon;

    @NonNull
    public final ImageView runPlanTitleIcon;

    @NonNull
    public final TextView runPlanWeeklyDays;

    @NonNull
    public final TextView runPlanWeeklyFrequencyLabel;

    @NonNull
    public final LinearLayout runPlanWeeklyFrequencyLayout;

    @NonNull
    public final TextView runPlanWeeklyFrequencyValue;

    @NonNull
    public final RecyclerView runPlanWeightRecyclerView;

    @NonNull
    public final TitleBar titleBar;

    private ActivityRunPlanBinding(@NonNull ConstraintLayout rootView, @NonNull ImageView loadingIv, @NonNull LottieAnimationView runPlanAssistantAnimation, @NonNull ConstraintLayout runPlanAssistantCard, @NonNull TextView runPlanAssistantDescription, @NonNull TextView runPlanAssistantTitle, @NonNull TextView runPlanBmiLabel, @NonNull ConstraintLayout runPlanBmiLayout, @NonNull TextView runPlanBmiValue, @NonNull LinearLayout runPlanContentLayout, @NonNull TextView runPlanDailyDistance, @NonNull View runPlanDivider, @NonNull AppCompatImageView runPlanEditIcon, @NonNull TextView runPlanGenerateButton, @NonNull LinearLayout runPlanGoalCompleteTask, @NonNull LinearLayout runPlanGoalImproveRunning, @NonNull LinearLayout runPlanGoalMaintainHealth, @NonNull LinearLayout runPlanGoalWeightLoss, @NonNull LinearLayout runPlanHeaderLayout, @NonNull RecyclerView runPlanHeightRecyclerView, @NonNull LinearLayout runPlanHeightWeightSelector, @NonNull TextView runPlanRemainingGoalLabel, @NonNull LinearLayout runPlanRemainingGoalLayout, @NonNull TextView runPlanRemainingGoalValue, @NonNull TextView runPlanRunCountLabel, @NonNull LinearLayout runPlanRunCountLayout, @NonNull TextView runPlanRunCountValue, @NonNull NestedScrollView runPlanScrollView, @NonNull LinearLayout runPlanStatsLayout, @NonNull Group runPlanStepOneDown, @NonNull ConstraintLayout runPlanStepOneLayout, @NonNull TextView runPlanStepOneNextButton, @NonNull TextView runPlanStepOneTitle, @NonNull ConstraintLayout runPlanStepThreeLayout, @NonNull TextView runPlanStepThreeTitle, @NonNull LinearLayout runPlanStepTowGoalSelector, @NonNull TextView runPlanStepTowIcon, @NonNull ConstraintLayout runPlanStepTowLayout, @NonNull Group runPlanStepTowRDown, @NonNull TextView runPlanStepTowRNextButton, @NonNull TextView runPlanStepTowTitle, @NonNull ConstraintLayout runPlanStepTowTitleLayout, @NonNull LinearLayout runPlanStepTowTitleLayout2, @NonNull TextView runPlanStepTowValue, @NonNull TextView runPlanSubtitleText, @NonNull ConstraintLayout runPlanSuggestionCard, @NonNull TextView runPlanSuggestionTip, @NonNull TextView runPlanTargetLabel, @NonNull LinearLayout runPlanTargetRow, @NonNull ImageView runPlanTipIcon, @NonNull ImageView runPlanTitleIcon, @NonNull TextView runPlanWeeklyDays, @NonNull TextView runPlanWeeklyFrequencyLabel, @NonNull LinearLayout runPlanWeeklyFrequencyLayout, @NonNull TextView runPlanWeeklyFrequencyValue, @NonNull RecyclerView runPlanWeightRecyclerView, @NonNull TitleBar titleBar) {
        this.rootView = rootView;
        this.loadingIv = loadingIv;
        this.runPlanAssistantAnimation = runPlanAssistantAnimation;
        this.runPlanAssistantCard = runPlanAssistantCard;
        this.runPlanAssistantDescription = runPlanAssistantDescription;
        this.runPlanAssistantTitle = runPlanAssistantTitle;
        this.runPlanBmiLabel = runPlanBmiLabel;
        this.runPlanBmiLayout = runPlanBmiLayout;
        this.runPlanBmiValue = runPlanBmiValue;
        this.runPlanContentLayout = runPlanContentLayout;
        this.runPlanDailyDistance = runPlanDailyDistance;
        this.runPlanDivider = runPlanDivider;
        this.runPlanEditIcon = runPlanEditIcon;
        this.runPlanGenerateButton = runPlanGenerateButton;
        this.runPlanGoalCompleteTask = runPlanGoalCompleteTask;
        this.runPlanGoalImproveRunning = runPlanGoalImproveRunning;
        this.runPlanGoalMaintainHealth = runPlanGoalMaintainHealth;
        this.runPlanGoalWeightLoss = runPlanGoalWeightLoss;
        this.runPlanHeaderLayout = runPlanHeaderLayout;
        this.runPlanHeightRecyclerView = runPlanHeightRecyclerView;
        this.runPlanHeightWeightSelector = runPlanHeightWeightSelector;
        this.runPlanRemainingGoalLabel = runPlanRemainingGoalLabel;
        this.runPlanRemainingGoalLayout = runPlanRemainingGoalLayout;
        this.runPlanRemainingGoalValue = runPlanRemainingGoalValue;
        this.runPlanRunCountLabel = runPlanRunCountLabel;
        this.runPlanRunCountLayout = runPlanRunCountLayout;
        this.runPlanRunCountValue = runPlanRunCountValue;
        this.runPlanScrollView = runPlanScrollView;
        this.runPlanStatsLayout = runPlanStatsLayout;
        this.runPlanStepOneDown = runPlanStepOneDown;
        this.runPlanStepOneLayout = runPlanStepOneLayout;
        this.runPlanStepOneNextButton = runPlanStepOneNextButton;
        this.runPlanStepOneTitle = runPlanStepOneTitle;
        this.runPlanStepThreeLayout = runPlanStepThreeLayout;
        this.runPlanStepThreeTitle = runPlanStepThreeTitle;
        this.runPlanStepTowGoalSelector = runPlanStepTowGoalSelector;
        this.runPlanStepTowIcon = runPlanStepTowIcon;
        this.runPlanStepTowLayout = runPlanStepTowLayout;
        this.runPlanStepTowRDown = runPlanStepTowRDown;
        this.runPlanStepTowRNextButton = runPlanStepTowRNextButton;
        this.runPlanStepTowTitle = runPlanStepTowTitle;
        this.runPlanStepTowTitleLayout = runPlanStepTowTitleLayout;
        this.runPlanStepTowTitleLayout2 = runPlanStepTowTitleLayout2;
        this.runPlanStepTowValue = runPlanStepTowValue;
        this.runPlanSubtitleText = runPlanSubtitleText;
        this.runPlanSuggestionCard = runPlanSuggestionCard;
        this.runPlanSuggestionTip = runPlanSuggestionTip;
        this.runPlanTargetLabel = runPlanTargetLabel;
        this.runPlanTargetRow = runPlanTargetRow;
        this.runPlanTipIcon = runPlanTipIcon;
        this.runPlanTitleIcon = runPlanTitleIcon;
        this.runPlanWeeklyDays = runPlanWeeklyDays;
        this.runPlanWeeklyFrequencyLabel = runPlanWeeklyFrequencyLabel;
        this.runPlanWeeklyFrequencyLayout = runPlanWeeklyFrequencyLayout;
        this.runPlanWeeklyFrequencyValue = runPlanWeeklyFrequencyValue;
        this.runPlanWeightRecyclerView = runPlanWeightRecyclerView;
        this.titleBar = titleBar;
    }

    @NonNull
    public static ActivityRunPlanBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.loading_iv;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.runPlanAssistantAnimation;
            LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(rootView, i);
            if (lottieAnimationView != null) {
                i = R.id.runPlanAssistantCard;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                if (constraintLayout != null) {
                    i = R.id.runPlanAssistantDescription;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.runPlanAssistantTitle;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView2 != null) {
                            i = R.id.runPlanBmiLabel;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView3 != null) {
                                i = R.id.runPlanBmiLayout;
                                ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                if (constraintLayout2 != null) {
                                    i = R.id.runPlanBmiValue;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView4 != null) {
                                        i = R.id.runPlanContentLayout;
                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                        if (linearLayout != null) {
                                            i = R.id.runPlanDailyDistance;
                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView5 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.runPlanDivider))) != null) {
                                                i = R.id.runPlanEditIcon;
                                                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                                                if (appCompatImageView != null) {
                                                    i = R.id.runPlanGenerateButton;
                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView6 != null) {
                                                        i = R.id.runPlanGoalCompleteTask;
                                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                        if (linearLayout2 != null) {
                                                            i = R.id.runPlanGoalImproveRunning;
                                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                            if (linearLayout3 != null) {
                                                                i = R.id.runPlanGoalMaintainHealth;
                                                                LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                                if (linearLayout4 != null) {
                                                                    i = R.id.runPlanGoalWeightLoss;
                                                                    LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                                    if (linearLayout5 != null) {
                                                                        i = R.id.runPlanHeaderLayout;
                                                                        LinearLayout linearLayout6 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                                        if (linearLayout6 != null) {
                                                                            i = R.id.runPlanHeightRecyclerView;
                                                                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                                                            if (recyclerView != null) {
                                                                                i = R.id.runPlanHeightWeightSelector;
                                                                                LinearLayout linearLayout7 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                if (linearLayout7 != null) {
                                                                                    i = R.id.runPlanRemainingGoalLabel;
                                                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                    if (textView7 != null) {
                                                                                        i = R.id.runPlanRemainingGoalLayout;
                                                                                        LinearLayout linearLayout8 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                        if (linearLayout8 != null) {
                                                                                            i = R.id.runPlanRemainingGoalValue;
                                                                                            TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                            if (textView8 != null) {
                                                                                                i = R.id.runPlanRunCountLabel;
                                                                                                TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                if (textView9 != null) {
                                                                                                    i = R.id.runPlanRunCountLayout;
                                                                                                    LinearLayout linearLayout9 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                                    if (linearLayout9 != null) {
                                                                                                        i = R.id.runPlanRunCountValue;
                                                                                                        TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                        if (textView10 != null) {
                                                                                                            i = R.id.runPlanScrollView;
                                                                                                            NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(rootView, i);
                                                                                                            if (nestedScrollView != null) {
                                                                                                                i = R.id.runPlanStatsLayout;
                                                                                                                LinearLayout linearLayout10 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                                                if (linearLayout10 != null) {
                                                                                                                    i = R.id.runPlanStepOneDown;
                                                                                                                    Group group = (Group) ViewBindings.findChildViewById(rootView, i);
                                                                                                                    if (group != null) {
                                                                                                                        i = R.id.runPlanStepOneLayout;
                                                                                                                        ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                                                        if (constraintLayout3 != null) {
                                                                                                                            i = R.id.runPlanStepOneNextButton;
                                                                                                                            TextView textView11 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                            if (textView11 != null) {
                                                                                                                                i = R.id.runPlanStepOneTitle;
                                                                                                                                TextView textView12 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                if (textView12 != null) {
                                                                                                                                    i = R.id.runPlanStepThreeLayout;
                                                                                                                                    ConstraintLayout constraintLayout4 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                    if (constraintLayout4 != null) {
                                                                                                                                        i = R.id.runPlanStepThreeTitle;
                                                                                                                                        TextView textView13 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                        if (textView13 != null) {
                                                                                                                                            i = R.id.runPlanStepTowGoalSelector;
                                                                                                                                            LinearLayout linearLayout11 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                            if (linearLayout11 != null) {
                                                                                                                                                i = R.id.runPlanStepTowIcon;
                                                                                                                                                TextView textView14 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                if (textView14 != null) {
                                                                                                                                                    i = R.id.runPlanStepTowLayout;
                                                                                                                                                    ConstraintLayout constraintLayout5 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                    if (constraintLayout5 != null) {
                                                                                                                                                        i = R.id.runPlanStepTowRDown;
                                                                                                                                                        Group group2 = (Group) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                        if (group2 != null) {
                                                                                                                                                            i = R.id.runPlanStepTowRNextButton;
                                                                                                                                                            TextView textView15 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                            if (textView15 != null) {
                                                                                                                                                                i = R.id.runPlanStepTowTitle;
                                                                                                                                                                TextView textView16 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                if (textView16 != null) {
                                                                                                                                                                    i = R.id.runPlanStepTowTitleLayout;
                                                                                                                                                                    ConstraintLayout constraintLayout6 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                    if (constraintLayout6 != null) {
                                                                                                                                                                        i = R.id.runPlanStepTowTitleLayout2;
                                                                                                                                                                        LinearLayout linearLayout12 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                        if (linearLayout12 != null) {
                                                                                                                                                                            i = R.id.runPlanStepTowValue;
                                                                                                                                                                            TextView textView17 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                            if (textView17 != null) {
                                                                                                                                                                                i = R.id.runPlanSubtitleText;
                                                                                                                                                                                TextView textView18 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                if (textView18 != null) {
                                                                                                                                                                                    i = R.id.runPlanSuggestionCard;
                                                                                                                                                                                    ConstraintLayout constraintLayout7 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                    if (constraintLayout7 != null) {
                                                                                                                                                                                        i = R.id.runPlanSuggestionTip;
                                                                                                                                                                                        TextView textView19 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                        if (textView19 != null) {
                                                                                                                                                                                            i = R.id.runPlanTargetLabel;
                                                                                                                                                                                            TextView textView20 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                            if (textView20 != null) {
                                                                                                                                                                                                i = R.id.runPlanTargetRow;
                                                                                                                                                                                                LinearLayout linearLayout13 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                if (linearLayout13 != null) {
                                                                                                                                                                                                    i = R.id.runPlanTipIcon;
                                                                                                                                                                                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                    if (imageView2 != null) {
                                                                                                                                                                                                        i = R.id.runPlanTitleIcon;
                                                                                                                                                                                                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                        if (imageView3 != null) {
                                                                                                                                                                                                            i = R.id.runPlanWeeklyDays;
                                                                                                                                                                                                            TextView textView21 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                            if (textView21 != null) {
                                                                                                                                                                                                                i = R.id.runPlanWeeklyFrequencyLabel;
                                                                                                                                                                                                                TextView textView22 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                if (textView22 != null) {
                                                                                                                                                                                                                    i = R.id.runPlanWeeklyFrequencyLayout;
                                                                                                                                                                                                                    LinearLayout linearLayout14 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                    if (linearLayout14 != null) {
                                                                                                                                                                                                                        i = R.id.runPlanWeeklyFrequencyValue;
                                                                                                                                                                                                                        TextView textView23 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                        if (textView23 != null) {
                                                                                                                                                                                                                            i = R.id.runPlanWeightRecyclerView;
                                                                                                                                                                                                                            RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                            if (recyclerView2 != null) {
                                                                                                                                                                                                                                i = R.id.titleBar;
                                                                                                                                                                                                                                TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                                if (titleBar != null) {
                                                                                                                                                                                                                                    return new ActivityRunPlanBinding((ConstraintLayout) rootView, imageView, lottieAnimationView, constraintLayout, textView, textView2, textView3, constraintLayout2, textView4, linearLayout, textView5, findChildViewById, appCompatImageView, textView6, linearLayout2, linearLayout3, linearLayout4, linearLayout5, linearLayout6, recyclerView, linearLayout7, textView7, linearLayout8, textView8, textView9, linearLayout9, textView10, nestedScrollView, linearLayout10, group, constraintLayout3, textView11, textView12, constraintLayout4, textView13, linearLayout11, textView14, constraintLayout5, group2, textView15, textView16, constraintLayout6, linearLayout12, textView17, textView18, constraintLayout7, textView19, textView20, linearLayout13, imageView2, imageView3, textView21, textView22, linearLayout14, textView23, recyclerView2, titleBar);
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
    public static ActivityRunPlanBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityRunPlanBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_run_plan, parent, false);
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
