package com.byazt.yrd;

import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 156, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends com.byazt.eox.dm<Long, com.byazt.bgu.ix> {

    @com.byazt.od.st(st = {0, 1, 156, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static class st {
        public static l st = new l();
    }

    public static l st() {
        return st.st;
    }

    private l() {
        super(16, 16);
    }

    public void st(com.byazt.bgu.ix ixVar) {
        if (ixVar == null) {
            return;
        }
        put(Long.valueOf(ixVar.st()), ixVar);
    }

    public com.byazt.bgu.ix st(long j, long j2) {
        return get(get(Long.valueOf(j)) != null ? Long.valueOf(j) : Long.valueOf(j2));
    }

    public com.byazt.bgu.ix st(long j) {
        return get(Long.valueOf(j));
    }
}
