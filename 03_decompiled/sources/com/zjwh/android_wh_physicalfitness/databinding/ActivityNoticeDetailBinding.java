package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityNoticeDetailBinding implements ViewBinding {

    @NonNull
    public final View bottomLine;

    @NonNull
    public final Button btnOrder;

    @NonNull
    public final ImageView imageView;

    @NonNull
    public final TitleBar layoutTitle;

    @NonNull
    public final StatusLayout loadingEmptyLayout;

    @NonNull
    public final Group morningGroup;

    @NonNull
    public final Group morningGroup2;

    @NonNull
    public final Guideline morningGuide;

    @NonNull
    public final TextView noticeDetailMorningGoalTv;

    @NonNull
    public final TextView noticeDetailMorningGoalTv2;

    @NonNull
    public final TextView noticeDetailMorningName;

    @NonNull
    public final TextView noticeDetailMorningName2;

    @NonNull
    public final ImageView noticeDetailMorningScccessIv;

    @NonNull
    public final ImageView noticeDetailMorningScccessIv2;

    @NonNull
    public final TextView noticeDetailMorningTargetTv;

    @NonNull
    public final TextView noticeDetailMorningTargetTv2;

    @NonNull
    public final CardView noticeDetailSemesterData;

    @NonNull
    public final TextView noticeDetailSemesterName;

    @NonNull
    public final FrameLayout rlBtn;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final NestedScrollView scrollView;

    @NonNull
    public final TextView tvAuthor;

    @NonNull
    public final TextView tvContent;

    @NonNull
    public final TextView tvTime;

    @NonNull
    public final TextView tvTitle;

    private ActivityNoticeDetailBinding(@NonNull RelativeLayout rootView, @NonNull View bottomLine, @NonNull Button btnOrder, @NonNull ImageView imageView, @NonNull TitleBar layoutTitle, @NonNull StatusLayout loadingEmptyLayout, @NonNull Group morningGroup, @NonNull Group morningGroup2, @NonNull Guideline morningGuide, @NonNull TextView noticeDetailMorningGoalTv, @NonNull TextView noticeDetailMorningGoalTv2, @NonNull TextView noticeDetailMorningName, @NonNull TextView noticeDetailMorningName2, @NonNull ImageView noticeDetailMorningScccessIv, @NonNull ImageView noticeDetailMorningScccessIv2, @NonNull TextView noticeDetailMorningTargetTv, @NonNull TextView noticeDetailMorningTargetTv2, @NonNull CardView noticeDetailSemesterData, @NonNull TextView noticeDetailSemesterName, @NonNull FrameLayout rlBtn, @NonNull NestedScrollView scrollView, @NonNull TextView tvAuthor, @NonNull TextView tvContent, @NonNull TextView tvTime, @NonNull TextView tvTitle) {
        this.rootView = rootView;
        this.bottomLine = bottomLine;
        this.btnOrder = btnOrder;
        this.imageView = imageView;
        this.layoutTitle = layoutTitle;
        this.loadingEmptyLayout = loadingEmptyLayout;
        this.morningGroup = morningGroup;
        this.morningGroup2 = morningGroup2;
        this.morningGuide = morningGuide;
        this.noticeDetailMorningGoalTv = noticeDetailMorningGoalTv;
        this.noticeDetailMorningGoalTv2 = noticeDetailMorningGoalTv2;
        this.noticeDetailMorningName = noticeDetailMorningName;
        this.noticeDetailMorningName2 = noticeDetailMorningName2;
        this.noticeDetailMorningScccessIv = noticeDetailMorningScccessIv;
        this.noticeDetailMorningScccessIv2 = noticeDetailMorningScccessIv2;
        this.noticeDetailMorningTargetTv = noticeDetailMorningTargetTv;
        this.noticeDetailMorningTargetTv2 = noticeDetailMorningTargetTv2;
        this.noticeDetailSemesterData = noticeDetailSemesterData;
        this.noticeDetailSemesterName = noticeDetailSemesterName;
        this.rlBtn = rlBtn;
        this.scrollView = scrollView;
        this.tvAuthor = tvAuthor;
        this.tvContent = tvContent;
        this.tvTime = tvTime;
        this.tvTitle = tvTitle;
    }

    @NonNull
    public static ActivityNoticeDetailBinding bind(@NonNull View rootView) {
        int i = R.id.bottomLine;
        View findChildViewById = ViewBindings.findChildViewById(rootView, i);
        if (findChildViewById != null) {
            i = R.id.btnOrder;
            Button button = (Button) ViewBindings.findChildViewById(rootView, i);
            if (button != null) {
                i = R.id.imageView;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.layout_title;
                    TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                    if (titleBar != null) {
                        i = R.id.loadingEmptyLayout;
                        StatusLayout statusLayout = (StatusLayout) ViewBindings.findChildViewById(rootView, i);
                        if (statusLayout != null) {
                            i = R.id.morning_group;
                            Group group = (Group) ViewBindings.findChildViewById(rootView, i);
                            if (group != null) {
                                i = R.id.morning_group2;
                                Group group2 = (Group) ViewBindings.findChildViewById(rootView, i);
                                if (group2 != null) {
                                    i = R.id.morning_guide;
                                    Guideline guideline = (Guideline) ViewBindings.findChildViewById(rootView, i);
                                    if (guideline != null) {
                                        i = R.id.notice_detail_morning_goal_tv;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView != null) {
                                            i = R.id.notice_detail_morning_goal_tv2;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView2 != null) {
                                                i = R.id.notice_detail_morning_name;
                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView3 != null) {
                                                    i = R.id.notice_detail_morning_name2;
                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView4 != null) {
                                                        i = R.id.notice_detail_morning_scccess_iv;
                                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                        if (imageView2 != null) {
                                                            i = R.id.notice_detail_morning_scccess_iv2;
                                                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                            if (imageView3 != null) {
                                                                i = R.id.notice_detail_morning_target_tv;
                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                if (textView5 != null) {
                                                                    i = R.id.notice_detail_morning_target_tv2;
                                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (textView6 != null) {
                                                                        i = R.id.notice_detail_semester_data;
                                                                        CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, i);
                                                                        if (cardView != null) {
                                                                            i = R.id.notice_detail_semester_name;
                                                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                            if (textView7 != null) {
                                                                                i = R.id.rlBtn;
                                                                                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                if (frameLayout != null) {
                                                                                    i = R.id.scrollView;
                                                                                    NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(rootView, i);
                                                                                    if (nestedScrollView != null) {
                                                                                        i = R.id.tvAuthor;
                                                                                        TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                        if (textView8 != null) {
                                                                                            i = R.id.tvContent;
                                                                                            TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                            if (textView9 != null) {
                                                                                                i = R.id.tvTime;
                                                                                                TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                if (textView10 != null) {
                                                                                                    i = R.id.tvTitle;
                                                                                                    TextView textView11 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                    if (textView11 != null) {
                                                                                                        return new ActivityNoticeDetailBinding((RelativeLayout) rootView, findChildViewById, button, imageView, titleBar, statusLayout, group, group2, guideline, textView, textView2, textView3, textView4, imageView2, imageView3, textView5, textView6, cardView, textView7, frameLayout, nestedScrollView, textView8, textView9, textView10, textView11);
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
    public static ActivityNoticeDetailBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityNoticeDetailBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_notice_detail, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
