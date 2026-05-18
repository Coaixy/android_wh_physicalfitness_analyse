package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.TextViewDrawable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ExerciseRecordCompleteListItemBinding implements ViewBinding {

    @NonNull
    public final ImageView addPhotoTv;

    @NonNull
    public final TextView bottomView;

    @NonNull
    public final CardView cardView;

    @NonNull
    public final ConstraintLayout cllayout;

    @NonNull
    public final ImageView imageView;

    @NonNull
    public final ConstraintLayout itemDataLayout;

    @NonNull
    public final ImageView itemThemeImg;

    @NonNull
    public final ConstraintLayout itemTopDataView;

    @NonNull
    public final View itemTopView;

    @NonNull
    public final TextView ivComplete;

    @NonNull
    public final ImageView ivNode;

    @NonNull
    public final CardView layoutUploadImg;

    @NonNull
    public final View line;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tvBecameInvalid;

    @NonNull
    public final TextViewDrawable tvCheckDetail;

    @NonNull
    public final TextView tvLocation;

    @NonNull
    public final TextView tvPunchedTime;

    @NonNull
    public final TextView tvPunchedTimeLabel;

    @NonNull
    public final TextView tvReUpload;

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

    private ExerciseRecordCompleteListItemBinding(@NonNull ConstraintLayout rootView, @NonNull ImageView addPhotoTv, @NonNull TextView bottomView, @NonNull CardView cardView, @NonNull ConstraintLayout cllayout, @NonNull ImageView imageView, @NonNull ConstraintLayout itemDataLayout, @NonNull ImageView itemThemeImg, @NonNull ConstraintLayout itemTopDataView, @NonNull View itemTopView, @NonNull TextView ivComplete, @NonNull ImageView ivNode, @NonNull CardView layoutUploadImg, @NonNull View line, @NonNull TextView tvBecameInvalid, @NonNull TextViewDrawable tvCheckDetail, @NonNull TextView tvLocation, @NonNull TextView tvPunchedTime, @NonNull TextView tvPunchedTimeLabel, @NonNull TextView tvReUpload, @NonNull TextView tvStartTime, @NonNull TextView tvStatus, @NonNull TextView tvStep, @NonNull TextView tvStepLabel, @NonNull TextView tvTime, @NonNull TextView tvTimeLabel) {
        this.rootView = rootView;
        this.addPhotoTv = addPhotoTv;
        this.bottomView = bottomView;
        this.cardView = cardView;
        this.cllayout = cllayout;
        this.imageView = imageView;
        this.itemDataLayout = itemDataLayout;
        this.itemThemeImg = itemThemeImg;
        this.itemTopDataView = itemTopDataView;
        this.itemTopView = itemTopView;
        this.ivComplete = ivComplete;
        this.ivNode = ivNode;
        this.layoutUploadImg = layoutUploadImg;
        this.line = line;
        this.tvBecameInvalid = tvBecameInvalid;
        this.tvCheckDetail = tvCheckDetail;
        this.tvLocation = tvLocation;
        this.tvPunchedTime = tvPunchedTime;
        this.tvPunchedTimeLabel = tvPunchedTimeLabel;
        this.tvReUpload = tvReUpload;
        this.tvStartTime = tvStartTime;
        this.tvStatus = tvStatus;
        this.tvStep = tvStep;
        this.tvStepLabel = tvStepLabel;
        this.tvTime = tvTime;
        this.tvTimeLabel = tvTimeLabel;
    }

    @NonNull
    public static ExerciseRecordCompleteListItemBinding bind(@NonNull View rootView) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.add_photo_tv;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.bottom_view;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.cardView;
                CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, i);
                if (cardView != null) {
                    i = R.id.cllayout;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                    if (constraintLayout != null) {
                        i = R.id.imageView;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                        if (imageView2 != null) {
                            i = R.id.item_data_layout;
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                            if (constraintLayout2 != null) {
                                i = R.id.item_themeImg;
                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                if (imageView3 != null) {
                                    i = R.id.itemTopDataView;
                                    ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                    if (constraintLayout3 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.item_top_view))) != null) {
                                        i = R.id.ivComplete;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView2 != null) {
                                            i = R.id.iv_node;
                                            ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                            if (imageView4 != null) {
                                                i = R.id.layoutUploadImg;
                                                CardView cardView2 = (CardView) ViewBindings.findChildViewById(rootView, i);
                                                if (cardView2 != null && (findChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.line))) != null) {
                                                    i = R.id.tvBecameInvalid;
                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView3 != null) {
                                                        i = R.id.tvCheckDetail;
                                                        TextViewDrawable textViewDrawable = (TextViewDrawable) ViewBindings.findChildViewById(rootView, i);
                                                        if (textViewDrawable != null) {
                                                            i = R.id.tvLocation;
                                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView4 != null) {
                                                                i = R.id.tvPunchedTime;
                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                if (textView5 != null) {
                                                                    i = R.id.tvPunchedTimeLabel;
                                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (textView6 != null) {
                                                                        i = R.id.tvReUpload;
                                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                        if (textView7 != null) {
                                                                            i = R.id.tvStartTime;
                                                                            TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                            if (textView8 != null) {
                                                                                i = R.id.tvStatus;
                                                                                TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                if (textView9 != null) {
                                                                                    i = R.id.tvStep;
                                                                                    TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                    if (textView10 != null) {
                                                                                        i = R.id.tvStepLabel;
                                                                                        TextView textView11 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                        if (textView11 != null) {
                                                                                            i = R.id.tvTime;
                                                                                            TextView textView12 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                            if (textView12 != null) {
                                                                                                i = R.id.tvTimeLabel;
                                                                                                TextView textView13 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                if (textView13 != null) {
                                                                                                    return new ExerciseRecordCompleteListItemBinding((ConstraintLayout) rootView, imageView, textView, cardView, constraintLayout, imageView2, constraintLayout2, imageView3, constraintLayout3, findChildViewById, textView2, imageView4, cardView2, findChildViewById2, textView3, textViewDrawable, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13);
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
    public static ExerciseRecordCompleteListItemBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ExerciseRecordCompleteListItemBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.exercise_record_complete_list_item, parent, false);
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
