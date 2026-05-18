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
import androidx.constraintlayout.widget.Group;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.utils.map.WHMapView;
import com.zjwh.android_wh_physicalfitness.view.TextViewDrawable;
import com.zjwh.android_wh_physicalfitness.view.running.RunningButtonView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class FragmentOutdoorBinding implements ViewBinding {

    @NonNull
    public final ImageView IvLocation;

    @NonNull
    public final ImageView imageView2;

    @NonNull
    public final ImageView ivGpsStrength;

    @NonNull
    public final WHMapView mapView;

    @NonNull
    public final ConstraintLayout permissionNoLocation;

    @NonNull
    public final TextView permissionNoTip;

    @NonNull
    public final TextViewDrawable permissionNoTitle;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final Group sportToDayWarmUpTip;

    @NonNull
    public final CardView sportTypeMap;

    @NonNull
    public final RunningButtonView sportTypeStartBtn;

    @NonNull
    public final ImageView sportWarmUp;

    @NonNull
    public final TextView sportWarmUpTip;

    @NonNull
    public final View view;

    private FragmentOutdoorBinding(@NonNull ConstraintLayout rootView, @NonNull ImageView IvLocation, @NonNull ImageView imageView2, @NonNull ImageView ivGpsStrength, @NonNull WHMapView mapView, @NonNull ConstraintLayout permissionNoLocation, @NonNull TextView permissionNoTip, @NonNull TextViewDrawable permissionNoTitle, @NonNull Group sportToDayWarmUpTip, @NonNull CardView sportTypeMap, @NonNull RunningButtonView sportTypeStartBtn, @NonNull ImageView sportWarmUp, @NonNull TextView sportWarmUpTip, @NonNull View view) {
        this.rootView = rootView;
        this.IvLocation = IvLocation;
        this.imageView2 = imageView2;
        this.ivGpsStrength = ivGpsStrength;
        this.mapView = mapView;
        this.permissionNoLocation = permissionNoLocation;
        this.permissionNoTip = permissionNoTip;
        this.permissionNoTitle = permissionNoTitle;
        this.sportToDayWarmUpTip = sportToDayWarmUpTip;
        this.sportTypeMap = sportTypeMap;
        this.sportTypeStartBtn = sportTypeStartBtn;
        this.sportWarmUp = sportWarmUp;
        this.sportWarmUpTip = sportWarmUpTip;
        this.view = view;
    }

    @NonNull
    public static FragmentOutdoorBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.IvLocation;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.imageView2;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView2 != null) {
                i = R.id.ivGpsStrength;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView3 != null) {
                    i = R.id.mapView;
                    WHMapView wHMapView = (WHMapView) ViewBindings.findChildViewById(rootView, i);
                    if (wHMapView != null) {
                        i = R.id.permission_no_location;
                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                        if (constraintLayout != null) {
                            i = R.id.permission_no_tip;
                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView != null) {
                                i = R.id.permission_no_title;
                                TextViewDrawable textViewDrawable = (TextViewDrawable) ViewBindings.findChildViewById(rootView, i);
                                if (textViewDrawable != null) {
                                    i = R.id.sport_to_day_warm_up_tip;
                                    Group group = (Group) ViewBindings.findChildViewById(rootView, i);
                                    if (group != null) {
                                        i = R.id.sport_type_map;
                                        CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, i);
                                        if (cardView != null) {
                                            i = R.id.sport_type_start_btn;
                                            RunningButtonView runningButtonView = (RunningButtonView) ViewBindings.findChildViewById(rootView, i);
                                            if (runningButtonView != null) {
                                                i = R.id.sport_warm_up;
                                                ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                if (imageView4 != null) {
                                                    i = R.id.sport_warm_up_tip;
                                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView2 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.view))) != null) {
                                                        return new FragmentOutdoorBinding((ConstraintLayout) rootView, imageView, imageView2, imageView3, wHMapView, constraintLayout, textView, textViewDrawable, group, cardView, runningButtonView, imageView4, textView2, findChildViewById);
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
    public static FragmentOutdoorBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static FragmentOutdoorBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_outdoor, parent, false);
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
