package com.byazt.zm;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.acse.ottn.p3;
import com.baidu.mobads.sdk.internal.cb;
import com.byazt.cui.st;
import com.byazt.hd.ax;
import com.byazt.hd.e;
import com.byazt.hv.jf;
import com.byazt.id.mi;
import com.byazt.lx.ax;
import com.byazt.lx.m;
import com.byazt.lx.re;
import com.byazt.lx.sl;
import com.byazt.tmb.zw;
import com.byazt.xn.eb;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.openalliance.ad.constant.ba;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SKIP_FIND_UNNECESSARY_STREAM, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k implements st {
    public static final AtomicInteger st = new AtomicInteger(0);
    public String re;
    public List<com.byazt.cui.st> k = new ArrayList();
    public HashMap<String, HashMap<String, byte[]>> eb = new HashMap<>();
    public AtomicInteger ix = new AtomicInteger(0);
    public final ExecutorService l = mi.st();

    private k(l lVar, String str, String str2, JSONObject jSONObject, String str3, String str4) {
        if (lVar != null) {
            if (lVar.st()) {
                com.byazt.cui.ix ixVar = new com.byazt.cui.ix(this, str, str2, jSONObject, str3, str4);
                ixVar.ix();
                this.k.add(ixVar);
            }
            if (lVar.ix()) {
                com.byazt.cui.l lVar2 = new com.byazt.cui.l(this, str, str2, jSONObject, str3, str4);
                lVar2.ix();
                this.k.add(lVar2);
            }
            this.re = str4;
            st.incrementAndGet();
            st((WebView) null, this.re);
        }
    }

    public static boolean l() {
        return true;
    }

    @Override // com.byazt.zm.st
    public AtomicInteger ix() {
        return this.ix;
    }

    public void k() {
        if (!this.k.isEmpty()) {
            Iterator<com.byazt.cui.st> it = this.k.iterator();
            while (it.hasNext()) {
                it.next().l();
            }
        }
        this.k.clear();
    }

    public WebResourceResponse ix(WebView webView, final ix ixVar, WebResourceResponse webResourceResponse) {
        String ix;
        if (ixVar != null && (ix = ixVar.ix()) != null && TextUtils.equals(ix, p3.f)) {
            if (jf.ix().px() == 1) {
                WebResourceResponse st2 = st(jf.getContext(), this.re, ixVar);
                if (st2 != null) {
                    st2.getResponseHeaders().put("Access-Control-Allow-Origin", "*");
                    return st2;
                }
            } else {
                st(new Runnable() { // from class: com.byazt.zm.k.2
                    @Override // java.lang.Runnable
                    public void run() {
                        k.this.st(jf.getContext(), k.this.re, ixVar);
                    }
                });
            }
        }
        return webResourceResponse;
    }

    @Override // com.byazt.zm.st
    public HashMap<String, HashMap<String, byte[]>> st() {
        return this.eb;
    }

    public static l st(zw zwVar, Context context) {
        boolean z = false;
        boolean z2 = zwVar.qm() == 1;
        boolean st2 = com.byazt.uz.ix.st(zwVar.eb() / 100.0f, false);
        boolean z3 = jf.ix().s() == 1;
        boolean z4 = e.k(context) || !(jf.ix().o() == 1);
        boolean l = l();
        boolean z5 = z2 && z3 && z4 && l;
        if (st2 && z3 && l) {
            z = true;
        }
        l lVar = new l();
        lVar.st(z5);
        lVar.ix(z);
        return lVar;
    }

    public static String ix(Context context) {
        return com.byazt.nt.ix.ix(context).getAbsolutePath() + File.separator + ".lp_cache";
    }

    public static k st(Context context, zw zwVar, String str) {
        JSONObject iz;
        l st2 = st(zwVar, context);
        if ((!st2.st() && !st2.ix()) || (iz = zwVar.iz()) == null) {
            return null;
        }
        String optString = iz.optString(ba.D);
        if (TextUtils.isEmpty(optString)) {
            return null;
        }
        String optString2 = iz.optString("req_id");
        if (TextUtils.isEmpty(optString2)) {
            return null;
        }
        return new k(st2, optString, optString2, iz, zwVar.oe(), str);
    }

    public WebResourceResponse st(WebView webView, ix ixVar, WebResourceResponse webResourceResponse) {
        Iterator<com.byazt.cui.st> it = this.k.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (it.next().st(webView)) {
                z = true;
            }
        }
        return !z ? webResourceResponse : ix(webView, ixVar, webResourceResponse);
    }

    @Override // com.byazt.zm.st
    public void st(final Runnable runnable) {
        this.l.submit(new Runnable() { // from class: com.byazt.zm.k.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (k.this.l) {
                    try {
                        runnable.run();
                    } finally {
                    }
                }
            }
        });
    }

    public WebResourceResponse st(final Context context, final String str, final ix ixVar) {
        WebResourceResponse webResourceResponse;
        final Pair<WebResourceResponse, WebResourceResponse> st2;
        final Pair<WebResourceResponse, m> st3 = st(ixVar);
        if (st3 == null || (webResourceResponse = (WebResourceResponse) st3.first) == null) {
            return null;
        }
        Iterator<com.byazt.cui.st> it = this.k.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (it.next().st((m) st3.second)) {
                z = true;
            }
        }
        if (!z || (st2 = st(webResourceResponse)) == null) {
            return null;
        }
        for (final com.byazt.cui.st stVar : this.k) {
            stVar.st(ixVar, (WebResourceResponse) st2.second, (m) st3.second, new st.InterfaceC0142st() { // from class: com.byazt.zm.k.3
                @Override // com.byazt.cui.st.InterfaceC0142st
                public void st(boolean z2, final Map<String, Object> map) {
                    if (z2) {
                        k.this.st(new Runnable() { // from class: com.byazt.zm.k.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    AtomicBoolean atomicBoolean = stVar.eb;
                                    if (atomicBoolean == null || atomicBoolean.get()) {
                                        return;
                                    }
                                    AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                    k.this.st(context, str, ixVar, (WebResourceResponse) st2.second, (m) st3.second, map, stVar);
                                } catch (Throwable th) {
                                    ax.st(th);
                                }
                            }
                        });
                    }
                }
            });
        }
        return (WebResourceResponse) st2.first;
    }

    public void st(Context context, String str, ix ixVar, WebResourceResponse webResourceResponse, m mVar, Map<String, Object> map, com.byazt.cui.st stVar) {
        if (stVar.st(mVar)) {
            jf.ix().n();
            if (jf.ix().n() == 1) {
                stVar.st(context, str, ixVar, webResourceResponse, mVar, map);
            } else {
                stVar.ix(context, str, ixVar, webResourceResponse, mVar, map);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.util.Pair<android.webkit.WebResourceResponse, android.webkit.WebResourceResponse> st(android.webkit.WebResourceResponse r19) {
        /*
            r18 = this;
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream
            r1.<init>()
            r2 = 0
            java.io.InputStream r0 = r19.getData()     // Catch: java.lang.Exception -> L26
            int r0 = com.byazt.fx.ix.st(r0, r1)     // Catch: java.lang.Exception -> L26
            r3 = -1
            if (r0 == r3) goto L29
            java.io.ByteArrayInputStream r3 = new java.io.ByteArrayInputStream     // Catch: java.lang.Exception -> L26
            byte[] r0 = r1.toByteArray()     // Catch: java.lang.Exception -> L26
            r3.<init>(r0)     // Catch: java.lang.Exception -> L26
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream     // Catch: java.lang.Exception -> L24
            byte[] r4 = r1.toByteArray()     // Catch: java.lang.Exception -> L24
            r0.<init>(r4)     // Catch: java.lang.Exception -> L24
            goto L39
        L24:
            r0 = move-exception
            goto L2c
        L26:
            r0 = move-exception
            r3 = r2
            goto L2c
        L29:
            r0 = r2
            r3 = r0
            goto L39
        L2c:
            com.byazt.hd.ax.st(r0)
            r1.close()     // Catch: java.lang.Throwable -> L33
            goto L38
        L33:
            r0 = move-exception
            r1 = r0
            com.byazt.hd.ax.st(r1)
        L38:
            r0 = r2
        L39:
            boolean r1 = l()
            if (r1 == 0) goto L8f
            android.webkit.WebResourceResponse r1 = new android.webkit.WebResourceResponse
            java.lang.String r5 = r19.getMimeType()
            java.lang.String r6 = r19.getEncoding()
            int r7 = r19.getStatusCode()
            java.lang.String r8 = r19.getReasonPhrase()
            java.util.Map r9 = r19.getResponseHeaders()
            r2 = 0
            if (r3 != 0) goto L5f
            java.io.ByteArrayInputStream r3 = new java.io.ByteArrayInputStream
            byte[] r4 = new byte[r2]
            r3.<init>(r4)
        L5f:
            r10 = r3
            r4 = r1
            r4.<init>(r5, r6, r7, r8, r9, r10)
            android.webkit.WebResourceResponse r3 = new android.webkit.WebResourceResponse
            java.lang.String r12 = r19.getMimeType()
            java.lang.String r13 = r19.getEncoding()
            int r14 = r19.getStatusCode()
            java.lang.String r15 = r19.getReasonPhrase()
            java.util.Map r16 = r19.getResponseHeaders()
            if (r0 != 0) goto L83
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream
            byte[] r2 = new byte[r2]
            r0.<init>(r2)
        L83:
            r17 = r0
            r11 = r3
            r11.<init>(r12, r13, r14, r15, r16, r17)
            android.util.Pair r0 = new android.util.Pair
            r0.<init>(r1, r3)
            return r0
        L8f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.zm.k.st(android.webkit.WebResourceResponse):android.util.Pair");
    }

    private Pair<WebResourceResponse, m> st(ix ixVar) {
        if (l() && ixVar != null) {
            try {
                sl re = eb.st().ix().re();
                ax.st stVar = new ax.st();
                Map<String, String> l = ixVar.l();
                if (l != null) {
                    for (String str : l.keySet()) {
                        stVar.ix(str, l.get(str));
                    }
                }
                stVar.st(ixVar.st().toString());
                com.byazt.lx.e ix = re.st(stVar.ix()).ix();
                int l2 = ix.l();
                if (l2 == 200) {
                    HashMap hashMap = new HashMap();
                    re mi = ix.mi();
                    if (mi != null) {
                        for (int i = 0; i < mi.st(); i++) {
                            hashMap.put(mi.st(i), mi.ix(i));
                        }
                    }
                    InputStream l3 = ix.re().l();
                    m st2 = st(hashMap);
                    return new Pair<>(new WebResourceResponse(st2.st() + "/" + st2.ix(), st2.l() == null ? null : st2.l().toString(), l2, st(l2), hashMap, l3), st2);
                }
            } catch (Throwable th) {
                com.byazt.hd.ax.st(th);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.byazt.lx.m st(java.util.Map<java.lang.String, java.lang.String> r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L2f
            java.lang.String r0 = "Content-Type"
            boolean r1 = r3.containsKey(r0)
            if (r1 == 0) goto L11
            java.lang.Object r3 = r3.get(r0)
            java.lang.String r3 = (java.lang.String) r3
            goto L30
        L11:
            java.lang.String r0 = "content-type"
            boolean r1 = r3.containsKey(r0)
            if (r1 == 0) goto L20
            java.lang.Object r3 = r3.get(r0)
            java.lang.String r3 = (java.lang.String) r3
            goto L30
        L20:
            java.lang.String r0 = "CONTENT-TYPE"
            boolean r1 = r3.containsKey(r0)
            if (r1 == 0) goto L2f
            java.lang.Object r3 = r3.get(r0)
            java.lang.String r3 = (java.lang.String) r3
            goto L30
        L2f:
            r3 = 0
        L30:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto L38
            java.lang.String r3 = "text/html; charset=UTF-8"
        L38:
            com.byazt.lx.m r3 = com.byazt.lx.m.st(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.zm.k.st(java.util.Map):com.byazt.lx.m");
    }

    public static void st(Context context) {
        if (l()) {
            try {
                File file = new File(ix(context));
                if (System.currentTimeMillis() - file.lastModified() <= 3000 || !file.exists()) {
                    return;
                }
                com.byazt.fx.st.ix(ix(context));
            } catch (Throwable th) {
                com.byazt.hd.ax.st(th);
            }
        }
    }

    public void st(WebView webView, String str) {
        if (e.st(str)) {
            this.ix.incrementAndGet();
            this.ix.get();
            Iterator<com.byazt.cui.st> it = this.k.iterator();
            while (it.hasNext()) {
                it.next().st(str);
            }
        }
    }

    private String st(int i) {
        if (i == 100) {
            return "Continue";
        }
        if (i != 101) {
            switch (i) {
                case 200:
                    return cb.k;
                case 201:
                    return "Created";
                case 202:
                    return "Accepted";
                case 203:
                    return "Non-Authoritative Information";
                case 204:
                    return "No Content";
                case 205:
                    return "Reset Content";
                case 206:
                    return "Partial Content";
                default:
                    switch (i) {
                        case 400:
                            return "Bad Request";
                        case 401:
                            return "Unauthorized";
                        case 402:
                            return "Payment Required";
                        case 403:
                            return "Forbidden";
                        case 404:
                            return "Not Found";
                        case 405:
                            return "Method Not Allowed";
                        case 406:
                            return "Not Acceptable";
                        case 407:
                            return "Proxy Authentication Required";
                        case 408:
                            return "Request Time-out";
                        case 409:
                            return "Conflict";
                        case 410:
                            return "Gone";
                        case 411:
                            return "Length Required";
                        case 412:
                            return "Precondition Failed";
                        case 413:
                            return "Request Entity Too Large";
                        case 414:
                            return "Request-URI Too Large";
                        case 415:
                            return "Unsupported Media Type";
                        case 416:
                            return "Requested range not satisfiable";
                        case 417:
                            return "Expectation Failed";
                        default:
                            switch (i) {
                                case 500:
                                    return "Internal Server Error";
                                case 501:
                                    return "Not Implemented";
                                case TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_ISNOTX5CORE /* 502 */:
                                    return "Bad Gateway";
                                case 503:
                                    return "Service Unavailable";
                                case TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_FAILED /* 504 */:
                                    return "Gateway Time-out";
                                case TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_COUNTS /* 505 */:
                                    return "HTTP Version not supported";
                                default:
                                    return "";
                            }
                    }
            }
        }
        return "Switching Protocols";
    }
}
