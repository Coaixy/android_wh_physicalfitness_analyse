package com.byazt.yj;

import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.byazt.hd.ax;
import com.byazt.qh.m;
import com.byazt.tmb.mp;
import com.byazt.tmb.zw;
import com.igexin.push.g.s;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 34, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class st {

    /* renamed from: com.byazt.yj.st$st, reason: collision with other inner class name */
    public interface InterfaceC0318st {
        com.byazt.to.st st(String str, m.st stVar, String str2);

        boolean st();
    }

    public static com.byazt.to.st st(WebView webView, zw zwVar, String str, InterfaceC0318st interfaceC0318st) {
        mp mpVar;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        m.st st = m.st(str);
        boolean z = interfaceC0318st != null && interfaceC0318st.st();
        if (st != m.st.IMAGE && z && zwVar != null) {
            Iterator<mp> it = zwVar.r().iterator();
            while (it.hasNext()) {
                mpVar = it.next();
                if (!TextUtils.isEmpty(mpVar.st()) && !TextUtils.isEmpty(str)) {
                    String st2 = mpVar.st();
                    if (st2.startsWith("https")) {
                        st2 = st2.replaceFirst("https", "http");
                    }
                    if ((str.startsWith("https") ? str.replaceFirst("https", "http") : str).equals(st2)) {
                        break;
                    }
                }
            }
        }
        mpVar = null;
        if (st == m.st.IMAGE) {
            com.byazt.to.st stVar = new com.byazt.to.st();
            stVar.st(5);
            stVar.st(st(str, ix.ix(zwVar, str)));
            return stVar;
        }
        if (mpVar == null) {
            if (interfaceC0318st == null) {
                return null;
            }
            return interfaceC0318st.st(str, st, "");
        }
        com.byazt.to.st stVar2 = new com.byazt.to.st();
        stVar2.st(st(str, mpVar.mi()));
        stVar2.st(5);
        return stVar2;
    }

    private static WebResourceResponse st(String str, String str2) {
        WebResourceResponse webResourceResponse = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            InputStream st = com.byazt.va.ix.st(str, str2);
            if (st == null) {
                return null;
            }
            WebResourceResponse webResourceResponse2 = new WebResourceResponse(m.st.IMAGE.getType(), s.b, st);
            try {
                Map<String, String> responseHeaders = webResourceResponse2.getResponseHeaders();
                if (responseHeaders == null) {
                    responseHeaders = new HashMap<>();
                }
                responseHeaders.put("Access-Control-Allow-Origin", "*");
                webResourceResponse2.setResponseHeaders(responseHeaders);
                return webResourceResponse2;
            } catch (Throwable th) {
                th = th;
                webResourceResponse = webResourceResponse2;
                ax.l("CacheInterceptUtil", "get image WebResourceResponse error", th);
                return webResourceResponse;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
