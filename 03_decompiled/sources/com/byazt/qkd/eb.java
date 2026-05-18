package com.byazt.qkd;

import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 270, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb implements k {
    public int eb;
    public long ix;
    public int k = 0;
    public int l;
    public long st;

    @Override // com.byazt.qkd.k
    public void a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("total_duration", this.st);
            jSONObject.put("buffers_time", this.ix);
            jSONObject.put("break_reason", this.l);
            jSONObject.put("video_backup", this.k);
            jSONObject.put("vbtt_skip_type", this.eb);
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    public void ix(long j) {
        this.ix = j;
    }

    public void l(int i) {
        this.k = i;
    }

    public void st(int i) {
        this.eb = i;
    }

    public void ix(int i) {
        this.l = i;
    }

    public void st(long j) {
        this.st = j;
    }
}
