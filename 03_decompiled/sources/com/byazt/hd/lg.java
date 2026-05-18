package com.byazt.hd;

import android.os.Handler;
import android.os.Looper;

@com.byazt.od.st(st = {0, 1, 874, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class lg {
    public static volatile Handler st;

    public static Handler ix() {
        if (st == null) {
            synchronized (lg.class) {
                try {
                    if (st == null) {
                        st = new Handler(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public static Handler l() {
        return com.byazt.uf.st.st().l();
    }

    public static Handler st() {
        return com.byazt.uf.st.st().ix();
    }
}
