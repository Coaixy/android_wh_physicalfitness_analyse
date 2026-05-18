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
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityMyAppealInfoBinding implements ViewBinding {

    @NonNull
    public final LinearLayout activityMyAppealInfo;

    @NonNull
    public final TextView etAppealInfo;

    @NonNull
    public final StatusLayout loadingEmptyLayout;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView tvAppealPerson;

    @NonNull
    public final TextView tvAppealResult;

    @NonNull
    public final TextView tvAppealTime;

    private ActivityMyAppealInfoBinding(@NonNull LinearLayout rootView, @NonNull LinearLayout activityMyAppealInfo, @NonNull TextView etAppealInfo, @NonNull StatusLayout loadingEmptyLayout, @NonNull TextView tvAppealPerson, @NonNull TextView tvAppealResult, @NonNull TextView tvAppealTime) {
        this.rootView = rootView;
        this.activityMyAppealInfo = activityMyAppealInfo;
        this.etAppealInfo = etAppealInfo;
        this.loadingEmptyLayout = loadingEmptyLayout;
        this.tvAppealPerson = tvAppealPerson;
        this.tvAppealResult = tvAppealResult;
        this.tvAppealTime = tvAppealTime;
    }

    @NonNull
    public static ActivityMyAppealInfoBinding bind(@NonNull View rootView) {
        LinearLayout linearLayout = (LinearLayout) rootView;
        int i = R.id.et_appeal_info;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.loading_empty_layout;
            StatusLayout statusLayout = (StatusLayout) ViewBindings.findChildViewById(rootView, i);
            if (statusLayout != null) {
                i = R.id.tv_appeal_person;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.tv_appeal_result;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        i = R.id.tv_appeal_time;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView4 != null) {
                            return new ActivityMyAppealInfoBinding(linearLayout, linearLayout, textView, statusLayout, textView2, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityMyAppealInfoBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityMyAppealInfoBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_my_appeal_info, parent, false);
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
