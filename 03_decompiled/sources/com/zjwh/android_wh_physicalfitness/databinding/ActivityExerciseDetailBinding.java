package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.TextViewDrawable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityExerciseDetailBinding implements ViewBinding {

    @NonNull
    public final CardView cardDataLayout;

    @NonNull
    public final CardView cardImage;

    @NonNull
    public final TextView cardInfo;

    @NonNull
    public final TextView ivComplete;

    @NonNull
    public final ImageView ivPunched;

    @NonNull
    public final LinearLayout layoutDefault;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView tvAddress;

    @NonNull
    public final TextView tvImageViewLabel;

    @NonNull
    public final TextViewDrawable tvPunchedTime;

    @NonNull
    public final TextView tvStartTime;

    @NonNull
    public final TextView tvStatus;

    @NonNull
    public final TextView tvStep;

    @NonNull
    public final TextView tvStepLabel;

    @NonNull
    public final TextView tvTime;

    @NonNull
    public final TextView tvTimeLabel;

    private ActivityExerciseDetailBinding(@NonNull LinearLayout rootView, @NonNull CardView cardDataLayout, @NonNull CardView cardImage, @NonNull TextView cardInfo, @NonNull TextView ivComplete, @NonNull ImageView ivPunched, @NonNull LinearLayout layoutDefault, @NonNull TextView tvAddress, @NonNull TextView tvImageViewLabel, @NonNull TextViewDrawable tvPunchedTime, @NonNull TextView tvStartTime, @NonNull TextView tvStatus, @NonNull TextView tvStep, @NonNull TextView tvStepLabel, @NonNull TextView tvTime, @NonNull TextView tvTimeLabel) {
        this.rootView = rootView;
        this.cardDataLayout = cardDataLayout;
        this.cardImage = cardImage;
        this.cardInfo = cardInfo;
        this.ivComplete = ivComplete;
        this.ivPunched = ivPunched;
        this.layoutDefault = layoutDefault;
        this.tvAddress = tvAddress;
        this.tvImageViewLabel = tvImageViewLabel;
        this.tvPunchedTime = tvPunchedTime;
        this.tvStartTime = tvStartTime;
        this.tvStatus = tvStatus;
        this.tvStep = tvStep;
        this.tvStepLabel = tvStepLabel;
        this.tvTime = tvTime;
        this.tvTimeLabel = tvTimeLabel;
    }

    @NonNull
    public static ActivityExerciseDetailBinding bind(@NonNull View rootView) {
        int i = R.id.card_data_layout;
        CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, i);
        if (cardView != null) {
            i = R.id.card_image;
            CardView cardView2 = (CardView) ViewBindings.findChildViewById(rootView, i);
            if (cardView2 != null) {
                i = R.id.card_info;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.ivComplete;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.ivPunched;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                        if (imageView != null) {
                            i = R.id.layoutDefault;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                            if (linearLayout != null) {
                                i = R.id.tvAddress;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView3 != null) {
                                    i = R.id.tvImageViewLabel;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView4 != null) {
                                        i = R.id.tvPunchedTime;
                                        TextViewDrawable textViewDrawable = (TextViewDrawable) ViewBindings.findChildViewById(rootView, i);
                                        if (textViewDrawable != null) {
                                            i = R.id.tvStartTime;
                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView5 != null) {
                                                i = R.id.tvStatus;
                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView6 != null) {
                                                    i = R.id.tvStep;
                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView7 != null) {
                                                        i = R.id.tvStepLabel;
                                                        TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView8 != null) {
                                                            i = R.id.tvTime;
                                                            TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView9 != null) {
                                                                i = R.id.tvTimeLabel;
                                                                TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                if (textView10 != null) {
                                                                    return new ActivityExerciseDetailBinding((LinearLayout) rootView, cardView, cardView2, textView, textView2, imageView, linearLayout, textView3, textView4, textViewDrawable, textView5, textView6, textView7, textView8, textView9, textView10);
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
    public static ActivityExerciseDetailBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityExerciseDetailBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_exercise_detail, parent, false);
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
