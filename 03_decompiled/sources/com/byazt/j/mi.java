package com.byazt.j;

import android.os.Handler;
import android.os.HandlerThread;

@com.byazt.od.st(st = {0, 1, 172, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi {
    public static volatile Handler ix;
    public static volatile Handler l;
    public static volatile HandlerThread st;

    public static Handler ix() {
        if (ix == null) {
            st();
        }
        return ix;
    }

    public static HandlerThread st() {
        if (st == null) {
            synchronized (mi.class) {
                try {
                    if (st == null) {
                        HandlerThread handlerThread = new HandlerThread("default_npth_thread");
                        st = handlerThread;
                        handlerThread.start();
                        ix = new Handler(st.getLooper());
                    }
                } finally {
                }
            }
        }
        return st;
    }
}
