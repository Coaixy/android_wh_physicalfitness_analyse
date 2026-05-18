package com.byazt.kx;

import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 97, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm {
    public final com.byazt.fu.dm ix;
    public final boolean k;
    public final com.byazt.fu.k l;
    public final st st;

    public enum st {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public dm(st stVar, com.byazt.fu.dm dmVar, com.byazt.fu.k kVar, boolean z) {
        this.st = stVar;
        this.ix = dmVar;
        this.l = kVar;
        this.k = z;
    }

    public com.byazt.fu.dm ix() {
        return this.ix;
    }

    public boolean k() {
        return this.k;
    }

    public com.byazt.fu.k l() {
        return this.l;
    }

    public st st() {
        return this.st;
    }
}
