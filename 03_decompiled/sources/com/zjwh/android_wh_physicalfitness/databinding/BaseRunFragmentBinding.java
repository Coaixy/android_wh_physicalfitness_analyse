package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.utils.map.WHMapView;
import com.zjwh.android_wh_physicalfitness.view.TextViewDrawable;
import com.zjwh.android_wh_physicalfitness.view.progress.NewRunOperateButton;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class BaseRunFragmentBinding implements ViewBinding {

    @NonNull
    public final ImageView PauseAnimation;

    @NonNull
    public final NestedScrollView bottomSheet;

    @NonNull
    public final ConstraintLayout cardDataLayout;

    @NonNull
    public final AppCompatImageView faceErrorClose;

    @NonNull
    public final ConstraintLayout faceErrorLayout;

    @NonNull
    public final Guideline guideLine;

    @NonNull
    public final Guideline guideLineLeft;

    @NonNull
    public final Guideline guideLineRight;

    @NonNull
    public final TextView layoutOutArea;

    @NonNull
    public final LinearLayout layoutRunGoalPace;

    @NonNull
    public final LinearLayout llPause;

    @NonNull
    public final AppCompatImageView maxDrawer;

    @NonNull
    public final ConstraintLayout maxInfo;

    @NonNull
    public final AppCompatImageView mixDrawer;

    @NonNull
    public final ConstraintLayout mixInfo;

    @NonNull
    public final WHMapView mvMap;

    @NonNull
    public final LinearLayout myRunningGoal;

    @NonNull
    public final TextView nextPassTip;

    @NonNull
    public final ConstraintLayout passFivePointLayout;

    @NonNull
    public final TextView passIconTip;

    @NonNull
    private final CoordinatorLayout rootView;

    @NonNull
    public final NewRunOperateButton runFinish;

    @NonNull
    public final ProgressBar runGoalProgressBar;

    @NonNull
    public final ImageView runGpsStrength;

    @NonNull
    public final TextView runGpsTip;

    @NonNull
    public final NewRunOperateButton runKeep;

    @NonNull
    public final ImageButton runLockBtn;

    @NonNull
    public final TextView runNumUnit;

    @NonNull
    public final TextView runNumUnit2;

    @NonNull
    public final NewRunOperateButton runPause;

    @NonNull
    public final TextView runRandomFiveNumber;

    @NonNull
    public final Group runRandomGroup;

    @NonNull
    public final TextView runSequenceFiveNumber;

    @NonNull
    public final NewRunOperateButton runUnlockView;

    @NonNull
    public final TextView runUserId;

    @NonNull
    public final AppCompatImageView sportMusic;

    @NonNull
    public final TextView sportMusicTip;

    @NonNull
    public final View title;

    @NonNull
    public final TextView tvConsume2;

    @NonNull
    public final TextView tvConsumeLabel2;

    @NonNull
    public final TextView tvPassPoint;

    @NonNull
    public final TextViewDrawable tvPause;

    @NonNull
    public final TextView tvRandomPassPoint;

    @NonNull
    public final TextView tvRunGoalAvgPace;

    @NonNull
    public final TextView tvRunGoalFastestPace;

    @NonNull
    public final TextView tvRunGoalProgress;

    @NonNull
    public final TextView tvRunGoalRemaining;

    @NonNull
    public final TextView tvRunGoalTitle;

    @NonNull
    public final TextView tvSpeed;

    @NonNull
    public final TextView tvSpeed2;

    @NonNull
    public final TextView tvSpeedLabel;

    @NonNull
    public final TextView tvSpeedLabel2;

    @NonNull
    public final TextView tvStepAvg;

    @NonNull
    public final TextView tvStepAvg2;

    @NonNull
    public final TextView tvStepAvgLabel;

    @NonNull
    public final TextView tvStepAvgLabel2;

    @NonNull
    public final TextView tvTarget;

    @NonNull
    public final TextView tvValidDistance;

    @NonNull
    public final TextView tvValidDistance2;

    @NonNull
    public final TextView tvValidTime;

    @NonNull
    public final TextView tvValidTimeLabel;

    private BaseRunFragmentBinding(@NonNull CoordinatorLayout rootView, @NonNull ImageView PauseAnimation, @NonNull NestedScrollView bottomSheet, @NonNull ConstraintLayout cardDataLayout, @NonNull AppCompatImageView faceErrorClose, @NonNull ConstraintLayout faceErrorLayout, @NonNull Guideline guideLine, @NonNull Guideline guideLineLeft, @NonNull Guideline guideLineRight, @NonNull TextView layoutOutArea, @NonNull LinearLayout layoutRunGoalPace, @NonNull LinearLayout llPause, @NonNull AppCompatImageView maxDrawer, @NonNull ConstraintLayout maxInfo, @NonNull AppCompatImageView mixDrawer, @NonNull ConstraintLayout mixInfo, @NonNull WHMapView mvMap, @NonNull LinearLayout myRunningGoal, @NonNull TextView nextPassTip, @NonNull ConstraintLayout passFivePointLayout, @NonNull TextView passIconTip, @NonNull NewRunOperateButton runFinish, @NonNull ProgressBar runGoalProgressBar, @NonNull ImageView runGpsStrength, @NonNull TextView runGpsTip, @NonNull NewRunOperateButton runKeep, @NonNull ImageButton runLockBtn, @NonNull TextView runNumUnit, @NonNull TextView runNumUnit2, @NonNull NewRunOperateButton runPause, @NonNull TextView runRandomFiveNumber, @NonNull Group runRandomGroup, @NonNull TextView runSequenceFiveNumber, @NonNull NewRunOperateButton runUnlockView, @NonNull TextView runUserId, @NonNull AppCompatImageView sportMusic, @NonNull TextView sportMusicTip, @NonNull View title, @NonNull TextView tvConsume2, @NonNull TextView tvConsumeLabel2, @NonNull TextView tvPassPoint, @NonNull TextViewDrawable tvPause, @NonNull TextView tvRandomPassPoint, @NonNull TextView tvRunGoalAvgPace, @NonNull TextView tvRunGoalFastestPace, @NonNull TextView tvRunGoalProgress, @NonNull TextView tvRunGoalRemaining, @NonNull TextView tvRunGoalTitle, @NonNull TextView tvSpeed, @NonNull TextView tvSpeed2, @NonNull TextView tvSpeedLabel, @NonNull TextView tvSpeedLabel2, @NonNull TextView tvStepAvg, @NonNull TextView tvStepAvg2, @NonNull TextView tvStepAvgLabel, @NonNull TextView tvStepAvgLabel2, @NonNull TextView tvTarget, @NonNull TextView tvValidDistance, @NonNull TextView tvValidDistance2, @NonNull TextView tvValidTime, @NonNull TextView tvValidTimeLabel) {
        this.rootView = rootView;
        this.PauseAnimation = PauseAnimation;
        this.bottomSheet = bottomSheet;
        this.cardDataLayout = cardDataLayout;
        this.faceErrorClose = faceErrorClose;
        this.faceErrorLayout = faceErrorLayout;
        this.guideLine = guideLine;
        this.guideLineLeft = guideLineLeft;
        this.guideLineRight = guideLineRight;
        this.layoutOutArea = layoutOutArea;
        this.layoutRunGoalPace = layoutRunGoalPace;
        this.llPause = llPause;
        this.maxDrawer = maxDrawer;
        this.maxInfo = maxInfo;
        this.mixDrawer = mixDrawer;
        this.mixInfo = mixInfo;
        this.mvMap = mvMap;
        this.myRunningGoal = myRunningGoal;
        this.nextPassTip = nextPassTip;
        this.passFivePointLayout = passFivePointLayout;
        this.passIconTip = passIconTip;
        this.runFinish = runFinish;
        this.runGoalProgressBar = runGoalProgressBar;
        this.runGpsStrength = runGpsStrength;
        this.runGpsTip = runGpsTip;
        this.runKeep = runKeep;
        this.runLockBtn = runLockBtn;
        this.runNumUnit = runNumUnit;
        this.runNumUnit2 = runNumUnit2;
        this.runPause = runPause;
        this.runRandomFiveNumber = runRandomFiveNumber;
        this.runRandomGroup = runRandomGroup;
        this.runSequenceFiveNumber = runSequenceFiveNumber;
        this.runUnlockView = runUnlockView;
        this.runUserId = runUserId;
        this.sportMusic = sportMusic;
        this.sportMusicTip = sportMusicTip;
        this.title = title;
        this.tvConsume2 = tvConsume2;
        this.tvConsumeLabel2 = tvConsumeLabel2;
        this.tvPassPoint = tvPassPoint;
        this.tvPause = tvPause;
        this.tvRandomPassPoint = tvRandomPassPoint;
        this.tvRunGoalAvgPace = tvRunGoalAvgPace;
        this.tvRunGoalFastestPace = tvRunGoalFastestPace;
        this.tvRunGoalProgress = tvRunGoalProgress;
        this.tvRunGoalRemaining = tvRunGoalRemaining;
        this.tvRunGoalTitle = tvRunGoalTitle;
        this.tvSpeed = tvSpeed;
        this.tvSpeed2 = tvSpeed2;
        this.tvSpeedLabel = tvSpeedLabel;
        this.tvSpeedLabel2 = tvSpeedLabel2;
        this.tvStepAvg = tvStepAvg;
        this.tvStepAvg2 = tvStepAvg2;
        this.tvStepAvgLabel = tvStepAvgLabel;
        this.tvStepAvgLabel2 = tvStepAvgLabel2;
        this.tvTarget = tvTarget;
        this.tvValidDistance = tvValidDistance;
        this.tvValidDistance2 = tvValidDistance2;
        this.tvValidTime = tvValidTime;
        this.tvValidTimeLabel = tvValidTimeLabel;
    }

    @NonNull
    public static BaseRunFragmentBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.PauseAnimation;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.bottom_sheet;
            NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(rootView, i);
            if (nestedScrollView != null) {
                i = R.id.card_data_layout;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                if (constraintLayout != null) {
                    i = R.id.face_error_close;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                    if (appCompatImageView != null) {
                        i = R.id.face_error_layout;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                        if (constraintLayout2 != null) {
                            i = R.id.guideLine;
                            Guideline guideline = (Guideline) ViewBindings.findChildViewById(rootView, i);
                            if (guideline != null) {
                                i = R.id.guideLineLeft;
                                Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(rootView, i);
                                if (guideline2 != null) {
                                    i = R.id.guideLineRight;
                                    Guideline guideline3 = (Guideline) ViewBindings.findChildViewById(rootView, i);
                                    if (guideline3 != null) {
                                        i = R.id.layoutOutArea;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView != null) {
                                            i = R.id.layout_run_goal_pace;
                                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                            if (linearLayout != null) {
                                                i = R.id.llPause;
                                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                if (linearLayout2 != null) {
                                                    i = R.id.maxDrawer;
                                                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                                                    if (appCompatImageView2 != null) {
                                                        i = R.id.maxInfo;
                                                        ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                        if (constraintLayout3 != null) {
                                                            i = R.id.mixDrawer;
                                                            AppCompatImageView appCompatImageView3 = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                                                            if (appCompatImageView3 != null) {
                                                                i = R.id.mixInfo;
                                                                ConstraintLayout constraintLayout4 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                                if (constraintLayout4 != null) {
                                                                    i = R.id.mv_map;
                                                                    WHMapView wHMapView = (WHMapView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (wHMapView != null) {
                                                                        i = R.id.my_running_goal;
                                                                        LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                                        if (linearLayout3 != null) {
                                                                            i = R.id.next_pass_tip;
                                                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                            if (textView2 != null) {
                                                                                i = R.id.pass_five_point_layout;
                                                                                ConstraintLayout constraintLayout5 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                if (constraintLayout5 != null) {
                                                                                    i = R.id.pass_icon_tip;
                                                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                    if (textView3 != null) {
                                                                                        i = R.id.run_finish;
                                                                                        NewRunOperateButton newRunOperateButton = (NewRunOperateButton) ViewBindings.findChildViewById(rootView, i);
                                                                                        if (newRunOperateButton != null) {
                                                                                            i = R.id.run_goal_progress_bar;
                                                                                            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, i);
                                                                                            if (progressBar != null) {
                                                                                                i = R.id.run_gps_strength;
                                                                                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                                                                if (imageView2 != null) {
                                                                                                    i = R.id.run_gps_tip;
                                                                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                    if (textView4 != null) {
                                                                                                        i = R.id.run_keep;
                                                                                                        NewRunOperateButton newRunOperateButton2 = (NewRunOperateButton) ViewBindings.findChildViewById(rootView, i);
                                                                                                        if (newRunOperateButton2 != null) {
                                                                                                            i = R.id.run_lock_btn;
                                                                                                            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, i);
                                                                                                            if (imageButton != null) {
                                                                                                                i = R.id.runNumUnit;
                                                                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                if (textView5 != null) {
                                                                                                                    i = R.id.runNumUnit2;
                                                                                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                    if (textView6 != null) {
                                                                                                                        i = R.id.run_pause;
                                                                                                                        NewRunOperateButton newRunOperateButton3 = (NewRunOperateButton) ViewBindings.findChildViewById(rootView, i);
                                                                                                                        if (newRunOperateButton3 != null) {
                                                                                                                            i = R.id.run_random_five_number;
                                                                                                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                            if (textView7 != null) {
                                                                                                                                i = R.id.run_random_group;
                                                                                                                                Group group = (Group) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                if (group != null) {
                                                                                                                                    i = R.id.run_sequence_five_number;
                                                                                                                                    TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                    if (textView8 != null) {
                                                                                                                                        i = R.id.run_unlock_view;
                                                                                                                                        NewRunOperateButton newRunOperateButton4 = (NewRunOperateButton) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                        if (newRunOperateButton4 != null) {
                                                                                                                                            i = R.id.run_user_id;
                                                                                                                                            TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                            if (textView9 != null) {
                                                                                                                                                i = R.id.sport_music;
                                                                                                                                                AppCompatImageView appCompatImageView4 = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                if (appCompatImageView4 != null) {
                                                                                                                                                    i = R.id.sport_music_tip;
                                                                                                                                                    TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                    if (textView10 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.title))) != null) {
                                                                                                                                                        i = R.id.tvConsume2;
                                                                                                                                                        TextView textView11 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                        if (textView11 != null) {
                                                                                                                                                            i = R.id.tvConsumeLabel2;
                                                                                                                                                            TextView textView12 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                            if (textView12 != null) {
                                                                                                                                                                i = R.id.tvPassPoint;
                                                                                                                                                                TextView textView13 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                if (textView13 != null) {
                                                                                                                                                                    i = R.id.tvPause;
                                                                                                                                                                    TextViewDrawable textViewDrawable = (TextViewDrawable) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                    if (textViewDrawable != null) {
                                                                                                                                                                        i = R.id.tvRandomPassPoint;
                                                                                                                                                                        TextView textView14 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                        if (textView14 != null) {
                                                                                                                                                                            i = R.id.tv_run_goal_avg_pace;
                                                                                                                                                                            TextView textView15 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                            if (textView15 != null) {
                                                                                                                                                                                i = R.id.tv_run_goal_fastest_pace;
                                                                                                                                                                                TextView textView16 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                if (textView16 != null) {
                                                                                                                                                                                    i = R.id.tv_run_goal_progress;
                                                                                                                                                                                    TextView textView17 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                    if (textView17 != null) {
                                                                                                                                                                                        i = R.id.tv_run_goal_remaining;
                                                                                                                                                                                        TextView textView18 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                        if (textView18 != null) {
                                                                                                                                                                                            i = R.id.tv_run_goal_title;
                                                                                                                                                                                            TextView textView19 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                            if (textView19 != null) {
                                                                                                                                                                                                i = R.id.tvSpeed;
                                                                                                                                                                                                TextView textView20 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                if (textView20 != null) {
                                                                                                                                                                                                    i = R.id.tvSpeed2;
                                                                                                                                                                                                    TextView textView21 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                    if (textView21 != null) {
                                                                                                                                                                                                        i = R.id.tvSpeedLabel;
                                                                                                                                                                                                        TextView textView22 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                        if (textView22 != null) {
                                                                                                                                                                                                            i = R.id.tvSpeedLabel2;
                                                                                                                                                                                                            TextView textView23 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                            if (textView23 != null) {
                                                                                                                                                                                                                i = R.id.tvStepAvg;
                                                                                                                                                                                                                TextView textView24 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                if (textView24 != null) {
                                                                                                                                                                                                                    i = R.id.tvStepAvg2;
                                                                                                                                                                                                                    TextView textView25 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                    if (textView25 != null) {
                                                                                                                                                                                                                        i = R.id.tvStepAvgLabel;
                                                                                                                                                                                                                        TextView textView26 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                        if (textView26 != null) {
                                                                                                                                                                                                                            i = R.id.tvStepAvgLabel2;
                                                                                                                                                                                                                            TextView textView27 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                            if (textView27 != null) {
                                                                                                                                                                                                                                i = R.id.tvTarget;
                                                                                                                                                                                                                                TextView textView28 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                                if (textView28 != null) {
                                                                                                                                                                                                                                    i = R.id.tvValidDistance;
                                                                                                                                                                                                                                    TextView textView29 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                                    if (textView29 != null) {
                                                                                                                                                                                                                                        i = R.id.tvValidDistance2;
                                                                                                                                                                                                                                        TextView textView30 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                                        if (textView30 != null) {
                                                                                                                                                                                                                                            i = R.id.tvValidTime;
                                                                                                                                                                                                                                            TextView textView31 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                                            if (textView31 != null) {
                                                                                                                                                                                                                                                i = R.id.tvValidTimeLabel;
                                                                                                                                                                                                                                                TextView textView32 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                                                if (textView32 != null) {
                                                                                                                                                                                                                                                    return new BaseRunFragmentBinding((CoordinatorLayout) rootView, imageView, nestedScrollView, constraintLayout, appCompatImageView, constraintLayout2, guideline, guideline2, guideline3, textView, linearLayout, linearLayout2, appCompatImageView2, constraintLayout3, appCompatImageView3, constraintLayout4, wHMapView, linearLayout3, textView2, constraintLayout5, textView3, newRunOperateButton, progressBar, imageView2, textView4, newRunOperateButton2, imageButton, textView5, textView6, newRunOperateButton3, textView7, group, textView8, newRunOperateButton4, textView9, appCompatImageView4, textView10, findChildViewById, textView11, textView12, textView13, textViewDrawable, textView14, textView15, textView16, textView17, textView18, textView19, textView20, textView21, textView22, textView23, textView24, textView25, textView26, textView27, textView28, textView29, textView30, textView31, textView32);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static BaseRunFragmentBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static BaseRunFragmentBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.base_run_fragment, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public CoordinatorLayout getRoot() {
        return this.rootView;
    }
}
