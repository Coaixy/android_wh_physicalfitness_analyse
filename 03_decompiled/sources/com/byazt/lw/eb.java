package com.byazt.lw;

import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DOWNLOAD_RETRYTIMES302_EXCEED, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends ix {
    public static volatile eb st;

    private eb() {
    }

    public static ix st() {
        if (st == null) {
            synchronized (ix.class) {
                try {
                    if (st == null) {
                        st = new eb();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    @Override // com.byazt.lw.ix
    public int ix() {
        return com.byazt.eb.eb.st().l();
    }

    @Override // com.byazt.lw.ix
    public long l() {
        return com.byazt.eb.eb.st().ix();
    }
}
