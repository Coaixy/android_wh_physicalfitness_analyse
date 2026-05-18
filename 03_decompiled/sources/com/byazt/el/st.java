package com.byazt.el;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;

@com.byazt.od.st(st = {0, 1, 1687, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static volatile ThreadPoolExecutor ix;
    public static volatile ScheduledExecutorService k;
    public static volatile ThreadPoolExecutor l;
    public static volatile st st;
    public static final ConcurrentHashMap<String, l> eb = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, l> re = new ConcurrentHashMap<>();

    private st() {
        ix = eb.st();
        l = eb.ix();
        k = eb.l();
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

    public void st(l lVar) {
        if (lVar != null) {
            if (ix != null) {
                ix.execute(lVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("param is not be null");
    }
}
