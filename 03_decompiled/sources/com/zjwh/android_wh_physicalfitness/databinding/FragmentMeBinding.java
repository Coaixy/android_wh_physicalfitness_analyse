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
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.appbar.AppBarLayout;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.youth.banner.Banner;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.ImageBoxView;
import com.zjwh.android_wh_physicalfitness.view.SmartTextView;
import com.zjwh.android_wh_physicalfitness.view.TextViewDrawable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class FragmentMeBinding implements ViewBinding {

    @NonNull
    public final AppBarLayout appBarLayout;

    @NonNull
    public final Group bindingSchool;

    @NonNull
    public final LinearLayoutCompat homeMenuContent;

    @NonNull
    public final FrameLayout itemSportRecords;

    @NonNull
    public final ImageBoxView ivIcon;

    @NonNull
    public final AppCompatImageView ivScan;

    @NonNull
    public final AppCompatImageView ivService;

    @NonNull
    public final AppCompatImageView ivSetting;

    @NonNull
    public final AppCompatImageView ivVipAvatar;

    @NonNull
    public final AppCompatImageView ivVipIcon;

    @NonNull
    public final FrameLayout luContentView;

    @NonNull
    public final SmartRefreshLayout meSmart;

    @NonNull
    public final Group noSchool;

    @NonNull
    private final SmartRefreshLayout rootView;

    @NonNull
    public final ConstraintLayout schoolNameContent;

    @NonNull
    public final ImageView schoolToggleGreen;

    @NonNull
    public final ConstraintLayout tbSportTitleContent;

    @NonNull
    public final TextView tvCampus;

    @NonNull
    public final SmartTextView tvName;

    @NonNull
    public final TextView tvSchoolName;

    @NonNull
    public final TextView tvUnboundSchool;

    @NonNull
    public final TextView tvVipTime;

    @NonNull
    public final ImageView unboundSchoolArrow;

    @NonNull
    public final Banner userBanner;

    @NonNull
    public final TextView userFunction;

    @NonNull
    public final RecyclerView userFunctionTop;

    @NonNull
    public final LinearLayout userInfo;

    @NonNull
    public final TextViewDrawable userInfoIdCard;

    @NonNull
    public final ConstraintLayout userInfoLayout;

    @NonNull
    public final ConstraintLayout userVipLayout;

    private FragmentMeBinding(@NonNull SmartRefreshLayout rootView, @NonNull AppBarLayout appBarLayout, @NonNull Group bindingSchool, @NonNull LinearLayoutCompat homeMenuContent, @NonNull FrameLayout itemSportRecords, @NonNull ImageBoxView ivIcon, @NonNull AppCompatImageView ivScan, @NonNull AppCompatImageView ivService, @NonNull AppCompatImageView ivSetting, @NonNull AppCompatImageView ivVipAvatar, @NonNull AppCompatImageView ivVipIcon, @NonNull FrameLayout luContentView, @NonNull SmartRefreshLayout meSmart, @NonNull Group noSchool, @NonNull ConstraintLayout schoolNameContent, @NonNull ImageView schoolToggleGreen, @NonNull ConstraintLayout tbSportTitleContent, @NonNull TextView tvCampus, @NonNull SmartTextView tvName, @NonNull TextView tvSchoolName, @NonNull TextView tvUnboundSchool, @NonNull TextView tvVipTime, @NonNull ImageView unboundSchoolArrow, @NonNull Banner userBanner, @NonNull TextView userFunction, @NonNull RecyclerView userFunctionTop, @NonNull LinearLayout userInfo, @NonNull TextViewDrawable userInfoIdCard, @NonNull ConstraintLayout userInfoLayout, @NonNull ConstraintLayout userVipLayout) {
        this.rootView = rootView;
        this.appBarLayout = appBarLayout;
        this.bindingSchool = bindingSchool;
        this.homeMenuContent = homeMenuContent;
        this.itemSportRecords = itemSportRecords;
        this.ivIcon = ivIcon;
        this.ivScan = ivScan;
        this.ivService = ivService;
        this.ivSetting = ivSetting;
        this.ivVipAvatar = ivVipAvatar;
        this.ivVipIcon = ivVipIcon;
        this.luContentView = luContentView;
        this.meSmart = meSmart;
        this.noSchool = noSchool;
        this.schoolNameContent = schoolNameContent;
        this.schoolToggleGreen = schoolToggleGreen;
        this.tbSportTitleContent = tbSportTitleContent;
        this.tvCampus = tvCampus;
        this.tvName = tvName;
        this.tvSchoolName = tvSchoolName;
        this.tvUnboundSchool = tvUnboundSchool;
        this.tvVipTime = tvVipTime;
        this.unboundSchoolArrow = unboundSchoolArrow;
        this.userBanner = userBanner;
        this.userFunction = userFunction;
        this.userFunctionTop = userFunctionTop;
        this.userInfo = userInfo;
        this.userInfoIdCard = userInfoIdCard;
        this.userInfoLayout = userInfoLayout;
        this.userVipLayout = userVipLayout;
    }

    @NonNull
    public static FragmentMeBinding bind(@NonNull View rootView) {
        int i = R.id.app_bar_layout;
        AppBarLayout appBarLayout = (AppBarLayout) ViewBindings.findChildViewById(rootView, i);
        if (appBarLayout != null) {
            i = R.id.binding_school;
            Group group = (Group) ViewBindings.findChildViewById(rootView, i);
            if (group != null) {
                i = R.id.home_menu_content;
                LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(rootView, i);
                if (linearLayoutCompat != null) {
                    i = R.id.item_sport_records;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                    if (frameLayout != null) {
                        i = R.id.ivIcon;
                        ImageBoxView imageBoxView = (ImageBoxView) ViewBindings.findChildViewById(rootView, i);
                        if (imageBoxView != null) {
                            i = R.id.ivScan;
                            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                            if (appCompatImageView != null) {
                                i = R.id.ivService;
                                AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                                if (appCompatImageView2 != null) {
                                    i = R.id.ivSetting;
                                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                                    if (appCompatImageView3 != null) {
                                        i = R.id.ivVipAvatar;
                                        AppCompatImageView appCompatImageView4 = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                                        if (appCompatImageView4 != null) {
                                            i = R.id.ivVipIcon;
                                            AppCompatImageView appCompatImageView5 = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                                            if (appCompatImageView5 != null) {
                                                i = R.id.luContentView;
                                                FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                                                if (frameLayout2 != null) {
                                                    SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) rootView;
                                                    i = R.id.no_school;
                                                    Group group2 = (Group) ViewBindings.findChildViewById(rootView, i);
                                                    if (group2 != null) {
                                                        i = R.id.school_name_content;
                                                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                        if (constraintLayout != null) {
                                                            i = R.id.school_toggle_green;
                                                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                            if (imageView != null) {
                                                                i = R.id.tb_sport_title_content;
                                                                ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                                if (constraintLayout2 != null) {
                                                                    i = R.id.tvCampus;
                                                                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (textView != null) {
                                                                        i = R.id.tvName;
                                                                        SmartTextView smartTextView = (SmartTextView) ViewBindings.findChildViewById(rootView, i);
                                                                        if (smartTextView != null) {
                                                                            i = R.id.tvSchoolName;
                                                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                            if (textView2 != null) {
                                                                                i = R.id.tvUnboundSchool;
                                                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                if (textView3 != null) {
                                                                                    i = R.id.tvVipTime;
                                                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                    if (textView4 != null) {
                                                                                        i = R.id.unbound_school_arrow;
                                                                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                                                        if (imageView2 != null) {
                                                                                            i = R.id.user_banner;
                                                                                            Banner banner = (Banner) ViewBindings.findChildViewById(rootView, i);
                                                                                            if (banner != null) {
                                                                                                i = R.id.user_function;
                                                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                if (textView5 != null) {
                                                                                                    i = R.id.user_function_top;
                                                                                                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                                                                                    if (recyclerView != null) {
                                                                                                        i = R.id.user_info;
                                                                                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                                        if (linearLayout != null) {
                                                                                                            i = R.id.user_info_id_card;
                                                                                                            TextViewDrawable textViewDrawable = (TextViewDrawable) ViewBindings.findChildViewById(rootView, i);
                                                                                                            if (textViewDrawable != null) {
                                                                                                                i = R.id.user_info_layout;
                                                                                                                ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                                                if (constraintLayout3 != null) {
                                                                                                                    i = R.id.user_vip_layout;
                                                                                                                    ConstraintLayout constraintLayout4 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                                                    if (constraintLayout4 != null) {
                                                                                                                        return new FragmentMeBinding(smartRefreshLayout, appBarLayout, group, linearLayoutCompat, frameLayout, imageBoxView, appCompatImageView, appCompatImageView2, appCompatImageView3, appCompatImageView4, appCompatImageView5, frameLayout2, smartRefreshLayout, group2, constraintLayout, imageView, constraintLayout2, textView, smartTextView, textView2, textView3, textView4, imageView2, banner, textView5, recyclerView, linearLayout, textViewDrawable, constraintLayout3, constraintLayout4);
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
    public static FragmentMeBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static FragmentMeBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_me, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public SmartRefreshLayout getRoot() {
        return this.rootView;
    }
}
