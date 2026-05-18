package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class AttendanceUnsignViewBinding implements ViewBinding {

    @NonNull
    public final TextView attendanceCheckLabel;

    @NonNull
    public final TextView attendanceCheckTime;

    @NonNull
    public final TextView attendanceEndTime;

    @NonNull
    public final TextView attendanceRange;

    @NonNull
    public final TextView attendanceStartTime;

    @NonNull
    public final LinearLayout checkLayout;

    @NonNull
    public final View line;

    @NonNull
    private final RelativeLayout rootView;

    private AttendanceUnsignViewBinding(@NonNull RelativeLayout rootView, @NonNull TextView attendanceCheckLabel, @NonNull TextView attendanceCheckTime, @NonNull TextView attendanceEndTime, @NonNull TextView attendanceRange, @NonNull TextView attendanceStartTime, @NonNull LinearLayout checkLayout, @NonNull View line) {
        this.rootView = rootView;
        this.attendanceCheckLabel = attendanceCheckLabel;
        this.attendanceCheckTime = attendanceCheckTime;
        this.attendanceEndTime = attendanceEndTime;
        this.attendanceRange = attendanceRange;
        this.attendanceStartTime = attendanceStartTime;
        this.checkLayout = checkLayout;
        this.line = line;
    }

    @NonNull
    public static AttendanceUnsignViewBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.attendance_check_label;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.attendance_check_time;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.attendance_end_time;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView3 != null) {
                    i = R.id.attendance_range;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView4 != null) {
                        i = R.id.attendance_start_time;
                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView5 != null) {
                            i = R.id.check_layout;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                            if (linearLayout != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.line))) != null) {
                                return new AttendanceUnsignViewBinding((RelativeLayout) rootView, textView, textView2, textView3, textView4, textView5, linearLayout, findChildViewById);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static AttendanceUnsignViewBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static AttendanceUnsignViewBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.attendance_unsign_view, parent, false);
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
