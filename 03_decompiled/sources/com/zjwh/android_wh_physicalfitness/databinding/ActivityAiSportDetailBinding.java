package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.HeadersAnimView;
import com.zjwh.android_wh_physicalfitness.view.VideoPlayView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityAiSportDetailBinding implements ViewBinding {

    @NonNull
    public final Button btnStart;

    @NonNull
    public final ConstraintLayout completionStats;

    @NonNull
    public final TextView gv1;

    @NonNull
    public final TextView gv5;

    @NonNull
    public final TextView gv6;

    @NonNull
    public final TextView gv7;

    @NonNull
    public final HeadersAnimView hav;

    @NonNull
    public final ImageView ivSport;

    @NonNull
    public final AiActivityAiSportExplainChild2Binding modeParent;

    @NonNull
    public final TitleBar navOverlay;

    @NonNull
    public final LinearLayout recordsContainer;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final ConstraintLayout startButtonContainer;

    @NonNull
    public final TextView tvCareful;

    @NonNull
    public final TextView tvCompletePeople;

    @NonNull
    public final TextView tvPractice;

    @NonNull
    public final TextView tvRecorder1;

    @NonNull
    public final TextView tvRecorder2;

    @NonNull
    public final TextView tvRecorder3;

    @NonNull
    public final TextView tvSportNameDes;

    @NonNull
    public final VideoPlayView videoPlay;

    @NonNull
    public final CardView videoPlayParent;

    private ActivityAiSportDetailBinding(@NonNull ConstraintLayout rootView, @NonNull Button btnStart, @NonNull ConstraintLayout completionStats, @NonNull TextView gv1, @NonNull TextView gv5, @NonNull TextView gv6, @NonNull TextView gv7, @NonNull HeadersAnimView hav, @NonNull ImageView ivSport, @NonNull AiActivityAiSportExplainChild2Binding modeParent, @NonNull TitleBar navOverlay, @NonNull LinearLayout recordsContainer, @NonNull ConstraintLayout startButtonContainer, @NonNull TextView tvCareful, @NonNull TextView tvCompletePeople, @NonNull TextView tvPractice, @NonNull TextView tvRecorder1, @NonNull TextView tvRecorder2, @NonNull TextView tvRecorder3, @NonNull TextView tvSportNameDes, @NonNull VideoPlayView videoPlay, @NonNull CardView videoPlayParent) {
        this.rootView = rootView;
        this.btnStart = btnStart;
        this.completionStats = completionStats;
        this.gv1 = gv1;
        this.gv5 = gv5;
        this.gv6 = gv6;
        this.gv7 = gv7;
        this.hav = hav;
        this.ivSport = ivSport;
        this.modeParent = modeParent;
        this.navOverlay = navOverlay;
        this.recordsContainer = recordsContainer;
        this.startButtonContainer = startButtonContainer;
        this.tvCareful = tvCareful;
        this.tvCompletePeople = tvCompletePeople;
        this.tvPractice = tvPractice;
        this.tvRecorder1 = tvRecorder1;
        this.tvRecorder2 = tvRecorder2;
        this.tvRecorder3 = tvRecorder3;
        this.tvSportNameDes = tvSportNameDes;
        this.videoPlay = videoPlay;
        this.videoPlayParent = videoPlayParent;
    }

    @NonNull
    public static ActivityAiSportDetailBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.btn_start;
        Button button = (Button) ViewBindings.findChildViewById(rootView, i);
        if (button != null) {
            i = R.id.completion_stats;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
            if (constraintLayout != null) {
                i = R.id.gv1;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.gv5;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.gv6;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            i = R.id.gv7;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView4 != null) {
                                i = R.id.hav;
                                HeadersAnimView headersAnimView = (HeadersAnimView) ViewBindings.findChildViewById(rootView, i);
                                if (headersAnimView != null) {
                                    i = R.id.ivSport;
                                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                    if (imageView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.modeParent))) != null) {
                                        AiActivityAiSportExplainChild2Binding bind = AiActivityAiSportExplainChild2Binding.bind(findChildViewById);
                                        i = R.id.nav_overlay;
                                        TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                                        if (titleBar != null) {
                                            i = R.id.records_container;
                                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                            if (linearLayout != null) {
                                                i = R.id.start_button_container;
                                                ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                if (constraintLayout2 != null) {
                                                    i = R.id.tvCareful;
                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView5 != null) {
                                                        i = R.id.tvCompletePeople;
                                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView6 != null) {
                                                            i = R.id.tvPractice;
                                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView7 != null) {
                                                                i = R.id.tvRecorder1;
                                                                TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                if (textView8 != null) {
                                                                    i = R.id.tvRecorder2;
                                                                    TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (textView9 != null) {
                                                                        i = R.id.tvRecorder3;
                                                                        TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                        if (textView10 != null) {
                                                                            i = R.id.tvSportNameDes;
                                                                            TextView textView11 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                            if (textView11 != null) {
                                                                                i = R.id.videoPlay;
                                                                                VideoPlayView videoPlayView = (VideoPlayView) ViewBindings.findChildViewById(rootView, i);
                                                                                if (videoPlayView != null) {
                                                                                    i = R.id.videoPlayParent;
                                                                                    CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, i);
                                                                                    if (cardView != null) {
                                                                                        return new ActivityAiSportDetailBinding((ConstraintLayout) rootView, button, constraintLayout, textView, textView2, textView3, textView4, headersAnimView, imageView, bind, titleBar, linearLayout, constraintLayout2, textView5, textView6, textView7, textView8, textView9, textView10, textView11, videoPlayView, cardView);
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
    public static ActivityAiSportDetailBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityAiSportDetailBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_ai_sport_detail, parent, false);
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
