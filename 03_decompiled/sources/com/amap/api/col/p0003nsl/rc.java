package com.amap.api.col.p0003nsl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class rc extends sc {
    public static int a(sb sbVar, int i) {
        sbVar.b(1);
        b(sbVar, i);
        return a(sbVar);
    }

    private static void b(sb sbVar, int i) {
        sbVar.b(0, i);
    }

    public static int a(sb sbVar, int[] iArr) {
        sbVar.a(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            sbVar.a(iArr[length]);
        }
        return sbVar.a();
    }

    private static int a(sb sbVar) {
        return sbVar.b();
    }
}
