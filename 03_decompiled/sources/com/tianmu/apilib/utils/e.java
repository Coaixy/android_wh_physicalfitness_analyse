package com.tianmu.apilib.utils;

import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import com.tianmu.http.constant.HttpConstant;
import java.io.Closeable;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import javax.net.ssl.HttpsURLConnection;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e {
    private static HttpURLConnection a(String str, String str2) {
        HttpURLConnection httpURLConnection;
        URL url = new URL(str);
        if (str == null || !str.startsWith(HttpConstant.HTTPS)) {
            httpURLConnection = (HttpURLConnection) url.openConnection();
        } else {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
            httpsURLConnection.setHostnameVerifier(com.tianmu.b.b.a.c().a());
            httpsURLConnection.setSSLSocketFactory(com.tianmu.b.b.a.c().b());
            httpURLConnection = httpsURLConnection;
        }
        httpURLConnection.setRequestProperty("accept", "*/*");
        httpURLConnection.setRequestProperty("connection", HttpHeaders.KEEP_ALIVE);
        if (!TextUtils.isEmpty(str2)) {
            httpURLConnection.setRequestProperty("User-Agent", str2);
        }
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.setConnectTimeout(3000);
        httpURLConnection.setReadTimeout(3000);
        httpURLConnection.setUseCaches(false);
        return httpURLConnection;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0019, code lost:
    
        if (com.tianmu.apilib.utils.QuickAppLinkUtil.isFilterQuickAppLink(r4) != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String b(java.lang.String r4, java.lang.String r5, int r6, java.util.List<java.lang.String> r7) {
        /*
            r0 = 5
            if (r6 < r0) goto L4
            goto L45
        L4:
            r7.add(r4)
            java.net.HttpURLConnection r0 = a(r4, r5)     // Catch: java.lang.Throwable -> L43
            int r1 = r0.getResponseCode()     // Catch: java.lang.Throwable -> L3f
            r2 = 200(0xc8, float:2.8E-43)
            java.lang.String r3 = ""
            if (r2 != r1) goto L23
            boolean r5 = com.tianmu.apilib.utils.QuickAppLinkUtil.isFilterQuickAppLink(r4)     // Catch: java.lang.Throwable -> L3f
            if (r5 == 0) goto L3f
        L1b:
            com.tianmu.apilib.utils.QuickAppLinkUtil.reportAppLink(r7)     // Catch: java.lang.Throwable -> L3f
            a(r0)
            r4 = r3
            goto L45
        L23:
            boolean r1 = a(r1)     // Catch: java.lang.Throwable -> L3f
            if (r1 == 0) goto L3f
            java.lang.String r1 = "Location"
            java.lang.String r1 = r0.getHeaderField(r1)     // Catch: java.lang.Throwable -> L3f
            boolean r2 = com.tianmu.apilib.utils.QuickAppLinkUtil.isFilterQuickAppLink(r1)     // Catch: java.lang.Throwable -> L3f
            if (r2 == 0) goto L39
            r7.add(r1)     // Catch: java.lang.Throwable -> L3f
            goto L1b
        L39:
            int r6 = r6 + 1
            java.lang.String r4 = b(r1, r5, r6, r7)     // Catch: java.lang.Throwable -> L3f
        L3f:
            a(r0)
            goto L45
        L43:
            r0 = 0
            goto L3f
        L45:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.apilib.utils.e.b(java.lang.String, java.lang.String, int, java.util.List):java.lang.String");
    }

    public static void a(String str, String str2, int i, List<String> list) {
        HttpURLConnection httpURLConnection;
        if (i >= 5) {
            return;
        }
        list.add(str);
        InputStream inputStream = null;
        try {
            httpURLConnection = a(str, str2);
        } catch (Throwable unused) {
            httpURLConnection = null;
        }
        try {
            int responseCode = httpURLConnection.getResponseCode();
            if (200 == responseCode) {
                inputStream = httpURLConnection.getInputStream();
            } else if (a(responseCode)) {
                String headerField = httpURLConnection.getHeaderField("Location");
                if (QuickAppLinkUtil.isFilterQuickAppLink(headerField)) {
                    list.add(headerField);
                    QuickAppLinkUtil.reportAppLink(list);
                    a(httpURLConnection);
                    a(null);
                    return;
                }
                a(headerField, str2, i + 1, list);
            } else {
                inputStream = httpURLConnection.getErrorStream();
            }
            a(httpURLConnection);
            a(inputStream);
        } catch (Throwable unused2) {
            a(httpURLConnection);
            a(null);
        }
    }

    private static void a(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private static void a(Closeable... closeableArr) {
        if (closeableArr == null || closeableArr.length <= 0) {
            return;
        }
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }

    public static boolean a(int i) {
        return 301 == i || 302 == i || 303 == i;
    }
}
