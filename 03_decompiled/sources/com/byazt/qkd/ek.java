package com.byazt.qkd;

import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 270, 185})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ek implements k {
    public long dm;
    public String eb;
    public long ix;
    public int k;
    public int l;
    public long lg;
    public int m;
    public int mi;
    public JSONArray re;
    public long st;
    public boolean v;

    @Override // com.byazt.qkd.k
    public void a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.st);
            jSONObject.put("total_duration", this.ix);
            jSONObject.put("error_code", this.l);
            jSONObject.put("extra_error_code", this.k);
            jSONObject.put("error_message", this.eb);
            jSONObject.put("event_list", this.re);
            jSONObject.put("vbtt_skip_type", this.mi);
            jSONObject.put("video_cache_size", this.dm);
            jSONObject.put("current", this.lg);
            jSONObject.put("percent", this.m);
            jSONObject.put("has_endcard_skip", this.v);
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    public void ix(long j) {
        this.dm = j;
    }

    public void k(long j) {
        this.ix = j;
    }

    public void l(long j) {
        this.st = j;
    }

    public void st(boolean z) {
        this.v = z;
    }

    public void ix(int i) {
        this.mi = i;
    }

    public void k(int i) {
        this.k = i;
    }

    public void l(int i) {
        this.l = i;
    }

    public void st(long j) {
        this.lg = j;
    }

    public void st(int i) {
        this.m = i;
    }

    public void st(JSONArray jSONArray) {
        this.re = jSONArray;
    }

    public void st(String str) {
        this.eb = str;
    }
}
