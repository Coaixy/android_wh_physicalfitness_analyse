package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class NotificationRunningBinding implements ViewBinding {

    @NonNull
    public final TextView notificationRunningDistanceLabel;

    @NonNull
    public final TextView notificationRunningDistanceValue;

    @NonNull
    public final ImageView notificationRunningIcon;

    @NonNull
    public final ImageView notificationRunningLogo;

    @NonNull
    public final TextView notificationRunningPaceLabel;

    @NonNull
    public final TextView notificationRunningPaceValue;

    @NonNull
    public final TextView notificationRunningTimeLabel;

    @NonNull
    public final TextView notificationRunningTimeValue;

    @NonNull
    public final TextView notificationRunningTitle;

    @NonNull
    private final LinearLayout rootView;

    private NotificationRunningBinding(@NonNull LinearLayout rootView, @NonNull TextView notificationRunningDistanceLabel, @NonNull TextView notificationRunningDistanceValue, @NonNull ImageView notificationRunningIcon, @NonNull ImageView notificationRunningLogo, @NonNull TextView notificationRunningPaceLabel, @NonNull TextView notificationRunningPaceValue, @NonNull TextView notificationRunningTimeLabel, @NonNull TextView notificationRunningTimeValue, @NonNull TextView notificationRunningTitle) {
        this.rootView = rootView;
        this.notificationRunningDistanceLabel = notificationRunningDistanceLabel;
        this.notificationRunningDistanceValue = notificationRunningDistanceValue;
        this.notificationRunningIcon = notificationRunningIcon;
        this.notificationRunningLogo = notificationRunningLogo;
        this.notificationRunningPaceLabel = notificationRunningPaceLabel;
        this.notificationRunningPaceValue = notificationRunningPaceValue;
        this.notificationRunningTimeLabel = notificationRunningTimeLabel;
        this.notificationRunningTimeValue = notificationRunningTimeValue;
        this.notificationRunningTitle = notificationRunningTitle;
    }

    @NonNull
    public static NotificationRunningBinding bind(@NonNull View rootView) {
        int i = R.id.notification_running_distance_label;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.notification_running_distance_value;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.notification_running_icon;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.notification_running_logo;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView2 != null) {
                        i = R.id.notification_running_pace_label;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            i = R.id.notification_running_pace_value;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView4 != null) {
                                i = R.id.notification_running_time_label;
                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView5 != null) {
                                    i = R.id.notification_running_time_value;
                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView6 != null) {
                                        i = R.id.notification_running_title;
                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView7 != null) {
                                            return new NotificationRunningBinding((LinearLayout) rootView, textView, textView2, imageView, imageView2, textView3, textView4, textView5, textView6, textView7);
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
    public static NotificationRunningBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static NotificationRunningBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.notification_running, parent, false);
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
