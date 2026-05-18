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
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amap.api.maps.TextureMapView;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.TextViewDrawable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class FragmentHomeMapBinding implements ViewBinding {

    @NonNull
    public final ImageView IvLocation;

    @NonNull
    public final LinearLayout btnMapGoal;

    @NonNull
    public final LinearLayout btnMapSportWarmUp;

    @NonNull
    public final ImageView btnRefresh;

    @NonNull
    public final ImageView imgStartBtn;

    @NonNull
    public final ImageView ivGpsStrength;

    @NonNull
    public final AppCompatImageView ivSportTip;

    @NonNull
    public final LinearLayout layoutGoalNoSet;

    @NonNull
    public final LinearLayout layoutGoalSet;

    @NonNull
    public final LinearLayout layoutStartBtnTip;

    @NonNull
    public final ImageView mapGoalIc;

    @NonNull
    public final TextureMapView mapView;

    @NonNull
    public final ConstraintLayout permissionNoLocation;

    @NonNull
    public final TextView permissionNoTip;

    @NonNull
    public final TextViewDrawable permissionNoTitle;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextViewDrawable sportTip;

    @NonNull
    public final FrameLayout sportTypeStartBtn;

    @NonNull
    public final TextView tvMapUserId;

    @NonNull
    public final TextView tvMyGoalLabel;

    @NonNull
    public final TextView tvMyGoalPlaceholder;

    @NonNull
    public final TextView tvMyGoalValue;

    @NonNull
    public final TextViewDrawable tvRunningArea;

    @NonNull
    public final TextView tvStartBtnFreezeTime;

    @NonNull
    public final TextView tvStartBtnState;

    @NonNull
    public final TextViewDrawable tvTarget;

    @NonNull
    public final View view;

    private FragmentHomeMapBinding(@NonNull ConstraintLayout rootView, @NonNull ImageView IvLocation, @NonNull LinearLayout btnMapGoal, @NonNull LinearLayout btnMapSportWarmUp, @NonNull ImageView btnRefresh, @NonNull ImageView imgStartBtn, @NonNull ImageView ivGpsStrength, @NonNull AppCompatImageView ivSportTip, @NonNull LinearLayout layoutGoalNoSet, @NonNull LinearLayout layoutGoalSet, @NonNull LinearLayout layoutStartBtnTip, @NonNull ImageView mapGoalIc, @NonNull TextureMapView mapView, @NonNull ConstraintLayout permissionNoLocation, @NonNull TextView permissionNoTip, @NonNull TextViewDrawable permissionNoTitle, @NonNull TextViewDrawable sportTip, @NonNull FrameLayout sportTypeStartBtn, @NonNull TextView tvMapUserId, @NonNull TextView tvMyGoalLabel, @NonNull TextView tvMyGoalPlaceholder, @NonNull TextView tvMyGoalValue, @NonNull TextViewDrawable tvRunningArea, @NonNull TextView tvStartBtnFreezeTime, @NonNull TextView tvStartBtnState, @NonNull TextViewDrawable tvTarget, @NonNull View view) {
        this.rootView = rootView;
        this.IvLocation = IvLocation;
        this.btnMapGoal = btnMapGoal;
        this.btnMapSportWarmUp = btnMapSportWarmUp;
        this.btnRefresh = btnRefresh;
        this.imgStartBtn = imgStartBtn;
        this.ivGpsStrength = ivGpsStrength;
        this.ivSportTip = ivSportTip;
        this.layoutGoalNoSet = layoutGoalNoSet;
        this.layoutGoalSet = layoutGoalSet;
        this.layoutStartBtnTip = layoutStartBtnTip;
        this.mapGoalIc = mapGoalIc;
        this.mapView = mapView;
        this.permissionNoLocation = permissionNoLocation;
        this.permissionNoTip = permissionNoTip;
        this.permissionNoTitle = permissionNoTitle;
        this.sportTip = sportTip;
        this.sportTypeStartBtn = sportTypeStartBtn;
        this.tvMapUserId = tvMapUserId;
        this.tvMyGoalLabel = tvMyGoalLabel;
        this.tvMyGoalPlaceholder = tvMyGoalPlaceholder;
        this.tvMyGoalValue = tvMyGoalValue;
        this.tvRunningArea = tvRunningArea;
        this.tvStartBtnFreezeTime = tvStartBtnFreezeTime;
        this.tvStartBtnState = tvStartBtnState;
        this.tvTarget = tvTarget;
        this.view = view;
    }

    @NonNull
    public static FragmentHomeMapBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.IvLocation;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.btn_map_goal;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
            if (linearLayout != null) {
                i = R.id.btn_map_sport_warm_up;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout2 != null) {
                    i = R.id.btnRefresh;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView2 != null) {
                        i = R.id.img_start_btn;
                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                        if (imageView3 != null) {
                            i = R.id.ivGpsStrength;
                            ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                            if (imageView4 != null) {
                                i = R.id.iv_sport_tip;
                                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                                if (appCompatImageView != null) {
                                    i = R.id.layout_goal_no_set;
                                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                    if (linearLayout3 != null) {
                                        i = R.id.layout_goal_set;
                                        LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                        if (linearLayout4 != null) {
                                            i = R.id.layout_start_btn_tip;
                                            LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                            if (linearLayout5 != null) {
                                                i = R.id.map_goal_ic;
                                                ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                if (imageView5 != null) {
                                                    i = R.id.mapView;
                                                    TextureMapView textureMapView = (TextureMapView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textureMapView != null) {
                                                        i = R.id.permission_no_location;
                                                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                        if (constraintLayout != null) {
                                                            i = R.id.permission_no_tip;
                                                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView != null) {
                                                                i = R.id.permission_no_title;
                                                                TextViewDrawable textViewDrawable = (TextViewDrawable) ViewBindings.findChildViewById(rootView, i);
                                                                if (textViewDrawable != null) {
                                                                    i = R.id.sport_tip;
                                                                    TextViewDrawable textViewDrawable2 = (TextViewDrawable) ViewBindings.findChildViewById(rootView, i);
                                                                    if (textViewDrawable2 != null) {
                                                                        i = R.id.sport_type_start_btn;
                                                                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                                                                        if (frameLayout != null) {
                                                                            i = R.id.tv_map_user_id;
                                                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                            if (textView2 != null) {
                                                                                i = R.id.tv_my_goal_label;
                                                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                if (textView3 != null) {
                                                                                    i = R.id.tv_my_goal_placeholder;
                                                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                    if (textView4 != null) {
                                                                                        i = R.id.tv_my_goal_value;
                                                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                        if (textView5 != null) {
                                                                                            i = R.id.tvRunningArea;
                                                                                            TextViewDrawable textViewDrawable3 = (TextViewDrawable) ViewBindings.findChildViewById(rootView, i);
                                                                                            if (textViewDrawable3 != null) {
                                                                                                i = R.id.tv_start_btn_freeze_time;
                                                                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                if (textView6 != null) {
                                                                                                    i = R.id.tv_start_btn_state;
                                                                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                    if (textView7 != null) {
                                                                                                        i = R.id.tvTarget;
                                                                                                        TextViewDrawable textViewDrawable4 = (TextViewDrawable) ViewBindings.findChildViewById(rootView, i);
                                                                                                        if (textViewDrawable4 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.view))) != null) {
                                                                                                            return new FragmentHomeMapBinding((ConstraintLayout) rootView, imageView, linearLayout, linearLayout2, imageView2, imageView3, imageView4, appCompatImageView, linearLayout3, linearLayout4, linearLayout5, imageView5, textureMapView, constraintLayout, textView, textViewDrawable, textViewDrawable2, frameLayout, textView2, textView3, textView4, textView5, textViewDrawable3, textView6, textView7, textViewDrawable4, findChildViewById);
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
    public static FragmentHomeMapBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static FragmentHomeMapBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_home_map, parent, false);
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
