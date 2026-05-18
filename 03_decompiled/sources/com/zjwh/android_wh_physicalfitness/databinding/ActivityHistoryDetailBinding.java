package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.youth.banner.Banner;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.utils.map.WHMapView;
import com.zjwh.android_wh_physicalfitness.view.RunGoalDualLayerProgressView;
import com.zjwh.android_wh_physicalfitness.view.TextViewDrawable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityHistoryDetailBinding implements ViewBinding {

    @NonNull
    public final LinearLayout bottomLayout;

    @NonNull
    public final TextView btnShareSportMood;

    @NonNull
    public final FrameLayout cdActivityAlbum;

    @NonNull
    public final ConstraintLayout completeRes;

    @NonNull
    public final LinearLayout cvPrize;

    @NonNull
    public final FrameLayout cvUnCompleteReason;

    @NonNull
    public final CardView flNative;

    @NonNull
    public final FrameLayout flutterContainer;

    @NonNull
    public final ConstraintLayout historyDetailTitle;

    @NonNull
    public final ImageView ivActivityAlbum;

    @NonNull
    public final TextView ivCompleteIcon;

    @NonNull
    public final ImageView ivHead;

    @NonNull
    public final LinearLayout lapsDataCard;

    @NonNull
    public final LinearLayout layoutPersonalGoal;

    @NonNull
    public final FrameLayout layoutRunGoalPaceExtra;

    @NonNull
    public final LinearLayout layoutRunGoalProgressBlock;

    @NonNull
    public final LinearLayout llAppeal;

    @NonNull
    public final LinearLayout llShareSportMood;

    @NonNull
    public final ConstraintLayout obtainNewMedalData;

    @NonNull
    public final ImageView obtainNewMedalDataTitle;

    @NonNull
    public final ImageView prizeImg;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final RunGoalDualLayerProgressView runGoalProgress;

    @NonNull
    public final ImageView runHisFullScreen;

    @NonNull
    public final ImageView runHisPlayBack;

    @NonNull
    public final NestedScrollView runHisScroll;

    @NonNull
    public final WHMapView runHistoryMap;

    @NonNull
    public final CardView runHistoryMapData;

    @NonNull
    public final TextView runNumUnit2;

    @NonNull
    public final LinearLayout runSportComplete;

    @NonNull
    public final Banner runSportDetailBanner;

    @NonNull
    public final RecyclerView rvLapsRowsSummary;

    @NonNull
    public final RecyclerView rvPrize;

    @NonNull
    public final RecyclerView rvUnCompleteReason;

    @NonNull
    public final ImageView sportDetailClose;

    @NonNull
    public final FrameLayout sportDetailSettingWeight;

    @NonNull
    public final TextViewDrawable sportDetailShareTv;

    @NonNull
    public final TextViewDrawable sportDetailStretchTv;

    @NonNull
    public final TextView sportName;

    @NonNull
    public final TextView textView3;

    @NonNull
    public final TextView tvAppeal;

    @NonNull
    public final TextView tvAscent;

    @NonNull
    public final TextView tvCalorie;

    @NonNull
    public final TextView tvCompleteDetail;

    @NonNull
    public final TextView tvCompleteText;

    @NonNull
    public final TextView tvDate;

    @NonNull
    public final TextView tvDetailRule;

    @NonNull
    public final AppCompatTextView tvDistance;

    @NonNull
    public final TextView tvLapsExpand;

    @NonNull
    public final TextView tvLapsMoreMetrics;

    @NonNull
    public final TextView tvName;

    @NonNull
    public final TextView tvPower;

    @NonNull
    public final TextView tvReRun;

    @NonNull
    public final TextView tvRunGoalAvgPace;

    @NonNull
    public final TextView tvRunGoalFastestPace;

    @NonNull
    public final TextView tvRunGoalMotivation;

    @NonNull
    public final TextView tvRunGoalPercent;

    @NonNull
    public final TextView tvRunGoalTitle;

    @NonNull
    public final TextView tvSpeed;

    @NonNull
    public final TextView tvSpeedLabel;

    @NonNull
    public final TextView tvStep;

    @NonNull
    public final TextView tvStepAvg;

    @NonNull
    public final TextView tvStepAvgLabel;

    @NonNull
    public final TextView tvStretchTip;

    @NonNull
    public final TextView tvStride;

    @NonNull
    public final TextView tvUserId;

    @NonNull
    public final TextView tvValidDistance;

    private ActivityHistoryDetailBinding(@NonNull ConstraintLayout rootView, @NonNull LinearLayout bottomLayout, @NonNull TextView btnShareSportMood, @NonNull FrameLayout cdActivityAlbum, @NonNull ConstraintLayout completeRes, @NonNull LinearLayout cvPrize, @NonNull FrameLayout cvUnCompleteReason, @NonNull CardView flNative, @NonNull FrameLayout flutterContainer, @NonNull ConstraintLayout historyDetailTitle, @NonNull ImageView ivActivityAlbum, @NonNull TextView ivCompleteIcon, @NonNull ImageView ivHead, @NonNull LinearLayout lapsDataCard, @NonNull LinearLayout layoutPersonalGoal, @NonNull FrameLayout layoutRunGoalPaceExtra, @NonNull LinearLayout layoutRunGoalProgressBlock, @NonNull LinearLayout llAppeal, @NonNull LinearLayout llShareSportMood, @NonNull ConstraintLayout obtainNewMedalData, @NonNull ImageView obtainNewMedalDataTitle, @NonNull ImageView prizeImg, @NonNull RunGoalDualLayerProgressView runGoalProgress, @NonNull ImageView runHisFullScreen, @NonNull ImageView runHisPlayBack, @NonNull NestedScrollView runHisScroll, @NonNull WHMapView runHistoryMap, @NonNull CardView runHistoryMapData, @NonNull TextView runNumUnit2, @NonNull LinearLayout runSportComplete, @NonNull Banner runSportDetailBanner, @NonNull RecyclerView rvLapsRowsSummary, @NonNull RecyclerView rvPrize, @NonNull RecyclerView rvUnCompleteReason, @NonNull ImageView sportDetailClose, @NonNull FrameLayout sportDetailSettingWeight, @NonNull TextViewDrawable sportDetailShareTv, @NonNull TextViewDrawable sportDetailStretchTv, @NonNull TextView sportName, @NonNull TextView textView3, @NonNull TextView tvAppeal, @NonNull TextView tvAscent, @NonNull TextView tvCalorie, @NonNull TextView tvCompleteDetail, @NonNull TextView tvCompleteText, @NonNull TextView tvDate, @NonNull TextView tvDetailRule, @NonNull AppCompatTextView tvDistance, @NonNull TextView tvLapsExpand, @NonNull TextView tvLapsMoreMetrics, @NonNull TextView tvName, @NonNull TextView tvPower, @NonNull TextView tvReRun, @NonNull TextView tvRunGoalAvgPace, @NonNull TextView tvRunGoalFastestPace, @NonNull TextView tvRunGoalMotivation, @NonNull TextView tvRunGoalPercent, @NonNull TextView tvRunGoalTitle, @NonNull TextView tvSpeed, @NonNull TextView tvSpeedLabel, @NonNull TextView tvStep, @NonNull TextView tvStepAvg, @NonNull TextView tvStepAvgLabel, @NonNull TextView tvStretchTip, @NonNull TextView tvStride, @NonNull TextView tvUserId, @NonNull TextView tvValidDistance) {
        this.rootView = rootView;
        this.bottomLayout = bottomLayout;
        this.btnShareSportMood = btnShareSportMood;
        this.cdActivityAlbum = cdActivityAlbum;
        this.completeRes = completeRes;
        this.cvPrize = cvPrize;
        this.cvUnCompleteReason = cvUnCompleteReason;
        this.flNative = flNative;
        this.flutterContainer = flutterContainer;
        this.historyDetailTitle = historyDetailTitle;
        this.ivActivityAlbum = ivActivityAlbum;
        this.ivCompleteIcon = ivCompleteIcon;
        this.ivHead = ivHead;
        this.lapsDataCard = lapsDataCard;
        this.layoutPersonalGoal = layoutPersonalGoal;
        this.layoutRunGoalPaceExtra = layoutRunGoalPaceExtra;
        this.layoutRunGoalProgressBlock = layoutRunGoalProgressBlock;
        this.llAppeal = llAppeal;
        this.llShareSportMood = llShareSportMood;
        this.obtainNewMedalData = obtainNewMedalData;
        this.obtainNewMedalDataTitle = obtainNewMedalDataTitle;
        this.prizeImg = prizeImg;
        this.runGoalProgress = runGoalProgress;
        this.runHisFullScreen = runHisFullScreen;
        this.runHisPlayBack = runHisPlayBack;
        this.runHisScroll = runHisScroll;
        this.runHistoryMap = runHistoryMap;
        this.runHistoryMapData = runHistoryMapData;
        this.runNumUnit2 = runNumUnit2;
        this.runSportComplete = runSportComplete;
        this.runSportDetailBanner = runSportDetailBanner;
        this.rvLapsRowsSummary = rvLapsRowsSummary;
        this.rvPrize = rvPrize;
        this.rvUnCompleteReason = rvUnCompleteReason;
        this.sportDetailClose = sportDetailClose;
        this.sportDetailSettingWeight = sportDetailSettingWeight;
        this.sportDetailShareTv = sportDetailShareTv;
        this.sportDetailStretchTv = sportDetailStretchTv;
        this.sportName = sportName;
        this.textView3 = textView3;
        this.tvAppeal = tvAppeal;
        this.tvAscent = tvAscent;
        this.tvCalorie = tvCalorie;
        this.tvCompleteDetail = tvCompleteDetail;
        this.tvCompleteText = tvCompleteText;
        this.tvDate = tvDate;
        this.tvDetailRule = tvDetailRule;
        this.tvDistance = tvDistance;
        this.tvLapsExpand = tvLapsExpand;
        this.tvLapsMoreMetrics = tvLapsMoreMetrics;
        this.tvName = tvName;
        this.tvPower = tvPower;
        this.tvReRun = tvReRun;
        this.tvRunGoalAvgPace = tvRunGoalAvgPace;
        this.tvRunGoalFastestPace = tvRunGoalFastestPace;
        this.tvRunGoalMotivation = tvRunGoalMotivation;
        this.tvRunGoalPercent = tvRunGoalPercent;
        this.tvRunGoalTitle = tvRunGoalTitle;
        this.tvSpeed = tvSpeed;
        this.tvSpeedLabel = tvSpeedLabel;
        this.tvStep = tvStep;
        this.tvStepAvg = tvStepAvg;
        this.tvStepAvgLabel = tvStepAvgLabel;
        this.tvStretchTip = tvStretchTip;
        this.tvStride = tvStride;
        this.tvUserId = tvUserId;
        this.tvValidDistance = tvValidDistance;
    }

    @NonNull
    public static ActivityHistoryDetailBinding bind(@NonNull View rootView) {
        int i = R.id.bottomLayout;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.btnShareSportMood;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.cd_activity_album;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                if (frameLayout != null) {
                    i = R.id.complete_res;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                    if (constraintLayout != null) {
                        i = R.id.cvPrize;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                        if (linearLayout2 != null) {
                            i = R.id.cvUnCompleteReason;
                            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                            if (frameLayout2 != null) {
                                i = R.id.fl_native;
                                CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, i);
                                if (cardView != null) {
                                    i = R.id.flutter_container;
                                    FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                                    if (frameLayout3 != null) {
                                        i = R.id.history_detail_title;
                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                        if (constraintLayout2 != null) {
                                            i = R.id.iv_activity_album;
                                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                            if (imageView != null) {
                                                i = R.id.ivCompleteIcon;
                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView2 != null) {
                                                    i = R.id.iv_head;
                                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                    if (imageView2 != null) {
                                                        i = R.id.laps_data_card;
                                                        LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                        if (linearLayout3 != null) {
                                                            i = R.id.layout_personal_goal;
                                                            LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                            if (linearLayout4 != null) {
                                                                i = R.id.layout_run_goal_pace_extra;
                                                                FrameLayout frameLayout4 = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                                                                if (frameLayout4 != null) {
                                                                    i = R.id.layout_run_goal_progress_block;
                                                                    LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                                    if (linearLayout5 != null) {
                                                                        i = R.id.llAppeal;
                                                                        LinearLayout linearLayout6 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                                        if (linearLayout6 != null) {
                                                                            i = R.id.llShareSportMood;
                                                                            LinearLayout linearLayout7 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                                            if (linearLayout7 != null) {
                                                                                i = R.id.obtain_new_medal_data;
                                                                                ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                if (constraintLayout3 != null) {
                                                                                    i = R.id.obtain_new_medal_data_title;
                                                                                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                                                    if (imageView3 != null) {
                                                                                        i = R.id.prizeImg;
                                                                                        ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                                                        if (imageView4 != null) {
                                                                                            i = R.id.run_goal_progress;
                                                                                            RunGoalDualLayerProgressView runGoalDualLayerProgressView = (RunGoalDualLayerProgressView) ViewBindings.findChildViewById(rootView, i);
                                                                                            if (runGoalDualLayerProgressView != null) {
                                                                                                i = R.id.run_his_full_screen;
                                                                                                ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                                                                if (imageView5 != null) {
                                                                                                    i = R.id.run_his_play_back;
                                                                                                    ImageView imageView6 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                                                                    if (imageView6 != null) {
                                                                                                        i = R.id.run_his_scroll;
                                                                                                        NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(rootView, i);
                                                                                                        if (nestedScrollView != null) {
                                                                                                            i = R.id.run_history_map;
                                                                                                            WHMapView wHMapView = (WHMapView) ViewBindings.findChildViewById(rootView, i);
                                                                                                            if (wHMapView != null) {
                                                                                                                i = R.id.run_history_map_data;
                                                                                                                CardView cardView2 = (CardView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                if (cardView2 != null) {
                                                                                                                    i = R.id.runNumUnit2;
                                                                                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                    if (textView3 != null) {
                                                                                                                        i = R.id.run_sport_complete;
                                                                                                                        LinearLayout linearLayout8 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                                                        if (linearLayout8 != null) {
                                                                                                                            i = R.id.run_sport_detail_banner;
                                                                                                                            Banner banner = (Banner) ViewBindings.findChildViewById(rootView, i);
                                                                                                                            if (banner != null) {
                                                                                                                                i = R.id.rv_laps_rows_summary;
                                                                                                                                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                if (recyclerView != null) {
                                                                                                                                    i = R.id.rvPrize;
                                                                                                                                    RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                    if (recyclerView2 != null) {
                                                                                                                                        i = R.id.rvUnCompleteReason;
                                                                                                                                        RecyclerView recyclerView3 = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                        if (recyclerView3 != null) {
                                                                                                                                            i = R.id.sport_detail_close;
                                                                                                                                            ImageView imageView7 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                            if (imageView7 != null) {
                                                                                                                                                i = R.id.sport_detail_setting_weight;
                                                                                                                                                FrameLayout frameLayout5 = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                if (frameLayout5 != null) {
                                                                                                                                                    i = R.id.sport_detail_share_tv;
                                                                                                                                                    TextViewDrawable textViewDrawable = (TextViewDrawable) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                    if (textViewDrawable != null) {
                                                                                                                                                        i = R.id.sport_detail_stretch_tv;
                                                                                                                                                        TextViewDrawable textViewDrawable2 = (TextViewDrawable) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                        if (textViewDrawable2 != null) {
                                                                                                                                                            i = R.id.sport_name;
                                                                                                                                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                            if (textView4 != null) {
                                                                                                                                                                i = R.id.textView3;
                                                                                                                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                if (textView5 != null) {
                                                                                                                                                                    i = R.id.tvAppeal;
                                                                                                                                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                    if (textView6 != null) {
                                                                                                                                                                        i = R.id.tvAscent;
                                                                                                                                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                        if (textView7 != null) {
                                                                                                                                                                            i = R.id.tvCalorie;
                                                                                                                                                                            TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                            if (textView8 != null) {
                                                                                                                                                                                i = R.id.tv_complete_detail;
                                                                                                                                                                                TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                if (textView9 != null) {
                                                                                                                                                                                    i = R.id.tv_CompleteText;
                                                                                                                                                                                    TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                    if (textView10 != null) {
                                                                                                                                                                                        i = R.id.tv_date;
                                                                                                                                                                                        TextView textView11 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                        if (textView11 != null) {
                                                                                                                                                                                            i = R.id.tvDetailRule;
                                                                                                                                                                                            TextView textView12 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                            if (textView12 != null) {
                                                                                                                                                                                                i = R.id.tvDistance;
                                                                                                                                                                                                AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                if (appCompatTextView != null) {
                                                                                                                                                                                                    i = R.id.tv_laps_expand;
                                                                                                                                                                                                    TextView textView13 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                    if (textView13 != null) {
                                                                                                                                                                                                        i = R.id.tv_laps_more_metrics;
                                                                                                                                                                                                        TextView textView14 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                        if (textView14 != null) {
                                                                                                                                                                                                            i = R.id.tv_name;
                                                                                                                                                                                                            TextView textView15 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                            if (textView15 != null) {
                                                                                                                                                                                                                i = R.id.tvPower;
                                                                                                                                                                                                                TextView textView16 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                if (textView16 != null) {
                                                                                                                                                                                                                    i = R.id.tvReRun;
                                                                                                                                                                                                                    TextView textView17 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                    if (textView17 != null) {
                                                                                                                                                                                                                        i = R.id.tv_run_goal_avg_pace;
                                                                                                                                                                                                                        TextView textView18 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                        if (textView18 != null) {
                                                                                                                                                                                                                            i = R.id.tv_run_goal_fastest_pace;
                                                                                                                                                                                                                            TextView textView19 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                            if (textView19 != null) {
                                                                                                                                                                                                                                i = R.id.tv_run_goal_motivation;
                                                                                                                                                                                                                                TextView textView20 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                                if (textView20 != null) {
                                                                                                                                                                                                                                    i = R.id.tv_run_goal_percent;
                                                                                                                                                                                                                                    TextView textView21 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                                    if (textView21 != null) {
                                                                                                                                                                                                                                        i = R.id.tv_run_goal_title;
                                                                                                                                                                                                                                        TextView textView22 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                                        if (textView22 != null) {
                                                                                                                                                                                                                                            i = R.id.tvSpeed;
                                                                                                                                                                                                                                            TextView textView23 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                                            if (textView23 != null) {
                                                                                                                                                                                                                                                i = R.id.tvSpeedLabel;
                                                                                                                                                                                                                                                TextView textView24 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                                                if (textView24 != null) {
                                                                                                                                                                                                                                                    i = R.id.tvStep;
                                                                                                                                                                                                                                                    TextView textView25 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                                                    if (textView25 != null) {
                                                                                                                                                                                                                                                        i = R.id.tvStepAvg;
                                                                                                                                                                                                                                                        TextView textView26 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                                                        if (textView26 != null) {
                                                                                                                                                                                                                                                            i = R.id.tvStepAvgLabel;
                                                                                                                                                                                                                                                            TextView textView27 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                                                            if (textView27 != null) {
                                                                                                                                                                                                                                                                i = R.id.tvStretchTip;
                                                                                                                                                                                                                                                                TextView textView28 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                                                                if (textView28 != null) {
                                                                                                                                                                                                                                                                    i = R.id.tvStride;
                                                                                                                                                                                                                                                                    TextView textView29 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                                                                    if (textView29 != null) {
                                                                                                                                                                                                                                                                        i = R.id.tv_user_id;
                                                                                                                                                                                                                                                                        TextView textView30 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                                                                        if (textView30 != null) {
                                                                                                                                                                                                                                                                            i = R.id.tvValidDistance;
                                                                                                                                                                                                                                                                            TextView textView31 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                                                                                                                            if (textView31 != null) {
                                                                                                                                                                                                                                                                                return new ActivityHistoryDetailBinding((ConstraintLayout) rootView, linearLayout, textView, frameLayout, constraintLayout, linearLayout2, frameLayout2, cardView, frameLayout3, constraintLayout2, imageView, textView2, imageView2, linearLayout3, linearLayout4, frameLayout4, linearLayout5, linearLayout6, linearLayout7, constraintLayout3, imageView3, imageView4, runGoalDualLayerProgressView, imageView5, imageView6, nestedScrollView, wHMapView, cardView2, textView3, linearLayout8, banner, recyclerView, recyclerView2, recyclerView3, imageView7, frameLayout5, textViewDrawable, textViewDrawable2, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, appCompatTextView, textView13, textView14, textView15, textView16, textView17, textView18, textView19, textView20, textView21, textView22, textView23, textView24, textView25, textView26, textView27, textView28, textView29, textView30, textView31);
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
    public static ActivityHistoryDetailBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityHistoryDetailBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_history_detail, parent, false);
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
