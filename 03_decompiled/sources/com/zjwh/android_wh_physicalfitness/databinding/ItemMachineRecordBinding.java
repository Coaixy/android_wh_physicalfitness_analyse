package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ItemMachineRecordBinding implements ViewBinding {

    @NonNull
    public final ImageView ivSportType;

    @NonNull
    public final ConstraintLayout layoutContent;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tvContent;

    @NonNull
    public final TextView tvScoreTime;

    @NonNull
    public final TextView tvSmartDevices;

    @NonNull
    public final TextView tvSportTime;

    @NonNull
    public final TextView tvTitle;

    private ItemMachineRecordBinding(@NonNull ConstraintLayout rootView, @NonNull ImageView ivSportType, @NonNull ConstraintLayout layoutContent, @NonNull TextView tvContent, @NonNull TextView tvScoreTime, @NonNull TextView tvSmartDevices, @NonNull TextView tvSportTime, @NonNull TextView tvTitle) {
        this.rootView = rootView;
        this.ivSportType = ivSportType;
        this.layoutContent = layoutContent;
        this.tvContent = tvContent;
        this.tvScoreTime = tvScoreTime;
        this.tvSmartDevices = tvSmartDevices;
        this.tvSportTime = tvSportTime;
        this.tvTitle = tvTitle;
    }

    @NonNull
    public static ItemMachineRecordBinding bind(@NonNull View rootView) {
        int i = R.id.iv_sport_type;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
            i = R.id.tv_content;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.tv_score_time;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.tv_smartDevices;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        i = R.id.tv_sport_time;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView4 != null) {
                            i = R.id.tv_title;
                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView5 != null) {
                                return new ItemMachineRecordBinding(constraintLayout, imageView, constraintLayout, textView, textView2, textView3, textView4, textView5);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemMachineRecordBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemMachineRecordBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_machine_record, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
