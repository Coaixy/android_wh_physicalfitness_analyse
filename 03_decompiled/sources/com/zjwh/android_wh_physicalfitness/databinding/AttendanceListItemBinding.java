package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class AttendanceListItemBinding implements ViewBinding {

    @NonNull
    public final TextView attendanceState;

    @NonNull
    public final TextView attendanceTime;

    @NonNull
    public final LinearLayout attendanceValidLayout;

    @NonNull
    public final TextView attendanceValidTime;

    @NonNull
    public final View line;

    @NonNull
    private final LinearLayout rootView;

    private AttendanceListItemBinding(@NonNull LinearLayout rootView, @NonNull TextView attendanceState, @NonNull TextView attendanceTime, @NonNull LinearLayout attendanceValidLayout, @NonNull TextView attendanceValidTime, @NonNull View line) {
        this.rootView = rootView;
        this.attendanceState = attendanceState;
        this.attendanceTime = attendanceTime;
        this.attendanceValidLayout = attendanceValidLayout;
        this.attendanceValidTime = attendanceValidTime;
        this.line = line;
    }

    @NonNull
    public static AttendanceListItemBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.attendance_state;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.attendance_time;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.attendance_valid_layout;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout != null) {
                    i = R.id.attendance_valid_time;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView3 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.line))) != null) {
                        return new AttendanceListItemBinding((LinearLayout) rootView, textView, textView2, linearLayout, textView3, findChildViewById);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static AttendanceListItemBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static AttendanceListItemBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.attendance_list_item, parent, false);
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
