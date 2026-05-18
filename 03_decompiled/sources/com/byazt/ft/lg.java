package com.byazt.ft;

import java.util.Arrays;

@com.byazt.od.st(st = {0, 1, 971, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class lg {
    public float ix;
    public float st;

    public lg(float f, float f2) {
        this.st = f;
        this.ix = f2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            lg lgVar = (lg) obj;
            if (Float.compare(lgVar.st, this.st) == 0 && Float.compare(lgVar.ix, this.ix) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.st), Float.valueOf(this.ix)});
    }
}
