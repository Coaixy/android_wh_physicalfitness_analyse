package com.zjwh.android_wh_physicalfitness.statistics;

import android.content.Context;
import com.heytap.mcssdk.constant.b;
import com.zjwh.android_wh_physicalfitness.entity.statistics.PvDataInfoV29;
import com.zjwh.android_wh_physicalfitness.statistics.UMengHelper;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bJ,\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fJ@\u0010\u0011\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000fJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0005R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/statistics/StatisticsManage;", "", "()V", "indices", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "clear", "", "click", "context", "Landroid/content/Context;", "pvDataInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/statistics/PvDataInfoV29;", b.k, "", "value", UMengHelper.UMengValue.EXPOSURE, "position", "adExposingCodes", "isExposure", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class StatisticsManage {

    @NotNull
    private final ArrayList<Integer> indices = new ArrayList<>();

    public static /* synthetic */ void exposure$default(StatisticsManage statisticsManage, Context context, int i, PvDataInfoV29 pvDataInfoV29, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 32) != 0) {
            str3 = null;
        }
        statisticsManage.exposure(context, i, pvDataInfoV29, str, str2, str3);
    }

    public final void clear() {
        this.indices.clear();
    }

    public final void click(@NotNull Context context, @Nullable PvDataInfoV29 pvDataInfo, @Nullable String eventId, @Nullable String value) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (eventId != null) {
            UMengHelper.uMengEvent(context, eventId, value);
        }
    }

    public final void exposure(@NotNull Context context, int position, @Nullable PvDataInfoV29 pvDataInfo, @Nullable String eventId, @Nullable String value, @Nullable String adExposingCodes) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isExposure(position)) {
            return;
        }
        this.indices.add(Integer.valueOf(position));
        if (eventId != null) {
            UMengHelper.uMengEvent(context, eventId, value);
        }
    }

    public final boolean isExposure(int position) {
        return this.indices.contains(Integer.valueOf(position));
    }
}
