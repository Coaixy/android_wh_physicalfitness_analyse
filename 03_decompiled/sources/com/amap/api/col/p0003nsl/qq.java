package com.amap.api.col.p0003nsl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class qq extends sc {
    public static int a(sb sbVar, int i, int i2, int i3) {
        sbVar.b(3);
        c(sbVar, i3);
        b(sbVar, i2);
        a(sbVar, i);
        return a(sbVar);
    }

    private static void b(sb sbVar, int i) {
        sbVar.b(1, i);
    }

    private static void c(sb sbVar, int i) {
        sbVar.b(2, i);
    }

    public static int b(sb sbVar, byte[] bArr) {
        sbVar.a(1, bArr.length, 1);
        for (int length = bArr.length - 1; length >= 0; length--) {
            sbVar.a(bArr[length]);
        }
        return sbVar.a();
    }

    private static void a(sb sbVar, int i) {
        sbVar.b(0, i);
    }

    public static int a(sb sbVar, byte[] bArr) {
        sbVar.a(1, bArr.length, 1);
        for (int length = bArr.length - 1; length >= 0; length--) {
            sbVar.a(bArr[length]);
        }
        return sbVar.a();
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
