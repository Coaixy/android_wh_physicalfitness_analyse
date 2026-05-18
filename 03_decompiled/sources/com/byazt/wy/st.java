package com.byazt.wy;

import com.huawei.openalliance.ad.constant.br;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 168, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public boolean dm;
    public long eb;
    public boolean ix;
    public boolean k;
    public boolean l;
    public long mi;
    public long re;
    public boolean st;

    /* renamed from: com.byazt.wy.st$st, reason: collision with other inner class name */
    public interface InterfaceC0307st {
        boolean ab();

        st mp();
    }

    public st eb(boolean z) {
        this.l = z;
        return this;
    }

    public st ix(boolean z) {
        this.k = z;
        return this;
    }

    public st k(boolean z) {
        this.ix = z;
        return this;
    }

    public st l(boolean z) {
        this.st = z;
        return this;
    }

    public void st(boolean z) {
        this.dm = z;
    }

    public st ix(long j) {
        this.re = j;
        return this;
    }

    public st l(long j) {
        this.mi = j;
        return this;
    }

    public st st(long j) {
        this.eb = j;
        return this;
    }

    public JSONObject st() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isCompleted", this.st);
            jSONObject.put("isFromVideoDetailPage", this.ix);
            jSONObject.put("isFromDetailPage", this.l);
            jSONObject.put("duration", this.eb);
            jSONObject.put("totalPlayDuration", this.re);
            jSONObject.put("currentPlayPosition", this.mi);
            jSONObject.put("isAutoPlay", this.k);
            jSONObject.put(br.f.l, this.dm);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static st st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        st stVar = new st();
        stVar.l(jSONObject.optBoolean("isCompleted"));
        stVar.k(jSONObject.optBoolean("isFromVideoDetailPage"));
        stVar.eb(jSONObject.optBoolean("isFromDetailPage"));
        stVar.st(jSONObject.optLong("duration"));
        stVar.ix(jSONObject.optLong("totalPlayDuration"));
        stVar.l(jSONObject.optLong("currentPlayPosition"));
        stVar.ix(jSONObject.optBoolean("isAutoPlay"));
        stVar.st(jSONObject.optBoolean(br.f.l));
        return stVar;
    }
}
