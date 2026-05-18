package com.byazt.qkd;

import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 270, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg implements k {
    public long ix;
    public int k;
    public int l;
    public long st;

    @Override // com.byazt.qkd.k
    public void a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("video_start_duration", this.st);
            jSONObject.put("video_cache_size", this.ix);
            jSONObject.put("is_auto_play", this.l);
            jSONObject.put("is_supplement_replay", this.k);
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

    public void ix(int i) {
        this.l = i;
    }

    public void st(int i) {
        this.k = i;
    }
}
