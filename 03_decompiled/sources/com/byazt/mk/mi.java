package com.byazt.mk;

@com.byazt.od.st(st = {0, 1, 58, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi {
    public static volatile mi st;
    public com.byazt.suh.re ix = null;

    private mi() {
    }

    public static mi st() {
        if (st == null) {
            synchronized (mi.class) {
                try {
                    if (st == null) {
                        st = new mi();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public com.byazt.suh.re ix() {
        return this.ix;
    }
}
