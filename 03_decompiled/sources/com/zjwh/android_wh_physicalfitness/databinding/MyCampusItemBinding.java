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
public final class MyCampusItemBinding implements ViewBinding {

    @NonNull
    public final LinearLayout activityChangeSchool;

    @NonNull
    public final View currentLine;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView tvCurrentSchool;

    private MyCampusItemBinding(@NonNull LinearLayout rootView, @NonNull LinearLayout activityChangeSchool, @NonNull View currentLine, @NonNull TextView tvCurrentSchool) {
        this.rootView = rootView;
        this.activityChangeSchool = activityChangeSchool;
        this.currentLine = currentLine;
        this.tvCurrentSchool = tvCurrentSchool;
    }

    @NonNull
    public static MyCampusItemBinding bind(@NonNull View rootView) {
        LinearLayout linearLayout = (LinearLayout) rootView;
        int i = R.id.current_line;
        View findChildViewById = ViewBindings.findChildViewById(rootView, i);
        if (findChildViewById != null) {
            i = R.id.tv_current_school;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                return new MyCampusItemBinding(linearLayout, linearLayout, findChildViewById, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static MyCampusItemBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static MyCampusItemBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.my_campus_item, parent, false);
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
