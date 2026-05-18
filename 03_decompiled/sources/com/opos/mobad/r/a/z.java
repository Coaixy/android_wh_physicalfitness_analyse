package com.opos.mobad.r.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public enum z implements com.heytap.nearx.a.a.i {
    UNKNOWN_STATUS(0),
    VIP(1),
    NORMAL(2);

    public static final com.heytap.nearx.a.a.e<z> d = com.heytap.nearx.a.a.e.a(z.class);
    private final int e;

    z(int i) {
        this.e = i;
    }

    public static z fromValue(int i) {
        if (i == 0) {
            return UNKNOWN_STATUS;
        }
        if (i == 1) {
            return VIP;
        }
        if (i != 2) {
            return null;
        }
        return NORMAL;
    }

    @Override // com.heytap.nearx.a.a.i
    public int getValue() {
        return this.e;
    }
}
