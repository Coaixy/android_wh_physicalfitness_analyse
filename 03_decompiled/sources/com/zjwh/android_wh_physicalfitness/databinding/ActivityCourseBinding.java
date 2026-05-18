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
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import com.zjwh.android_wh_physicalfitness.view.TextViewDrawable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityCourseBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout clTeacherCourse;

    @NonNull
    public final FrameLayout ffExit;

    @NonNull
    public final Guideline guideLine;

    @NonNull
    public final TextViewDrawable ivArrow;

    @NonNull
    public final ImageView ivExitClass;

    @NonNull
    public final StatusLayout loadingEmptyLayout;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView tvClassTip;

    @NonNull
    public final TextView tvCourse;

    @NonNull
    public final TextView tvSelectCourseTimeRange1;

    @NonNull
    public final TextView tvSemesterName;

    @NonNull
    public final TextView tvTeacher;

    private ActivityCourseBinding(@NonNull LinearLayout rootView, @NonNull ConstraintLayout clTeacherCourse, @NonNull FrameLayout ffExit, @NonNull Guideline guideLine, @NonNull TextViewDrawable ivArrow, @NonNull ImageView ivExitClass, @NonNull StatusLayout loadingEmptyLayout, @NonNull TextView tvClassTip, @NonNull TextView tvCourse, @NonNull TextView tvSelectCourseTimeRange1, @NonNull TextView tvSemesterName, @NonNull TextView tvTeacher) {
        this.rootView = rootView;
        this.clTeacherCourse = clTeacherCourse;
        this.ffExit = ffExit;
        this.guideLine = guideLine;
        this.ivArrow = ivArrow;
        this.ivExitClass = ivExitClass;
        this.loadingEmptyLayout = loadingEmptyLayout;
        this.tvClassTip = tvClassTip;
        this.tvCourse = tvCourse;
        this.tvSelectCourseTimeRange1 = tvSelectCourseTimeRange1;
        this.tvSemesterName = tvSemesterName;
        this.tvTeacher = tvTeacher;
    }

    @NonNull
    public static ActivityCourseBinding bind(@NonNull View rootView) {
        int i = R.id.clTeacherCourse;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
        if (constraintLayout != null) {
            i = R.id.ff_exit;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
            if (frameLayout != null) {
                i = R.id.guideLine;
                Guideline guideline = (Guideline) ViewBindings.findChildViewById(rootView, i);
                if (guideline != null) {
                    i = R.id.ivArrow;
                    TextViewDrawable textViewDrawable = (TextViewDrawable) ViewBindings.findChildViewById(rootView, i);
                    if (textViewDrawable != null) {
                        i = R.id.iv_exit_class;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                        if (imageView != null) {
                            i = R.id.loadingEmptyLayout;
                            StatusLayout statusLayout = (StatusLayout) ViewBindings.findChildViewById(rootView, i);
                            if (statusLayout != null) {
                                i = R.id.tv_class_tip;
                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView != null) {
                                    i = R.id.tvCourse;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView2 != null) {
                                        i = R.id.tvSelectCourseTimeRange1;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView3 != null) {
                                            i = R.id.tvSemesterName;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView4 != null) {
                                                i = R.id.tvTeacher;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView5 != null) {
                                                    return new ActivityCourseBinding((LinearLayout) rootView, constraintLayout, frameLayout, guideline, textViewDrawable, imageView, statusLayout, textView, textView2, textView3, textView4, textView5);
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
    public static ActivityCourseBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityCourseBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_course, parent, false);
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
