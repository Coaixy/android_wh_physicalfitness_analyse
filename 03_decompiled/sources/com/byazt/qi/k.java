package com.byazt.qi;

import androidx.annotation.Nullable;

@com.byazt.od.st(st = {0, 1, 1843, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static <T> int ix(@Nullable T[] tArr, T t) {
        if (tArr == null) {
            return -1;
        }
        for (int i = 0; i < tArr.length; i++) {
            T t2 = tArr[i];
            if (t2 == t || (t2 != null && t2.equals(t))) {
                return i;
            }
        }
        return -1;
    }

    public static <T> boolean st(@Nullable T[] tArr) {
        return tArr == null || tArr.length == 0;
    }

    public static <T> boolean st(@Nullable T[] tArr, T t) {
        return ix(tArr, t) != -1;
    }

    public static <T> boolean st(@Nullable T[] tArr, T[] tArr2) {
        if (tArr2 == null) {
            return true;
        }
        for (T t : tArr2) {
            if (!st(tArr, t)) {
                return false;
            }
        }
        return true;
    }
}
