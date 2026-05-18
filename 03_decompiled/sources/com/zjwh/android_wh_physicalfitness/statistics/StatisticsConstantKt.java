package com.zjwh.android_wh_physicalfitness.statistics;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001¨\u0006\u0005"}, d2 = {"findTrackingItem", "", "modelId", "", "itemId", "sportsword_1_3_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStatisticsConstant.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StatisticsConstant.kt\ncom/zjwh/android_wh_physicalfitness/statistics/StatisticsConstantKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,707:1\n1#2:708\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class StatisticsConstantKt {
    @Nullable
    public static final String findTrackingItem(int i, @NotNull String itemId) {
        Object obj;
        TrackingModelEnum trackingModelEnum;
        List<String> items;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        TrackingModelEnum[] values = TrackingModelEnum.values();
        int length = values.length;
        int i2 = 0;
        while (true) {
            obj = null;
            if (i2 >= length) {
                trackingModelEnum = null;
                break;
            }
            trackingModelEnum = values[i2];
            if (trackingModelEnum.getModelId() == i) {
                break;
            }
            i2++;
        }
        if (trackingModelEnum == null || (items = trackingModelEnum.getItems()) == null) {
            return null;
        }
        Iterator<T> it = items.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual((String) next, itemId)) {
                obj = next;
                break;
            }
        }
        return (String) obj;
    }
}
