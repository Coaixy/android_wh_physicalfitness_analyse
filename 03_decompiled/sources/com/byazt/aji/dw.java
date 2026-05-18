package com.byazt.aji;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.byazt.hv.mp;
import com.byazt.hv.z;
import com.byazt.iv.j;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.iv.yq;
import com.byazt.kg.dm;
import com.byazt.qc.SSWebView;
import com.byazt.sr.ThemeStatusBroadcastReceiver;
import com.byazt.tmb.a;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.openalliance.ad.constant.ba;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, 25})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class dw extends com.byazt.qz.st implements ax, ek {
    public int ax;
    public String dm;
    public com.byazt.kg.dm e;
    public com.byazt.iv.st ek;
    public com.byazt.ty.lg f;
    public long g;
    public mi iy;
    public zw lg;
    public com.byazt.mh.st m;
    public Context mi;
    public e q;
    public final Map<String, com.byazt.sv.l> re;
    public com.byazt.zc.re sl;
    public mp t;
    public String v;

    public dw(Context context, com.byazt.ty.t tVar, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, com.byazt.mh.st stVar, zw zwVar, com.byazt.ty.lg lgVar, e eVar) {
        super(context, tVar, themeStatusBroadcastReceiver);
        this.re = Collections.synchronizedMap(new HashMap());
        this.ax = 8;
        this.g = -1L;
        this.mi = context;
        this.dm = tVar.re();
        this.lg = zwVar;
        this.m = stVar;
        this.st = tVar.eb();
        String st = st(zwVar);
        this.v = st;
        this.f = lgVar;
        this.q = eVar;
        st(yq.ix(st));
        themeStatusBroadcastReceiver.st(this);
        sl();
        t();
        ax();
    }

    private boolean e() {
        return !TextUtils.isEmpty(this.dm) && this.dm.equals("splash_ad");
    }

    private void iy() {
        if (this.t == null || ((ViewGroup) this.l.getParent()) == null) {
            return;
        }
        mp mpVar = this.t;
        mpVar.st(new gi(this.l, mpVar, this.lg));
    }

    @Override // com.byazt.aji.ek
    public mp D_() {
        return this.t;
    }

    public void ax() {
        if (this.l == null || this.e != null) {
            return;
        }
        com.byazt.sp.l lVar = new com.byazt.sp.l();
        com.byazt.sp.k kVar = new com.byazt.sp.k();
        com.byazt.sp.eb ebVar = new com.byazt.sp.eb(this.t);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ba.D, this.lg.yj());
            jSONObject.put("log_extra", this.lg.oe());
        } catch (Throwable unused) {
        }
        HashSet hashSet = new HashSet();
        hashSet.add("subscribe_app_ad");
        hashSet.add("adInfo");
        hashSet.add("webview_time_track");
        hashSet.add("download_app_ad");
        hashSet.add("sendReward");
        this.e = lVar.st(com.byazt.hv.jf.getContext(), this.l, ebVar, kVar, hashSet, "embeded_ad".equals(this.dm) ? dm.st.FEED : dm.st.OTHER).eb(this.v).k(com.byazt.pv.st.dm()).st(com.byazt.pv.st.st()).eb(jSONObject).st("sdkEdition", com.byazt.pv.st.l()).ix(com.byazt.pv.st.re()).l(com.byazt.pv.st.eb()).l(false);
        mi miVar = new mi(this.mi, this.t, this.lg, this.sl, e(), this.e, v());
        this.iy = miVar;
        this.l.setWebViewClient(miVar);
        com.byazt.ty.lg lgVar = this.f;
        if (lgVar instanceof m) {
            ((m) lgVar).st(this.e);
        }
        Set<String> m = this.e.m();
        if (this.t == null || m == null || m.size() <= 0) {
            return;
        }
        final WeakReference weakReference = new WeakReference(this.e);
        Iterator<String> it = m.iterator();
        while (it.hasNext()) {
            this.t.re().st(it.next(), (com.byazt.se.eb<?, ?>) new com.byazt.se.eb<JSONObject, JSONObject>() { // from class: com.byazt.aji.dw.2
                @Override // com.byazt.se.eb
                public JSONObject st(JSONObject jSONObject2, com.byazt.se.re reVar) throws Exception {
                    try {
                        com.byazt.kg.dm dmVar = (com.byazt.kg.dm) weakReference.get();
                        if (dmVar == null) {
                            return null;
                        }
                        return dmVar.k(st(), jSONObject2);
                    } catch (Throwable unused2) {
                        return null;
                    }
                }
            });
        }
    }

    @Override // com.byazt.sr.st
    public void b_(int i) {
        if (this.t == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", i);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        this.t.ix("themeChange", jSONObject);
    }

    @Override // com.byazt.qz.st, com.byazt.aji.ax
    public void dm() {
        super.dm();
        if (this.t == null) {
            return;
        }
        iy();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("expressShow", true);
            this.t.ix("expressShow", jSONObject);
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
    }

    public mi ek() {
        return this.iy;
    }

    @Override // com.byazt.qz.st
    public void lg() {
        com.byazt.iv.st k = com.byazt.hv.dm.iy().k();
        this.ek = k;
        k.st(this);
    }

    @Override // com.byazt.qz.st
    public void m() {
        super.m();
        com.byazt.iv.st stVar = this.ek;
        if (stVar != null) {
            stVar.ix(this);
        }
    }

    @Override // com.byazt.qz.st
    public void re() {
        mp mpVar = this.t;
        if (mpVar == null) {
            return;
        }
        mpVar.ix("expressWebviewRecycle", (JSONObject) null);
    }

    public void sl() {
        if (this.l == null) {
            return;
        }
        mp mpVar = new mp(this.mi);
        this.t = mpVar;
        mpVar.ix(this.l).st(this.lg).ix(this.lg.yj()).k(this.lg.oe()).st(this.dm).l(uh.l(this.dm)).eb(uh.q(this.lg)).st(this).k(this.st).st(this.q).st(this.l).st(this.m);
    }

    public void t() {
        SSWebView sSWebView = this.l;
        if (sSWebView == null) {
            return;
        }
        sSWebView.setMaterialMeta(j.st(this.lg));
        try {
            this.l.setBackgroundColor(0);
            this.l.setBackgroundResource(R.color.transparent);
        } catch (Exception unused) {
        }
        st(this.l);
        if (st() != null) {
            this.sl = new com.byazt.zc.re(this.lg, st()).ix(false);
        }
        this.sl.st(this.m);
        this.l.setWebChromeClient(new com.byazt.uq.l(this.t, this.sl));
        this.l.setDownloadListener(new DownloadListener() { // from class: com.byazt.aji.dw.1
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                if (!dw.this.re.containsKey(str)) {
                    com.byazt.sv.l st = com.byazt.ln.dm.st(dw.this.mi, str, dw.this.lg, dw.this.dm);
                    dw.this.re.put(str, st);
                    st.st(uh.i(dw.this.lg), false);
                } else {
                    com.byazt.sv.l lVar = (com.byazt.sv.l) dw.this.re.get(str);
                    if (lVar != null) {
                        lVar.st(uh.i(dw.this.lg), false);
                    }
                }
            }
        });
        if ("rewarded_video".equals(this.dm) || "fullscreen_interstitial_ad".equals(this.dm)) {
            tp.st((com.byazt.pn.l) this.l);
        }
        com.byazt.qz.eb.st().st(this.l, this.t);
    }

    @Override // com.byazt.qz.st
    public void eb() {
        if (st() == null) {
            return;
        }
        try {
            st().resumeTimers();
        } catch (Exception unused) {
        }
    }

    @Override // com.byazt.qz.st
    public void k() {
        if (this.eb.get()) {
            return;
        }
        com.byazt.zc.re reVar = this.sl;
        if (reVar != null) {
            reVar.re();
        }
        SSWebView sSWebView = this.l;
        if (sSWebView != null) {
            sSWebView.I_();
            this.l.setOnShakeListener(null);
        }
        mp mpVar = this.t;
        if (mpVar != null) {
            mpVar.eb();
        }
        super.k();
        this.re.clear();
        this.t = null;
        com.byazt.kg.dm dmVar = this.e;
        if (dmVar == null) {
            return;
        }
        dmVar.y();
    }

    @Override // com.byazt.qz.st, com.byazt.aji.ax
    public void ix(final int i) {
        com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.aji.dw.3
            @Override // java.lang.Runnable
            public void run() {
                dw.this.l(i);
                dw.this.k(i);
                if (i == dw.this.ax) {
                    return;
                }
                dw.this.ax = i;
                dw.this.ix(i == 0);
            }
        });
    }

    @Override // com.byazt.qz.st, com.byazt.ty.k
    public int l() {
        return a.ix(this.lg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(boolean z) {
        if (this.t == null || this.l == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("adVisible", z);
            this.t.ix("expressAdShow", jSONObject);
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(int i) {
        com.byazt.kg.dm dmVar = this.e;
        if (dmVar == null) {
            return;
        }
        if (i == 0) {
            dmVar.ix(true);
            this.e.st(false);
        } else {
            dmVar.ix(false);
            this.e.st(true);
        }
    }

    public static String st(zw zwVar) {
        return com.byazt.to.ix.ix(a.dm(zwVar) ? "v3" : null);
    }

    public static void st(Map<String, Object> map, zw zwVar, NativeExpressView nativeExpressView) {
        try {
            map.put("dynamic_show_type", Integer.valueOf(nativeExpressView.getDynamicShowType()));
            byte showDLFactorsEventParams = nativeExpressView.getShowDLFactorsEventParams();
            if (showDLFactorsEventParams != -1) {
                map.put("biz_type", Byte.valueOf(showDLFactorsEventParams));
            }
            int renderEngineCacheType = nativeExpressView.getRenderEngineCacheType();
            if (a.re(zwVar) != null && !TextUtils.isEmpty(a.re(zwVar).v())) {
                map.put("engine_version", a.re(zwVar).v());
            }
            map.put("engine_type", Integer.valueOf(renderEngineCacheType));
        } catch (Exception e) {
            e.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(int i) {
        try {
            if (z.st() && i == 0) {
                long xb = com.byazt.hv.jf.ix().xb();
                if (this.g != -1 && System.currentTimeMillis() - this.g > xb) {
                    SSWebView st = st();
                    WebView webView = st.getWebView();
                    st.removeView(webView);
                    st.addView(webView);
                }
                this.g = -1L;
                return;
            }
            this.g = System.currentTimeMillis();
        } catch (Exception unused) {
        }
    }

    private void st(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        try {
            com.byazt.uq.ix.st(this.mi).st(false).st(sSWebView);
            sSWebView.setVerticalScrollBarEnabled(false);
            sSWebView.setHorizontalScrollBarEnabled(false);
            sSWebView.clearCache(true);
            sSWebView.clearHistory();
            com.byazt.iv.p.st(sSWebView, z.k, zw.k(this.lg));
            sSWebView.setMixedContentMode(0);
            sSWebView.setJavaScriptEnabled(true);
            sSWebView.setJavaScriptCanOpenWindowsAutomatically(true);
            sSWebView.setDomStorageEnabled(true);
            sSWebView.setDatabaseEnabled(true);
            sSWebView.setAppCacheEnabled(true);
            sSWebView.setAllowFileAccess(false);
            sSWebView.setSupportZoom(true);
            sSWebView.setBuiltInZoomControls(true);
            sSWebView.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
            sSWebView.setUseWideViewPort(true);
        } catch (Exception e) {
            com.byazt.hd.ax.k("WebViewRender", e.toString());
        }
    }

    @Override // com.byazt.qz.st
    public SSWebView st() {
        return this.l;
    }

    @Override // com.byazt.qz.st
    public void st(boolean z, int i) {
        super.st(z, i);
        com.byazt.mh.st stVar = this.m;
        if (stVar != null) {
            stVar.st(z, i);
            this.m.ix(false);
        }
    }

    @Override // com.byazt.qz.st
    public void st(float f, float f2) {
        float f3 = this.mi.getResources().getDisplayMetrics().density;
        float f4 = Resources.getSystem().getDisplayMetrics().density;
        super.st(tp.ix(f3, tp.st(f4, f)), tp.ix(f3, tp.st(f4, f2)));
    }
}
