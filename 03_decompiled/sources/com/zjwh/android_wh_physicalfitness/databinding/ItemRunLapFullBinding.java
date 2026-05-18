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
public final class ItemRunLapFullBinding implements ViewBinding {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView tvLapCadence;

    @NonNull
    public final TextView tvLapCumulative;

    @NonNull
    public final TextView tvLapDuration;

    @NonNull
    public final TextView tvLapElevation;

    @NonNull
    public final TextView tvLapIndex;

    @NonNull
    public final TextView tvLapKm;

    @NonNull
    public final TextView tvLapPace;

    @NonNull
    public final TextView tvLapStride;

    private ItemRunLapFullBinding(@NonNull LinearLayout rootView, @NonNull TextView tvLapCadence, @NonNull TextView tvLapCumulative, @NonNull TextView tvLapDuration, @NonNull TextView tvLapElevation, @NonNull TextView tvLapIndex, @NonNull TextView tvLapKm, @NonNull TextView tvLapPace, @NonNull TextView tvLapStride) {
        this.rootView = rootView;
        this.tvLapCadence = tvLapCadence;
        this.tvLapCumulative = tvLapCumulative;
        this.tvLapDuration = tvLapDuration;
        this.tvLapElevation = tvLapElevation;
        this.tvLapIndex = tvLapIndex;
        this.tvLapKm = tvLapKm;
        this.tvLapPace = tvLapPace;
        this.tvLapStride = tvLapStride;
    }

    @NonNull
    public static ItemRunLapFullBinding bind(@NonNull View rootView) {
        int i = R.id.tv_lap_cadence;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.tv_lap_cumulative;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.tv_lap_duration;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView3 != null) {
                    i = R.id.tv_lap_elevation;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView4 != null) {
                        i = R.id.tv_lap_index;
                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView5 != null) {
                            i = R.id.tv_lap_km;
                            TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView6 != null) {
                                i = R.id.tv_lap_pace;
                                TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView7 != null) {
                                    i = R.id.tv_lap_stride;
                                    TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView8 != null) {
                                        return new ItemRunLapFullBinding((LinearLayout) rootView, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8);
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
    public static ItemRunLapFullBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemRunLapFullBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_run_lap_full, parent, false);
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
