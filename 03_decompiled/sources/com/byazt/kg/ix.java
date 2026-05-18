package com.byazt.kg;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 152, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public dm ix;
    public int k;
    public ScheduledExecutorService st = null;
    public long l = 0;

    public ix(dm dmVar, int i) {
        this.ix = dmVar;
        this.k = i;
    }

    public boolean ix() {
        ScheduledExecutorService scheduledExecutorService = this.st;
        if (scheduledExecutorService != null) {
            return scheduledExecutorService.isShutdown();
        }
        return true;
    }

    public void st(long j) {
        this.l = j;
    }

    public void st(int i) {
        ScheduledExecutorService st = com.byazt.id.l.st(1, new com.byazt.id.m("/CrashMonitor"));
        this.st = st;
        st.scheduleAtFixedRate(new Runnable() { // from class: com.byazt.kg.ix.1
            @Override // java.lang.Runnable
            public void run() {
                System.currentTimeMillis();
                if (System.currentTimeMillis() - ix.this.l > ix.this.k) {
                    ix.this.st.shutdown();
                    if (ix.this.ix != null) {
                        ix.this.ix.ix(0, "自动检测卡死");
                    }
                }
            }
        }, 0L, i, TimeUnit.MILLISECONDS);
    }

    public void st() {
        ScheduledExecutorService scheduledExecutorService = this.st;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
        }
    }
}
