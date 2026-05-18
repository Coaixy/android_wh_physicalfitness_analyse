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
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityExtraPointDetailBinding implements ViewBinding {

    @NonNull
    public final TextView adminData1;

    @NonNull
    public final TextView adminData2;

    @NonNull
    public final LinearLayout adminDataLayout;

    @NonNull
    public final TextView adminExtraTime;

    @NonNull
    public final FrameLayout adminTitleLayout;

    @NonNull
    public final LinearLayout bottomView;

    @NonNull
    public final ImageView ivNode1;

    @NonNull
    public final ImageView ivNode2;

    @NonNull
    public final ImageView ivNode3;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final RecyclerView rvCredential;

    @NonNull
    public final TextView teacherData1;

    @NonNull
    public final TextView teacherData2;

    @NonNull
    public final LinearLayout teacherDataLayout;

    @NonNull
    public final TextView teacherExtraTime;

    @NonNull
    public final FrameLayout teacherTitleLayout;

    @NonNull
    public final TitleBar toolBar;

    @NonNull
    public final TextView tvCommit;

    @NonNull
    public final TextView tvExtraTime;

    @NonNull
    public final TextView tvNode1;

    @NonNull
    public final TextView tvNode2;

    @NonNull
    public final TextView tvNode3;

    @NonNull
    public final TextView tvSemester;

    @NonNull
    public final TextView tvTip;

    @NonNull
    public final TextView tvType;

    @NonNull
    public final View vLine1;

    @NonNull
    public final View vLine2;

    private ActivityExtraPointDetailBinding(@NonNull ConstraintLayout rootView, @NonNull TextView adminData1, @NonNull TextView adminData2, @NonNull LinearLayout adminDataLayout, @NonNull TextView adminExtraTime, @NonNull FrameLayout adminTitleLayout, @NonNull LinearLayout bottomView, @NonNull ImageView ivNode1, @NonNull ImageView ivNode2, @NonNull ImageView ivNode3, @NonNull RecyclerView rvCredential, @NonNull TextView teacherData1, @NonNull TextView teacherData2, @NonNull LinearLayout teacherDataLayout, @NonNull TextView teacherExtraTime, @NonNull FrameLayout teacherTitleLayout, @NonNull TitleBar toolBar, @NonNull TextView tvCommit, @NonNull TextView tvExtraTime, @NonNull TextView tvNode1, @NonNull TextView tvNode2, @NonNull TextView tvNode3, @NonNull TextView tvSemester, @NonNull TextView tvTip, @NonNull TextView tvType, @NonNull View vLine1, @NonNull View vLine2) {
        this.rootView = rootView;
        this.adminData1 = adminData1;
        this.adminData2 = adminData2;
        this.adminDataLayout = adminDataLayout;
        this.adminExtraTime = adminExtraTime;
        this.adminTitleLayout = adminTitleLayout;
        this.bottomView = bottomView;
        this.ivNode1 = ivNode1;
        this.ivNode2 = ivNode2;
        this.ivNode3 = ivNode3;
        this.rvCredential = rvCredential;
        this.teacherData1 = teacherData1;
        this.teacherData2 = teacherData2;
        this.teacherDataLayout = teacherDataLayout;
        this.teacherExtraTime = teacherExtraTime;
        this.teacherTitleLayout = teacherTitleLayout;
        this.toolBar = toolBar;
        this.tvCommit = tvCommit;
        this.tvExtraTime = tvExtraTime;
        this.tvNode1 = tvNode1;
        this.tvNode2 = tvNode2;
        this.tvNode3 = tvNode3;
        this.tvSemester = tvSemester;
        this.tvTip = tvTip;
        this.tvType = tvType;
        this.vLine1 = vLine1;
        this.vLine2 = vLine2;
    }

    @NonNull
    public static ActivityExtraPointDetailBinding bind(@NonNull View rootView) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.admin_data_1;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.admin_data_2;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.admin_data_layout;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout != null) {
                    i = R.id.admin_extraTime;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        i = R.id.admin_title_layout;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                        if (frameLayout != null) {
                            i = R.id.bottomView;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                            if (linearLayout2 != null) {
                                i = R.id.ivNode1;
                                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                if (imageView != null) {
                                    i = R.id.ivNode2;
                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                    if (imageView2 != null) {
                                        i = R.id.ivNode3;
                                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                        if (imageView3 != null) {
                                            i = R.id.rvCredential;
                                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                            if (recyclerView != null) {
                                                i = R.id.teacher_data_1;
                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView4 != null) {
                                                    i = R.id.teacher_data_2;
                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView5 != null) {
                                                        i = R.id.teacher_data_layout;
                                                        LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                        if (linearLayout3 != null) {
                                                            i = R.id.teacher_extraTime;
                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView6 != null) {
                                                                i = R.id.teacher_title_layout;
                                                                FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                                                                if (frameLayout2 != null) {
                                                                    i = R.id.tool_bar;
                                                                    TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                                                                    if (titleBar != null) {
                                                                        i = R.id.tvCommit;
                                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                        if (textView7 != null) {
                                                                            i = R.id.tvExtraTime;
                                                                            TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                            if (textView8 != null) {
                                                                                i = R.id.tvNode1;
                                                                                TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                if (textView9 != null) {
                                                                                    i = R.id.tvNode2;
                                                                                    TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                    if (textView10 != null) {
                                                                                        i = R.id.tvNode3;
                                                                                        TextView textView11 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                        if (textView11 != null) {
                                                                                            i = R.id.tv_semester;
                                                                                            TextView textView12 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                            if (textView12 != null) {
                                                                                                i = R.id.tv_tip;
                                                                                                TextView textView13 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                if (textView13 != null) {
                                                                                                    i = R.id.tv_type;
                                                                                                    TextView textView14 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                    if (textView14 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.vLine1))) != null && (findChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.vLine2))) != null) {
                                                                                                        return new ActivityExtraPointDetailBinding((ConstraintLayout) rootView, textView, textView2, linearLayout, textView3, frameLayout, linearLayout2, imageView, imageView2, imageView3, recyclerView, textView4, textView5, linearLayout3, textView6, frameLayout2, titleBar, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, findChildViewById, findChildViewById2);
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
    public static ActivityExtraPointDetailBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityExtraPointDetailBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_extra_point_detail, parent, false);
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
