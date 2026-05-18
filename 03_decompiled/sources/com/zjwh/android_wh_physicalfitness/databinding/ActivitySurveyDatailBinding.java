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
public final class ActivitySurveyDatailBinding implements ViewBinding {

    @NonNull
    public final TextView everyoneLuck;

    @NonNull
    public final TextView rewardName;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final ImageView surveyIv;

    @NonNull
    public final TextView surveyJoin;

    @NonNull
    public final TextView surveyTime;

    @NonNull
    public final TextView surveyTitle;

    private ActivitySurveyDatailBinding(@NonNull LinearLayout rootView, @NonNull TextView everyoneLuck, @NonNull TextView rewardName, @NonNull ImageView surveyIv, @NonNull TextView surveyJoin, @NonNull TextView surveyTime, @NonNull TextView surveyTitle) {
        this.rootView = rootView;
        this.everyoneLuck = everyoneLuck;
        this.rewardName = rewardName;
        this.surveyIv = surveyIv;
        this.surveyJoin = surveyJoin;
        this.surveyTime = surveyTime;
        this.surveyTitle = surveyTitle;
    }

    @NonNull
    public static ActivitySurveyDatailBinding bind(@NonNull View rootView) {
        int i = R.id.everyone_luck;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.rewardName;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.survey_iv;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.survey_join;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        i = R.id.survey_time;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView4 != null) {
                            i = R.id.survey_title;
                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView5 != null) {
                                return new ActivitySurveyDatailBinding((LinearLayout) rootView, textView, textView2, imageView, textView3, textView4, textView5);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivitySurveyDatailBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivitySurveyDatailBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_survey_datail, parent, false);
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
