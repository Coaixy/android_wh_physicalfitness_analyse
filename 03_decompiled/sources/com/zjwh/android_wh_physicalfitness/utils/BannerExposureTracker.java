package com.zjwh.android_wh_physicalfitness.utils;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010#\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0005J\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0005J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005H\u0007J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0005H\u0007J\u0016\u0010\u0011\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005H\u0007J\u0016\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005R \u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/BannerExposureTracker;", "", "()V", "exposedBannerMap", "", "", "", "clearExposureHistory", "", "clearScreenExposureHistory", "screenId", "getExposedCount", "", "getScreenExposedCount", "isExposed", "", "bannerId", "markExposed", "shouldTrackExposure", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBannerExposureTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BannerExposureTracker.kt\ncom/zjwh/android_wh_physicalfitness/utils/BannerExposureTracker\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,99:1\n372#2,7:100\n1#3:107\n1747#4,3:108\n*S KotlinDebug\n*F\n+ 1 BannerExposureTracker.kt\ncom/zjwh/android_wh_physicalfitness/utils/BannerExposureTracker\n*L\n28#1:100,7\n77#1:108,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BannerExposureTracker {

    @NotNull
    private final Map<String, Set<String>> exposedBannerMap = new LinkedHashMap();

    public final void clearExposureHistory() {
        this.exposedBannerMap.clear();
    }

    public final void clearScreenExposureHistory(@NotNull String screenId) {
        Intrinsics.checkNotNullParameter(screenId, "screenId");
        this.exposedBannerMap.remove(screenId);
    }

    public final int getExposedCount() {
        Iterator<T> it = this.exposedBannerMap.values().iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((Set) it.next()).size();
        }
        return i;
    }

    public final int getScreenExposedCount(@NotNull String screenId) {
        Intrinsics.checkNotNullParameter(screenId, "screenId");
        Set<String> set = this.exposedBannerMap.get(screenId);
        if (set != null) {
            return set.size();
        }
        return 0;
    }

    public final boolean isExposed(@NotNull String screenId, @NotNull String bannerId) {
        Intrinsics.checkNotNullParameter(screenId, "screenId");
        Intrinsics.checkNotNullParameter(bannerId, "bannerId");
        Set<String> set = this.exposedBannerMap.get(screenId);
        if (set != null) {
            return set.contains(bannerId);
        }
        return false;
    }

    public final void markExposed(@NotNull String screenId, @NotNull String bannerId) {
        Intrinsics.checkNotNullParameter(screenId, "screenId");
        Intrinsics.checkNotNullParameter(bannerId, "bannerId");
        Map<String, Set<String>> map = this.exposedBannerMap;
        Set<String> set = map.get(screenId);
        if (set == null) {
            set = new LinkedHashSet<>();
            map.put(screenId, set);
        }
        set.add(bannerId);
    }

    public final boolean shouldTrackExposure(@NotNull String screenId, @NotNull String bannerId) {
        Intrinsics.checkNotNullParameter(screenId, "screenId");
        Intrinsics.checkNotNullParameter(bannerId, "bannerId");
        Set<String> set = this.exposedBannerMap.get(screenId);
        return set == null || !set.contains(bannerId);
    }

    @Deprecated(message = "使用带screenId参数的方法代替", replaceWith = @ReplaceWith(expression = "isExposed(screenId, bannerId)", imports = {}))
    public final boolean isExposed(@NotNull String bannerId) {
        Intrinsics.checkNotNullParameter(bannerId, "bannerId");
        Collection<Set<String>> values = this.exposedBannerMap.values();
        if ((values instanceof Collection) && values.isEmpty()) {
            return false;
        }
        Iterator<T> it = values.iterator();
        while (it.hasNext()) {
            if (((Set) it.next()).contains(bannerId)) {
                return true;
            }
        }
        return false;
    }

    @Deprecated(message = "使用带screenId参数的方法代替", replaceWith = @ReplaceWith(expression = "shouldTrackExposure(screenId, bannerId)", imports = {}))
    public final boolean shouldTrackExposure(@NotNull String bannerId) {
        Intrinsics.checkNotNullParameter(bannerId, "bannerId");
        return !isExposed(bannerId);
    }

    @Deprecated(message = "使用带screenId参数的方法代替", replaceWith = @ReplaceWith(expression = "markExposed(screenId, bannerId)", imports = {}))
    public final void markExposed(@NotNull String bannerId) {
        Intrinsics.checkNotNullParameter(bannerId, "bannerId");
        markExposed("default", bannerId);
    }
}
