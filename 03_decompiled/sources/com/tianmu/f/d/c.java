package com.tianmu.f.d;

import android.text.TextUtils;
import com.efs.sdk.base.Constants;
import com.google.common.net.HttpHeaders;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c {
    public static InputStream a(com.tianmu.f.b.a aVar, HttpURLConnection httpURLConnection) {
        List<String> list = httpURLConnection.getHeaderFields().get("Content-Encoding");
        if (list != null) {
            for (String str : list) {
                if (str != null) {
                    if (str.contains(Constants.CP_GZIP)) {
                        return new GZIPInputStream(httpURLConnection.getInputStream());
                    }
                    if (str.contains("deflate")) {
                        return new InflaterInputStream(httpURLConnection.getInputStream(), new Inflater(true));
                    }
                }
            }
        }
        return httpURLConnection.getInputStream();
    }

    public static void b(com.tianmu.f.b.a aVar, HttpURLConnection httpURLConnection) {
        boolean g = aVar.g();
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip,deflate");
        httpURLConnection.setRequestProperty("accept", "*/*");
        httpURLConnection.setRequestProperty("connection", HttpHeaders.KEEP_ALIVE);
        if (g) {
            httpURLConnection.setRequestProperty("Content-Type", aVar.c() == null ? aVar.b().d() : "application/json");
            httpURLConnection.setRequestProperty("Accept", aVar.b().a());
        }
        Map<String, String> a2 = aVar.a();
        if (a2 != null) {
            for (Map.Entry<String, String> entry : a2.entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
    }

    public static OutputStream a(HttpURLConnection httpURLConnection, String str, com.tianmu.f.b.a aVar) {
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setUseCaches(false);
        if (aVar.c() != null) {
            str = aVar.c();
        }
        if (str == null) {
            return null;
        }
        byte[] bytes = str.getBytes(aVar.b().b());
        OutputStream outputStream = httpURLConnection.getOutputStream();
        outputStream.write(bytes);
        httpURLConnection.connect();
        return outputStream;
    }

    public static String a(Map<String, String> map, String str) {
        StringBuilder sb = new StringBuilder();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key != null && value != null) {
                    sb.append(key.trim());
                    sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
                    sb.append(URLEncoder.encode(value.trim(), str));
                    sb.append("&");
                }
            }
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.lastIndexOf("&"));
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(byte[] r6) {
        /*
            int r0 = r6.length
            if (r0 != 0) goto L7
            java.lang.String r6 = ""
            goto L68
        L7:
            r0 = 0
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            int r2 = r6.length     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            java.util.zip.Inflater r2 = new java.util.zip.Inflater     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            r2.<init>()     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            r2.setInput(r6)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2b
            r6 = 1024(0x400, float:1.435E-42)
            byte[] r6 = new byte[r6]     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2b
        L1a:
            boolean r3 = r2.finished()     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2b
            if (r3 != 0) goto L2d
            int r3 = r2.inflate(r6)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2b
            r4 = 0
            r1.write(r6, r4, r3)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2b
            goto L1a
        L29:
            r6 = move-exception
            goto L42
        L2b:
            r6 = move-exception
            goto L51
        L2d:
            java.lang.String r6 = r1.toString()     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2b
            r1.close()     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L3d
            r2.end()
            r1.close()     // Catch: java.io.IOException -> L3b
            goto L68
        L3b:
            r0 = move-exception
            goto L63
        L3d:
            r0 = move-exception
            r5 = r0
            r0 = r6
            r6 = r5
            goto L51
        L42:
            r0 = r2
            goto L69
        L44:
            r6 = move-exception
            goto L69
        L46:
            r6 = move-exception
            r2 = r0
            goto L51
        L49:
            r6 = move-exception
            goto L4d
        L4b:
            r6 = move-exception
            goto L4f
        L4d:
            r1 = r0
            goto L69
        L4f:
            r1 = r0
            r2 = r1
        L51:
            r6.printStackTrace()     // Catch: java.lang.Throwable -> L29
            if (r2 == 0) goto L59
            r2.end()
        L59:
            if (r1 == 0) goto L67
            r1.close()     // Catch: java.io.IOException -> L5f
            goto L67
        L5f:
            r6 = move-exception
            r5 = r0
            r0 = r6
            r6 = r5
        L63:
            r0.printStackTrace()
            goto L68
        L67:
            r6 = r0
        L68:
            return r6
        L69:
            if (r0 == 0) goto L6e
            r0.end()
        L6e:
            if (r1 == 0) goto L78
            r1.close()     // Catch: java.io.IOException -> L74
            goto L78
        L74:
            r0 = move-exception
            r0.printStackTrace()
        L78:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.f.d.c.a(byte[]):java.lang.String");
    }

    public static URL a(String str, String str2, String str3) {
        String str4;
        if (!"GET".equalsIgnoreCase(str2) || TextUtils.isEmpty(str3)) {
            str4 = null;
        } else {
            str4 = str + "?" + str3;
        }
        if (str4 != null) {
            str = str4;
        }
        return new URL(str);
    }

    public static void a(HttpURLConnection httpURLConnection, com.tianmu.f.b.a aVar) {
        httpURLConnection.setRequestMethod(aVar.d());
        httpURLConnection.setConnectTimeout((int) aVar.b().c());
        httpURLConnection.setReadTimeout((int) aVar.b().f());
        httpURLConnection.setAllowUserInteraction(false);
        httpURLConnection.setInstanceFollowRedirects(true);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setUseCaches(aVar.b().h());
    }
}
