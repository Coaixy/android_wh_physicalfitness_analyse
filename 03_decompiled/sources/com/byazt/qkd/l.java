package com.byazt.qkd;

import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 270, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements k {
    public long eb;
    public long ix;
    public int k;
    public int l;
    public int mi;
    public long re;
    public long st;

    @Override // com.byazt.qkd.k
    public void a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.st);
            jSONObject.put("total_duration", this.ix);
            jSONObject.put("vbtt_skip_type", this.l);
            jSONObject.put("skip_reason", this.k);
            jSONObject.put("video_cache_size", this.eb);
            jSONObject.put("current", this.re);
            jSONObject.put("percent", this.mi);
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    public void ix(long j) {
        this.eb = j;
    }

    public void k(long j) {
        this.ix = j;
    }

    public void l(long j) {
        this.st = j;
    }

    public void st(long j) {
        this.re = j;
    }

    public void ix(int i) {
        this.l = i;
    }

    public void l(int i) {
        this.k = i;
    }

    public void st(int i) {
        this.mi = i;
    }
}
