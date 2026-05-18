package com.byazt.qkd;

import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 270, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ax implements k {
    public int ix;
    public long l;
    public long st;

    @Override // com.byazt.qkd.k
    public void a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.st);
            jSONObject.put("buffers_count", this.ix);
            jSONObject.put("total_duration", this.l);
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    public void ix(long j) {
        this.l = j;
    }

    public void st(long j) {
        this.st = j;
    }

    public void st(int i) {
        this.ix = i;
    }
}
