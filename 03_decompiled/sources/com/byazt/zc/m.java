package com.byazt.zc;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.byazt.iv.uh;
import com.byazt.tmb.a;
import com.byazt.tmb.vz;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.cdo.oaps.ad.OapsKey;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CURRENT_DOWNLOAD_INDEX, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m implements com.byazt.mh.st {
    public volatile int ax;
    public JSONArray dm;
    public Boolean eb;
    public volatile boolean ek;
    public zw ix;
    public Boolean k;
    public JSONObject l;
    public JSONArray lg;
    public boolean m;
    public JSONObject mi;
    public Boolean re;
    public AtomicLong sl;
    public String st;
    public JSONObject t;
    public int v;

    public m(String str, zw zwVar, JSONObject jSONObject, JSONObject jSONObject2) {
        this.st = "embeded_ad";
        Boolean bool = Boolean.FALSE;
        this.k = bool;
        this.eb = bool;
        this.re = bool;
        this.m = false;
        this.sl = new AtomicLong();
        this.ax = 0;
        this.ek = false;
        this.st = str;
        this.ix = zwVar;
        this.mi = jSONObject;
        this.dm = new JSONArray();
        this.lg = new JSONArray();
        this.l = jSONObject2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f() {
        if (this.re.booleanValue()) {
            return true;
        }
        return this.eb.booleanValue() && this.k.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject iy() {
        JSONObject jSONObject = this.l;
        if (jSONObject != null && jSONObject.has("xSize")) {
            Object opt = this.l.opt("xSize");
            if (opt instanceof JSONObject) {
                JSONObject jSONObject2 = (JSONObject) opt;
                if (jSONObject2.has("width") && jSONObject2.has("height")) {
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        jSONObject3.putOpt("width", Double.valueOf(((JSONObject) opt).optDouble("width")));
                        jSONObject3.putOpt("height", Double.valueOf(((JSONObject) opt).optDouble("height")));
                        return jSONObject3;
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        return null;
    }

    @Override // com.byazt.yb.l
    public void ax() {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.22
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    m.this.st(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                    m mVar = m.this;
                    mVar.st(mVar.mi, "render_failed", jSONObject);
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.mh.st
    public void e() {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.25
                @Override // java.lang.Runnable
                public void run() {
                    if (m.this.f() && !m.this.m) {
                        if (m.this.dm != null && m.this.dm.length() != 0) {
                            try {
                                m.this.mi.put("native_switchBackgroundAndForeground", m.this.dm);
                            } catch (Exception unused) {
                            }
                        }
                        if (m.this.lg != null && m.this.lg.length() != 0) {
                            try {
                                m.this.mi.put("intercept_source", m.this.lg);
                            } catch (Exception unused2) {
                            }
                        }
                        HashMap hashMap = new HashMap();
                        hashMap.put("webview_time_track", m.this.mi);
                        com.byazt.hv.dm.iy().rt();
                        k.mi(m.this.ix, m.this.st, "webview_time_track", hashMap);
                        m.this.m = true;
                    }
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.mh.st
    public void ek() {
        this.k = Boolean.TRUE;
    }

    public void sl() {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.16
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    m.this.st(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                    m.this.st(jSONObject, "type", "native_enterForeground");
                    m mVar = m.this;
                    mVar.st(mVar.dm, jSONObject);
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.yb.ix
    public void t() {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.21
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    m.this.st(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                    m mVar = m.this;
                    mVar.st(mVar.mi, "no_native_render", jSONObject);
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    public void v() {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.15
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    m.this.st(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                    m.this.st(jSONObject, "type", "native_enterBackground");
                    m mVar = m.this;
                    mVar.st(mVar.dm, jSONObject);
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.yb.k
    public void dm() {
        ix((JSONObject) null);
    }

    @Override // com.byazt.yb.st
    public void eb(final String str) {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.3
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    m.this.st(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                    m mVar = m.this;
                    mVar.st(mVar.mi, str, jSONObject);
                    if (m.this.st.equals("splash_ad") || m.this.st.equals("cache_splash_ad")) {
                        return;
                    }
                    com.byazt.ad.st.st().st("ugen_render", "native_render_success", String.valueOf(currentTimeMillis) + "0");
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.yb.l
    public void ix() {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.12
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    m.this.st(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                    m mVar = m.this;
                    mVar.st(mVar.mi, "render_success", jSONObject);
                    if (m.this.st.equals("splash_ad") || m.this.st.equals("cache_splash_ad")) {
                        return;
                    }
                    if (m.this.mi.optInt("webview_source", -1) == 2) {
                        ax.st(m.this.st, "no count ENDCARD_SOURCE");
                        return;
                    }
                    com.byazt.ad.st.st().st("ugen_render", "h5_render_success", String.valueOf(currentTimeMillis) + "0");
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.yb.st
    public void k(final String str) {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.2
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    m.this.st(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                    m mVar = m.this;
                    mVar.st(mVar.mi, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.yb.ix
    public void l() {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.27
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    m.this.st(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                    m mVar = m.this;
                    mVar.st(mVar.mi, "native_render_start", jSONObject);
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    public void lg() {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.13
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    m.this.st(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                    m mVar = m.this;
                    mVar.st(mVar.mi, "native_endcard_show", jSONObject);
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    public void m() {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.14
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    m.this.st(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                    m mVar = m.this;
                    mVar.st(mVar.mi, "native_endcard_close", jSONObject);
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.yb.k
    public void mi() {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.10
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    m.this.st(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                    m mVar = m.this;
                    mVar.st(mVar.mi, "webview_load_success", jSONObject);
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.yb.k
    public void re() {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.9
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    m.this.st(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                    m mVar = m.this;
                    mVar.st(mVar.mi, "webview_load_start", (Object) jSONObject, false);
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.yb.ix
    public void eb() {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.8
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    m.this.st(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                    m mVar = m.this;
                    mVar.st(mVar.mi, "native_render_end", jSONObject);
                    long currentTimeMillis2 = System.currentTimeMillis();
                    JSONObject jSONObject2 = new JSONObject();
                    m.this.st(jSONObject2, "ts", Long.valueOf(currentTimeMillis2));
                    m mVar2 = m.this;
                    mVar2.st(mVar2.mi, "render_success", jSONObject2);
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.yb.st
    public void ix(final String str) {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.29
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    m.this.st(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                    m mVar = m.this;
                    mVar.st(mVar.mi, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    public void k() {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.7
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    m.this.st(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                    m mVar = m.this;
                    mVar.st(mVar.mi, "native_render_end", jSONObject);
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.yb.st
    public void l(final String str) {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.30
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    m.this.st(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                    m mVar = m.this;
                    mVar.st(mVar.mi, str, jSONObject);
                    if (m.this.st.equals("splash_ad") || m.this.st.equals("cache_splash_ad")) {
                        return;
                    }
                    com.byazt.ad.st.st().st("ugen_render", "native_render_success", String.valueOf(currentTimeMillis) + "0");
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.yb.k
    public void mi(final String str) {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.20
                @Override // java.lang.Runnable
                public void run() {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    m.this.st(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                    m.this.st(jSONObject, "jsb", str);
                    m mVar = m.this;
                    mVar.st(mVar.mi, "webview_jsb_end", jSONObject);
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.yb.k
    public void re(final String str) {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.19
                @Override // java.lang.Runnable
                public void run() {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    m.this.st(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                    m.this.st(jSONObject, "jsb", str);
                    m mVar = m.this;
                    mVar.st(mVar.mi, "webview_jsb_start", jSONObject);
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.yb.st
    public void ix(final int i, final String str) {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.31
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    m.this.st(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                    m.this.st(jSONObject, "code", Integer.valueOf(i));
                    m mVar = m.this;
                    mVar.st(mVar.mi, str, jSONObject);
                    if (m.this.st.equals("splash_ad") || m.this.st.equals("cache_splash_ad")) {
                        return;
                    }
                    com.byazt.ad.st.st().st("ugen_render", "native_render_fail", String.valueOf(currentTimeMillis) + "1");
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.mh.st
    public void k(final JSONObject jSONObject) {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.24
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject jSONObject2;
                    if (m.this.mi == null || (jSONObject2 = jSONObject) == null) {
                        return;
                    }
                    Iterator<String> keys = jSONObject2.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        m mVar = m.this;
                        mVar.st(mVar.mi, next, jSONObject.opt(next));
                    }
                    m.this.eb = Boolean.TRUE;
                    m.this.e();
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.yb.st
    public void l(final int i, final String str) {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.4
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    m.this.st(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                    m.this.st(jSONObject, "code", Integer.valueOf(i));
                    m mVar = m.this;
                    mVar.st(mVar.mi, str, jSONObject);
                    if (m.this.st.equals("splash_ad") || m.this.st.equals("cache_splash_ad")) {
                        return;
                    }
                    com.byazt.ad.st.st().st("ugen_render", "native_render_fail", String.valueOf(currentTimeMillis) + "1");
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.yb.l
    public void st() {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.1
                @Override // java.lang.Runnable
                public void run() {
                    m.this.sl.set(System.currentTimeMillis());
                    JSONObject jSONObject = new JSONObject();
                    m mVar = m.this;
                    mVar.st(jSONObject, "ts", Long.valueOf(mVar.sl.get()));
                    m mVar2 = m.this;
                    mVar2.st(jSONObject, "render_sequence", Integer.valueOf(a.ix(mVar2.ix)));
                    m mVar3 = m.this;
                    mVar3.st(jSONObject, "render_timeout", Integer.valueOf(mVar3.v));
                    m.this.st(jSONObject, "webview_count", Integer.valueOf(com.byazt.qz.eb.st().eb()));
                    m.this.st(jSONObject, "available_cache_count", Integer.valueOf(com.byazt.qz.eb.st().l()));
                    vz mi = a.mi(m.this.ix);
                    if (mi != null) {
                        m.this.st(jSONObject, "rule_id", mi.dm());
                    } else {
                        m.this.st(jSONObject, "rule_id", "0");
                    }
                    JSONObject iy = m.this.iy();
                    if (iy != null) {
                        m.this.st(jSONObject, OapsKey.KEY_SIZE, iy);
                    }
                    m mVar4 = m.this;
                    mVar4.st(mVar4.mi, "render_start", jSONObject);
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    public void ix(final JSONObject jSONObject) {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.11
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject jSONObject2 = jSONObject;
                    if (jSONObject2 == null) {
                        jSONObject2 = new JSONObject();
                    }
                    m.this.st(jSONObject2, "ts", Long.valueOf(System.currentTimeMillis()));
                    m mVar = m.this;
                    mVar.st(mVar.mi, "webview_load_error", jSONObject2);
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.yb.l
    public void l(final JSONObject jSONObject) {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.23
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject2 = jSONObject;
                    if (jSONObject2 == null) {
                        jSONObject2 = new JSONObject();
                    }
                    m.this.st(jSONObject2, "ts", Long.valueOf(currentTimeMillis));
                    m mVar = m.this;
                    mVar.st(mVar.mi, "render_did_finish", jSONObject2);
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.yb.l
    public void st(final int i, final String str) {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.26
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    m.this.st(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                    m.this.st(jSONObject, "code", Integer.valueOf(i));
                    String str2 = str;
                    if (str2 != null) {
                        m.this.st(jSONObject, "reason", str2);
                    }
                    m mVar = m.this;
                    mVar.st(mVar.mi, "render_error", jSONObject);
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.yb.k
    public void ix(final String str, final long j, final long j2, final int i) {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.18
                @Override // java.lang.Runnable
                public void run() {
                    if (TextUtils.isEmpty(str) || j2 < j) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    m.this.st(jSONObject, "start_ts", Long.valueOf(j));
                    m.this.st(jSONObject, "end_ts", Long.valueOf(j2));
                    m.this.st(jSONObject, "intercept_type", Integer.valueOf(i));
                    m.this.st(jSONObject, "type", "intercept_js");
                    m.this.st(jSONObject, "url", str);
                    m.this.st(jSONObject, "duration", Long.valueOf(j2 - j));
                    m mVar = m.this;
                    mVar.st(mVar.lg, jSONObject);
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.yb.st
    public void st(final String str) {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.28
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    m.this.st(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                    m mVar = m.this;
                    mVar.st(mVar.mi, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.mh.st
    public void ix(boolean z) {
        try {
            if (!this.ek && this.ix != null) {
                this.ek = true;
                if (a.ix(this.ix) == 0 && this.ax != 0) {
                    if (this.t == null) {
                        this.t = new JSONObject();
                    }
                    this.t.put("render_sequence", a.ix(this.ix));
                    this.t.put("render_control", a.st(this.ix));
                    this.t.put("fetch_tpl_time_out", jf.ix().st(this.st, a.ix(this.ix)));
                    this.t.put("req_id", this.ix.kr());
                    this.t.put("ad_id", this.ix.yj());
                    this.t.put("ad_slot_type", uh.v(this.ix));
                    if (z) {
                        this.t.put("webview_time_cost", System.currentTimeMillis() - this.sl.get());
                        this.t.put("webview_result", 2);
                    }
                    com.byazt.vl.ax.st().st(this.t);
                }
            }
        } catch (Exception e) {
            ax.st(e);
        }
    }

    @Override // com.byazt.yb.st
    public void st(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.5
                @Override // java.lang.Runnable
                public void run() {
                    m.this.st(jSONObject, "ts", Long.valueOf(System.currentTimeMillis()));
                    m mVar = m.this;
                    mVar.st(mVar.mi, "render_exception", jSONObject);
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.yb.k
    public void st(final int i) {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.6
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    m.this.st(jSONObject, "ts", Long.valueOf(currentTimeMillis));
                    m.this.st(jSONObject, "isWebViewCache", Integer.valueOf(i));
                    if (m.this.ix != null) {
                        if (a.dm(m.this.ix)) {
                            m.this.st(jSONObject, "engine_version", "v3");
                        } else {
                            m.this.st(jSONObject, "engine_version", "v1");
                        }
                    }
                    m mVar = m.this;
                    mVar.st(mVar.mi, "before_webview_request", jSONObject);
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    public m() {
        this.st = "embeded_ad";
        Boolean bool = Boolean.FALSE;
        this.k = bool;
        this.eb = bool;
        this.re = bool;
        this.m = false;
        this.sl = new AtomicLong();
        this.ax = 0;
        this.ek = false;
    }

    @Override // com.byazt.yb.k
    public void st(final String str, final long j, final long j2, final int i) {
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.zc.m.17
                @Override // java.lang.Runnable
                public void run() {
                    if (TextUtils.isEmpty(str) || j2 < j) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    m.this.st(jSONObject, "start_ts", Long.valueOf(j));
                    m.this.st(jSONObject, "end_ts", Long.valueOf(j2));
                    m.this.st(jSONObject, "intercept_type", Integer.valueOf(i));
                    m.this.st(jSONObject, "type", "intercept_html");
                    m.this.st(jSONObject, "url", str);
                    m.this.st(jSONObject, "duration", Long.valueOf(j2 - j));
                    m mVar = m.this;
                    mVar.st(mVar.lg, jSONObject);
                }
            });
        } catch (Throwable th) {
            ax.ix("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.mh.st
    public void st(boolean z) {
        this.re = Boolean.valueOf(z);
    }

    @Override // com.byazt.mh.st
    public void st(boolean z, int i) {
        try {
            if (this.t == null) {
                this.t = new JSONObject();
            }
            this.t.put("error_code", i);
            this.t.put("webview_time_cost", System.currentTimeMillis() - this.sl.get());
            this.t.put("webview_result", !z ? 1 : 0);
        } catch (Exception e) {
            ax.st(e);
        }
    }

    @Override // com.byazt.mh.st
    public void st(int i, int i2, String str) {
        try {
            this.ax = i;
            if (this.t == null) {
                this.t = new JSONObject();
            }
            this.t.put(com.hihonor.adsdk.base.g.j.e.a.S0, i);
            this.t.put("error_code", i2);
        } catch (Exception e) {
            ax.st(e);
        }
    }

    public void ix(int i) {
        this.v = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(JSONObject jSONObject, String str, Object obj, boolean z) {
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (!z) {
            try {
                if (jSONObject.has(str)) {
                    return;
                }
            } catch (Exception e) {
                ax.ix("WebviewTimeTrack", e.getMessage());
                return;
            }
        }
        jSONObject.put(str, obj);
    }

    public void st(JSONObject jSONObject, String str, Object obj) {
        st(jSONObject, str, obj, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(JSONArray jSONArray, Object obj) {
        if (jSONArray == null || jSONArray.length() >= 10) {
            return;
        }
        try {
            jSONArray.put(obj);
        } catch (Exception e) {
            ax.ix("WebviewTimeTrack", e.getMessage());
        }
    }
}
