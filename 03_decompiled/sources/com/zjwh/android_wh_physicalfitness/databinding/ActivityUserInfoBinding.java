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
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.appbar.AppBarLayout;
import com.hjq.bar.TitleBar;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.ImageBoxView;
import com.zjwh.android_wh_physicalfitness.view.SmartTextView;
import com.zjwh.android_wh_physicalfitness.view.XCollapsingToolbarLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityUserInfoBinding implements ViewBinding {

    @NonNull
    public final AppBarLayout appBar;

    @NonNull
    public final XCollapsingToolbarLayout ctlUserInfoBar;

    @NonNull
    public final RecyclerView dynamicRecycler;

    @NonNull
    public final LinearLayout flexUserInfo;

    @NonNull
    public final ImageBoxView ivIcon;

    @NonNull
    public final AppCompatImageView ivIsTalent;

    @NonNull
    public final AppCompatImageView ivSex;

    @NonNull
    public final TextView meNoBindSchool;

    @NonNull
    public final FrameLayout meSchoolInfo;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final RecyclerView rvUserInfoTag;

    @NonNull
    public final Toolbar tbHomeTitle;

    @NonNull
    public final TitleBar titleLayout;

    @NonNull
    public final ImageView topicDetailIv;

    @NonNull
    public final TextView tvAppreciateNum;

    @NonNull
    public final TextView tvConcernNum;

    @NonNull
    public final TextView tvFansNum;

    @NonNull
    public final TextView tvFansNumTip;

    @NonNull
    public final SmartTextView tvName;

    @NonNull
    public final TextView tvSign;

    @NonNull
    public final CoordinatorLayout userDetailCdl;

    @NonNull
    public final SmartRefreshLayout userSmart;

    @NonNull
    public final TextView userTip;

    private ActivityUserInfoBinding(@NonNull LinearLayout rootView, @NonNull AppBarLayout appBar, @NonNull XCollapsingToolbarLayout ctlUserInfoBar, @NonNull RecyclerView dynamicRecycler, @NonNull LinearLayout flexUserInfo, @NonNull ImageBoxView ivIcon, @NonNull AppCompatImageView ivIsTalent, @NonNull AppCompatImageView ivSex, @NonNull TextView meNoBindSchool, @NonNull FrameLayout meSchoolInfo, @NonNull RecyclerView rvUserInfoTag, @NonNull Toolbar tbHomeTitle, @NonNull TitleBar titleLayout, @NonNull ImageView topicDetailIv, @NonNull TextView tvAppreciateNum, @NonNull TextView tvConcernNum, @NonNull TextView tvFansNum, @NonNull TextView tvFansNumTip, @NonNull SmartTextView tvName, @NonNull TextView tvSign, @NonNull CoordinatorLayout userDetailCdl, @NonNull SmartRefreshLayout userSmart, @NonNull TextView userTip) {
        this.rootView = rootView;
        this.appBar = appBar;
        this.ctlUserInfoBar = ctlUserInfoBar;
        this.dynamicRecycler = dynamicRecycler;
        this.flexUserInfo = flexUserInfo;
        this.ivIcon = ivIcon;
        this.ivIsTalent = ivIsTalent;
        this.ivSex = ivSex;
        this.meNoBindSchool = meNoBindSchool;
        this.meSchoolInfo = meSchoolInfo;
        this.rvUserInfoTag = rvUserInfoTag;
        this.tbHomeTitle = tbHomeTitle;
        this.titleLayout = titleLayout;
        this.topicDetailIv = topicDetailIv;
        this.tvAppreciateNum = tvAppreciateNum;
        this.tvConcernNum = tvConcernNum;
        this.tvFansNum = tvFansNum;
        this.tvFansNumTip = tvFansNumTip;
        this.tvName = tvName;
        this.tvSign = tvSign;
        this.userDetailCdl = userDetailCdl;
        this.userSmart = userSmart;
        this.userTip = userTip;
    }

    @NonNull
    public static ActivityUserInfoBinding bind(@NonNull View rootView) {
        int i = R.id.app_bar;
        AppBarLayout appBarLayout = (AppBarLayout) ViewBindings.findChildViewById(rootView, i);
        if (appBarLayout != null) {
            i = R.id.ctl_user_info_bar;
            XCollapsingToolbarLayout xCollapsingToolbarLayout = (XCollapsingToolbarLayout) ViewBindings.findChildViewById(rootView, i);
            if (xCollapsingToolbarLayout != null) {
                i = R.id.dynamicRecycler;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                if (recyclerView != null) {
                    i = R.id.flex_user_info;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                    if (linearLayout != null) {
                        i = R.id.ivIcon;
                        ImageBoxView imageBoxView = (ImageBoxView) ViewBindings.findChildViewById(rootView, i);
                        if (imageBoxView != null) {
                            i = R.id.ivIsTalent;
                            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                            if (appCompatImageView != null) {
                                i = R.id.iv_sex;
                                AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                                if (appCompatImageView2 != null) {
                                    i = R.id.me_no_bind_school;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView != null) {
                                        i = R.id.me_school_info;
                                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                                        if (frameLayout != null) {
                                            i = R.id.rv_user_info_tag;
                                            RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                            if (recyclerView2 != null) {
                                                i = R.id.tb_home_title;
                                                Toolbar toolbar = (Toolbar) ViewBindings.findChildViewById(rootView, i);
                                                if (toolbar != null) {
                                                    i = R.id.title_layout;
                                                    TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                                                    if (titleBar != null) {
                                                        i = R.id.topic_detail_iv;
                                                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                        if (imageView != null) {
                                                            i = R.id.tvAppreciateNum;
                                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView2 != null) {
                                                                i = R.id.tvConcernNum;
                                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                if (textView3 != null) {
                                                                    i = R.id.tvFansNum;
                                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (textView4 != null) {
                                                                        i = R.id.tvFansNumTip;
                                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                        if (textView5 != null) {
                                                                            i = R.id.tvName;
                                                                            SmartTextView smartTextView = (SmartTextView) ViewBindings.findChildViewById(rootView, i);
                                                                            if (smartTextView != null) {
                                                                                i = R.id.tvSign;
                                                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                if (textView6 != null) {
                                                                                    i = R.id.user_detail_cdl;
                                                                                    CoordinatorLayout coordinatorLayout = (CoordinatorLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                    if (coordinatorLayout != null) {
                                                                                        i = R.id.user_smart;
                                                                                        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                        if (smartRefreshLayout != null) {
                                                                                            i = R.id.user_tip;
                                                                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                            if (textView7 != null) {
                                                                                                return new ActivityUserInfoBinding((LinearLayout) rootView, appBarLayout, xCollapsingToolbarLayout, recyclerView, linearLayout, imageBoxView, appCompatImageView, appCompatImageView2, textView, frameLayout, recyclerView2, toolbar, titleBar, imageView, textView2, textView3, textView4, textView5, smartTextView, textView6, coordinatorLayout, smartRefreshLayout, textView7);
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
    public static ActivityUserInfoBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityUserInfoBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_user_info, parent, false);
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
