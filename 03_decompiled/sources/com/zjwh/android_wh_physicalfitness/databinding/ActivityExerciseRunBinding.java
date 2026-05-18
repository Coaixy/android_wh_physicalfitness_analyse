package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityExerciseRunBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout bodyLayout;

    @NonNull
    public final NewRunOperateButton btnRunFinish;

    @NonNull
    public final NewRunOperateButton btnRunKeep;

    @NonNull
    public final NewRunOperateButton btnRunPause;

    @NonNull
    public final Guideline guideLine;

    @NonNull
    public final Guideline guideLineBottom;

    @NonNull
    public final Guideline guideLineTop;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final ImageButton runLockBtn;

    @NonNull
    public final FrameLayout runLockBtnLayout;

    @NonNull
    public final FrameLayout runLockTransparentLayout;

    @NonNull
    public final NewRunOperateButton runUnLockView;

    @NonNull
    public final TextView tvStep;

    @NonNull
    public final TextView tvTime;

    @NonNull
    public final FrameLayout videoLayout;

    private ActivityExerciseRunBinding(@NonNull LinearLayout rootView, @NonNull ConstraintLayout bodyLayout, @NonNull NewRunOperateButton btnRunFinish, @NonNull NewRunOperateButton btnRunKeep, @NonNull NewRunOperateButton btnRunPause, @NonNull Guideline guideLine, @NonNull Guideline guideLineBottom, @NonNull Guideline guideLineTop, @NonNull ImageButton runLockBtn, @NonNull FrameLayout runLockBtnLayout, @NonNull FrameLayout runLockTransparentLayout, @NonNull NewRunOperateButton runUnLockView, @NonNull TextView tvStep, @NonNull TextView tvTime, @NonNull FrameLayout videoLayout) {
        this.rootView = rootView;
        this.bodyLayout = bodyLayout;
        this.btnRunFinish = btnRunFinish;
        this.btnRunKeep = btnRunKeep;
        this.btnRunPause = btnRunPause;
        this.guideLine = guideLine;
        this.guideLineBottom = guideLineBottom;
        this.guideLineTop = guideLineTop;
        this.runLockBtn = runLockBtn;
        this.runLockBtnLayout = runLockBtnLayout;
        this.runLockTransparentLayout = runLockTransparentLayout;
        this.runUnLockView = runUnLockView;
        this.tvStep = tvStep;
        this.tvTime = tvTime;
        this.videoLayout = videoLayout;
    }

    @NonNull
    public static ActivityExerciseRunBinding bind(@NonNull View rootView) {
        int i = R.id.bodyLayout;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
        if (constraintLayout != null) {
            i = R.id.btnRunFinish;
            NewRunOperateButton newRunOperateButton = (NewRunOperateButton) ViewBindings.findChildViewById(rootView, i);
            if (newRunOperateButton != null) {
                i = R.id.btnRunKeep;
                NewRunOperateButton newRunOperateButton2 = (NewRunOperateButton) ViewBindings.findChildViewById(rootView, i);
                if (newRunOperateButton2 != null) {
                    i = R.id.btnRunPause;
                    NewRunOperateButton newRunOperateButton3 = (NewRunOperateButton) ViewBindings.findChildViewById(rootView, i);
                    if (newRunOperateButton3 != null) {
                        i = R.id.guideLine;
                        Guideline guideline = (Guideline) ViewBindings.findChildViewById(rootView, i);
                        if (guideline != null) {
                            i = R.id.guideLineBottom;
                            Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(rootView, i);
                            if (guideline2 != null) {
                                i = R.id.guideLineTop;
                                Guideline guideline3 = (Guideline) ViewBindings.findChildViewById(rootView, i);
                                if (guideline3 != null) {
                                    i = R.id.run_lock_btn;
                                    ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, i);
                                    if (imageButton != null) {
                                        i = R.id.run_lock_btn_layout;
                                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                                        if (frameLayout != null) {
                                            i = R.id.runLockTransparentLayout;
                                            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                                            if (frameLayout2 != null) {
                                                i = R.id.runUnLockView;
                                                NewRunOperateButton newRunOperateButton4 = (NewRunOperateButton) ViewBindings.findChildViewById(rootView, i);
                                                if (newRunOperateButton4 != null) {
                                                    i = R.id.tvStep;
                                                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView != null) {
                                                        i = R.id.tvTime;
                                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView2 != null) {
                                                            i = R.id.videoLayout;
                                                            FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                                                            if (frameLayout3 != null) {
                                                                return new ActivityExerciseRunBinding((LinearLayout) rootView, constraintLayout, newRunOperateButton, newRunOperateButton2, newRunOperateButton3, guideline, guideline2, guideline3, imageButton, frameLayout, frameLayout2, newRunOperateButton4, textView, textView2, frameLayout3);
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
    public static ActivityExerciseRunBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityExerciseRunBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_exercise_run, parent, false);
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
