package com.zjwh.android_wh_physicalfitness.adapter;

import android.graphics.Color;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.database.LapsBean;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/RunLapsFullAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/database/LapsBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "convert", "", "holder", "item", "formatDurationMmSs", "", "seconds", "", "formatPace", "paceSecPerKm", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class RunLapsFullAdapter extends BaseQuickAdapter<LapsBean, BaseViewHolder> {
    /* JADX WARN: Multi-variable type inference failed */
    public RunLapsFullAdapter() {
        super(R.layout.item_run_lap_full, null, 2, 0 == true ? 1 : 0);
    }

    private final String formatDurationMmSs(long seconds) {
        long coerceAtLeast = RangesKt.coerceAtLeast(seconds, 0L);
        long j = 60;
        long j2 = coerceAtLeast / j;
        long j3 = coerceAtLeast % j;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2), Long.valueOf(j3)}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    private final String formatPace(double paceSecPerKm) {
        if (paceSecPerKm <= 0.0d) {
            return "--";
        }
        int i = (int) (paceSecPerKm * 60);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format("%02d'%02d''", Arrays.copyOf(new Object[]{Integer.valueOf(i / 60), Integer.valueOf(i % 60)}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull LapsBean item) {
        String valueOf;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        boolean z = holder.getLayoutPosition() == 0;
        int i = R.id.tv_lap_index;
        int lapIndex = item.getLapIndex();
        if (z) {
            valueOf = lapIndex + " 🚀";
        } else {
            valueOf = String.valueOf(lapIndex);
        }
        holder.setText(i, valueOf);
        int i2 = R.id.tv_lap_km;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(item.getDistance() / 1000.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        holder.setText(i2, format);
        holder.setText(R.id.tv_lap_duration, formatDurationMmSs(item.getDuration()));
        holder.setText(R.id.tv_lap_cumulative, formatDurationMmSs(item.getCumulativeDuration()));
        holder.setText(R.id.tv_lap_pace, formatPace(item.getAvgPace()));
        holder.setText(R.id.tv_lap_cadence, String.valueOf(MathKt.roundToInt(item.getAvgCadence())));
        holder.setText(R.id.tv_lap_stride, String.valueOf(MathKt.roundToInt(item.getAvgStride())));
        int i3 = R.id.tv_lap_elevation;
        String format2 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(item.getElevationGain())}, 1));
        Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
        holder.setText(i3, format2);
        int parseColor = Color.parseColor(z ? "#98B53D" : "#040507");
        holder.setTextColor(R.id.tv_lap_index, parseColor);
        holder.setTextColor(R.id.tv_lap_km, parseColor);
        holder.setTextColor(R.id.tv_lap_duration, parseColor);
        holder.setTextColor(R.id.tv_lap_cumulative, parseColor);
        holder.setTextColor(R.id.tv_lap_pace, parseColor);
        holder.setTextColor(R.id.tv_lap_cadence, parseColor);
        holder.setTextColor(R.id.tv_lap_stride, parseColor);
        holder.setTextColor(R.id.tv_lap_elevation, parseColor);
        holder.itemView.setBackgroundColor(z ? Color.parseColor("#EAF4CF") : 0);
    }
}
