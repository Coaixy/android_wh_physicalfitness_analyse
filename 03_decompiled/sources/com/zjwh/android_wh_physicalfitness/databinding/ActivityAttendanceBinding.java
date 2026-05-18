package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityAttendanceBinding implements ViewBinding {

    @NonNull
    public final TextView attendanceName;

    @NonNull
    public final ViewStub attendanceSignInView;

    @NonNull
    public final ViewStub attendanceSignOutView;

    @NonNull
    public final ViewStub attendanceUnsignView;

    @NonNull
    public final TextView attendanceValid;

    @NonNull
    public final TextView attendanceValidTime;

    @NonNull
    public final TextView bottomTipText;

    @NonNull
    public final LinearLayout headerLayout;

    @NonNull
    public final StatusLayout loadingView;

    @NonNull
    public final LinearLayout nameLayout;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final ImageView userIcon;

    @NonNull
    public final TextView userName;

    private ActivityAttendanceBinding(@NonNull LinearLayout rootView, @NonNull TextView attendanceName, @NonNull ViewStub attendanceSignInView, @NonNull ViewStub attendanceSignOutView, @NonNull ViewStub attendanceUnsignView, @NonNull TextView attendanceValid, @NonNull TextView attendanceValidTime, @NonNull TextView bottomTipText, @NonNull LinearLayout headerLayout, @NonNull StatusLayout loadingView, @NonNull LinearLayout nameLayout, @NonNull ImageView userIcon, @NonNull TextView userName) {
        this.rootView = rootView;
        this.attendanceName = attendanceName;
        this.attendanceSignInView = attendanceSignInView;
        this.attendanceSignOutView = attendanceSignOutView;
        this.attendanceUnsignView = attendanceUnsignView;
        this.attendanceValid = attendanceValid;
        this.attendanceValidTime = attendanceValidTime;
        this.bottomTipText = bottomTipText;
        this.headerLayout = headerLayout;
        this.loadingView = loadingView;
        this.nameLayout = nameLayout;
        this.userIcon = userIcon;
        this.userName = userName;
    }

    @NonNull
    public static ActivityAttendanceBinding bind(@NonNull View rootView) {
        int i = R.id.attendanceName;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.attendance_sign_in_view;
            ViewStub viewStub = (ViewStub) ViewBindings.findChildViewById(rootView, i);
            if (viewStub != null) {
                i = R.id.attendance_sign_out_view;
                ViewStub viewStub2 = (ViewStub) ViewBindings.findChildViewById(rootView, i);
                if (viewStub2 != null) {
                    i = R.id.attendance_unsign_view;
                    ViewStub viewStub3 = (ViewStub) ViewBindings.findChildViewById(rootView, i);
                    if (viewStub3 != null) {
                        i = R.id.attendance_valid;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView2 != null) {
                            i = R.id.attendance_valid_time;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView3 != null) {
                                i = R.id.bottom_tip_text;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView4 != null) {
                                    i = R.id.headerLayout;
                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                    if (linearLayout != null) {
                                        i = R.id.loading_view;
                                        StatusLayout statusLayout = (StatusLayout) ViewBindings.findChildViewById(rootView, i);
                                        if (statusLayout != null) {
                                            i = R.id.nameLayout;
                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                            if (linearLayout2 != null) {
                                                i = R.id.user_icon;
                                                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                if (imageView != null) {
                                                    i = R.id.user_name;
                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView5 != null) {
                                                        return new ActivityAttendanceBinding((LinearLayout) rootView, textView, viewStub, viewStub2, viewStub3, textView2, textView3, textView4, linearLayout, statusLayout, linearLayout2, imageView, textView5);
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
    public static ActivityAttendanceBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityAttendanceBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_attendance, parent, false);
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
