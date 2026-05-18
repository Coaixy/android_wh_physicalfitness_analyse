package com.byazt.cn;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public enum ix {
    NO_ERROR(0),
    PROTOCOL_ERROR(1),
    INTERNAL_ERROR(2),
    FLOW_CONTROL_ERROR(3),
    REFUSED_STREAM(7),
    CANCEL(8);

    public final int mi;

    ix(int i) {
        this.mi = i;
    }

    public static ix st(int i) {
        try {
            for (ix ixVar : values()) {
                if (ixVar.mi == i) {
                    return ixVar;
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
