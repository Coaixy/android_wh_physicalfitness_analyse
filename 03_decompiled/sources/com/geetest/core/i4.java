package com.geetest.core;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class i4 extends t4 {
    public final double e;

    public i4(double d) {
        super(u4.IEEE_754_DOUBLE_PRECISION_FLOAT);
        this.e = d;
    }

    @Override // com.geetest.core.t4, com.geetest.core.h4
    public boolean equals(Object obj) {
        if (obj instanceof i4) {
            return super.equals(obj) && this.e == ((i4) obj).e;
        }
        return false;
    }

    @Override // com.geetest.core.t4, com.geetest.core.h4
    public int hashCode() {
        return super.hashCode() ^ Double.valueOf(this.e).hashCode();
    }

    @Override // com.geetest.core.t4
    public String toString() {
        return String.valueOf(this.e);
    }
}
