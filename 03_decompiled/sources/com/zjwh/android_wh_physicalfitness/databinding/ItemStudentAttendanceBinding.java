package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.SegmentControlView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ItemStudentAttendanceBinding implements ViewBinding {

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final SegmentControlView scv;

    @NonNull
    public final TextView tvStudentname;

    @NonNull
    public final TextView tvStudentnumber;

    private ItemStudentAttendanceBinding(@NonNull RelativeLayout rootView, @NonNull SegmentControlView scv, @NonNull TextView tvStudentname, @NonNull TextView tvStudentnumber) {
        this.rootView = rootView;
        this.scv = scv;
        this.tvStudentname = tvStudentname;
        this.tvStudentnumber = tvStudentnumber;
    }

    @NonNull
    public static ItemStudentAttendanceBinding bind(@NonNull View rootView) {
        int i = R.id.scv;
        SegmentControlView segmentControlView = (SegmentControlView) ViewBindings.findChildViewById(rootView, i);
        if (segmentControlView != null) {
            i = R.id.tv_studentname;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.tv_studentnumber;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    return new ItemStudentAttendanceBinding((RelativeLayout) rootView, segmentControlView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemStudentAttendanceBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemStudentAttendanceBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_student_attendance, parent, false);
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
