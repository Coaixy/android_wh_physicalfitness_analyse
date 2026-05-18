package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityDianaErrorReportDetailBinding implements ViewBinding {

    @NonNull
    public final RecyclerView recyclerViewImages;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView tvLevel;

    @NonNull
    public final TextView tvScore;

    @NonNull
    public final TextView tvSportItem;

    @NonNull
    public final TextView tvUploadTime;

    @NonNull
    public final TextView tvValue;

    private ActivityDianaErrorReportDetailBinding(@NonNull LinearLayout rootView, @NonNull RecyclerView recyclerViewImages, @NonNull TextView tvLevel, @NonNull TextView tvScore, @NonNull TextView tvSportItem, @NonNull TextView tvUploadTime, @NonNull TextView tvValue) {
        this.rootView = rootView;
        this.recyclerViewImages = recyclerViewImages;
        this.tvLevel = tvLevel;
        this.tvScore = tvScore;
        this.tvSportItem = tvSportItem;
        this.tvUploadTime = tvUploadTime;
        this.tvValue = tvValue;
    }

    @NonNull
    public static ActivityDianaErrorReportDetailBinding bind(@NonNull View rootView) {
        int i = R.id.recyclerViewImages;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
        if (recyclerView != null) {
            i = R.id.tvLevel;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.tvScore;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.tvSportItem;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        i = R.id.tvUploadTime;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView4 != null) {
                            i = R.id.tvValue;
                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView5 != null) {
                                return new ActivityDianaErrorReportDetailBinding((LinearLayout) rootView, recyclerView, textView, textView2, textView3, textView4, textView5);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityDianaErrorReportDetailBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityDianaErrorReportDetailBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_diana_error_report_detail, parent, false);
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
