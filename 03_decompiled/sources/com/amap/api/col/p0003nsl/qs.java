package com.amap.api.col.p0003nsl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class qs extends sc {
    public static int a(sb sbVar, int i, byte b, int i2, int i3) {
        sbVar.b(4);
        c(sbVar, i3);
        b(sbVar, i2);
        a(sbVar, i);
        a(sbVar, b);
        return a(sbVar);
    }

    private static void b(sb sbVar, int i) {
        sbVar.b(2, i);
    }

    private static void c(sb sbVar, int i) {
        sbVar.b(3, i);
    }

    public static int b(sb sbVar, int[] iArr) {
        sbVar.a(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            sbVar.a(iArr[length]);
        }
        return sbVar.a();
    }

    private static void a(sb sbVar, int i) {
        sbVar.b(0, i);
    }

    private static void a(sb sbVar, byte b) {
        sbVar.a(1, b);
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
