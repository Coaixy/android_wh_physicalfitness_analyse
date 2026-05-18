package com.byazt.wmb;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.byazt.ar.BaseLandingPageActivity;
import com.byazt.hb.ix;
import com.byazt.hd.ab;
import com.byazt.hd.ax;
import com.byazt.hd.lg;
import com.byazt.hv.jf;
import com.byazt.hv.mp;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.iv.x;
import com.byazt.kg.dm;
import com.byazt.kg.mi;
import com.byazt.qc.SSWebView;
import com.byazt.rj.RewardLpBottomView;
import com.byazt.tmb.q;
import com.byazt.tmb.s;
import com.byazt.tmb.zw;
import com.byazt.ww.eb;
import com.byazt.yt.PlayableEndcardFrameLayout;
import com.byazt.zc.m;
import com.byazt.zc.re;
import com.byazt.zv.AbstractEndCardFrameLayout;
import com.huawei.openalliance.ad.constant.ba;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 695, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends com.byazt.wmb.st implements ab.st, re.ix {
    public static final mi.st rt = new mi.st() { // from class: com.byazt.wmb.l.2
        @Override // com.byazt.kg.mi.st
        public void st(String str, String str2, Throwable th) {
            ax.l(str, str2, th);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public DownloadListener f3815a;
    public final AtomicBoolean ab;
    public String an;
    public final com.byazt.ww.l b;
    public ix.InterfaceC0170ix by;
    public final AtomicBoolean c;
    public final AtomicBoolean dw;
    public final AtomicBoolean gi;
    public ix.st gu;
    public PlayableEndcardFrameLayout j;
    public com.byazt.rv.ix ja;
    public final com.byazt.ww.ix jz;
    public com.byazt.xh.l mp;
    public final eb oj;
    public final ab qj;
    public com.byazt.wy.st tp;
    public final com.byazt.xj.st uh;
    public boolean ut;
    public dm vr;
    public FrameLayout wy;
    public com.byazt.zc.mi y;
    public RewardLpBottomView yq;
    public long z;
    public final st zw;

    public interface st {
        void st(WebView webView, String str);

        void st(WebView webView, String str, Bitmap bitmap);
    }

    public l(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar, String str, int i, int i2, boolean z, AbstractEndCardFrameLayout abstractEndCardFrameLayout) {
        super(tTBaseVideoActivity, zwVar, str, i, i2, z);
        this.c = new AtomicBoolean(false);
        this.dw = new AtomicBoolean(false);
        this.gi = new AtomicBoolean(false);
        this.ab = new AtomicBoolean(false);
        this.qj = new ab(Looper.getMainLooper(), this);
        this.z = 0L;
        this.zw = new st() { // from class: com.byazt.wmb.l.1
            @Override // com.byazt.wmb.l.st
            public void st(WebView webView, String str2) {
                if (l.this.st.an() instanceof com.byazt.zrg.dm) {
                    return;
                }
                l.this.qj.removeMessages(101);
                if (l.this.c.getAndSet(true)) {
                    return;
                }
                if (x.l(l.this.ix) || l.this.ut) {
                    if (l.this.i()) {
                        l.this.st(0);
                    } else if (l.this.gu != null) {
                        l.this.gu.st();
                    }
                }
            }

            @Override // com.byazt.wmb.l.st
            public void st(WebView webView, String str2, Bitmap bitmap) {
                if (x.l(l.this.ix)) {
                    if (l.this.ix.lu() == 1 || q.t(l.this.ix)) {
                        l.this.l(1);
                        l.this.qj.sendEmptyMessageDelayed(101, 10000L);
                    }
                    if (l.this.dw.getAndSet(true)) {
                        return;
                    }
                    l.this.z = System.currentTimeMillis();
                    l.this.by.st();
                }
            }
        };
        this.oj = new eb() { // from class: com.byazt.wmb.l.3
            @Override // com.byazt.ww.eb
            public void ix() {
                if (!q.st(l.this.ix) || q.t(l.this.ix)) {
                    return;
                }
                l.this.st.st(1);
            }

            @Override // com.byazt.ww.eb
            public void st(int i3) {
                l.this.dm.lg(true);
                if (q.t(l.this.ix)) {
                    l.this.by.ix();
                }
                l.this.st.l(i3);
            }

            @Override // com.byazt.ww.eb
            public void st() {
                if (s.v(l.this.ix)) {
                    l.this.st.k(3);
                }
            }
        };
        this.jz = new com.byazt.ww.ix() { // from class: com.byazt.wmb.l.4
            @Override // com.byazt.ww.ix
            public void st(boolean z2, int i3, String str2) {
                if (z2) {
                    l.this.e = true;
                }
            }
        };
        this.b = new com.byazt.ww.l() { // from class: com.byazt.wmb.l.5
            @Override // com.byazt.ww.l
            public void st() {
                l.this.qj.removeMessages(101);
            }
        };
        this.mi = abstractEndCardFrameLayout.getPlayableWebView();
        this.wy = (FrameLayout) this.st.findViewById(2114387919);
        this.j = (PlayableEndcardFrameLayout) this.st.findViewById(2114387675);
        this.yq = (RewardLpBottomView) this.st.findViewById(2114387824);
        this.uh = new com.byazt.xj.st(this.l, tTBaseVideoActivity, zwVar, x.l(this.ix) ? 2 : 1, tTBaseVideoActivity.an().vr(), abstractEndCardFrameLayout.getVideoArea());
        st();
    }

    private void by() {
        this.m = x.st(this.ix);
        float po = this.ix.po();
        if (TextUtils.isEmpty(this.m)) {
            return;
        }
        String trim = this.m.trim();
        this.m = trim;
        if (this.q == 1) {
            if (trim.contains("?")) {
                this.m += "&orientation=portrait";
            } else {
                this.m += "?orientation=portrait";
            }
        }
        if (this.m.contains("?")) {
            this.m += "&height=" + this.jf + "&width=" + this.g + "&aspect_ratio=" + po;
            return;
        }
        this.m += "?height=" + this.jf + "&width=" + this.g + "&aspect_ratio=" + po;
    }

    private void j() {
        ix.st stVar = this.gu;
        if (stVar != null) {
            stVar.st();
            l(2);
        }
    }

    private void uh() {
        if (this.st.a() == null) {
            return;
        }
        long e = !this.st.a().st() ? this.st.a().e() : 0L;
        boolean t = this.st.a().t();
        if (!(this.st.an() instanceof com.byazt.zrg.dm)) {
            dm dmVar = this.vr;
            t = dmVar != null && dmVar.mi();
        }
        this.uh.st(e, t);
    }

    private void ut() {
        RewardLpBottomView rewardLpBottomView;
        if (!x.mi(this.ix)) {
            this.yq = null;
            return;
        }
        if (q.k(this.ix)) {
            this.yq = null;
            return;
        }
        if (!q.mi(this.ix)) {
            this.yq = null;
        } else {
            if (this.j == null || (rewardLpBottomView = this.yq) == null) {
                return;
            }
            rewardLpBottomView.st(this.ix, this.l);
            this.j.st(new PlayableEndcardFrameLayout.st() { // from class: com.byazt.wmb.l.7
                @Override // com.byazt.yt.PlayableEndcardFrameLayout.st
                public void st() {
                    if (l.this.yq != null) {
                        l.this.yq.ix();
                    }
                    TTBaseVideoActivity tTBaseVideoActivity = l.this.st;
                    if (tTBaseVideoActivity != null) {
                        tTBaseVideoActivity.m(1);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vr() {
        this.e = true;
        this.gi.set(true);
        this.qj.sendMessage(ix(4));
        TTBaseVideoActivity tTBaseVideoActivity = this.st;
        if (tTBaseVideoActivity != null) {
            tTBaseVideoActivity.t(8);
        }
        ix.InterfaceC0170ix interfaceC0170ix = this.by;
        if (interfaceC0170ix != null) {
            interfaceC0170ix.st();
        }
    }

    private void yq() {
        this.qj.sendMessage(ix(3));
        j();
        this.st.l(0);
    }

    public boolean ab() {
        mp mpVar = this.dm;
        if (mpVar != null) {
            return mpVar.v();
        }
        return true;
    }

    @Override // com.byazt.wmb.st
    public void ax() {
        super.ax();
        com.byazt.zc.mi miVar = this.y;
        if (miVar != null) {
            miVar.st(0);
        }
    }

    @Override // com.byazt.wmb.st
    public void c() {
        super.c();
        this.uh.l();
        com.byazt.xh.l lVar = this.mp;
        if (lVar != null) {
            lVar.l();
        }
    }

    @Override // com.byazt.wmb.st
    public void ek() {
        super.ek();
        dm dmVar = this.vr;
        if (dmVar != null) {
            dmVar.y();
        }
        re reVar = this.sl;
        if (reVar != null) {
            reVar.st((re.ix) null);
        }
        this.uh.k();
        com.byazt.xh.l lVar = this.mp;
        if (lVar != null) {
            lVar.k();
        }
        com.byazt.zc.mi miVar = this.y;
        if (miVar != null) {
            miVar.k();
        }
        this.f3815a = null;
    }

    public void gi() {
        SSWebView sSWebView;
        if (this.ek || (sSWebView = this.mi) == null || sSWebView.getWebView() == null) {
            return;
        }
        this.mi.loadUrl(this.m);
        this.ek = true;
        dm dmVar = this.vr;
        if (dmVar != null) {
            dmVar.re(this.m);
        }
    }

    public boolean mp() {
        return !this.gi.get();
    }

    public void qj() {
        st(true);
        dm dmVar = this.vr;
        if (dmVar != null) {
            dmVar.ix(true);
        }
        l(true);
        st(false, true);
        com.byazt.uq.k kVar = this.v;
        if (kVar != null) {
            kVar.ix(false);
        }
    }

    @Override // com.byazt.wmb.st
    public void sl() {
        super.sl();
        if (this.vr != null && tp.k(this.mi)) {
            this.vr.ix(true);
        }
        com.byazt.xh.l lVar = this.mp;
        if (lVar != null) {
            lVar.l();
        }
        com.byazt.zc.mi miVar = this.y;
        if (miVar != null) {
            miVar.l();
        }
    }

    @Override // com.byazt.wmb.st
    public void t() {
        super.t();
        dm dmVar = this.vr;
        if (dmVar != null) {
            dmVar.ix(false);
        }
        com.byazt.xh.l lVar = this.mp;
        if (lVar != null) {
            lVar.ix();
        }
    }

    public mp wy() {
        return this.dm;
    }

    @Override // com.byazt.wmb.st
    public String x() {
        return "playable";
    }

    public void y() {
        if (this.mi == null || this.vr != null) {
            return;
        }
        if (com.byazt.hv.dm.iy().rt()) {
            mi.st(rt);
        }
        com.byazt.sp.l lVar = new com.byazt.sp.l();
        k kVar = new k(this.oj);
        com.byazt.sp.eb ebVar = new com.byazt.sp.eb(this.dm);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ba.D, this.ix.yj());
            jSONObject.put("log_extra", this.ix.oe());
        } catch (Throwable unused) {
        }
        HashSet hashSet = new HashSet();
        hashSet.add("subscribe_app_ad");
        hashSet.add("adInfo");
        hashSet.add("webview_time_track");
        hashSet.add("download_app_ad");
        dm st2 = lVar.st(jf.getContext(), this.mi, ebVar, kVar, hashSet, dm.st.LAND_PAGE).eb(this.m).k(com.byazt.pv.st.dm()).st(com.byazt.pv.st.st()).eb(jSONObject).st("sdkEdition", com.byazt.pv.st.l()).ix(com.byazt.pv.st.re()).l(com.byazt.pv.st.eb()).st(10L).ix(10L).l(false).st(false);
        this.vr = st2;
        Set<String> m = st2.m();
        if (this.dm == null || m == null || m.size() <= 0) {
            return;
        }
        final WeakReference weakReference = new WeakReference(this.vr);
        Iterator<String> it = m.iterator();
        while (it.hasNext()) {
            this.dm.re().st(it.next(), (com.byazt.se.eb<?, ?>) new com.byazt.se.eb<JSONObject, JSONObject>() { // from class: com.byazt.wmb.l.9
                @Override // com.byazt.se.eb
                public JSONObject st(JSONObject jSONObject2, com.byazt.se.re reVar) throws Exception {
                    try {
                        dm dmVar = (dm) weakReference.get();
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

    public long z() {
        return System.currentTimeMillis() - this.z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(boolean z, Map<String, Object> map, View view) {
        SSWebView sSWebView = this.mi;
        if (sSWebView == null) {
            return;
        }
        re ix = new re(this.ix, sSWebView).ix(true);
        this.sl = ix;
        ix.st(this);
        this.sl.st(true);
        this.sl.st(z ? "reward_endcard" : "fullscreen_endcard");
        mp mpVar = new mp(this.st);
        this.dm = mpVar;
        mpVar.ix(this.mi).st(this.ix).ix(this.ix.yj()).k(this.ix.oe()).l(z ? 7 : 5).st(this.p).eb(uh.q(this.ix)).st(this.mi).ix(com.byazt.pq.dm.st(this.ix)).st(this.l).st(map).st(this.x).st(view).l(this.st.st()).st(this.oj);
        if (!x.l(this.ix)) {
            this.dm.dm(true);
        }
        this.dm.st(this.jz);
        this.dm.st(this.b);
        ut();
        by();
        y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", i);
        } catch (Exception unused) {
        }
        com.byazt.vl.ax.st().l(jSONObject);
    }

    public void eb(boolean z) {
        if (this.dm == null || this.st.isFinishing()) {
            return;
        }
        try {
            this.dm.mi(z);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isReward", z);
            this.dm.ix("isVerifyReward", jSONObject);
        } catch (Exception e) {
            ax.st(e);
        }
    }

    @Override // com.byazt.wmb.st
    public void k(boolean z) {
        super.k(z);
        if (!z) {
            this.uh.ix();
        }
        com.byazt.xh.l lVar = this.mp;
        if (lVar != null) {
            lVar.ix();
        }
    }

    @Override // com.byazt.wmb.st
    public void re() {
        SSWebView sSWebView = this.mi;
        if (sSWebView != null && sSWebView.getVisibility() == 0) {
            this.by.l().st(true);
        }
        super.re();
        this.uh.st();
        dm dmVar = this.vr;
        if (dmVar != null) {
            dmVar.ix(false);
        }
        st(true, false);
    }

    public void st(com.byazt.wy.st stVar) {
        this.tp = stVar;
    }

    @Override // com.byazt.wmb.st
    public void st(boolean z, Map<String, Object> map, View view) {
        if (uh.p(this.ix) && this.wy != null) {
            st(map, view);
        } else {
            ix(z, map, view);
        }
    }

    public void re(boolean z) {
        if (this.dm == null || this.st.isFinishing()) {
            return;
        }
        this.ut = z;
    }

    private void st(final Map<String, Object> map, final View view) {
        com.byazt.zc.mi miVar = new com.byazt.zc.mi(this.ix);
        this.y = miVar;
        miVar.st(true);
        this.y.st();
        this.wy.setVisibility(0);
        TTBaseVideoActivity tTBaseVideoActivity = this.st;
        FrameLayout frameLayout = this.wy;
        com.byazt.zc.mi miVar2 = this.y;
        zw zwVar = this.ix;
        String str = this.l;
        com.byazt.xh.l lVar = new com.byazt.xh.l(tTBaseVideoActivity, frameLayout, miVar2, zwVar, str, uh.l(str), this.tp);
        this.mp = lVar;
        lVar.st();
        this.mp.st(new com.byazt.emq.st() { // from class: com.byazt.wmb.l.6
            @Override // com.byazt.emq.st
            public void st(View view2) {
                l.this.vr();
            }

            @Override // com.byazt.emq.st
            public void st(int i) {
                l.this.mp = null;
                lg.ix().post(new Runnable() { // from class: com.byazt.wmb.l.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (l.this.wy != null) {
                            l.this.wy.setVisibility(8);
                        }
                        AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                        l lVar2 = l.this;
                        lVar2.ek = false;
                        lVar2.ix(lVar2.k, map, view);
                        l lVar3 = l.this;
                        lVar3.ix(lVar3.f3815a, l.this.ja);
                        l.this.f3815a = null;
                        l.this.gi();
                    }
                });
            }
        });
    }

    @Override // com.byazt.wmb.st
    public void st(DownloadListener downloadListener, com.byazt.rv.ix ixVar) {
        this.f3815a = downloadListener;
        this.ja = ixVar;
        ix(downloadListener, ixVar);
    }

    private void st(com.byazt.rv.ix ixVar) {
        RewardLpBottomView rewardLpBottomView;
        if (!x.mi(this.ix) || (rewardLpBottomView = this.yq) == null) {
            return;
        }
        rewardLpBottomView.setDownLoadClickListener(ixVar);
    }

    @Override // com.byazt.wmb.st
    public void st(int i) {
        super.st(i);
        uh();
    }

    public void st(ix.InterfaceC0170ix interfaceC0170ix) {
        this.by = interfaceC0170ix;
    }

    @Override // com.byazt.hd.ab.st
    public void st(Message message) {
        int i = message.what;
        if (i == 101) {
            yq();
            return;
        }
        if (i != 102) {
            return;
        }
        this.qj.removeMessages(102);
        this.by.l().st(true);
        this.st.sp();
        int i2 = message.arg1;
        if (i2 == 2) {
            j();
        } else if (i2 == 0 || i2 == 1) {
            qj();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(DownloadListener downloadListener, com.byazt.rv.ix ixVar) {
        if (this.mi == null) {
            return;
        }
        this.ja = null;
        com.byazt.uq.k kVar = new com.byazt.uq.k(this.st, this.dm, this.ix.yj(), this.sl) { // from class: com.byazt.wmb.l.8
            public final long lg = System.currentTimeMillis();

            @Override // com.byazt.uq.k, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                if (l.this.vr != null && str != null && !str.contains("about:blank")) {
                    l.this.vr.mi(str);
                }
                super.onPageFinished(webView, str);
                l.this.zw.st(webView, str);
                if (l.this.yq != null) {
                    l.this.yq.st();
                }
                if (webView == null || !q.st(l.this.ix)) {
                    return;
                }
                webView.evaluateJavascript(BaseLandingPageActivity.st(this.lg), null);
            }

            @Override // com.byazt.uq.k, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                l.this.gi.set(true);
                l.this.zw.st(webView, str, bitmap);
            }

            @Override // com.byazt.uq.k, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                l.this.iy.set(false);
                l.this.f = this.dm;
                l lVar = l.this;
                lVar.t = i;
                lVar.ax = str;
                if (lVar.vr != null) {
                    l.this.vr.st(i, str, str2);
                }
                super.onReceivedError(webView, i, str, str2);
            }

            @Override // com.byazt.uq.k, android.webkit.WebViewClient
            @TargetApi(21)
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                if (l.this.vr != null) {
                    try {
                        l.this.vr.st(webResourceRequest.isForMainFrame(), webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode());
                    } catch (Throwable unused) {
                    }
                }
                if (l.this.m.equals(String.valueOf(webResourceRequest.getUrl()))) {
                    if (webResourceRequest.isForMainFrame()) {
                        l.this.iy.set(false);
                        l.this.f = this.dm;
                    }
                    if (webResourceResponse != null) {
                        l.this.t = webResourceResponse.getStatusCode();
                        l.this.ax = "onReceivedHttpError";
                    }
                }
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            }

            @Override // com.byazt.uq.k, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                return super.shouldInterceptRequest(webView, str);
            }

            @Override // com.byazt.uq.k, android.webkit.WebViewClient
            @TargetApi(21)
            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                try {
                    String uri = webResourceRequest.getUrl().toString();
                    zw zwVar = l.this.ix;
                    if (zwVar == null) {
                        return super.shouldInterceptRequest(webView, uri);
                    }
                    if (TextUtils.isEmpty(zwVar.jr())) {
                        return super.shouldInterceptRequest(webView, uri);
                    }
                    l.this.eb++;
                    return super.shouldInterceptRequest(webView, uri);
                } catch (Throwable th) {
                    ax.l("PlayableEndCard", "shouldInterceptRequest error1", th);
                    return super.shouldInterceptRequest(webView, webResourceRequest);
                }
            }

            @Override // com.byazt.uq.k, android.webkit.WebViewClient
            @TargetApi(23)
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                if (webResourceRequest.isForMainFrame()) {
                    l.this.iy.set(false);
                    l.this.f = this.dm;
                }
                l.this.t = webResourceError.getErrorCode();
                l.this.ax = String.valueOf(webResourceError.getDescription());
                super.onReceivedError(webView, webResourceRequest, webResourceError);
            }
        };
        this.v = kVar;
        this.mi.setWebViewClient(kVar);
        this.mi.setWebChromeClient(new com.byazt.uq.l(this.dm, this.sl));
        st(this.mi);
        this.mi.setBackgroundColor(-16777216);
        this.mi.setDisplayZoomControls(false);
        this.mi.setDownloadListener(downloadListener);
        st(ixVar);
    }

    @Override // com.byazt.zc.re.ix
    public void st(String str) {
        if (TextUtils.isEmpty(this.an)) {
            this.an = str;
        }
        if (TextUtils.equals(this.an, str)) {
            return;
        }
        this.an = str;
        this.st.m(1);
    }

    public void ix(int i, int i2) {
        if (this.dm == null || this.st.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("skip_remain_time", i);
            if (this.k) {
                jSONObject.put("reward_remain_time", i2);
            }
            this.dm.ix("reward_button_status", jSONObject);
        } catch (Exception e) {
            ax.st(e);
        }
    }

    public void st(ix.st stVar) {
        this.gu = stVar;
    }

    @Override // com.byazt.wmb.st
    public void st(Map<String, Object> map) {
        m mVar = this.lg;
        if (mVar != null) {
            mVar.m();
        }
        if (map == null || !x.l(this.ix)) {
            return;
        }
        map.put("duration", Long.valueOf(z()));
    }

    @Override // com.byazt.wmb.st
    public void ix(boolean z) {
        dm dmVar = this.vr;
        if (dmVar != null) {
            dmVar.st(z);
        }
        this.uh.st(z);
    }

    private Message ix(int i) {
        Message obtain = Message.obtain();
        obtain.what = 102;
        obtain.arg1 = i;
        return obtain;
    }
}
