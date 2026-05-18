package com.life.humanaction.staisport.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.life.humanaction.staisport.R;
import com.life.humanaction.staisport.wigth.MyImageView;
import com.life.humanaction.staisport.wigth.ScoreTextView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class StAiLayoutCameraWorkingBinding implements ViewBinding {

    @NonNull
    public final TextView TvCompleteAndExit;

    @NonNull
    public final ProgressBar processBar;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final MyImageView scoreBg;

    @NonNull
    public final TextView tvChangeValue;

    @NonNull
    public final TextView tvEffectiveTime;

    @NonNull
    public final TextView tvFeedBackRemind;

    @NonNull
    public final ScoreTextView tvScore;

    @NonNull
    public final TextView tvTarget;

    @NonNull
    public final TextView tvTime;

    @NonNull
    public final View vAnimation;

    private StAiLayoutCameraWorkingBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ProgressBar progressBar, @NonNull MyImageView myImageView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull ScoreTextView scoreTextView, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull View view) {
        this.rootView = constraintLayout;
        this.TvCompleteAndExit = textView;
        this.processBar = progressBar;
        this.scoreBg = myImageView;
        this.tvChangeValue = textView2;
        this.tvEffectiveTime = textView3;
        this.tvFeedBackRemind = textView4;
        this.tvScore = scoreTextView;
        this.tvTarget = textView5;
        this.tvTime = textView6;
        this.vAnimation = view;
    }

    @NonNull
    public static StAiLayoutCameraWorkingBinding bind(@NonNull View view) {
        View findChildViewById;
        int i = R.id.TvCompleteAndExit;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.process_bar;
            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
            if (progressBar != null) {
                i = R.id.score_bg;
                MyImageView myImageView = (MyImageView) ViewBindings.findChildViewById(view, i);
                if (myImageView != null) {
                    i = R.id.tv_change_value;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.tv_effective_time;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView3 != null) {
                            i = R.id.tv_feed_back_remind;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView4 != null) {
                                i = R.id.tv_score;
                                ScoreTextView scoreTextView = (ScoreTextView) ViewBindings.findChildViewById(view, i);
                                if (scoreTextView != null) {
                                    i = R.id.tv_target;
                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView5 != null) {
                                        i = R.id.tv_time;
                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView6 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.v_animation))) != null) {
                                            return new StAiLayoutCameraWorkingBinding((ConstraintLayout) view, textView, progressBar, myImageView, textView2, textView3, textView4, scoreTextView, textView5, textView6, findChildViewById);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static StAiLayoutCameraWorkingBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static StAiLayoutCameraWorkingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.st_ai_layout_camera_working, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
