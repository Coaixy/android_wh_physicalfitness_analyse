package com.byazt.qkd;

import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 270, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi implements k {
    public long ix;
    public int l = 0;
    public long st;

    @Override // com.byazt.qkd.k
    public void a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("total_duration", this.st);
            jSONObject.put("buffers_time", this.ix);
            jSONObject.put("video_backup", this.l);
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    public void ix(long j) {
        this.ix = j;
    }

    public void st(long j) {
        this.st = j;
    }

    public void st(int i) {
        this.l = i;
    }
}
