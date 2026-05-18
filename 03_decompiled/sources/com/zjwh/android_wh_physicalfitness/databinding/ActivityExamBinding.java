package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityExamBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout clControl;

    @NonNull
    public final CoordinatorLayout coordinator;

    @NonNull
    public final ConstraintLayout layoutTitle;

    @NonNull
    public final ImageButton leftImage;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final RecyclerView rvContent;

    @NonNull
    public final TextView tv01;

    @NonNull
    public final TextView tvErrorNum;

    @NonNull
    public final TextView tvPoint;

    @NonNull
    public final TextView tvProgress;

    @NonNull
    public final TextView tvRightNum;

    @NonNull
    public final TextView tvSubmit;

    @NonNull
    public final TextView tvTitle;

    @NonNull
    public final View vMask;

    @NonNull
    public final ViewPager2 viewPage;

    private ActivityExamBinding(@NonNull ConstraintLayout rootView, @NonNull ConstraintLayout clControl, @NonNull CoordinatorLayout coordinator, @NonNull ConstraintLayout layoutTitle, @NonNull ImageButton leftImage, @NonNull RecyclerView rvContent, @NonNull TextView tv01, @NonNull TextView tvErrorNum, @NonNull TextView tvPoint, @NonNull TextView tvProgress, @NonNull TextView tvRightNum, @NonNull TextView tvSubmit, @NonNull TextView tvTitle, @NonNull View vMask, @NonNull ViewPager2 viewPage) {
        this.rootView = rootView;
        this.clControl = clControl;
        this.coordinator = coordinator;
        this.layoutTitle = layoutTitle;
        this.leftImage = leftImage;
        this.rvContent = rvContent;
        this.tv01 = tv01;
        this.tvErrorNum = tvErrorNum;
        this.tvPoint = tvPoint;
        this.tvProgress = tvProgress;
        this.tvRightNum = tvRightNum;
        this.tvSubmit = tvSubmit;
        this.tvTitle = tvTitle;
        this.vMask = vMask;
        this.viewPage = viewPage;
    }

    @NonNull
    public static ActivityExamBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.cl_control;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
        if (constraintLayout != null) {
            i = R.id.coordinator;
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) ViewBindings.findChildViewById(rootView, i);
            if (coordinatorLayout != null) {
                i = R.id.layout_title;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                if (constraintLayout2 != null) {
                    i = R.id.left_image;
                    ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, i);
                    if (imageButton != null) {
                        i = R.id.rv_content;
                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                        if (recyclerView != null) {
                            i = R.id.tv_01;
                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView != null) {
                                i = R.id.tv_error_num;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView2 != null) {
                                    i = R.id.tv_point;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView3 != null) {
                                        i = R.id.tv_progress;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView4 != null) {
                                            i = R.id.tv_right_num;
                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView5 != null) {
                                                i = R.id.tv_submit;
                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView6 != null) {
                                                    i = R.id.tv_title;
                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView7 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.v_mask))) != null) {
                                                        i = R.id.view_page;
                                                        ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(rootView, i);
                                                        if (viewPager2 != null) {
                                                            return new ActivityExamBinding((ConstraintLayout) rootView, constraintLayout, coordinatorLayout, constraintLayout2, imageButton, recyclerView, textView, textView2, textView3, textView4, textView5, textView6, textView7, findChildViewById, viewPager2);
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
    public static ActivityExamBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityExamBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_exam, parent, false);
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
