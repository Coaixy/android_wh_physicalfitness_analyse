package com.amap.api.col.p0003nsl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public enum hc {
    STRONG(1),
    WEAK(2),
    NETWORK(3);

    private int d;

    hc(int i) {
        this.d = i;
    }

    public final int a() {
        return this.d;
    }

    public static hc a(int i) {
        return i != 2 ? i != 3 ? STRONG : NETWORK : WEAK;
    }
}
