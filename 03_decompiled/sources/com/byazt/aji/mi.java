package com.byazt.aji;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.byazt.hv.mp;
import com.byazt.qh.m;
import com.byazt.tmb.a;
import com.byazt.tmb.zw;
import com.byazt.yj.st;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class mi extends com.byazt.uq.k {
    public final com.byazt.kg.dm lg;
    public zw m;
    public com.byazt.ty.t sl;
    public ArrayList<Integer> st;
    public boolean v;

    public mi(Context context, mp mpVar, zw zwVar, com.byazt.zc.re reVar, boolean z, com.byazt.kg.dm dmVar, com.byazt.ty.t tVar) {
        super(context, mpVar, zwVar.yj(), reVar);
        this.st = new ArrayList<>();
        this.m = zwVar;
        this.v = z;
        this.lg = dmVar;
        this.sl = tVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String k() {
        if (a.re(this.m) != null) {
            return a.re(this.m).v();
        }
        if (a.mi(this.m) != null) {
            return "v3";
        }
        return null;
    }

    @Override // com.byazt.uq.k, android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        this.re = false;
        super.onPageFinished(webView, str);
    }

    @Override // com.byazt.uq.k, android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.mi = false;
        super.onPageStarted(webView, str, bitmap);
        com.byazt.ty.t tVar = this.sl;
        if (tVar == null || !tVar.dw()) {
            return;
        }
        com.byazt.hd.t.st(webView, "javascript:window.SDK_INJECT_DATA=" + this.sl.eb());
    }

    @Override // com.byazt.uq.k, android.webkit.WebViewClient
    @TargetApi(21)
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        try {
            return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
        } catch (Throwable th) {
            com.byazt.hd.ax.l("ExpressClient", "shouldInterceptRequest error1", th);
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    public int st() {
        Iterator<Integer> it = this.st.iterator();
        while (it.hasNext()) {
            Integer next = it.next();
            if (next.intValue() == 3 || next.intValue() == 2 || next.intValue() == -1) {
                return next.intValue();
            }
        }
        return TextUtils.isEmpty(k()) ? -1 : 1;
    }

    @Override // com.byazt.uq.k, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        try {
            com.byazt.kg.dm dmVar = this.lg;
            if (dmVar != null) {
                dmVar.dm(str);
            }
            long currentTimeMillis = System.currentTimeMillis();
            com.byazt.to.st st = com.byazt.yj.st.st(webView, this.m, str, new st.InterfaceC0318st() { // from class: com.byazt.aji.mi.1
                @Override // com.byazt.yj.st.InterfaceC0318st
                public boolean st() {
                    return true;
                }

                @Override // com.byazt.yj.st.InterfaceC0318st
                public com.byazt.to.st st(String str2, m.st stVar, String str3) {
                    return com.byazt.to.ix.st(str2, stVar, str3, mi.this.k());
                }
            });
            st(currentTimeMillis, System.currentTimeMillis(), str, (st == null || st.st() == null) ? 2 : 1);
            if (st != null && st.getType() != 5) {
                this.st.add(Integer.valueOf(st.getType()));
            }
            if (st != null && st.st() != null) {
                com.byazt.kg.dm dmVar2 = this.lg;
                if (dmVar2 != null) {
                    dmVar2.lg(str);
                }
                return st.st();
            }
        } catch (Throwable th) {
            com.byazt.hd.ax.l("ExpressClient", "shouldInterceptRequest error2", th);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    private void st(long j, long j2, String str, int i) {
        com.byazt.zc.re reVar = this.eb;
        if (reVar == null || reVar.l() == null) {
            return;
        }
        m.st st = com.byazt.qh.m.st(str);
        if (st == m.st.HTML) {
            this.eb.l().st(str, j, j2, i);
        } else if (st == m.st.JS) {
            this.eb.l().ix(str, j, j2, i);
        }
    }
}
