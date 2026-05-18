package com.byazt.dt;

import com.byazt.gq.ab;
import com.byazt.gq.jf;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 1320, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class dm extends ab {
    public final long ix;
    public final com.byazt.iq.eb l;
    public final String st;

    public dm(String str, long j, com.byazt.iq.eb ebVar) {
        this.st = str;
        this.ix = j;
        this.l = ebVar;
    }

    @Override // com.byazt.gq.ab
    public long ix() {
        return this.ix;
    }

    @Override // com.byazt.gq.ab
    public com.byazt.iq.eb l() {
        return this.l;
    }

    @Override // com.byazt.gq.ab
    public jf st() {
        String str = this.st;
        if (str != null) {
            return jf.st(str);
        }
        return null;
    }
}
