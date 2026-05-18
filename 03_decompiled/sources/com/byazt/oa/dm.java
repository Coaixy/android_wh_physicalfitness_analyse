package com.byazt.oa;

import com.byazt.gq.dw;
import com.byazt.lx.ax;
import com.byazt.lx.st;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1271, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm extends ax {
    public dw ix;

    public dm(dw dwVar) {
        this.ix = dwVar;
    }

    @Override // com.byazt.lx.ax
    public com.byazt.lx.st eb() {
        return new st.C0213st().st().ix();
    }

    @Override // com.byazt.lx.ax
    public com.byazt.lx.mi ix() {
        return com.byazt.lx.mi.l(this.ix.st().st().toString());
    }

    @Override // com.byazt.lx.ax
    public Map k() {
        return this.ix.l().l();
    }

    @Override // com.byazt.lx.ax
    public String l() {
        return this.ix.ix();
    }

    @Override // com.byazt.lx.ax
    public ax.st mi() {
        return super.mi();
    }

    @Override // com.byazt.lx.ax
    public Object st() {
        return this.ix.eb();
    }

    public String toString() {
        return this.ix.toString();
    }
}
