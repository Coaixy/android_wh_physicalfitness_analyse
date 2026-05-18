package com.tencent.smtt.utils;

import com.tianmu.http.constant.HttpConstant;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class f {

    public interface a {
        void a(int i);
    }

    public static String a(String str, Map<String, String> map, byte[] bArr, a aVar, boolean z) {
        HttpURLConnection a2;
        if (bArr == null || (a2 = a(str, map)) == null) {
            return null;
        }
        if (z) {
            a(a2, bArr);
        } else {
            b(a2, bArr);
        }
        return a(a2, aVar, false);
    }

    private static void b(HttpURLConnection httpURLConnection, byte[] bArr) {
        OutputStream outputStream = null;
        try {
            try {
                outputStream = httpURLConnection.getOutputStream();
                outputStream.write(bArr);
                outputStream.flush();
            } catch (Exception e) {
                TbsLog.e("HttpUtil", "writePostData exception: " + e);
            }
        } finally {
            a(outputStream);
        }
    }

    public static String a(String str, byte[] bArr, a aVar, boolean z) {
        String str2;
        String str3;
        try {
            str3 = str + (z ? h.a().c() : g.a().b());
            try {
                bArr = z ? h.a().a(bArr) : g.a().a(bArr);
            } catch (Exception e) {
                e.printStackTrace();
                TbsLog.e("HttpUtils", "rsaKey exception #2: " + e);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            str2 = "rsaKey exception #1: " + e2;
        }
        if (bArr == null) {
            str2 = "postData is null";
            TbsLog.e("HttpUtils", str2);
            return null;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", HttpConstant.DEFAULT_CONTENT_TYPE);
        hashMap.put("Content-Length", String.valueOf(bArr.length));
        HttpURLConnection a2 = a(str3, hashMap);
        if (a2 == null) {
            return null;
        }
        b(a2, bArr);
        return a(a2, aVar, z);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:8|(6:(9:(1:46)|14|15|16|17|18|(2:19|(1:21)(1:22))|(1:24)(1:29)|25)(1:12)|17|18|(3:19|(0)(0)|21)|(0)(0)|25)|13|14|15|16) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0080, code lost:
    
        r4 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0081, code lost:
    
        r0 = r5;
        r5 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0052 A[Catch: all -> 0x0057, LOOP:0: B:19:0x004b->B:21:0x0052, LOOP_END, TryCatch #2 {all -> 0x0057, blocks: (B:18:0x0049, B:19:0x004b, B:21:0x0052, B:24:0x005e, B:29:0x006e), top: B:17:0x0049 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005c A[EDGE_INSN: B:22:0x005c->B:23:0x005c BREAK  A[LOOP:0: B:19:0x004b->B:21:0x0052], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005e A[Catch: all -> 0x0057, TryCatch #2 {all -> 0x0057, blocks: (B:18:0x0049, B:19:0x004b, B:21:0x0052, B:24:0x005e, B:29:0x006e), top: B:17:0x0049 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006e A[Catch: all -> 0x0057, TRY_LEAVE, TryCatch #2 {all -> 0x0057, blocks: (B:18:0x0049, B:19:0x004b, B:21:0x0052, B:24:0x005e, B:29:0x006e), top: B:17:0x0049 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String a(java.net.HttpURLConnection r4, com.tencent.smtt.utils.f.a r5, boolean r6) {
        /*
            r0 = 0
            int r1 = r4.getResponseCode()     // Catch: java.lang.Throwable -> Lb
            if (r5 == 0) goto Lf
            r5.a(r1)     // Catch: java.lang.Throwable -> Lb
            goto Lf
        Lb:
            r4 = move-exception
            r5 = r0
            goto L8e
        Lf:
            r5 = 200(0xc8, float:2.8E-43)
            if (r1 != r5) goto L85
            java.io.InputStream r5 = r4.getInputStream()     // Catch: java.lang.Throwable -> Lb
            java.lang.String r4 = r4.getContentEncoding()     // Catch: java.lang.Throwable -> Lb
            if (r4 == 0) goto L2c
            java.lang.String r1 = "gzip"
            boolean r1 = r4.equalsIgnoreCase(r1)     // Catch: java.lang.Throwable -> Lb
            if (r1 == 0) goto L2c
            java.util.zip.GZIPInputStream r4 = new java.util.zip.GZIPInputStream     // Catch: java.lang.Throwable -> Lb
            r4.<init>(r5)     // Catch: java.lang.Throwable -> Lb
        L2a:
            r5 = r4
            goto L42
        L2c:
            if (r4 == 0) goto L42
            java.lang.String r1 = "deflate"
            boolean r4 = r4.equalsIgnoreCase(r1)     // Catch: java.lang.Throwable -> Lb
            if (r4 == 0) goto L42
            java.util.zip.InflaterInputStream r4 = new java.util.zip.InflaterInputStream     // Catch: java.lang.Throwable -> Lb
            java.util.zip.Inflater r1 = new java.util.zip.Inflater     // Catch: java.lang.Throwable -> Lb
            r2 = 1
            r1.<init>(r2)     // Catch: java.lang.Throwable -> Lb
            r4.<init>(r5, r1)     // Catch: java.lang.Throwable -> Lb
            goto L2a
        L42:
            java.io.ByteArrayOutputStream r4 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L80
            r4.<init>()     // Catch: java.lang.Throwable -> L80
            r0 = 128(0x80, float:1.8E-43)
            byte[] r0 = new byte[r0]     // Catch: java.lang.Throwable -> L57
        L4b:
            int r1 = r5.read(r0)     // Catch: java.lang.Throwable -> L57
            r2 = -1
            if (r1 == r2) goto L5c
            r2 = 0
            r4.write(r0, r2, r1)     // Catch: java.lang.Throwable -> L57
            goto L4b
        L57:
            r6 = move-exception
            r0 = r5
            r5 = r4
            r4 = r6
            goto L8e
        L5c:
            if (r6 == 0) goto L6e
            java.lang.String r0 = new java.lang.String     // Catch: java.lang.Throwable -> L57
            byte[] r6 = r4.toByteArray()     // Catch: java.lang.Throwable -> L57
            java.lang.String r1 = "utf-8"
            r0.<init>(r6, r1)     // Catch: java.lang.Throwable -> L57
        L6a:
            r3 = r0
            r0 = r5
            r5 = r3
            goto L87
        L6e:
            java.lang.String r0 = new java.lang.String     // Catch: java.lang.Throwable -> L57
            com.tencent.smtt.utils.g r6 = com.tencent.smtt.utils.g.a()     // Catch: java.lang.Throwable -> L57
            byte[] r1 = r4.toByteArray()     // Catch: java.lang.Throwable -> L57
            byte[] r6 = r6.c(r1)     // Catch: java.lang.Throwable -> L57
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L57
            goto L6a
        L80:
            r4 = move-exception
            r3 = r0
            r0 = r5
            r5 = r3
            goto L8e
        L85:
            r4 = r0
            r5 = r4
        L87:
            a(r0)
            a(r4)
            goto Lc3
        L8e:
            r4.printStackTrace()     // Catch: java.lang.Throwable -> Lc4
            java.lang.String r6 = "HttpUtil"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc4
            r1.<init>()     // Catch: java.lang.Throwable -> Lc4
            java.lang.String r2 = "httpPost exception: "
            r1.append(r2)     // Catch: java.lang.Throwable -> Lc4
            r1.append(r4)     // Catch: java.lang.Throwable -> Lc4
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> Lc4
            com.tencent.smtt.utils.TbsLog.e(r6, r1)     // Catch: java.lang.Throwable -> Lc4
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc4
            r6.<init>()     // Catch: java.lang.Throwable -> Lc4
            java.lang.String r1 = "[HttpError] "
            r6.append(r1)     // Catch: java.lang.Throwable -> Lc4
            java.lang.String r4 = r4.getMessage()     // Catch: java.lang.Throwable -> Lc4
            r6.append(r4)     // Catch: java.lang.Throwable -> Lc4
            java.lang.String r4 = r6.toString()     // Catch: java.lang.Throwable -> Lc4
            a(r0)
            a(r5)
            r5 = r4
        Lc3:
            return r5
        Lc4:
            r4 = move-exception
            a(r0)
            a(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.f.a(java.net.HttpURLConnection, com.tencent.smtt.utils.f$a, boolean):java.lang.String");
    }

    private static HttpURLConnection a(String str, Map<String, String> map) {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        } catch (Exception e) {
            e = e;
        }
        try {
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setConnectTimeout(20000);
            httpURLConnection.setRequestProperty("Connection", "close");
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
            return httpURLConnection;
        } catch (Exception e2) {
            e = e2;
            httpURLConnection2 = httpURLConnection;
            TbsLog.e("HttpUtil", "initHttpPostURLConnection exception: " + e);
            return httpURLConnection2;
        }
    }

    private static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    private static void a(HttpURLConnection httpURLConnection, byte[] bArr) {
        GZIPOutputStream gZIPOutputStream;
        try {
            gZIPOutputStream = new GZIPOutputStream(new BufferedOutputStream(httpURLConnection.getOutputStream(), 204800));
            try {
                try {
                    gZIPOutputStream.write(bArr);
                    gZIPOutputStream.flush();
                } catch (Exception e) {
                    e = e;
                    e.printStackTrace();
                    a(null);
                    a(gZIPOutputStream);
                }
            } catch (Throwable th) {
                th = th;
                a(null);
                a(gZIPOutputStream);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            gZIPOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            gZIPOutputStream = null;
            a(null);
            a(gZIPOutputStream);
            throw th;
        }
        a(null);
        a(gZIPOutputStream);
    }
}
