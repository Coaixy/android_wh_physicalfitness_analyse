package com.byazt.o;

import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.us.ek;
import com.byazt.ze.lg;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.openalliance.ad.constant.ba;
import com.tencent.smtt.sdk.TbsListener;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 179, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb implements ix {
    public static final AtomicInteger jf = new AtomicInteger();
    public long ax;
    public JSONObject c;
    public StringBuilder dm;
    public int e;
    public String eb;
    public int ek;
    public boolean f;
    public int g;
    public int i;
    public JSONArray ix;
    public int iy;
    public String k;
    public String l;
    public String lg;
    public double m;
    public String mi;
    public String p;
    public String q;
    public int re;
    public long sl;
    public StringBuilder st;
    public long t;
    public double v;
    public int x;

    @com.byazt.od.st(st = {0, 1, 179, 163})
    public static class st {
        public int dm;
        public int eb;
        public String ix;
        public String k;
        public String l;
        public double m;
        public int mi;
        public long re;
        public JSONObject sl;
        public String st;
        public int lg = -1;
        public String v = "";

        public st ix(String str) {
            this.l = str;
            return this;
        }

        public st k(String str) {
            this.k = str;
            return this;
        }

        public st l(String str) {
            this.ix = str;
            return this;
        }

        public st st(String str) {
            this.st = str;
            return this;
        }

        public st ix(int i) {
            this.mi = i;
            return this;
        }

        public st k(int i) {
            this.lg = i;
            return this;
        }

        public st l(int i) {
            this.dm = i;
            return this;
        }

        public st st(double d) {
            this.m = d;
            return this;
        }

        public st st(int i) {
            this.eb = i;
            return this;
        }

        public st st(long j) {
            this.re = j;
            return this;
        }

        public st st(JSONObject jSONObject) {
            this.sl = jSONObject;
            return this;
        }

        public eb st() {
            return new eb(this);
        }
    }

    @Override // com.byazt.o.ix
    public void ix(String str) {
        int indexOf = this.dm.indexOf(str);
        if (TextUtils.isEmpty(this.dm)) {
            this.dm.append(str);
        } else if (indexOf == -1) {
            StringBuilder sb = this.dm;
            sb.append(",");
            sb.append(str);
        }
    }

    public String l(String str) {
        if (TextUtils.isEmpty(str)) {
            return "unknown";
        }
        str.hashCode();
        switch (str) {
        }
        return "unknown";
    }

    @Override // com.byazt.o.ix
    public void st(int i, int i2, String str) {
        this.iy = i;
        this.g = i2;
        this.q = str;
    }

    private eb() {
        this.st = new StringBuilder();
        this.ix = new JSONArray();
        this.iy = -8888;
        this.f = false;
        this.g = -8888;
        this.i = 0;
        this.x = -1;
        this.i = jf.addAndGet(1);
    }

    @Override // com.byazt.o.ix
    public JSONObject st() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("rit", this.eb);
            jSONObject.put(ba.D, this.k);
            jSONObject.put("adtype", this.re);
            jSONObject.put("req_id", this.l);
            jSONObject.put("duration", this.mi);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private JSONObject ix() {
        JSONObject jSONObject = this.c;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("session_id", this.dm.toString());
            jSONObject.put("node_line", this.st.toString());
            jSONObject.put("node_line_detail", this.ix.toString());
            jSONObject.put("video_url", this.lg);
            jSONObject.put("video_duration", this.m);
            jSONObject.put("video_size", this.v);
            jSONObject.put("start_duration", this.t - this.sl);
            jSONObject.put("play_duration", SystemClock.elapsedRealtime() - this.sl);
            jSONObject.put("play_cache_size", this.ax);
            jSONObject.put("play_type", this.ek);
            jSONObject.put("player_type", this.e);
            jSONObject.put("video_index", this.i);
            jSONObject.put("is_audio", this.f ? 1 : 0);
            jSONObject.put("dynamic_join_type", this.x);
            int i = this.iy;
            if (i != -8888) {
                jSONObject.put("error_code", i);
            }
            jSONObject.put(a.hnadst, this.q);
            int i2 = this.g;
            if (i2 != -8888) {
                jSONObject.put("extra_error_code", i2);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // com.byazt.o.ix
    public void st(String str) {
        this.st.append(str);
        String l = l(str);
        JSONObject jSONObject = new JSONObject();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (TextUtils.equals("0505", str)) {
            this.sl = elapsedRealtime;
        } else if (TextUtils.equals("0506", str)) {
            this.t = elapsedRealtime;
        }
        try {
            jSONObject.putOpt("type", l);
            jSONObject.putOpt("ts", Long.valueOf(System.currentTimeMillis()));
        } catch (Exception unused) {
        }
        this.ix.put(jSONObject);
    }

    private eb(st stVar) {
        this.st = new StringBuilder();
        this.ix = new JSONArray();
        this.iy = -8888;
        this.f = false;
        this.g = -8888;
        this.i = 0;
        this.x = -1;
        this.l = stVar.ix;
        this.k = stVar.l;
        this.eb = stVar.k;
        this.re = stVar.eb;
        this.ek = stVar.dm;
        this.x = stVar.lg;
        this.ax = stVar.re;
        this.e = stVar.mi;
        this.m = stVar.m;
        this.p = stVar.st;
        this.c = stVar.sl;
        String str = stVar.v;
        this.dm = new StringBuilder(TextUtils.isEmpty(str) ? "" : str);
        this.i = jf.addAndGet(1);
    }

    @Override // com.byazt.o.ix
    public void st(long j, ek ekVar) {
        lg lgVar = (lg) com.byazt.zx.l.st("event");
        if (lgVar == null || ekVar == null) {
            return;
        }
        this.v = ekVar.getVideoSize();
        this.f = ekVar.isAudio();
        this.mi = String.valueOf(j);
        this.lg = ekVar.getUrl();
        lgVar.onStatsEvent(this.p, st(), ix());
    }
}
