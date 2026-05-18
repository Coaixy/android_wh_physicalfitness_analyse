package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.progress.CircleProgressBar;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class DialogSportRingBinding implements ViewBinding {

    @NonNull
    public final ImageView dialogClose;

    @NonNull
    public final View dialogGrabber;

    @NonNull
    public final ConstraintLayout layoutIndoorExercise;

    @NonNull
    public final ConstraintLayout layoutMorningRunning;

    @NonNull
    public final ConstraintLayout layoutOutdoorRunning;

    @NonNull
    public final CircleProgressBar progressIndoorExercise;

    @NonNull
    public final CircleProgressBar progressMorningRunning;

    @NonNull
    public final CircleProgressBar progressOutdoorRunning;

    @NonNull
    public final LinearLayout recordsContainer;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tvIndoorExercise;

    @NonNull
    public final TextView tvMorningRunning;

    @NonNull
    public final TextView tvOutdoorRunning;

    private DialogSportRingBinding(@NonNull ConstraintLayout rootView, @NonNull ImageView dialogClose, @NonNull View dialogGrabber, @NonNull ConstraintLayout layoutIndoorExercise, @NonNull ConstraintLayout layoutMorningRunning, @NonNull ConstraintLayout layoutOutdoorRunning, @NonNull CircleProgressBar progressIndoorExercise, @NonNull CircleProgressBar progressMorningRunning, @NonNull CircleProgressBar progressOutdoorRunning, @NonNull LinearLayout recordsContainer, @NonNull TextView tvIndoorExercise, @NonNull TextView tvMorningRunning, @NonNull TextView tvOutdoorRunning) {
        this.rootView = rootView;
        this.dialogClose = dialogClose;
        this.dialogGrabber = dialogGrabber;
        this.layoutIndoorExercise = layoutIndoorExercise;
        this.layoutMorningRunning = layoutMorningRunning;
        this.layoutOutdoorRunning = layoutOutdoorRunning;
        this.progressIndoorExercise = progressIndoorExercise;
        this.progressMorningRunning = progressMorningRunning;
        this.progressOutdoorRunning = progressOutdoorRunning;
        this.recordsContainer = recordsContainer;
        this.tvIndoorExercise = tvIndoorExercise;
        this.tvMorningRunning = tvMorningRunning;
        this.tvOutdoorRunning = tvOutdoorRunning;
    }

    @NonNull
    public static DialogSportRingBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.dialog_close;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.dialog_grabber))) != null) {
            i = R.id.layout_indoor_exercise;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
            if (constraintLayout != null) {
                i = R.id.layout_morning_running;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                if (constraintLayout2 != null) {
                    i = R.id.layout_outdoor_running;
                    ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                    if (constraintLayout3 != null) {
                        i = R.id.progress_indoor_exercise;
                        CircleProgressBar circleProgressBar = (CircleProgressBar) ViewBindings.findChildViewById(rootView, i);
                        if (circleProgressBar != null) {
                            i = R.id.progress_morning_running;
                            CircleProgressBar circleProgressBar2 = (CircleProgressBar) ViewBindings.findChildViewById(rootView, i);
                            if (circleProgressBar2 != null) {
                                i = R.id.progress_outdoor_running;
                                CircleProgressBar circleProgressBar3 = (CircleProgressBar) ViewBindings.findChildViewById(rootView, i);
                                if (circleProgressBar3 != null) {
                                    i = R.id.records_container;
                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                    if (linearLayout != null) {
                                        i = R.id.tv_indoor_exercise;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView != null) {
                                            i = R.id.tv_morning_running;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView2 != null) {
                                                i = R.id.tv_outdoor_running;
                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView3 != null) {
                                                    return new DialogSportRingBinding((ConstraintLayout) rootView, imageView, findChildViewById, constraintLayout, constraintLayout2, constraintLayout3, circleProgressBar, circleProgressBar2, circleProgressBar3, linearLayout, textView, textView2, textView3);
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
    public static DialogSportRingBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static DialogSportRingBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_sport_ring, parent, false);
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
