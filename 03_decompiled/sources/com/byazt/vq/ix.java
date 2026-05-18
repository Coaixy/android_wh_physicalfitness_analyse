package com.byazt.vq;

import java.util.Collection;

@com.byazt.od.st(st = {0, 1, 722, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static int st(boolean z, int i, int i2) {
        if (i2 == 0 || !z) {
            return i;
        }
        int i3 = i - 512;
        int abs = Math.abs(i3) % i2;
        return (i3 >= 0 || abs == 0) ? abs : i2 - abs;
    }

    public static boolean st(int i, Collection<?> collection) {
        return i >= 0 && i < collection.size();
    }
}
