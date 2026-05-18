package com.byazt.qkd;

import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 270, 106})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class e implements k {
    public boolean ix;
    public long st;

    @Override // com.byazt.qkd.k
    public void a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("video_cache_size", this.st);
            jSONObject.put("is_auto_play", this.ix);
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    public void st(long j) {
        this.st = j;
    }

    public void st(boolean z) {
        this.ix = z;
    }
}
