package com.byazt.m;

@com.byazt.od.st(st = {0, 1, 104, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static volatile st st;
    public int ix;

    private st() {
    }

    public static st st() {
        if (st == null) {
            synchronized (st.class) {
                try {
                    if (st == null) {
                        st = new st();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public int ix() {
        return this.ix;
    }

    public void st(int i) {
        if (i <= 0) {
            return;
        }
        this.ix = i;
    }
}
