package com.byazt.os;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@com.byazt.od.st(st = {0, 1, 1229, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements Callable<com.byazt.av.st> {
    public Long ix;
    public final st st;

    public l(st stVar, Long l) {
        this.st = stVar;
        this.ix = l;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public com.byazt.av.st call() throws Exception {
        Future st = com.byazt.tyi.st.st(new Callable<com.byazt.av.st>() { // from class: com.byazt.os.l.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public com.byazt.av.st call() throws Exception {
                try {
                    return l.this.st.st();
                } catch (Exception e) {
                    com.byazt.ae.st.ix("__kiteFingerTask#future call error " + e.getMessage());
                    return new com.byazt.av.st();
                }
            }
        });
        try {
            return this.ix.longValue() > 0 ? (com.byazt.av.st) st.get(this.ix.longValue(), TimeUnit.SECONDS) : (com.byazt.av.st) st.get();
        } catch (TimeoutException e) {
            com.byazt.ae.st.ix("__kiteFingerTask# collection timed out" + e.getMessage());
            return new com.byazt.av.st();
        }
    }
}
