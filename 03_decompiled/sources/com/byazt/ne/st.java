package com.byazt.ne;

@com.byazt.od.st(st = {0, 1, 1722, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static volatile st ix;
    public volatile ix st;

    private st() {
    }

    public static st st() {
        if (ix == null) {
            synchronized (st.class) {
                try {
                    if (ix == null) {
                        ix = new st();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    public ix ix() {
        return this.st;
    }
}
