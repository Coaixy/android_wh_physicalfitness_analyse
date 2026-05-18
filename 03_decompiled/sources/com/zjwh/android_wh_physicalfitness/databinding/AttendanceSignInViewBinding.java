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
public final class AttendanceSignInViewBinding implements ViewBinding {

    @NonNull
    public final TextView attendanceCheckTime;

    @NonNull
    public final TextView attendanceEndTime;

    @NonNull
    public final TextView attendanceLabel;

    @NonNull
    public final TextView attendanceRange;

    @NonNull
    public final TextView attendanceStartTime;

    @NonNull
    public final TextView checkBtnLabel;

    @NonNull
    public final LinearLayout checkLayout;

    @NonNull
    public final View line;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView validLabel;

    @NonNull
    public final TextView validTip;

    private AttendanceSignInViewBinding(@NonNull LinearLayout rootView, @NonNull TextView attendanceCheckTime, @NonNull TextView attendanceEndTime, @NonNull TextView attendanceLabel, @NonNull TextView attendanceRange, @NonNull TextView attendanceStartTime, @NonNull TextView checkBtnLabel, @NonNull LinearLayout checkLayout, @NonNull View line, @NonNull TextView validLabel, @NonNull TextView validTip) {
        this.rootView = rootView;
        this.attendanceCheckTime = attendanceCheckTime;
        this.attendanceEndTime = attendanceEndTime;
        this.attendanceLabel = attendanceLabel;
        this.attendanceRange = attendanceRange;
        this.attendanceStartTime = attendanceStartTime;
        this.checkBtnLabel = checkBtnLabel;
        this.checkLayout = checkLayout;
        this.line = line;
        this.validLabel = validLabel;
        this.validTip = validTip;
    }

    @NonNull
    public static AttendanceSignInViewBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.attendance_check_time;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.attendance_end_time;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.attendance_label;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView3 != null) {
                    i = R.id.attendance_range;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView4 != null) {
                        i = R.id.attendance_start_time;
                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView5 != null) {
                            i = R.id.check_btn_label;
                            TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView6 != null) {
                                i = R.id.check_layout;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                if (linearLayout != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.line))) != null) {
                                    i = R.id.valid_label;
                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView7 != null) {
                                        i = R.id.valid_tip;
                                        TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView8 != null) {
                                            return new AttendanceSignInViewBinding((LinearLayout) rootView, textView, textView2, textView3, textView4, textView5, textView6, linearLayout, findChildViewById, textView7, textView8);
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
    public static AttendanceSignInViewBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static AttendanceSignInViewBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.attendance_sign_in_view, parent, false);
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
