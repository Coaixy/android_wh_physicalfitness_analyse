package com.hihonor.hianalytics.hnha;

import android.text.TextUtils;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class l3 {

    public static class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b9 A[Catch: all -> 0x00a9, TryCatch #2 {all -> 0x00a9, blocks: (B:18:0x0037, B:29:0x00af, B:32:0x00b5, B:34:0x010a, B:36:0x00b9, B:39:0x00c3, B:41:0x00c7, B:42:0x00cd, B:44:0x00d1, B:45:0x00d9, B:47:0x00dd, B:48:0x00e5, B:50:0x00e9, B:51:0x00f1, B:55:0x0093), top: B:7:0x0015 }] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.io.Closeable, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.hihonor.hianalytics.hnha.m3 a(java.lang.String r7, byte[] r8, java.lang.String r9, java.util.Map<java.lang.String, java.lang.String> r10) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.hianalytics.hnha.l3.a(java.lang.String, byte[], java.lang.String, java.util.Map):com.hihonor.hianalytics.hnha.m3");
    }

    private static String b(HttpURLConnection httpURLConnection) {
        InputStream inputStream = null;
        try {
            try {
                inputStream = httpURLConnection.getInputStream();
                return com.hihonor.hianalytics.util.j.a(inputStream, 2048);
            } catch (IOException unused) {
                j2.g("HttpClient", "When Response Content From Connection inputStream operation exception!", Integer.valueOf(httpURLConnection.getResponseCode()));
                com.hihonor.hianalytics.util.k.a(inputStream);
                return "";
            }
        } finally {
            com.hihonor.hianalytics.util.k.a(inputStream);
        }
    }

    public static m3 a(String str, byte[] bArr, Map<String, String> map) {
        return a(str, bArr, "POST", map);
    }

    private static HttpURLConnection a(String str, int i, String str2, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            j2.b("HttpClient", "CreateConnection: invalid urlPath.");
            return null;
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        a(httpURLConnection);
        httpURLConnection.setRequestMethod(str2);
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(30000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
        httpURLConnection.setRequestProperty("Content-Length", String.valueOf(i));
        httpURLConnection.setRequestProperty("App-Ver", "1.0.5.300");
        httpURLConnection.setRequestProperty("Connection", "close");
        if (map != null && map.size() >= 1) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key != null && !TextUtils.isEmpty(key)) {
                    httpURLConnection.setRequestProperty(key, entry.getValue());
                }
            }
        }
        return httpURLConnection;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void a(java.net.HttpURLConnection r2) {
        /*
            java.lang.String r0 = "HttpClient"
            boolean r1 = r2 instanceof javax.net.ssl.HttpsURLConnection
            if (r1 == 0) goto L37
            javax.net.ssl.HttpsURLConnection r2 = (javax.net.ssl.HttpsURLConnection) r2
            android.content.Context r1 = com.hihonor.hianalytics.util.SystemUtils.getContext()     // Catch: java.io.IOException -> L11 java.security.GeneralSecurityException -> L17 java.security.KeyStoreException -> L1a java.security.NoSuchAlgorithmException -> L1d
            com.hihonor.secure.android.common.ssl.SSFCompatiableSystemCA r0 = com.hihonor.secure.android.common.ssl.SSFCompatiableSystemCA.getInstance(r1)     // Catch: java.io.IOException -> L11 java.security.GeneralSecurityException -> L17 java.security.KeyStoreException -> L1a java.security.NoSuchAlgorithmException -> L1d
            goto L21
        L11:
            java.lang.String r1 = "getSocketFactory(): IO Exception!"
        L13:
            com.hihonor.hianalytics.hnha.j2.g(r0, r1)
            goto L20
        L17:
            java.lang.String r1 = "getSocketFactory(): General Security Exception"
            goto L13
        L1a:
            java.lang.String r1 = "getSocketFactory(): Key Store exception"
            goto L13
        L1d:
            java.lang.String r1 = "getSocketFactory(): Algorithm Exception!"
            goto L13
        L20:
            r0 = 0
        L21:
            if (r0 == 0) goto L2f
            r2.setSSLSocketFactory(r0)
            com.hihonor.secure.android.common.ssl.hostname.StrictHostnameVerifier r0 = new com.hihonor.secure.android.common.ssl.hostname.StrictHostnameVerifier
            r0.<init>()
            r2.setHostnameVerifier(r0)
            goto L37
        L2f:
            com.hihonor.hianalytics.hnha.l3$a r2 = new com.hihonor.hianalytics.hnha.l3$a
            java.lang.String r0 = "No ssl socket factory set"
            r2.<init>(r0)
            throw r2
        L37:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.hianalytics.hnha.l3.a(java.net.HttpURLConnection):void");
    }
}
