package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ItemCourseOrStudentBinding implements ViewBinding {

    @NonNull
    public final ImageView ivArrow;

    @NonNull
    public final View line;

    @NonNull
    public final RelativeLayout rlCourseStu;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final TextView tv11;

    @NonNull
    public final TextView tv12;

    private ItemCourseOrStudentBinding(@NonNull RelativeLayout rootView, @NonNull ImageView ivArrow, @NonNull View line, @NonNull RelativeLayout rlCourseStu, @NonNull TextView tv11, @NonNull TextView tv12) {
        this.rootView = rootView;
        this.ivArrow = ivArrow;
        this.line = line;
        this.rlCourseStu = rlCourseStu;
        this.tv11 = tv11;
        this.tv12 = tv12;
    }

    @NonNull
    public static ItemCourseOrStudentBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.iv_arrow;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.line))) != null) {
            RelativeLayout relativeLayout = (RelativeLayout) rootView;
            i = R.id.tv1_1;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.tv1_2;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    return new ItemCourseOrStudentBinding(relativeLayout, imageView, findChildViewById, relativeLayout, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemCourseOrStudentBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemCourseOrStudentBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_course_or_student, parent, false);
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
