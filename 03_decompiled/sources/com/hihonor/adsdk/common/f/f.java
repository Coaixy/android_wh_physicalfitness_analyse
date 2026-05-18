package com.hihonor.adsdk.common.f;

import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class f {
    public static boolean hnadsa(Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }

    public static int hnadsb(Collection<?> collection) {
        if (collection == null) {
            return 0;
        }
        return collection.size();
    }

    @Nullable
    public static <T> T hnadsa(List<? extends T> list) {
        if (hnadsa((Collection<?>) list)) {
            return null;
        }
        return list.get(0);
    }

    @Nullable
    public static <T> T hnadsb(List<? extends T> list) {
        int hnadsb = hnadsb((Collection<?>) list);
        if (hnadsb == 0) {
            return null;
        }
        return list.get(hnadsb - 1);
    }

    @Nullable
    public static <T> T hnadsa(List<? extends T> list, @IntRange(from = 0) int i) {
        if (i >= 0 && i < hnadsb((Collection<?>) list)) {
            return list.get(i);
        }
        return null;
    }

    public static <T> boolean hnadsa(List<T> list, T t) {
        if (Objects.isNull(list)) {
            return false;
        }
        return list.add(t);
    }
}
