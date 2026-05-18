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
public final class AttendanceSignOutViewBinding implements ViewBinding {

    @NonNull
    public final TextView attendanceEndTime;

    @NonNull
    public final TextView attendanceLabel;

    @NonNull
    public final TextView attendanceStartTime;

    @NonNull
    public final TextView endValidLabel;

    @NonNull
    public final View line;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView startValidLabel;

    private AttendanceSignOutViewBinding(@NonNull LinearLayout rootView, @NonNull TextView attendanceEndTime, @NonNull TextView attendanceLabel, @NonNull TextView attendanceStartTime, @NonNull TextView endValidLabel, @NonNull View line, @NonNull TextView startValidLabel) {
        this.rootView = rootView;
        this.attendanceEndTime = attendanceEndTime;
        this.attendanceLabel = attendanceLabel;
        this.attendanceStartTime = attendanceStartTime;
        this.endValidLabel = endValidLabel;
        this.line = line;
        this.startValidLabel = startValidLabel;
    }

    @NonNull
    public static AttendanceSignOutViewBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.attendance_end_time;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.attendance_label;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.attendance_start_time;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView3 != null) {
                    i = R.id.end_valid_label;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView4 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.line))) != null) {
                        i = R.id.start_valid_label;
                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView5 != null) {
                            return new AttendanceSignOutViewBinding((LinearLayout) rootView, textView, textView2, textView3, textView4, findChildViewById, textView5);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static AttendanceSignOutViewBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static AttendanceSignOutViewBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.attendance_sign_out_view, parent, false);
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
