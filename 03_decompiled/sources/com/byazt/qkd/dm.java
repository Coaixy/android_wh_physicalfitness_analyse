package com.byazt.qkd;

import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 270, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm implements k {
    public long ix;
    public Map<String, Object> k;
    public int l;
    public long st;

    @Override // com.byazt.qkd.k
    public void a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        Map<String, Object> map = this.k;
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                try {
                    jSONObject.put(entry.getKey(), entry.getValue());
                } catch (Throwable th) {
                    com.byazt.hd.ax.st(th);
                }
            }
        }
        try {
            jSONObject.put("buffers_time", this.st);
            jSONObject.put("total_duration", this.ix);
            jSONObject.put("vbtt_skip_type", this.l);
        } catch (Throwable th2) {
            com.byazt.hd.ax.st(th2);
        }
    }

    public void ix(long j) {
        this.ix = j;
    }

    public void st(int i) {
        this.l = i;
    }

    public void st(long j) {
        this.st = j;
    }

    public void st(Map<String, Object> map) {
        this.k = map;
    }
}
