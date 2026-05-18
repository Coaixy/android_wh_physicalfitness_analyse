package com.byazt.qe;

import android.R;
import android.content.Context;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.annotation.RequiresApi;
import com.byazt.hv.mp;
import com.byazt.hv.z;
import com.byazt.iv.p;
import com.byazt.iv.uh;
import com.byazt.qc.SSWebView;
import com.byazt.qh.m;
import com.byazt.tmb.zw;
import com.byazt.yj.st;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_AUDIO_PTS, 1764})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class InteractWebView extends SSWebView {
    public zw dm;
    public Context eb;
    public com.byazt.pvb.ax lg;
    public Map<String, Object> mi;
    public mp re;

    public InteractWebView(Context context) {
        super(context);
        this.eb = context;
    }

    private void st(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        try {
            com.byazt.uq.ix.st(this.eb).st(false).st(sSWebView);
            sSWebView.setVerticalScrollBarEnabled(false);
            sSWebView.setHorizontalScrollBarEnabled(false);
            p.st(sSWebView, z.k, zw.k(this.dm));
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
            com.byazt.hd.ax.k("InteractWebView", e.toString());
        }
    }

    public com.byazt.pvb.ax getUGenContext() {
        return this.lg;
    }

    @Override // com.byazt.ea.BizWebView, com.byazt.pn.l
    public void loadUrl(String str) {
        super.loadUrl(str);
    }

    public void mi() {
        setBackgroundColor(0);
        setBackgroundResource(R.color.transparent);
        st((SSWebView) this);
        if (this.dm != null) {
            Context context = this.eb;
            mp mpVar = this.re;
            zw zwVar = this.dm;
            setWebViewClient(new st(context, mpVar, zwVar, zwVar.yj()));
        } else {
            setWebViewClient(new SSWebView.st());
        }
        com.byazt.qz.eb.st().st(this, this.re);
        setWebChromeClient(new com.byazt.uq.l(this.re));
    }

    @Override // com.byazt.qc.SSWebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    public void re() {
        Map<String, Object> map = this.mi;
        if (map == null || map.size() <= 0 || !this.mi.containsKey("key_material")) {
            return;
        }
        Object obj = this.mi.get("key_material");
        if (obj instanceof zw) {
            this.dm = (zw) obj;
            this.re = (mp) this.mi.get("key_js_object");
            if (this.mi.containsKey("key_data_list") && (this.mi.get("key_data_list") instanceof List)) {
                this.re.ix((List<JSONObject>) this.mi.get("key_data_list"));
            }
            this.re.ix(this).st(this.dm).st(uh.ix(this.dm)).ix(this.dm.yj()).k(this.dm.oe()).eb(uh.q(this.dm)).st((SSWebView) this);
        }
    }

    public void setUGenContext(com.byazt.pvb.ax axVar) {
        this.lg = axVar;
    }

    public void setUGenExtraMap(Map<String, Object> map) {
        this.mi = map;
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_AUDIO_PTS, 676})
    public static class st extends com.byazt.uq.k {
        public zw st;

        public st(Context context, mp mpVar, zw zwVar, String str) {
            super(context, mpVar, str);
            this.st = zwVar;
        }

        @Override // com.byazt.uq.k, android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(final WebView webView, String str) {
            try {
                com.byazt.to.st st = com.byazt.yj.st.st(webView, this.st, str, new st.InterfaceC0318st() { // from class: com.byazt.qe.InteractWebView.st.1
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
                com.byazt.hd.ax.l("InteractWebView", "shouldInterceptRequest error1", th);
                return super.shouldInterceptRequest(webView, webResourceRequest);
            }
        }
    }
}
