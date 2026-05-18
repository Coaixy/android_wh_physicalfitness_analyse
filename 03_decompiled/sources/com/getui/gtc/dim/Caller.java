package com.getui.gtc.dim;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public enum Caller {
    UNKNOWN(1),
    PUSH(2),
    GY(4),
    IDO(8),
    WUS(16),
    ONEID(32);

    public final int index;

    Caller(int i) {
        this.index = i;
    }

    public final boolean containAt(int i) {
        return (i & this.index) != 0;
    }
}
