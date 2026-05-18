package com.byazt.qe;

import android.R;
import android.content.Context;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.RequiresApi;
import com.byazt.hv.jf;
import com.byazt.hv.mp;
import com.byazt.hv.z;
import com.byazt.iv.p;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.kg.dm;
import com.byazt.pn.ix;
import com.byazt.qc.SSWebView;
import com.byazt.qh.m;
import com.byazt.tmb.e;
import com.byazt.tmb.gi;
import com.byazt.tmb.zw;
import com.byazt.yj.st;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.cdo.oaps.ad.OapsKey;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_AUDIO_PTS, MediaPlayer.MEDIA_PLAYER_OPTION_CODEC_STOP_TIMEOUT})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class PlayableFeedWebView extends SSWebView implements ix.st, com.byazt.pnh.ix, m {
    public int ax;
    public com.byazt.pnh.st dm;
    public final Runnable e;
    public final Context eb;
    public final Runnable ek;
    public com.byazt.ty.v f;
    public e g;
    public com.byazt.kg.dm iy;
    public double jf;
    public e lg;
    public final ViewGroup m;
    public final zw mi;
    public e q;
    public mp re;
    public com.byazt.qe.st sl;
    public boolean t;
    public boolean v;

    public PlayableFeedWebView(com.byazt.pnh.st stVar, ViewGroup viewGroup) {
        super(stVar.getContext());
        this.v = false;
        this.t = false;
        this.ax = 8;
        this.ek = new Runnable() { // from class: com.byazt.qe.PlayableFeedWebView.1
            @Override // java.lang.Runnable
            public void run() {
                PlayableFeedWebView.this.ix(0);
            }
        };
        this.e = new Runnable() { // from class: com.byazt.qe.PlayableFeedWebView.2
            @Override // java.lang.Runnable
            public void run() {
                PlayableFeedWebView.this.ix(8);
            }
        };
        this.f = new com.byazt.ty.v() { // from class: com.byazt.qe.PlayableFeedWebView.3
            @Override // com.byazt.ty.v
            public void ix(View view, int i, com.byazt.xf.l lVar, int i2) {
            }

            @Override // com.byazt.ty.v
            public void st(com.byazt.ty.ax axVar) {
            }

            @Override // com.byazt.ty.v
            public void st(View view, int i, com.byazt.xf.l lVar, int i2) {
                PlayableFeedWebView.this.sl.st(view, i, lVar, i2);
            }
        };
        this.dm = stVar;
        this.eb = stVar.getContext();
        this.mi = stVar.st();
        this.m = viewGroup;
        setVisibility(4);
        setTag("easy_pfwv");
        setTouchEventListener(this);
    }

    private void lg() {
        com.byazt.sp.l lVar = new com.byazt.sp.l();
        com.byazt.sp.eb ebVar = new com.byazt.sp.eb(this.re);
        com.byazt.sp.k kVar = new com.byazt.sp.k();
        HashSet hashSet = new HashSet();
        hashSet.add("subscribe_app_ad");
        hashSet.add("adInfo");
        hashSet.add("webview_time_track");
        hashSet.add("download_app_ad");
        com.byazt.kg.dm l = lVar.st(jf.getContext(), this, ebVar, kVar, hashSet, dm.st.OTHER).eb(getUrl()).k(com.byazt.pv.st.dm()).st(com.byazt.pv.st.st()).st("sdkEdition", com.byazt.pv.st.l()).ix(com.byazt.pv.st.re()).l(com.byazt.pv.st.eb()).l(false);
        this.iy = l;
        Set<String> m = l.m();
        if (this.re == null || m == null || m.size() <= 0) {
            return;
        }
        final WeakReference weakReference = new WeakReference(this.iy);
        Iterator<String> it = m.iterator();
        while (it.hasNext()) {
            this.re.re().st(it.next(), (com.byazt.se.eb<?, ?>) new com.byazt.se.eb<JSONObject, JSONObject>() { // from class: com.byazt.qe.PlayableFeedWebView.4
                @Override // com.byazt.se.eb
                public JSONObject st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
                    try {
                        com.byazt.kg.dm dmVar = (com.byazt.kg.dm) weakReference.get();
                        if (dmVar == null) {
                            return null;
                        }
                        return dmVar.k(st(), jSONObject);
                    } catch (Throwable unused) {
                        return null;
                    }
                }
            });
        }
    }

    private void m() {
        mp mpVar = new mp(this.eb);
        this.re = mpVar;
        mpVar.ix(this).st(this.mi).ix(this.mi.yj()).k(this.mi.oe()).st(uh.ix(this.mi)).eb(uh.q(this.mi)).st((m) this).k(com.byazt.yj.ix.st(0.0f, 0.0f, false, this.mi, true)).st(this.f).st((SSWebView) this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void update() {
        st(Integer.MIN_VALUE, Integer.MIN_VALUE, this.m.getWidth(), this.m.getHeight());
        m();
        lg();
        v();
        loadUrl(gi.mi(this.mi).st(this.m.getWidth() <= this.m.getHeight()));
        setExpressVideoListener(this.sl);
    }

    private void v() {
        setBackgroundColor(0);
        setBackgroundResource(R.color.transparent);
        st((SSWebView) this);
        if (this.mi != null) {
            Context context = this.eb;
            mp mpVar = this.re;
            zw zwVar = this.mi;
            setWebViewClient(new st(context, mpVar, zwVar, zwVar.yj()));
        }
        com.byazt.qz.eb.st().st(this, this.re);
        setWebChromeClient(new com.byazt.uq.l(this.re));
    }

    @Override // com.byazt.qe.m
    public boolean E_() {
        return this.t;
    }

    @Override // com.byazt.qe.m
    public void F_() {
        if (this.re == null || ((ViewGroup) getParent()) == null) {
            return;
        }
        setOnShakeListener(new com.byazt.aji.gi(this, this.re, this.mi));
        if (this.dm != null) {
            this.dm.st(true, getMaxRectJson());
        }
        ix(getVisibility());
    }

    @Override // com.byazt.qc.SSWebView, com.byazt.ea.BizWebView, com.byazt.ea.MultiWebview, com.byazt.pn.l
    public void destroy() {
        this.sl = null;
        I_();
        setOnShakeListener(null);
        mp mpVar = this.re;
        if (mpVar != null) {
            mpVar.eb();
            this.re.st((SSWebView.ix) null);
        }
        this.re = null;
        super.destroy();
    }

    @Override // com.byazt.qc.SSWebView, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    public void dm() {
        st(false);
    }

    @Override // com.byazt.pnh.ix
    public JSONObject getActualRectJson() {
        return e.st(this.g);
    }

    @Override // com.byazt.qe.m
    public JSONObject getContainerInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            int left = this.m.getLeft();
            int top2 = this.m.getTop();
            jSONArray.put(0, tp.k(getContext(), left));
            jSONArray.put(1, tp.k(getContext(), top2));
            jSONObject.put(OapsKey.KEY_POINT, jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            int measuredWidth = this.m.getMeasuredWidth();
            int measuredHeight = this.m.getMeasuredHeight();
            jSONArray2.put(0, tp.k(getContext(), measuredWidth));
            jSONArray2.put(1, tp.k(getContext(), measuredHeight));
            jSONObject.put(OapsKey.KEY_SIZE, jSONArray2);
            return jSONObject;
        } catch (Exception e) {
            com.byazt.hd.ax.k("xeasy", e.getMessage());
            return null;
        }
    }

    @Override // com.byazt.qe.m
    public JSONObject getCreativeVideoViewInfo() {
        return new JSONObject();
    }

    @Override // com.byazt.qe.m
    public JSONObject getEstimatedInteractionAreaInfo() {
        com.byazt.pnh.st stVar = this.dm;
        if (stVar != null) {
            return stVar.ix();
        }
        return null;
    }

    @Override // com.byazt.pnh.ix
    public double getExceedAreaRate() {
        return this.jf;
    }

    public mp getJsObject() {
        return this.re;
    }

    @Override // com.byazt.pnh.ix
    public JSONObject getMaxRectJson() {
        return e.st(this.q);
    }

    @Override // com.byazt.qe.m
    public void k() {
        com.byazt.qe.st stVar = this.sl;
        if (stVar != null) {
            stVar.st((View) this);
        }
    }

    @Override // com.byazt.qe.m
    public void l() {
        if (this.dm != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("error_code", 1);
            } catch (JSONException e) {
                com.byazt.hd.ax.ix("xeasy", e.getMessage());
            }
            this.dm.st(false, jSONObject);
        }
    }

    @Override // com.byazt.ea.BizWebView, com.byazt.pn.l
    public void loadUrl(String str) {
        super.loadUrl(str);
    }

    public void mi() {
        if (this.v) {
            return;
        }
        this.v = true;
        postDelayed(new Runnable() { // from class: com.byazt.qe.PlayableFeedWebView.5
            @Override // java.lang.Runnable
            public void run() {
                PlayableFeedWebView.this.update();
            }
        }, 100L);
    }

    @Override // com.byazt.qc.SSWebView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        st(i == 0);
    }

    @Override // com.byazt.qc.SSWebView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        st(z);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        removeCallbacks(this.e);
        removeCallbacks(this.ek);
        if (i == 0) {
            postDelayed(this.ek, 50L);
        } else {
            postDelayed(this.e, 50L);
        }
    }

    public void re() {
        this.t = true;
        mp mpVar = this.re;
        if (mpVar != null) {
            mpVar.vr();
        }
    }

    @Override // com.byazt.qe.m
    public void setEasyPlayInteractionAreaInfo(e eVar) {
        this.g = eVar;
    }

    public void setEasyPlayableListener(com.byazt.qe.st stVar) {
        this.sl = stVar;
    }

    public void setExpressVideoListener(com.byazt.aji.v vVar) {
        mp mpVar = this.re;
        if (mpVar != null) {
            mpVar.st(vVar);
        }
    }

    @Override // com.byazt.qe.m
    public void ix() {
        com.byazt.pnh.st stVar = this.dm;
        if (stVar != null) {
            stVar.l();
        }
    }

    @Override // com.byazt.qe.m
    public void st(e eVar, double d) {
        this.q = eVar;
        this.jf = d;
        this.lg = eVar;
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_AUDIO_PTS, 1599})
    public static class st extends com.byazt.uq.k {
        public zw st;

        public st(Context context, mp mpVar, zw zwVar, String str) {
            super(context, mpVar, str);
            this.st = zwVar;
        }

        @Override // com.byazt.uq.k, android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(final WebView webView, String str) {
            try {
                com.byazt.to.st st = com.byazt.yj.st.st(webView, this.st, str, new st.InterfaceC0318st() { // from class: com.byazt.qe.PlayableFeedWebView.st.1
                    @Override // com.byazt.yj.st.InterfaceC0318st
                    public boolean st() {
                        return false;
                    }

                    @Override // com.byazt.yj.st.InterfaceC0318st
                    public com.byazt.to.st st(String str2, m.st stVar, String str3) {
                        com.byazt.to.st stVar2 = new com.byazt.to.st();
                        stVar2.st(5);
                        stVar2.st(com.byazt.pu.st.ix().st(webView, stVar, str2));
                        return stVar2;
                    }
                });
                if (st != null && st.st() != null) {
                    return st.st();
                }
            } catch (Throwable unused) {
            }
            return super.shouldInterceptRequest(webView, str);
        }

        @Override // com.byazt.uq.k, android.webkit.WebViewClient
        @RequiresApi(api = 21)
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            try {
                return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
            } catch (Throwable th) {
                com.byazt.hd.ax.l("xeasy", "shouldInterceptRequest error1", th);
                return super.shouldInterceptRequest(webView, webResourceRequest);
            }
        }
    }

    public void ix(int i) {
        if (i == this.ax) {
            return;
        }
        this.ax = i;
        if (this.re == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("adVisible", i == 0);
            this.re.ix("expressAdShow", jSONObject);
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
    }

    @Override // com.byazt.qe.m
    public void st(final int i, final int i2, final int i3, final int i4) {
        com.byazt.nf.mi.st((Runnable) new com.byazt.id.lg("changeFrame") { // from class: com.byazt.qe.PlayableFeedWebView.6
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i3, i4);
                int i5 = i;
                if (i5 == Integer.MIN_VALUE && i2 == Integer.MIN_VALUE) {
                    layoutParams.gravity = 17;
                }
                if (i5 != Integer.MIN_VALUE) {
                    PlayableFeedWebView.this.setTranslationX(i5);
                }
                int i6 = i2;
                if (i6 != Integer.MIN_VALUE) {
                    PlayableFeedWebView.this.setTranslationY(i6);
                }
                PlayableFeedWebView.this.setLayoutParams(layoutParams);
            }
        });
    }

    private void st(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        try {
            com.byazt.uq.ix.st(this.eb).st(false).st(sSWebView);
            sSWebView.setVerticalScrollBarEnabled(false);
            sSWebView.setHorizontalScrollBarEnabled(false);
            p.st(sSWebView, z.k, zw.k(this.mi));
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
            com.byazt.hd.ax.k("xeasy", e.toString());
        }
    }

    public void st(boolean z) {
        mp mpVar = this.re;
        if (mpVar != null) {
            mpVar.v(z);
        }
    }

    @Override // com.byazt.pn.ix.st
    public Pair<Boolean, Boolean> st(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return null;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int k = tp.k(getContext(), x);
        int k2 = tp.k(getContext(), y);
        e eVar = this.lg;
        if (eVar == null || eVar.st(k, k2)) {
            return null;
        }
        com.byazt.pnh.st stVar = this.dm;
        if (stVar != null) {
            stVar.st(this.mi, k, k2, 2);
        }
        return new Pair<>(Boolean.TRUE, Boolean.FALSE);
    }
}
