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
public final class ItemRunLapSummaryBinding implements ViewBinding {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView tvLapCumulative;

    @NonNull
    public final TextView tvLapDuration;

    @NonNull
    public final TextView tvLapIndex;

    @NonNull
    public final TextView tvLapKm;

    @NonNull
    public final TextView tvLapPace;

    private ItemRunLapSummaryBinding(@NonNull LinearLayout rootView, @NonNull TextView tvLapCumulative, @NonNull TextView tvLapDuration, @NonNull TextView tvLapIndex, @NonNull TextView tvLapKm, @NonNull TextView tvLapPace) {
        this.rootView = rootView;
        this.tvLapCumulative = tvLapCumulative;
        this.tvLapDuration = tvLapDuration;
        this.tvLapIndex = tvLapIndex;
        this.tvLapKm = tvLapKm;
        this.tvLapPace = tvLapPace;
    }

    @NonNull
    public static ItemRunLapSummaryBinding bind(@NonNull View rootView) {
        int i = R.id.tv_lap_cumulative;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.tv_lap_duration;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.tv_lap_index;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView3 != null) {
                    i = R.id.tv_lap_km;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView4 != null) {
                        i = R.id.tv_lap_pace;
                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView5 != null) {
                            return new ItemRunLapSummaryBinding((LinearLayout) rootView, textView, textView2, textView3, textView4, textView5);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemRunLapSummaryBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemRunLapSummaryBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_run_lap_summary, parent, false);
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
