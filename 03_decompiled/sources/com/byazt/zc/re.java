package com.byazt.zc;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.byazt.hd.ax;
import com.byazt.hd.t;
import com.byazt.hv.jf;
import com.byazt.iv.rt;
import com.byazt.pw.BaseConstants;
import com.byazt.tmb.zw;
import com.byazt.vd.st;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.openalliance.ad.constant.ba;
import com.huawei.openalliance.ad.constant.x;
import com.zjwh.android_wh_physicalfitness.view.jsbridge.BridgeUtil;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CURRENT_DOWNLOAD_INDEX, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public String ab;
    public String eb;
    public com.byazt.pn.l g;
    public long gi;
    public JSONObject i;
    public String k;
    public WeakReference<ix> mp;
    public com.byazt.mh.st p;
    public Runnable qj;
    public final zw re;
    public int st = 0;
    public volatile boolean ix = false;
    public int l = -1;
    public String mi = x.dh;
    public long dm = 0;
    public long lg = 0;
    public long m = 0;
    public long v = 0;
    public long sl = 0;
    public boolean t = false;
    public long ax = 0;
    public long ek = 0;
    public long e = 0;
    public long iy = -1;
    public boolean f = false;
    public AtomicInteger q = new AtomicInteger(0);
    public boolean jf = false;
    public AtomicBoolean x = new AtomicBoolean(false);
    public boolean c = false;
    public boolean dw = true;
    public final AtomicBoolean z = new AtomicBoolean(false);
    public final Map<String, rt.st> wy = new ConcurrentHashMap();

    public interface ix {
        void st(String str);
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CURRENT_DOWNLOAD_INDEX, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_STATS_REPORT_INTERVAL})
    public static class st {
        public final WeakReference<ix> ix;
        public final AtomicInteger st;

        public st(AtomicInteger atomicInteger, WeakReference<ix> weakReference) {
            this.st = atomicInteger;
            this.ix = weakReference;
        }

        @JavascriptInterface
        public String getUrl() {
            return "";
        }

        @JavascriptInterface
        public void readHtml(String str, String str2) {
        }

        @JavascriptInterface
        public void readPercent(String str) {
            int i = 0;
            try {
                int intValue = Float.valueOf(str).intValue();
                if (intValue > 100) {
                    i = 100;
                } else if (intValue >= 0) {
                    i = intValue;
                }
            } catch (Throwable unused) {
            }
            AtomicInteger atomicInteger = this.st;
            if (atomicInteger != null) {
                atomicInteger.set(i);
            }
            WeakReference<ix> weakReference = this.ix;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.ix.get().st(str);
        }
    }

    public re(zw zwVar, com.byazt.pn.l lVar) {
        this.re = zwVar;
        this.g = lVar;
        if (lVar != null) {
            lVar.addJavascriptInterface(new st(this.q, this.mp), "JS_LANDING_PAGE_LOG_OBJ");
        }
        this.gi = System.currentTimeMillis();
        this.ab = String.valueOf(SystemClock.elapsedRealtime());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lg() {
        try {
            if (!TextUtils.isEmpty(com.byazt.vd.st.st) && this.re != null) {
                StringBuilder sb = new StringBuilder(com.byazt.vd.st.st);
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt(ba.D, this.re.yj());
                jSONObject.putOpt("ad_id", this.re.bq());
                jSONObject.put("log_extra", this.re.oe());
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("web_init_time", this.e);
                jSONObject2.put("click_time", this.ek);
                jSONObject2.put("web_url", this.re.oc());
                jSONObject.put("client_info", jSONObject2);
                com.byazt.vd.st.st(sb, "\"/** adInfo **/\"", jSONObject.toString());
                String sb2 = sb.toString();
                if (TextUtils.isEmpty(sb2)) {
                    return;
                }
                String concat = BridgeUtil.JAVASCRIPT_STR.concat(String.valueOf(sb2));
                com.byazt.pn.l lVar = this.g;
                if (lVar != null) {
                    t.st(lVar, concat);
                }
            }
        } catch (Throwable th) {
            ax.l(th.getMessage());
        }
    }

    public Map<String, rt.st> dm() {
        return this.wy;
    }

    public void eb() {
        if (this.dw) {
            this.dw = false;
            final JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("start", this.gi);
                jSONObject.put(TtmlNode.END, System.currentTimeMillis());
                com.byazt.agh.st.st(jSONObject, this.re);
            } catch (JSONException e) {
                ax.st(e);
            }
            k.st(this.re, x.dh, "agg_stay_page", new com.byazt.ao.st() { // from class: com.byazt.zc.re.1
                @Override // com.byazt.ao.st
                public void st(JSONObject jSONObject2) throws JSONException {
                    jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject);
                }
            });
        }
        if (this.st == 2) {
            if (this.m > 0 || !ix()) {
                long currentTimeMillis = System.currentTimeMillis();
                this.lg = currentTimeMillis;
                long max = currentTimeMillis - Math.max(this.dm, this.m);
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("load_status", this.st);
                    jSONObject2.put("max_scroll_percent", this.q.get());
                    jSONObject2.putOpt(a.S0, "h5");
                    jSONObject2.putOpt("render_type_2", 0);
                } catch (JSONException unused) {
                }
                st("stay_page", jSONObject2, Math.min(max, 600000L));
                com.byazt.ox.l.eb().st("landingPause", this.re, this.ab);
            }
        }
    }

    public re k(long j) {
        this.iy = j;
        return this;
    }

    public void mi() {
        com.byazt.rx.st oy;
        com.byazt.pn.l lVar;
        if (this.st != 2 || !this.t || (oy = jf.ix().oy()) == null || (lVar = this.g) == null) {
            return;
        }
        oy.st(lVar.getWebView(), this.re);
    }

    public void re() {
        com.byazt.pn.l lVar = this.g;
        if (lVar != null) {
            lVar.removeJavascriptInterface("JS_LANDING_PAGE_LOG_OBJ");
        }
        this.g = null;
        if (!this.x.get() && this.ix) {
            k.l(this.re, this.mi, System.currentTimeMillis() - this.ax);
        }
        if (x.dh.equals(this.mi) || "landingpage_endcard".equals(this.mi)) {
            com.byazt.ox.l.eb().st("landingFinish", this.re, this.ab);
        }
        this.qj = null;
        if (this.wy.isEmpty()) {
            return;
        }
        com.byazt.vl.ax.st().ix(new com.byazt.lvb.st() { // from class: com.byazt.zc.re.2
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() {
                com.byazt.ir.ix st2 = com.byazt.ir.ix.ix().st("web_cache_hit_report");
                if (re.this.re != null) {
                    st2.re(re.this.re.kr());
                }
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                for (rt.st stVar : re.this.wy.values()) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("url", stVar.l());
                        jSONObject2.put("hit", stVar.k());
                        jSONObject2.put("miss", stVar.eb());
                        jSONArray.put(jSONObject2);
                    } catch (JSONException unused) {
                    }
                }
                try {
                    jSONObject.put("hit_records", jSONArray);
                } catch (JSONException unused2) {
                }
                st2.ix(jSONObject.toString());
                return st2;
            }
        }, "web_cache_hit_report");
    }

    public boolean ix() {
        return this.c;
    }

    public void k() {
        this.dm = System.currentTimeMillis();
        if (this.ax == 0) {
            this.ax = System.currentTimeMillis();
        }
        if (x.dh.equals(this.mi) || "landingpage_endcard".equals(this.mi)) {
            if (this.z.compareAndSet(false, true)) {
                com.byazt.ox.l.eb().st("landingStart", this.re, this.ab);
            } else {
                com.byazt.ox.l.eb().st("landingContinue", this.re, this.ab);
            }
        }
    }

    public com.byazt.mh.st l() {
        return this.p;
    }

    public void st(ix ixVar) {
        this.mp = new WeakReference<>(ixVar);
    }

    public re ix(boolean z) {
        this.jf = z;
        return this;
    }

    public re l(long j) {
        this.e = j;
        return this;
    }

    public void st(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mi = str;
    }

    public re ix(long j) {
        this.ek = j;
        return this;
    }

    public void ix(String str) {
        if (this.jf) {
            if ("load_finish".equals(str) && x.dh.equals(this.mi)) {
                Runnable runnable = new Runnable() { // from class: com.byazt.zc.re.3
                    @Override // java.lang.Runnable
                    public void run() {
                        re.this.lg();
                    }
                };
                this.qj = runnable;
                com.byazt.vd.st.st(new st.RunnableC0294st(runnable));
            }
            long j = this.sl - this.v;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("error_code", this.l);
                jSONObject.put(a.hnadst, this.k);
                jSONObject.put("error_url", this.eb);
                jSONObject.putOpt(a.S0, "h5");
                jSONObject.putOpt("render_type_2", 0);
                long j2 = this.ek;
                if (j2 > 0) {
                    jSONObject.put("exp_duration", this.sl - j2);
                }
                long j3 = this.e;
                if (j3 > 0) {
                    jSONObject.put("web_duration", this.sl - j3);
                }
                long j4 = this.iy;
                if (j4 >= 0) {
                    jSONObject.put("webview_duration", j4);
                }
            } catch (Exception unused) {
            }
            st(str, jSONObject, Math.min(j, 600000L));
        }
    }

    public String st() {
        return this.mi;
    }

    public void st(long j) {
        this.m = j;
    }

    public void st(boolean z) {
        this.c = z;
    }

    public void st(com.byazt.mh.st stVar) {
        this.p = stVar;
    }

    public void st(JSONObject jSONObject) {
        this.i = jSONObject;
    }

    public void st(WebView webView, int i) {
        if (this.v == 0 && i > 0) {
            this.st = 1;
            this.v = System.currentTimeMillis();
        } else {
            if (i != 100 || this.t) {
                return;
            }
            this.t = true;
            this.sl = System.currentTimeMillis();
            if (!x.dh.equals(this.mi) || this.st == 3) {
                return;
            }
            ix("landingpage_load_hundred");
        }
    }

    public void st(WebView webView, String str, Bitmap bitmap) {
        com.byazt.mh.st stVar = this.p;
        if (stVar != null) {
            stVar.re();
        }
        if (this.ix) {
            return;
        }
        this.ax = System.currentTimeMillis();
        this.ix = true;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt(a.S0, "h5");
            jSONObject.putOpt("render_type_2", 0);
        } catch (Exception unused) {
        }
        st("load_start", jSONObject);
    }

    public void st(WebView webView) {
        com.byazt.mh.st stVar = this.p;
        if (stVar != null) {
            stVar.mi();
        }
        if (this.sl <= 0) {
            this.sl = System.currentTimeMillis();
        }
        if (webView != null && !this.f && this.jf) {
            this.f = true;
            t.st(webView, "javascript:\n    function sendScroll() {\n        try {\n            var totalH = document.body.scrollHeight || document.documentElement.scrollHeight;\n            var clientH = window.innerHeight || document.documentElement.clientHeight;\n            var scrollH = document.body.scrollTop || document.documentElement.scrollTop;\n            var validH = scrollH + clientH;\n            var result = (validH / totalH * 100).toFixed(2);\n            console.log('LandingPageLogscroll status: (' + scrollH + '+' + clientH + ')/' + totalH + '=' + result);\n            window.JS_LANDING_PAGE_LOG_OBJ.readPercent(result);\n        } catch (e) {\n            console.log('sendScroll error' + e)\n        }\n    }\nsendScroll();\nwindow.addEventListener('scroll', function (e) {\n    sendScroll();\n});");
        }
        if (this.x.get()) {
            return;
        }
        if (this.st != 3) {
            this.st = 2;
        }
        this.x.set(true);
        this.dm = System.currentTimeMillis();
        if (this.st == 2) {
            ix("load_finish");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("error_code", this.l);
            jSONObject.put(a.hnadst, this.k);
            jSONObject.put("error_url", this.eb);
            jSONObject.putOpt(a.S0, "h5");
            jSONObject.putOpt("render_type_2", 0);
        } catch (Exception unused) {
        }
        st("load_fail", jSONObject);
    }

    public void st(int i, String str, String str2, String str3) {
        com.byazt.mh.st stVar = this.p;
        if (stVar != null) {
            stVar.dm();
        }
        if ((str3 == null || !str3.startsWith("image")) && this.st != 2) {
            this.st = 3;
        }
        this.l = i;
        this.k = str;
        this.eb = str2;
    }

    private void st(String str, JSONObject jSONObject) {
        st(str, jSONObject, -1L);
    }

    private void st(String str, JSONObject jSONObject, long j) {
        if (!this.jf || this.re == null || TextUtils.isEmpty(str)) {
            return;
        }
        JSONObject jSONObject2 = null;
        if (jSONObject != null) {
            try {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.toString());
                    if (j > 0) {
                        jSONObject3.put("duration", j);
                    }
                } catch (JSONException unused) {
                }
                jSONObject2 = jSONObject3;
            } catch (JSONException unused2) {
            }
        }
        k.l(this.re, this.mi, str, jSONObject2);
    }
}
