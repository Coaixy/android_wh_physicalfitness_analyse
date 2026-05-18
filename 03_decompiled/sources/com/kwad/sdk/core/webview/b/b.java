package com.kwad.sdk.core.webview.b;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebResourceResponse;
import androidx.annotation.Nullable;
import com.alipay.sdk.packet.e;
import com.baidu.mobads.sdk.internal.cb;
import com.google.common.net.HttpHeaders;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.core.webview.b.c.b;
import com.kwad.sdk.crash.utils.h;
import com.kwad.sdk.utils.y;
import com.tianmu.http.constant.HttpConstant;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    private static final Map<String, com.kwad.sdk.core.webview.b.a.b> bbL = new ConcurrentHashMap();
    private static final Map<String, String> bbM = new ConcurrentHashMap();

    @Nullable
    public static WebResourceResponse a(Context context, String str, com.kwad.sdk.h.a.b bVar, b.a aVar, boolean z) {
        com.kwad.sdk.core.webview.b.a.b bVar2;
        try {
            bVar2 = a(context, bVar, str, aVar);
        } catch (Exception e) {
            c.printStackTraceOnly(e);
            aVar.msg = "获取配置文件失败 崩溃" + Log.getStackTraceString(e);
            bVar2 = null;
        }
        if (bVar2 == null) {
            b(z, aVar.msg);
            if (TextUtils.isEmpty(aVar.msg)) {
                aVar.msg = "获取配置文件失败";
            }
            return null;
        }
        if (TextUtils.isEmpty(bVar2.bbT)) {
            b(z, "getResource [" + str + "] getFilePath from url fail");
            aVar.msg = "getFilePath from url fail";
            return null;
        }
        if (!com.kwad.sdk.core.webview.b.c.c.fS(bVar2.bbP)) {
            b(z, "mimetype为: " + bVar2.bbP + "不在拦截范围的文件");
            aVar.msg = "mimetype为: " + bVar2.bbP + "不在拦截范围的文件";
            return null;
        }
        BufferedInputStream hE = y.hE(bVar2.bbT);
        if (hE != null) {
            return a(hE, bVar2);
        }
        b(z, "getResource [" + str + "] inputStream is null");
        StringBuilder sb = new StringBuilder("inputStream is null,本地加载路径：");
        sb.append(bVar2.bbT);
        aVar.msg = sb.toString();
        return null;
    }

    private static String ae(String str, String str2) {
        return str + Uri.parse(str2).getPath();
    }

    private static void af(String str, String str2) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return;
        }
        bbM.put(str, str2);
    }

    private static void b(boolean z, String str) {
        if (z) {
            return;
        }
        c.d("HybridResourceManager", str);
    }

    private static com.kwad.sdk.core.webview.b.a.b fK(String str) {
        return bbL.get(String.valueOf(str.hashCode()));
    }

    private static String fL(String str) {
        return bbM.get(str);
    }

    private static WebResourceResponse a(InputStream inputStream, com.kwad.sdk.core.webview.b.a.b bVar) {
        String str = bVar.bbP;
        HashMap hashMap = new HashMap();
        hashMap.put("Access-Control-Allow-Origin", bVar.bbS.bbN);
        hashMap.put(HttpHeaders.ACCESS_CONTROL_ALLOW_CREDENTIALS, "true");
        hashMap.put(HttpHeaders.TIMING_ALLOW_ORIGIN, bVar.bbS.bbO);
        hashMap.put(e.d, str);
        hashMap.put("Date", bVar.bbS.bbQ);
        hashMap.put("union-cache ", "1");
        return new WebResourceResponse(bVar.bbP, "", bVar.status, cb.k, hashMap, inputStream);
    }

    private static com.kwad.sdk.core.webview.b.a.b a(Context context, com.kwad.sdk.h.a.b bVar, String str, b.a aVar) {
        InputStreamReader inputStreamReader;
        FileInputStream fileInputStream = null;
        try {
            String fL = fL(bVar.bfI);
            com.kwad.sdk.core.webview.b.a.b fK = !TextUtils.isEmpty(fL) ? fK(ae(fL, str)) : null;
            if (fK != null) {
                com.kwad.sdk.crash.utils.b.closeQuietly((Closeable) null);
                com.kwad.sdk.crash.utils.b.closeQuietly((Closeable) null);
                return fK;
            }
            String N = com.kwad.sdk.core.webview.b.c.a.N(context, bVar.bfJ);
            if (N == null) {
                aVar.msg = "获取配置文件失败 offlinepackage 为空";
                com.kwad.sdk.crash.utils.b.closeQuietly((Closeable) null);
                com.kwad.sdk.crash.utils.b.closeQuietly((Closeable) null);
                return null;
            }
            File file = new File(N);
            if (!file.exists()) {
                aVar.msg = "获取配置文件失败 下载文件路径不存在 " + N;
                com.kwad.sdk.crash.utils.b.closeQuietly((Closeable) null);
                com.kwad.sdk.crash.utils.b.closeQuietly((Closeable) null);
                return null;
            }
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                inputStreamReader = new InputStreamReader(fileInputStream2);
                try {
                    String b = h.b(inputStreamReader);
                    if (TextUtils.isEmpty(b)) {
                        aVar.msg = "获取配置文件失败 mainfest文件不存在";
                        com.kwad.sdk.crash.utils.b.closeQuietly(fileInputStream2);
                        com.kwad.sdk.crash.utils.b.closeQuietly(inputStreamReader);
                        return null;
                    }
                    JSONObject jSONObject = new JSONObject(b);
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                        com.kwad.sdk.core.webview.b.a.b bVar2 = new com.kwad.sdk.core.webview.b.a.b();
                        bVar2.parseJson(jSONObject2);
                        String host = Uri.parse(HttpConstant.HTTPS + next).getHost();
                        bVar2.bbU = host;
                        bVar2.bbT = com.kwad.sdk.core.webview.b.c.a.M(context, bVar.bfJ) + "/" + next;
                        if (TextUtils.isEmpty(bVar2.bbP)) {
                            bVar2.bbP = URLConnection.getFileNameMap().getContentTypeFor(bVar2.bbT);
                        }
                        a(next, bVar2);
                        fL = host;
                    }
                    af(bVar.bfI, fL);
                    com.kwad.sdk.core.webview.b.a.b fK2 = fK(ae(fL, str));
                    com.kwad.sdk.crash.utils.b.closeQuietly(fileInputStream2);
                    com.kwad.sdk.crash.utils.b.closeQuietly(inputStreamReader);
                    return fK2;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    com.kwad.sdk.crash.utils.b.closeQuietly(fileInputStream);
                    com.kwad.sdk.crash.utils.b.closeQuietly(inputStreamReader);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                inputStreamReader = null;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStreamReader = null;
        }
    }

    private static void a(String str, com.kwad.sdk.core.webview.b.a.b bVar) {
        bbL.put(String.valueOf(str.hashCode()), bVar);
    }
}
