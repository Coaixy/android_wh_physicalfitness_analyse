package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.bar.TitleBar;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityExamModuleBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout clFormal;

    @NonNull
    public final ConstraintLayout clSimulate;

    @NonNull
    public final ImageView ivFormalArrow;

    @NonNull
    public final ImageView ivSimulateArrow;

    @NonNull
    public final ConstraintLayout llPoint;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final SmartRefreshLayout smartRefresh;

    @NonNull
    public final TitleBar toolBar;

    @NonNull
    public final TextView tvFormal;

    @NonNull
    public final TextView tvFormalDate;

    @NonNull
    public final TextView tvFormalStart;

    @NonNull
    public final TextView tvPoint;

    @NonNull
    public final TextView tvSimulate;

    @NonNull
    public final TextView tvSimulateDate;

    @NonNull
    public final TextView tvSimulateEnd;

    @NonNull
    public final TextView tvTips;

    private ActivityExamModuleBinding(@NonNull LinearLayout rootView, @NonNull ConstraintLayout clFormal, @NonNull ConstraintLayout clSimulate, @NonNull ImageView ivFormalArrow, @NonNull ImageView ivSimulateArrow, @NonNull ConstraintLayout llPoint, @NonNull SmartRefreshLayout smartRefresh, @NonNull TitleBar toolBar, @NonNull TextView tvFormal, @NonNull TextView tvFormalDate, @NonNull TextView tvFormalStart, @NonNull TextView tvPoint, @NonNull TextView tvSimulate, @NonNull TextView tvSimulateDate, @NonNull TextView tvSimulateEnd, @NonNull TextView tvTips) {
        this.rootView = rootView;
        this.clFormal = clFormal;
        this.clSimulate = clSimulate;
        this.ivFormalArrow = ivFormalArrow;
        this.ivSimulateArrow = ivSimulateArrow;
        this.llPoint = llPoint;
        this.smartRefresh = smartRefresh;
        this.toolBar = toolBar;
        this.tvFormal = tvFormal;
        this.tvFormalDate = tvFormalDate;
        this.tvFormalStart = tvFormalStart;
        this.tvPoint = tvPoint;
        this.tvSimulate = tvSimulate;
        this.tvSimulateDate = tvSimulateDate;
        this.tvSimulateEnd = tvSimulateEnd;
        this.tvTips = tvTips;
    }

    @NonNull
    public static ActivityExamModuleBinding bind(@NonNull View rootView) {
        int i = R.id.cl_formal;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
        if (constraintLayout != null) {
            i = R.id.cl_simulate;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
            if (constraintLayout2 != null) {
                i = R.id.iv_formal_arrow;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.iv_simulate_arrow;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView2 != null) {
                        i = R.id.ll_point;
                        ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                        if (constraintLayout3 != null) {
                            i = R.id.smart_refresh;
                            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) ViewBindings.findChildViewById(rootView, i);
                            if (smartRefreshLayout != null) {
                                i = R.id.tool_bar;
                                TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                                if (titleBar != null) {
                                    i = R.id.tv_formal;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView != null) {
                                        i = R.id.tv_formal_date;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView2 != null) {
                                            i = R.id.tv_formal_start;
                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView3 != null) {
                                                i = R.id.tv_point;
                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView4 != null) {
                                                    i = R.id.tv_simulate;
                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView5 != null) {
                                                        i = R.id.tv_simulate_date;
                                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView6 != null) {
                                                            i = R.id.tv_simulate_end;
                                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView7 != null) {
                                                                i = R.id.tv_tips;
                                                                TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                if (textView8 != null) {
                                                                    return new ActivityExamModuleBinding((LinearLayout) rootView, constraintLayout, constraintLayout2, imageView, imageView2, constraintLayout3, smartRefreshLayout, titleBar, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8);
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
    public static ActivityExamModuleBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityExamModuleBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_exam_module, parent, false);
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
