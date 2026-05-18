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
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityMachineDetailBinding implements ViewBinding {

    @NonNull
    public final View aiView;

    @NonNull
    public final View intervalView1;

    @NonNull
    public final View intervalView2;

    @NonNull
    public final ImageView ivSportType;

    @NonNull
    public final AppCompatImageView ivStatusVideoPause;

    @NonNull
    public final TextView photoTip;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final RecyclerView rvPhotoPlaybackInvalid;

    @NonNull
    public final RecyclerView rvVideoPlaybackInvalid;

    @NonNull
    public final TitleBar titleBar;

    @NonNull
    public final View topView;

    @NonNull
    public final TextView tvMode1;

    @NonNull
    public final TextView tvMode2;

    @NonNull
    public final TextView tvMode3;

    @NonNull
    public final TextView tvMode4;

    @NonNull
    public final TextView tvRating;

    @NonNull
    public final TextView tvRatingTip;

    @NonNull
    public final TextView tvScoreTip;

    @NonNull
    public final TextView tvSportTime;

    @NonNull
    public final TextView tvSportTimeTip;

    @NonNull
    public final TextView tvUpgradingSuggest;

    @NonNull
    public final TextView tvUpgradingSuggestContent;

    @NonNull
    public final TextView tvVideoPlaybackInvalidNum;

    @NonNull
    public final CardView upgradingSuggestCard;

    @NonNull
    public final ConstraintLayout upgradingSuggestLayout;

    @NonNull
    public final CardView videoCard;

    @NonNull
    public final ImageView videoPlay;

    @NonNull
    public final TextView videoTip;

    @NonNull
    public final View viewUpgradingSuggest;

    private ActivityMachineDetailBinding(@NonNull LinearLayout rootView, @NonNull View aiView, @NonNull View intervalView1, @NonNull View intervalView2, @NonNull ImageView ivSportType, @NonNull AppCompatImageView ivStatusVideoPause, @NonNull TextView photoTip, @NonNull RecyclerView rvPhotoPlaybackInvalid, @NonNull RecyclerView rvVideoPlaybackInvalid, @NonNull TitleBar titleBar, @NonNull View topView, @NonNull TextView tvMode1, @NonNull TextView tvMode2, @NonNull TextView tvMode3, @NonNull TextView tvMode4, @NonNull TextView tvRating, @NonNull TextView tvRatingTip, @NonNull TextView tvScoreTip, @NonNull TextView tvSportTime, @NonNull TextView tvSportTimeTip, @NonNull TextView tvUpgradingSuggest, @NonNull TextView tvUpgradingSuggestContent, @NonNull TextView tvVideoPlaybackInvalidNum, @NonNull CardView upgradingSuggestCard, @NonNull ConstraintLayout upgradingSuggestLayout, @NonNull CardView videoCard, @NonNull ImageView videoPlay, @NonNull TextView videoTip, @NonNull View viewUpgradingSuggest) {
        this.rootView = rootView;
        this.aiView = aiView;
        this.intervalView1 = intervalView1;
        this.intervalView2 = intervalView2;
        this.ivSportType = ivSportType;
        this.ivStatusVideoPause = ivStatusVideoPause;
        this.photoTip = photoTip;
        this.rvPhotoPlaybackInvalid = rvPhotoPlaybackInvalid;
        this.rvVideoPlaybackInvalid = rvVideoPlaybackInvalid;
        this.titleBar = titleBar;
        this.topView = topView;
        this.tvMode1 = tvMode1;
        this.tvMode2 = tvMode2;
        this.tvMode3 = tvMode3;
        this.tvMode4 = tvMode4;
        this.tvRating = tvRating;
        this.tvRatingTip = tvRatingTip;
        this.tvScoreTip = tvScoreTip;
        this.tvSportTime = tvSportTime;
        this.tvSportTimeTip = tvSportTimeTip;
        this.tvUpgradingSuggest = tvUpgradingSuggest;
        this.tvUpgradingSuggestContent = tvUpgradingSuggestContent;
        this.tvVideoPlaybackInvalidNum = tvVideoPlaybackInvalidNum;
        this.upgradingSuggestCard = upgradingSuggestCard;
        this.upgradingSuggestLayout = upgradingSuggestLayout;
        this.videoCard = videoCard;
        this.videoPlay = videoPlay;
        this.videoTip = videoTip;
        this.viewUpgradingSuggest = viewUpgradingSuggest;
    }

    @NonNull
    public static ActivityMachineDetailBinding bind(@NonNull View rootView) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        View findChildViewById4;
        int i = R.id.ai_view;
        View findChildViewById5 = ViewBindings.findChildViewById(rootView, i);
        if (findChildViewById5 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.intervalView1))) != null && (findChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.intervalView2))) != null) {
            i = R.id.iv_sport_type;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.iv_status_video_pause;
                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                if (appCompatImageView != null) {
                    i = R.id.photo_tip;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.rv_photo_playback_invalid;
                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                        if (recyclerView != null) {
                            i = R.id.rv_video_playback_invalid;
                            RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                            if (recyclerView2 != null) {
                                i = R.id.title_bar;
                                TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                                if (titleBar != null && (findChildViewById3 = ViewBindings.findChildViewById(rootView, (i = R.id.top_view))) != null) {
                                    i = R.id.tvMode1;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView2 != null) {
                                        i = R.id.tvMode2;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView3 != null) {
                                            i = R.id.tvMode3;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView4 != null) {
                                                i = R.id.tvMode4;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView5 != null) {
                                                    i = R.id.tvRating;
                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView6 != null) {
                                                        i = R.id.tvRatingTip;
                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView7 != null) {
                                                            i = R.id.tvScoreTip;
                                                            TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView8 != null) {
                                                                i = R.id.tv_sport_time;
                                                                TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                if (textView9 != null) {
                                                                    i = R.id.tvSportTimeTip;
                                                                    TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (textView10 != null) {
                                                                        i = R.id.tv_upgradingSuggest;
                                                                        TextView textView11 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                        if (textView11 != null) {
                                                                            i = R.id.tv_upgradingSuggest_content;
                                                                            TextView textView12 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                            if (textView12 != null) {
                                                                                i = R.id.tv_video_playback_invalid_num;
                                                                                TextView textView13 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                if (textView13 != null) {
                                                                                    i = R.id.upgradingSuggest_card;
                                                                                    CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, i);
                                                                                    if (cardView != null) {
                                                                                        i = R.id.upgradingSuggestLayout;
                                                                                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                        if (constraintLayout != null) {
                                                                                            i = R.id.video_card;
                                                                                            CardView cardView2 = (CardView) ViewBindings.findChildViewById(rootView, i);
                                                                                            if (cardView2 != null) {
                                                                                                i = R.id.video_play;
                                                                                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                                                                if (imageView2 != null) {
                                                                                                    i = R.id.video_tip;
                                                                                                    TextView textView14 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                    if (textView14 != null && (findChildViewById4 = ViewBindings.findChildViewById(rootView, (i = R.id.view_upgradingSuggest))) != null) {
                                                                                                        return new ActivityMachineDetailBinding((LinearLayout) rootView, findChildViewById5, findChildViewById, findChildViewById2, imageView, appCompatImageView, textView, recyclerView, recyclerView2, titleBar, findChildViewById3, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, cardView, constraintLayout, cardView2, imageView2, textView14, findChildViewById4);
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
    public static ActivityMachineDetailBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityMachineDetailBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_machine_detail, parent, false);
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
