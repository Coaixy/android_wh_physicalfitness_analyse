package com.byazt.lw;

import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DOWNLOAD_RETRYTIMES302_EXCEED, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends ix {
    public static volatile st st;

    private st() {
    }

    public static ix st() {
        if (st == null) {
            synchronized (ix.class) {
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

    @Override // com.byazt.lw.ix
    public synchronized int ix() {
        int l = com.byazt.eb.eb.st().l();
        if (com.byazt.eb.eb.st().k() <= 0.0f) {
            return l;
        }
        return (int) Math.ceil(r1 * l);
    }

    @Override // com.byazt.lw.ix
    public synchronized long l() {
        return com.byazt.eb.eb.st().ix();
    }
}
