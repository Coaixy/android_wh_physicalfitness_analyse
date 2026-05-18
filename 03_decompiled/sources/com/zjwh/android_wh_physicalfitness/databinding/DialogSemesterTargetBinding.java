package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class DialogSemesterTargetBinding implements ViewBinding {

    @NonNull
    public final ImageView dialogClose;

    @NonNull
    public final View dialogGrabber;

    @NonNull
    public final AppCompatImageView ivAiSport;

    @NonNull
    public final AppCompatImageView ivAiSportArrow;

    @NonNull
    public final AppCompatImageView ivIndoorExercise;

    @NonNull
    public final AppCompatImageView ivIndoorExerciseArrow;

    @NonNull
    public final AppCompatImageView ivMorningRunning;

    @NonNull
    public final AppCompatImageView ivMorningRunningArrow;

    @NonNull
    public final AppCompatImageView ivOutdoorRunning;

    @NonNull
    public final AppCompatImageView ivOutdoorRunningArrow;

    @NonNull
    public final ConstraintLayout layoutAiSport;

    @NonNull
    public final ConstraintLayout layoutIndoorExercise;

    @NonNull
    public final ConstraintLayout layoutMorningRunning;

    @NonNull
    public final ConstraintLayout layoutOutdoorRunning;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tvAiSportUnit;

    @NonNull
    public final TextView tvIndoorExercise;

    @NonNull
    public final TextView tvIndoorExerciseUnit;

    @NonNull
    public final TextView tvMorningRunning;

    @NonNull
    public final TextView tvMorningRunningUnit;

    @NonNull
    public final TextView tvOutdoorRunning;

    @NonNull
    public final TextView tvOutdoorRunningUnit;

    private DialogSemesterTargetBinding(@NonNull ConstraintLayout rootView, @NonNull ImageView dialogClose, @NonNull View dialogGrabber, @NonNull AppCompatImageView ivAiSport, @NonNull AppCompatImageView ivAiSportArrow, @NonNull AppCompatImageView ivIndoorExercise, @NonNull AppCompatImageView ivIndoorExerciseArrow, @NonNull AppCompatImageView ivMorningRunning, @NonNull AppCompatImageView ivMorningRunningArrow, @NonNull AppCompatImageView ivOutdoorRunning, @NonNull AppCompatImageView ivOutdoorRunningArrow, @NonNull ConstraintLayout layoutAiSport, @NonNull ConstraintLayout layoutIndoorExercise, @NonNull ConstraintLayout layoutMorningRunning, @NonNull ConstraintLayout layoutOutdoorRunning, @NonNull TextView tvAiSportUnit, @NonNull TextView tvIndoorExercise, @NonNull TextView tvIndoorExerciseUnit, @NonNull TextView tvMorningRunning, @NonNull TextView tvMorningRunningUnit, @NonNull TextView tvOutdoorRunning, @NonNull TextView tvOutdoorRunningUnit) {
        this.rootView = rootView;
        this.dialogClose = dialogClose;
        this.dialogGrabber = dialogGrabber;
        this.ivAiSport = ivAiSport;
        this.ivAiSportArrow = ivAiSportArrow;
        this.ivIndoorExercise = ivIndoorExercise;
        this.ivIndoorExerciseArrow = ivIndoorExerciseArrow;
        this.ivMorningRunning = ivMorningRunning;
        this.ivMorningRunningArrow = ivMorningRunningArrow;
        this.ivOutdoorRunning = ivOutdoorRunning;
        this.ivOutdoorRunningArrow = ivOutdoorRunningArrow;
        this.layoutAiSport = layoutAiSport;
        this.layoutIndoorExercise = layoutIndoorExercise;
        this.layoutMorningRunning = layoutMorningRunning;
        this.layoutOutdoorRunning = layoutOutdoorRunning;
        this.tvAiSportUnit = tvAiSportUnit;
        this.tvIndoorExercise = tvIndoorExercise;
        this.tvIndoorExerciseUnit = tvIndoorExerciseUnit;
        this.tvMorningRunning = tvMorningRunning;
        this.tvMorningRunningUnit = tvMorningRunningUnit;
        this.tvOutdoorRunning = tvOutdoorRunning;
        this.tvOutdoorRunningUnit = tvOutdoorRunningUnit;
    }

    @NonNull
    public static DialogSemesterTargetBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.dialog_close;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.dialog_grabber))) != null) {
            i = R.id.iv_ai_sport;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
            if (appCompatImageView != null) {
                i = R.id.iv_ai_sport_arrow;
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                if (appCompatImageView2 != null) {
                    i = R.id.iv_indoor_exercise;
                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                    if (appCompatImageView3 != null) {
                        i = R.id.iv_indoor_exercise_arrow;
                        AppCompatImageView appCompatImageView4 = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                        if (appCompatImageView4 != null) {
                            i = R.id.iv_morning_running;
                            AppCompatImageView appCompatImageView5 = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                            if (appCompatImageView5 != null) {
                                i = R.id.iv_morning_running_arrow;
                                AppCompatImageView appCompatImageView6 = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                                if (appCompatImageView6 != null) {
                                    i = R.id.iv_outdoor_running;
                                    AppCompatImageView appCompatImageView7 = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                                    if (appCompatImageView7 != null) {
                                        i = R.id.iv_outdoor_running_arrow;
                                        AppCompatImageView appCompatImageView8 = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                                        if (appCompatImageView8 != null) {
                                            i = R.id.layout_ai_sport;
                                            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                            if (constraintLayout != null) {
                                                i = R.id.layout_indoor_exercise;
                                                ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                if (constraintLayout2 != null) {
                                                    i = R.id.layout_morning_running;
                                                    ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                    if (constraintLayout3 != null) {
                                                        i = R.id.layout_outdoor_running;
                                                        ConstraintLayout constraintLayout4 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                        if (constraintLayout4 != null) {
                                                            i = R.id.tv_ai_sport_unit;
                                                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView != null) {
                                                                i = R.id.tv_indoor_exercise;
                                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                if (textView2 != null) {
                                                                    i = R.id.tv_indoor_exercise_unit;
                                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (textView3 != null) {
                                                                        i = R.id.tv_morning_running;
                                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                        if (textView4 != null) {
                                                                            i = R.id.tv_morning_running_unit;
                                                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                            if (textView5 != null) {
                                                                                i = R.id.tv_outdoor_running;
                                                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                if (textView6 != null) {
                                                                                    i = R.id.tv_outdoor_running_unit;
                                                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                    if (textView7 != null) {
                                                                                        return new DialogSemesterTargetBinding((ConstraintLayout) rootView, imageView, findChildViewById, appCompatImageView, appCompatImageView2, appCompatImageView3, appCompatImageView4, appCompatImageView5, appCompatImageView6, appCompatImageView7, appCompatImageView8, constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4, textView, textView2, textView3, textView4, textView5, textView6, textView7);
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
    public static DialogSemesterTargetBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static DialogSemesterTargetBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_semester_target, parent, false);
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
