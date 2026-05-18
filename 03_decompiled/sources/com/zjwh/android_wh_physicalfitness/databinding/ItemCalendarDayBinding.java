package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ItemCalendarDayBinding implements ViewBinding {

    @NonNull
    public final ImageView calendarDayCheckIcon;

    @NonNull
    public final TextView calendarDayText;

    @NonNull
    public final TextView calendarDayTodayText;

    @NonNull
    private final FrameLayout rootView;

    private ItemCalendarDayBinding(@NonNull FrameLayout rootView, @NonNull ImageView calendarDayCheckIcon, @NonNull TextView calendarDayText, @NonNull TextView calendarDayTodayText) {
        this.rootView = rootView;
        this.calendarDayCheckIcon = calendarDayCheckIcon;
        this.calendarDayText = calendarDayText;
        this.calendarDayTodayText = calendarDayTodayText;
    }

    @NonNull
    public static ItemCalendarDayBinding bind(@NonNull View rootView) {
        int i = R.id.calendar_day_check_icon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.calendar_day_text;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.calendar_day_today_text;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    return new ItemCalendarDayBinding((FrameLayout) rootView, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemCalendarDayBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemCalendarDayBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_calendar_day, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
