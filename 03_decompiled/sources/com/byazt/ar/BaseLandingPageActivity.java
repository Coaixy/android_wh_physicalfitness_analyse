package com.byazt.ar;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.DownloadListener;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.byazt.hd.ax;
import com.byazt.hd.i;
import com.byazt.hv.by;
import com.byazt.hv.jf;
import com.byazt.hv.mp;
import com.byazt.hv.x;
import com.byazt.hv.z;
import com.byazt.ii.eb;
import com.byazt.il.UgenBanner;
import com.byazt.iv.p;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.iv.wy;
import com.byazt.ka.TTProgressBar;
import com.byazt.ld.ix;
import com.byazt.ln.dm;
import com.byazt.qc.SSWebView;
import com.byazt.sv.l;
import com.byazt.tmb.iy;
import com.byazt.tmb.rt;
import com.byazt.tmb.ut;
import com.byazt.tmb.zw;
import com.byazt.tz.TTViewStub;
import com.byazt.uq.k;
import com.byazt.zc.re;
import com.cdo.oaps.ad.OapsKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 273, 2340})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class BaseLandingPageActivity extends BaseThemeActivity implements eb {
    public com.byazt.pq.st ab;
    public ImageView ax;
    public UgenBanner by;
    public ix c;
    public TTViewStub dm;
    public mp dw;
    public TextView e;
    public Activity eb;
    public ImageView ek;
    public re f;
    public SSWebView i;
    public String ix;
    public TextView iy;
    public boolean j;
    public k jf;
    public int k;
    public String l;
    public TTViewStub lg;
    public String m;
    public TTViewStub mi;
    public View mp;
    public com.byazt.zm.k p;
    public com.byazt.bj.ix q;
    public Button qj;
    public TTViewStub re;
    public String st;
    public String t;
    public boolean v;
    public TextView wy;
    public TTProgressBar x;
    public boolean yq = false;
    public int sl = 0;
    public boolean g = false;
    public JSONArray gi = null;
    public String uh = "立即下载";
    public AtomicBoolean z = new AtomicBoolean(true);
    public final Map<String, l> y = Collections.synchronizedMap(new HashMap());
    public com.byazt.sv.st vr = new com.byazt.sv.st() { // from class: com.byazt.ar.BaseLandingPageActivity.1
        @Override // com.byazt.sv.st
        public void ix(long j, long j2, String str, String str2) {
            BaseLandingPageActivity.this.ix("暂停");
            com.byazt.ii.st.ix(BaseLandingPageActivity.this.st, j, j2);
        }

        @Override // com.byazt.sv.st
        public void l(long j, long j2, String str, String str2) {
            BaseLandingPageActivity.this.ix("下载失败");
            com.byazt.ii.st.l(BaseLandingPageActivity.this.st, j, j2);
        }

        @Override // com.byazt.sv.st
        public void st() {
            BaseLandingPageActivity baseLandingPageActivity = BaseLandingPageActivity.this;
            baseLandingPageActivity.ix(baseLandingPageActivity.st());
            com.byazt.ii.st.st(BaseLandingPageActivity.this.st);
        }

        @Override // com.byazt.sv.st
        public void st(long j, long j2, String str, String str2) {
            BaseLandingPageActivity.this.ix("下载中...");
            com.byazt.ii.st.st(BaseLandingPageActivity.this.st, j, j2);
        }

        @Override // com.byazt.sv.st
        public void st(long j, String str, String str2) {
            BaseLandingPageActivity.this.ix("点击安装");
            com.byazt.ii.st.ix(BaseLandingPageActivity.this.st);
        }

        @Override // com.byazt.sv.st
        public void st(String str, String str2) {
            BaseLandingPageActivity.this.ix("点击打开");
            com.byazt.ii.st.l(BaseLandingPageActivity.this.st);
        }
    };

    @com.byazt.od.st(st = {0, 1, 273, 1865})
    public static class st implements DownloadListener {
        public boolean eb;
        public zw ix;
        public String k;
        public Context l;
        public Map<String, l> st;

        public st(Map<String, l> map, zw zwVar, Context context, String str, boolean z) {
            this.st = map;
            this.ix = zwVar;
            this.l = context;
            this.k = str;
            this.eb = z;
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            Map<String, l> map = this.st;
            if (map != null && map.containsKey(str)) {
                l lVar = this.st.get(str);
                if (lVar != null) {
                    lVar.st(uh.i(this.ix), false);
                    return;
                }
                return;
            }
            l st = dm.st(this.l, str, this.ix, this.k);
            st.st(com.byazt.pq.dm.st(this.ix));
            st.k(this.eb);
            this.st.put(str, st);
            st.st(uh.i(this.ix), false);
        }
    }

    private void m() {
        zw zwVar = this.ut;
        if (zwVar == null) {
            return;
        }
        this.p = com.byazt.zm.k.st(this.eb, zwVar, this.m);
    }

    private com.byazt.rk.st sl() {
        iy ps = this.ut.ps();
        if (ps == null) {
            return null;
        }
        String re = ps.re();
        if (TextUtils.isEmpty(re)) {
            return null;
        }
        com.byazt.rk.st stVar = new com.byazt.rk.st();
        stVar.l(re);
        stVar.ix(ps.mi());
        stVar.st(re);
        return stVar;
    }

    private boolean t() {
        iy ps = this.ut.ps();
        if (ps == null) {
            return false;
        }
        ps.st(true);
        int l = ps.l();
        return (l == 1 || l == 2) && !this.j;
    }

    private void v() {
        if (this.i == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.ut);
        mp mpVar = new mp(this.eb);
        this.dw = mpVar;
        mpVar.k(this.v);
        this.dw.ix(this.i).st(this.ut).l(arrayList).ix(this.st).k(this.ix).l(this.k).st(this.l).eb(uh.q(this.ut)).st(this.i).st(true).ix(com.byazt.pq.dm.st(this.ut)).st(this);
    }

    public boolean dm() {
        try {
            if ((zw.l(this.ut) || ut.st(this.ut)) && tp.st(this.i)) {
                return true;
            }
            com.byazt.bj.ix ixVar = this.q;
            if (ixVar != null) {
                return ixVar.ix(this.eb, this.ut);
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public void eb() {
    }

    public void ix() {
        zw zwVar = this.ut;
        if (zwVar == null || zwVar.hb() != 4) {
            return;
        }
        TTViewStub tTViewStub = this.lg;
        if (tTViewStub != null) {
            tTViewStub.setVisibility(0);
        }
        Button button = (Button) findViewById(2114387729);
        this.qj = button;
        if (button != null) {
            ix(st());
            if (this.ab == null) {
                this.ab = dm.st(this.eb, this.ut, TextUtils.isEmpty(this.l) ? uh.st(this.k) : this.l);
            }
            this.ab.st(this.eb);
            this.ab.st(com.byazt.pq.dm.st(this.ut));
            this.ab.re(true);
            this.ab.k(this.yq);
            this.ab.st(this.vr, false);
            com.byazt.rv.st stVar = new com.byazt.rv.st(this.eb, this.ut, "embeded_ad_landingpage", this.k);
            ((com.byazt.sn.st) stVar.st(com.byazt.sn.st.class)).l(true);
            ((com.byazt.sn.st) stVar.st(com.byazt.sn.st.class)).st(true);
            ((com.byazt.sn.st) stVar.st(com.byazt.sn.st.class)).st((l) this.ab);
            this.qj.setOnClickListener(stVar);
            this.qj.setOnTouchListener(stVar);
            TextView textView = this.wy;
            if (textView != null) {
                textView.setOnClickListener(stVar);
                this.wy.setOnTouchListener(stVar);
            }
        }
    }

    public void k() {
        st("detail_skip");
        finish();
    }

    public void l() {
        if (tp.st(this.i)) {
            return;
        }
        com.byazt.bj.ix ixVar = this.q;
        if (ixVar != null) {
            ixVar.st(0);
        }
        onBackPressed();
    }

    public void lg() {
        if (this.ut == null) {
            return;
        }
        JSONArray l = l(this.m);
        int sl = uh.sl(this.ut);
        int v = uh.v(this.ut);
        x<com.byazt.zc.st> st2 = jf.st();
        if (l == null || st2 == null || sl <= 0 || v <= 0) {
            return;
        }
        rt rtVar = new rt();
        rtVar.eb = l;
        com.byazt.cy.ix tf = this.ut.tf();
        if (tf == null) {
            return;
        }
        st2.st(wy.ix(tf).l(6).st(), rtVar, v, new x.ix() { // from class: com.byazt.ar.BaseLandingPageActivity.9
            @Override // com.byazt.hv.x.ix
            public void st(int i, String str, com.byazt.tmb.ix ixVar) {
                BaseLandingPageActivity.this.st(0);
                ixVar.st(i);
                com.byazt.tmb.ix.st(ixVar);
            }

            @Override // com.byazt.hv.x.ix
            public void st(com.byazt.tmb.st stVar, com.byazt.tmb.ix ixVar) {
                if (stVar != null) {
                    try {
                        BaseLandingPageActivity.this.z.set(false);
                        BaseLandingPageActivity.this.dw.st(stVar.l());
                    } catch (Exception unused) {
                        BaseLandingPageActivity.this.st(0);
                    }
                }
            }
        });
    }

    public abstract View mi();

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.byazt.bj.ix ixVar = this.q;
        if (ixVar != null) {
            ixVar.st(this.eb, this.ut);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (dm()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ix();
    }

    @Override // com.byazt.ar.BaseThemeActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        this.l = intent.getStringExtra("event_tag");
        this.st = intent.getStringExtra("ad_id");
        this.ix = intent.getStringExtra("log_extra");
        this.k = intent.getIntExtra("source", -1);
        this.v = intent.getBooleanExtra("is_outer_click", false);
        this.m = intent.getStringExtra("url");
        this.yq = intent.getBooleanExtra("web_dl_factors", false) && !TextUtils.isEmpty(this.m) && this.m.contains("chengzijianzhan");
        this.m = uh.ix(this.ut, this.m);
        this.t = intent.getStringExtra("title");
        this.sl = intent.getIntExtra("get_phone_num_status", 0);
        this.g = intent.getBooleanExtra("video_is_auto_play", true);
        if (this.ut == null) {
            return;
        }
        this.eb = this;
        st(bundle);
        try {
            jf.st(this.eb);
        } catch (Throwable unused) {
        }
        View mi = mi();
        this.mp = mi;
        setContentView(mi);
        eb();
        re();
    }

    @Override // com.byazt.ar.BaseThemeActivity, android.app.Activity
    public void onDestroy() {
        iy ps;
        super.onDestroy();
        re reVar = this.f;
        if (reVar != null) {
            reVar.mi();
        }
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
        } catch (Throwable unused) {
        }
        SSWebView sSWebView = this.i;
        if (sSWebView != null) {
            by.st(this.eb, sSWebView);
            by.st(this.i);
        }
        this.i = null;
        com.byazt.zm.k kVar = this.p;
        if (kVar != null) {
            kVar.k();
        }
        mp mpVar = this.dw;
        if (mpVar != null) {
            mpVar.wy();
        }
        com.byazt.pq.st stVar = this.ab;
        if (stVar != null) {
            stVar.l();
        }
        for (Map.Entry<String, l> entry : this.y.entrySet()) {
            if (entry.getValue() != null) {
                entry.getValue().l();
            }
        }
        this.y.clear();
        re reVar2 = this.f;
        if (reVar2 != null) {
            reVar2.re();
        }
        UgenBanner ugenBanner = this.by;
        if (ugenBanner != null) {
            ugenBanner.st();
        }
        zw zwVar = this.ut;
        if (zwVar == null || (ps = zwVar.ps()) == null) {
            return;
        }
        ps.st(false);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        com.byazt.bj.ix ixVar = this.q;
        if (ixVar != null) {
            ixVar.st(i);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        mp mpVar = this.dw;
        if (mpVar != null) {
            mpVar.ab();
        }
        for (Map.Entry<String, l> entry : this.y.entrySet()) {
            if (entry.getValue() != null) {
                entry.getValue();
            }
        }
        k kVar = this.jf;
        if (kVar != null) {
            kVar.l();
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        Window window = getWindow();
        if (window != null) {
            com.byazt.ox.dm.st(window.getDecorView());
        }
        mp mpVar = this.dw;
        if (mpVar != null) {
            mpVar.z();
            this.dw.st(new SSWebView.ix() { // from class: com.byazt.ar.BaseLandingPageActivity.8
                @Override // com.byazt.qc.SSWebView.ix
                public void st(int i) {
                    BaseLandingPageActivity.this.dw.st(i);
                }
            });
        }
        com.byazt.pq.st stVar = this.ab;
        if (stVar != null) {
            stVar.ix();
        }
        for (Map.Entry<String, l> entry : this.y.entrySet()) {
            if (entry.getValue() != null) {
                entry.getValue().ix();
            }
        }
        re reVar = this.f;
        if (reVar != null) {
            reVar.k();
        }
        k kVar = this.jf;
        if (kVar != null) {
            kVar.ix(true);
        }
        lg();
        if (this.ut == null || !t()) {
            return;
        }
        if (this.by == null) {
            this.by = new UgenBanner(this);
        }
        addContentView(this.by, new ViewGroup.LayoutParams(-1, -2));
        this.j = true;
        com.byazt.tmb.eb iv = this.ut.iv();
        String l = iv != null ? iv.l() : this.ut.ce();
        this.by.setTopMargin(tp.l(this, 50.0f));
        this.by.st(sl(), this.ut, new com.byazt.rv.ix(this, this.ut, this.l, this.k), l, this.ut.af(), "立即打开", true);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        com.byazt.yg.l st2 = com.byazt.yg.l.st();
        zw zwVar = this.ut;
        st2.st(this, zwVar, uh.c(zwVar));
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        re reVar = this.f;
        if (reVar != null) {
            reVar.eb();
        }
        com.byazt.yg.l.st().ix((Context) this, this.ut, false);
    }

    public void re() {
        com.byazt.zc.k.st(this.ut, getClass().getName());
        com.byazt.zc.k.ix(this.ut);
        this.q = new com.byazt.bj.ix(this.f.st());
    }

    public void st(Bundle bundle) {
    }

    public void st(String str) {
    }

    public String st() {
        zw zwVar = this.ut;
        if (zwVar != null && !TextUtils.isEmpty(zwVar.vf())) {
            this.uh = this.ut.vf();
        }
        return this.uh;
    }

    private JSONArray l(String str) {
        int i;
        JSONArray jSONArray = this.gi;
        if (jSONArray != null && jSONArray.length() > 0) {
            return this.gi;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int indexOf = str.indexOf("?id=");
        int indexOf2 = str.indexOf("&");
        if (indexOf == -1 || indexOf2 == -1 || (i = indexOf + 4) >= indexOf2) {
            return null;
        }
        String substring = str.substring(i, indexOf2);
        if (TextUtils.isEmpty(substring)) {
            return null;
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(substring);
        return jSONArray2;
    }

    public void st(final ix.st stVar, boolean z) {
        ImageView imageView = (ImageView) findViewById(2114387705);
        this.ax = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ar.BaseLandingPageActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    BaseLandingPageActivity.this.l();
                }
            });
        }
        ImageView imageView2 = (ImageView) findViewById(2114387704);
        this.ek = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ar.BaseLandingPageActivity.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    BaseLandingPageActivity.this.k();
                }
            });
        }
        TextView textView = (TextView) findViewById(2114387952);
        this.e = textView;
        if (textView != null) {
            textView.setText(TextUtils.isEmpty(this.t) ? i.st(this.eb, "tt_web_title_default") : this.t);
        }
        TextView textView2 = (TextView) findViewById(2114387627);
        this.iy = textView2;
        if (textView2 != null) {
            zw zwVar = this.ut;
            if (zwVar != null && zwVar.vc() != null) {
                this.ut.vc().st("landing_page");
            }
            this.iy.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ar.BaseLandingPageActivity.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    BaseLandingPageActivity.this.st(stVar);
                }
            });
        }
        st(4);
    }

    public void st(ix.st stVar) {
        if (this.ut == null || isFinishing()) {
            return;
        }
        if (this.c == null) {
            ix(stVar);
        }
        ix ixVar = this.c;
        if (ixVar != null) {
            ixVar.st();
        }
    }

    public void st(boolean z) {
        com.byazt.uq.ix.st(this.eb).st(z).ix(false).st(this.i);
        SSWebView sSWebView = this.i;
        Context applicationContext = getApplicationContext();
        zw zwVar = this.ut;
        sSWebView.addJavascriptInterface(new com.byazt.osb.st(sSWebView, applicationContext, zwVar != null ? zwVar.re() : this.sl, this.ut), "CCWifiJSBridge");
        this.f = new re(this.ut, this.i).ix(true).ix(System.currentTimeMillis()).k(this.i.getCreateDuration());
        m();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(OapsKey.KEY_ADID, this.st);
            jSONObject.put("url", this.m);
            jSONObject.put("web_title", this.t);
            jSONObject.put("is_multi_process", com.byazt.zq.ix.l());
            jSONObject.put("event_tag", this.l);
        } catch (JSONException unused) {
        }
        this.f.st(jSONObject);
        v();
        k kVar = new k(this.eb, this.dw, this.st, this.f, this.p) { // from class: com.byazt.ar.BaseLandingPageActivity.5
            public final long lg = System.currentTimeMillis();

            @Override // com.byazt.uq.k, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                try {
                    BaseLandingPageActivity baseLandingPageActivity = BaseLandingPageActivity.this;
                    if (baseLandingPageActivity.x != null && !baseLandingPageActivity.isFinishing()) {
                        BaseLandingPageActivity.this.x.setVisibility(8);
                    }
                    if (webView != null) {
                        webView.evaluateJavascript(BaseLandingPageActivity.st(this.lg), null);
                    }
                } catch (Throwable unused2) {
                }
            }
        };
        this.jf = kVar;
        this.i.setWebViewClient(kVar);
        p.st(this.i, z.k, zw.k(this.ut));
        this.i.setMixedContentMode(0);
        this.i.setWebChromeClient(new com.byazt.uq.l(this.dw, this.f) { // from class: com.byazt.ar.BaseLandingPageActivity.6
            @Override // com.byazt.uq.l, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                BaseLandingPageActivity baseLandingPageActivity = BaseLandingPageActivity.this;
                if (baseLandingPageActivity.x == null || baseLandingPageActivity.isFinishing()) {
                    return;
                }
                if (i == 100 && BaseLandingPageActivity.this.x.isShown()) {
                    BaseLandingPageActivity.this.x.setVisibility(8);
                } else {
                    BaseLandingPageActivity.this.x.setProgress(i);
                }
            }
        });
        this.i.setDownloadListener(new st(this.y, this.ut, this.eb, this.l, this.yq));
        this.i.setVisibility(0);
        this.f.l(System.currentTimeMillis());
        this.i.loadUrl(this.m);
    }

    public void ix(ix.st stVar) {
        try {
            ix ixVar = new ix(this.eb, this.ut.vc(), this.l, true, com.byazt.va.ix.st());
            this.c = ixVar;
            com.byazt.on.l.st(this.eb, this.ut, ixVar);
            this.c.st(stVar);
        } catch (Exception e) {
            ax.l(e.getMessage());
        }
    }

    public void ix(final String str) {
        Button button;
        if (TextUtils.isEmpty(str) || (button = this.qj) == null) {
            return;
        }
        button.post(new Runnable() { // from class: com.byazt.ar.BaseLandingPageActivity.7
            @Override // java.lang.Runnable
            public void run() {
                BaseLandingPageActivity baseLandingPageActivity = BaseLandingPageActivity.this;
                if (baseLandingPageActivity.qj == null || baseLandingPageActivity.isFinishing()) {
                    return;
                }
                BaseLandingPageActivity.this.qj.setText(str);
            }
        });
    }

    public void st(int i) {
        if (zw.l(this.ut)) {
            tp.st((View) this.ek, 4);
        } else if (zw.l(this.ut)) {
            tp.st((View) this.ek, i);
        }
    }

    @Override // com.byazt.ii.eb
    public void st(boolean z, JSONArray jSONArray) {
        if (!z || jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        this.gi = jSONArray;
        lg();
    }

    public static String st(long j) {
        return "const existingScript = document.getElementById('" + j + "');if (!existingScript) {var script = document.createElement('script');script.id = '" + j + "';script.src = '" + ("https://sf3-fe-tos.pglstatp-toutiao.com/obj/ad-pattern/static/stylex-infra-mono/landing-sdk/index.js?t=" + System.currentTimeMillis()) + "';document.head?.appendChild(script);}";
    }
}
