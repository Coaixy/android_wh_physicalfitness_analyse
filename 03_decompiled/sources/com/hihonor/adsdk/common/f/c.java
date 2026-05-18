package com.hihonor.adsdk.common.f;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.Array;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class c {
    private static final String hnadsa = "ArrayUtils";

    public static int hnadsa(@Nullable Object obj) {
        if (obj == null) {
            com.hihonor.adsdk.common.b.b.hnadse(hnadsa, "getLength, array is null", new Object[0]);
            return 0;
        }
        try {
            return Array.getLength(obj);
        } catch (Exception e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "getLength, Array getLength Exception: " + e.getMessage(), new Object[0]);
            return 0;
        }
    }

    public static boolean hnadsb(@Nullable Object obj) {
        return hnadsa(obj) == 0;
    }

    public static boolean hnadsc(@Nullable Object obj) {
        return !hnadsb(obj);
    }

    public static void hnadsb(@NonNull Object obj, @IntRange(from = 0) int i, @Nullable Object obj2) {
        if (Objects.isNull(obj)) {
            com.hihonor.adsdk.common.b.b.hnadse(hnadsa, "set, array is null", new Object[0]);
            return;
        }
        try {
            Array.set(obj, i, obj2);
        } catch (Exception e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "set, Array set Exception: " + e.getMessage(), new Object[0]);
        }
    }

    @Nullable
    public static Object hnadsa(@NonNull Object obj, @IntRange(from = 0) int i, @Nullable Object obj2) {
        if (Objects.isNull(obj)) {
            com.hihonor.adsdk.common.b.b.hnadse(hnadsa, "get, array is null", new Object[0]);
            return obj2;
        }
        try {
            return Array.get(obj, i);
        } catch (Exception e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "get, Array get Exception: " + e.getMessage(), new Object[0]);
            return obj2;
        }
    }
}
