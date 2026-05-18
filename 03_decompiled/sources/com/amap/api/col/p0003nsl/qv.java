package com.amap.api.col.p0003nsl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class qv extends sc {
    public static int a(sb sbVar, byte b, int i) {
        sbVar.b(2);
        a(sbVar, i);
        a(sbVar, b);
        return a(sbVar);
    }

    private static void a(sb sbVar, byte b) {
        sbVar.a(0, b);
    }

    private static void a(sb sbVar, int i) {
        sbVar.b(1, i);
    }

    public static int a(sb sbVar, byte[] bArr) {
        sbVar.a(1, bArr.length, 1);
        for (int length = bArr.length - 1; length >= 0; length--) {
            sbVar.a(bArr[length]);
        }
        return sbVar.a();
    }

    private static int a(sb sbVar) {
        return sbVar.b();
    }
}
