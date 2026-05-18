package com.byazt.uq;

import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.byakv.z.SoftDecTool;
import com.byazt.aji.mi;
import com.byazt.hd.ax;
import com.byazt.hd.e;
import com.byazt.hd.ix;
import com.byazt.hd.lg;
import com.byazt.hd.t;
import com.byazt.hv.dm;
import com.byazt.hv.jf;
import com.byazt.hv.mp;
import com.byazt.iv.dw;
import com.byazt.iv.p;
import com.byazt.iv.rt;
import com.byazt.iv.uh;
import com.byazt.iv.ut;
import com.byazt.qc.SSWebView;
import com.byazt.qz.eb;
import com.byazt.tmb.ab;
import com.byazt.tmb.vr;
import com.byazt.tmb.zw;
import com.byazt.zc.re;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.constant.x;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.io.File;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 770, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends WebViewClient implements SSWebView.l {
    public static final HashSet<String> v;
    public re eb;
    public final mp ix;
    public final String k;
    public final Context l;
    public com.byazt.zm.k st;
    public boolean re = true;
    public boolean mi = true;
    public volatile AtomicInteger dm = new AtomicInteger(0);
    public long lg = -1;
    public boolean m = false;

    static {
        HashSet<String> hashSet = new HashSet<>();
        v = hashSet;
        hashSet.add("png");
        hashSet.add("ico");
        hashSet.add("jpg");
        hashSet.add("gif");
        hashSet.add("svg");
        hashSet.add("jpeg");
    }

    public k(Context context, mp mpVar, String str) {
        this.l = context;
        this.ix = mpVar;
        this.k = str;
    }

    private static String ix(String str) {
        int lastIndexOf;
        String substring;
        if (str == null || (lastIndexOf = str.lastIndexOf(46)) < 0 || lastIndexOf == str.length() - 1 || (substring = str.substring(lastIndexOf)) == null || !v.contains(substring.toLowerCase(Locale.getDefault()))) {
            return null;
        }
        return "image/" + substring;
    }

    private boolean st(Uri uri) {
        File ix = com.byazt.nt.ix.ix(jf.getContext());
        if (uri == null) {
            return false;
        }
        try {
            String lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment == null) {
                return false;
            }
            File canonicalFile = new File(ix, lastPathSegment).getCanonicalFile();
            if (canonicalFile.exists()) {
                return !canonicalFile.getPath().startsWith(ix.toString());
            }
            return false;
        } catch (Exception e) {
            ax.st(e);
            return false;
        }
    }

    public void l() {
        this.m = true;
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        re reVar = this.eb;
        if (reVar != null) {
            reVar.st(webView);
        }
        if (webView != null && this.re) {
            try {
                String st = ix.st(jf.ix().a(), this.k);
                if (!TextUtils.isEmpty(st)) {
                    t.st(webView, st);
                }
            } catch (Throwable unused) {
            }
        }
        super.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        re reVar = this.eb;
        if (reVar != null) {
            reVar.st(webView, str, bitmap);
        }
        if (this.mi) {
            ix.st(this.l).st(true).st(webView);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        re reVar = this.eb;
        if (reVar != null) {
            reVar.st(i, str, str2, ix(str2));
        }
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(21)
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (this.eb == null || webResourceResponse == null) {
            return;
        }
        Uri url = webResourceRequest.getUrl();
        String str = "";
        String uri = url != null ? url.toString() : "";
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        if (requestHeaders.containsKey("Accept")) {
            str = requestHeaders.get("Accept");
        } else if (requestHeaders.containsKey("accept")) {
            str = requestHeaders.get("accept");
        }
        this.eb.st(webResourceResponse.getStatusCode(), String.valueOf(webResourceResponse.getReasonPhrase()), uri, str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (sslErrorHandler != null) {
            try {
                sslErrorHandler.cancel();
            } catch (Throwable unused) {
            }
        }
        if (this.eb != null) {
            int i = 0;
            String str = "SslError: unknown";
            String str2 = null;
            if (sslError != null) {
                try {
                    i = sslError.getPrimaryError();
                    str = "SslError: " + String.valueOf(sslError);
                    str2 = sslError.getUrl();
                } catch (Throwable unused2) {
                }
            }
            this.eb.st(i, str, str2, ix(str2));
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        if (renderProcessGoneDetail.didCrash()) {
            ax.k("WebChromeClient", "The WebView rendering process crashed!");
            if (webView != null) {
                ViewGroup viewGroup = (ViewGroup) webView.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(webView);
                }
                webView.destroy();
                eb.st().ix();
            }
            return true;
        }
        ax.k("WebChromeClient", "System killed the WebView rendering process to reclaim memory. Recreating...");
        if (webView != null) {
            ViewGroup viewGroup2 = (ViewGroup) webView.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(webView);
            }
            webView.destroy();
            eb.st().ix();
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        if (webResourceRequest != null && st(webResourceRequest.getUrl())) {
            return null;
        }
        WebResourceResponse shouldInterceptRequest = super.shouldInterceptRequest(webView, webResourceRequest);
        if (this.st != null) {
            shouldInterceptRequest = this.st.st(webView, new com.byazt.zm.ix(webResourceRequest, null), shouldInterceptRequest);
        }
        if (st(webView, webResourceRequest)) {
            return new WebResourceResponse("", "", null);
        }
        Set<ab.l> st = rt.st().st(webResourceRequest.getUrl().toString());
        if (st == null || st.isEmpty()) {
            return shouldInterceptRequest;
        }
        rt st2 = rt.st();
        String uri = webResourceRequest.getUrl().toString();
        re reVar = this.eb;
        return st2.st(shouldInterceptRequest, uri, st, reVar != null ? reVar.dm() : null);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        mp mpVar;
        st(str);
        try {
        } catch (Exception e) {
            ax.ix("WebChromeClient", "shouldOverrideUrlLoading", e);
            mp mpVar2 = this.ix;
            if (mpVar2 != null && mpVar2.lg()) {
                return true;
            }
        }
        if (st(webView, str)) {
            return true;
        }
        com.byazt.zm.k kVar = this.st;
        if (kVar != null) {
            kVar.st(webView, str);
        }
        Uri parse = Uri.parse(str);
        String lowerCase = parse.getScheme().toLowerCase();
        if ("bytedance".equals(lowerCase)) {
            p.st(parse, this.ix);
            return true;
        }
        if (dm.iy().j() != null && ((Boolean) dm.iy().j().apply(com.byazt.kz.k.st().st(15).st(Boolean.class).st(0, new ut().st(ContentProviderManager.PROVIDER_URI, parse)).ix())).booleanValue()) {
            mp mpVar3 = this.ix;
            boolean st = (mpVar3 == null || mpVar3.dm() == null) ? false : com.byazt.uo.l.st(parse, this.ix.dm(), this.l, this.ix.qj(), hashCode());
            com.byazt.hv.ix.st().put("is_landing_page_open_market", true);
            if (st) {
                return true;
            }
        }
        if (!e.st(str) && (mpVar = this.ix) != null && mpVar.dm() != null) {
            final String qj = this.ix.qj();
            final zw dm = this.ix.dm();
            Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
            intent.setData(parse);
            intent.addFlags(268435456);
            com.byazt.zc.k.ix(dm, qj, "lp_open_dpl", lowerCase);
            if (!uh.gi()) {
                try {
                    st(this.l, intent);
                    com.byazt.zc.k.st(dm, qj, "lp_openurl", (Throwable) null);
                    com.byazt.zc.k.st(dm, qj, "lp_deeplink_success_realtime", (Throwable) null);
                    com.byazt.zc.dm.st().st(dm, qj, true, false);
                } catch (Throwable th) {
                    com.byazt.zc.k.st(dm, qj, "lp_openurl_failed", th);
                    com.byazt.zc.k.st(dm, qj, "lp_deeplink_fail_realtime", th);
                }
            } else if (uh.st(intent)) {
                com.byazt.hd.ix.st(this.l, intent, new ix.st() { // from class: com.byazt.uq.k.1
                    @Override // com.byazt.hd.ix.st
                    public void st() {
                        com.byazt.zc.k.st(dm, qj, "lp_openurl", (Throwable) null);
                        com.byazt.zc.k.st(dm, qj, "lp_deeplink_success_realtime", (Throwable) null);
                    }

                    @Override // com.byazt.hd.ix.st
                    public void st(Throwable th2) {
                        com.byazt.zc.k.st(dm, qj, "lp_openurl_failed", th2);
                        com.byazt.zc.k.st(dm, qj, "lp_deeplink_fail_realtime", th2);
                    }
                }, TextUtils.equals("main", UMModuleRegister.INNER));
                com.byazt.zc.dm.st().st(dm, qj, true, false);
            } else {
                com.byazt.zc.k.st(dm, qj, "lp_openurl_failed", (Throwable) null);
                com.byazt.zc.k.st(dm, qj, "lp_deeplink_fail_realtime", (Throwable) null);
            }
            return true;
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(23)
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        if (this.eb == null || webResourceError == null) {
            return;
        }
        Uri url = webResourceRequest.getUrl();
        String str = "";
        String uri = url != null ? url.toString() : "";
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        if (requestHeaders.containsKey("Accept")) {
            str = requestHeaders.get("Accept");
        } else if (requestHeaders.containsKey("accept")) {
            str = requestHeaders.get("accept");
        }
        this.eb.st(webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()), uri, str);
    }

    public boolean st(WebView webView, WebResourceRequest webResourceRequest) {
        return vr.st(webView, this.dm, this.ix, webResourceRequest, false, ix()) && !(this instanceof mi);
    }

    public boolean ix() {
        return System.currentTimeMillis() - this.lg < ((long) jf.ix().pg());
    }

    public boolean st(WebView webView, String str) {
        return vr.st(webView, this.dm, this.ix, str, false, ix()) && !(this instanceof mi);
    }

    private void st(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.contains("weixin://wap/pay") || str.contains("weixin://dl/business/?ticket") || str.contains("alipays://platformapi/startapp?appId")) {
            com.byazt.zc.k.l(this.ix.dm(), x.dh, "lp_pay");
        }
    }

    public void ix(boolean z) {
        if (!z || this.m) {
            this.lg = System.currentTimeMillis();
        }
    }

    public k(Context context, mp mpVar, String str, re reVar) {
        this.l = context;
        this.ix = mpVar;
        this.k = str;
        this.eb = reVar;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        if (str != null && st(Uri.parse(str))) {
            return null;
        }
        WebResourceResponse shouldInterceptRequest = super.shouldInterceptRequest(webView, str);
        if (this.st != null) {
            shouldInterceptRequest = this.st.st(webView, new com.byazt.zm.ix(null, str), shouldInterceptRequest);
        }
        if (st(webView, str)) {
            return new WebResourceResponse("", "", null);
        }
        Set<ab.l> st = rt.st().st(str);
        if (st == null || st.isEmpty()) {
            return shouldInterceptRequest;
        }
        rt st2 = rt.st();
        re reVar = this.eb;
        return st2.st(shouldInterceptRequest, str, st, reVar != null ? reVar.dm() : null);
    }

    private void st(Context context, Intent intent) {
        if (intent != null) {
            try {
                ComponentName resolveActivity = intent.resolveActivity(context.getPackageManager());
                if ((resolveActivity == null || !resolveActivity.getPackageName().equals(context.getPackageName())) && (intent.getFlags() & MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO) == 0) {
                    com.byazt.hd.ix.st(context, intent, null, TextUtils.equals("main", UMModuleRegister.INNER));
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.byazt.qc.SSWebView.l
    public void st(boolean z) {
        mp mpVar = this.ix;
        if (mpVar != null) {
            mpVar.l(z);
        }
    }

    public k(Context context, mp mpVar, String str, re reVar, com.byazt.zm.k kVar) {
        this.l = context;
        this.ix = mpVar;
        this.k = str;
        this.eb = reVar;
        this.st = kVar;
    }

    @Override // com.byazt.qc.SSWebView.l
    public void st(MotionEvent motionEvent) {
        zw dm;
        JSONObject iz;
        mp mpVar = this.ix;
        if (mpVar == null || (dm = mpVar.dm()) == null || (iz = dm.iz()) == null) {
            return;
        }
        final int optInt = iz.optInt("rit", 0);
        int toolType = motionEvent.getToolType(0);
        if (motionEvent.getActionMasked() == 0) {
            dw.st(motionEvent);
            if (toolType == 0) {
                lg.st().post(new Runnable() { // from class: com.byazt.uq.k.2
                    @Override // java.lang.Runnable
                    public void run() {
                        SoftDecTool.codeIdCountMap.put(Integer.valueOf(optInt), Integer.valueOf(SoftDecTool.codeIdCountMap.getOrDefault(Integer.valueOf(optInt), 0).intValue() + 1));
                    }
                });
            }
        }
    }
}
