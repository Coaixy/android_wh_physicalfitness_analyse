package com.byazt.iv;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 111, 153})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class yq {
    public static String st;

    public static String ix(String str) {
        try {
            if (!st()) {
                return str;
            }
            String b = com.byazt.hv.dm.iy().b();
            return TextUtils.isEmpty(b) ? str : Uri.parse(str).buildUpon().appendQueryParameter(ix(), b).appendQueryParameter("aid", "5001121").toString();
        } catch (Throwable unused) {
            return str;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0076 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.io.FileReader, java.io.Reader] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String st(java.lang.String r7) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            java.lang.String r2 = "com.union_test.toutiao"
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L56 java.lang.Exception -> L59
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L56 java.lang.Exception -> L59
            java.lang.String r5 = "data/data/"
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L56 java.lang.Exception -> L59
            r4.append(r2)     // Catch: java.lang.Throwable -> L56 java.lang.Exception -> L59
            java.lang.String r2 = "/"
            r4.append(r2)     // Catch: java.lang.Throwable -> L56 java.lang.Exception -> L59
            r4.append(r7)     // Catch: java.lang.Throwable -> L56 java.lang.Exception -> L59
            java.lang.String r7 = r4.toString()     // Catch: java.lang.Throwable -> L56 java.lang.Exception -> L59
            r3.<init>(r7)     // Catch: java.lang.Throwable -> L56 java.lang.Exception -> L59
            boolean r7 = r3.exists()     // Catch: java.lang.Throwable -> L56 java.lang.Exception -> L59
            if (r7 != 0) goto L2a
            return r1
        L2a:
            java.io.FileReader r7 = new java.io.FileReader     // Catch: java.lang.Throwable -> L56 java.lang.Exception -> L59
            r7.<init>(r3)     // Catch: java.lang.Throwable -> L56 java.lang.Exception -> L59
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L51
            r2.<init>(r7)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L51
        L34:
            java.lang.String r1 = r2.readLine()     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L41
            if (r1 == 0) goto L43
            r0.append(r1)     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L41
            goto L34
        L3e:
            r0 = move-exception
        L3f:
            r1 = r7
            goto L6f
        L41:
            r1 = move-exception
            goto L5d
        L43:
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L41
            r7.close()     // Catch: java.lang.Throwable -> L4a
        L4a:
            r2.close()     // Catch: java.lang.Throwable -> L4d
        L4d:
            return r0
        L4e:
            r0 = move-exception
            r2 = r1
            goto L3f
        L51:
            r2 = move-exception
            r6 = r2
            r2 = r1
            r1 = r6
            goto L5d
        L56:
            r0 = move-exception
            r2 = r1
            goto L6f
        L59:
            r7 = move-exception
            r2 = r1
            r1 = r7
            r7 = r2
        L5d:
            com.byazt.hd.ax.st(r1)     // Catch: java.lang.Throwable -> L3e
            if (r7 == 0) goto L65
            r7.close()     // Catch: java.lang.Throwable -> L65
        L65:
            if (r2 == 0) goto L6a
            r2.close()     // Catch: java.lang.Throwable -> L6a
        L6a:
            java.lang.String r7 = r0.toString()
            return r7
        L6f:
            if (r1 == 0) goto L74
            r1.close()     // Catch: java.lang.Throwable -> L74
        L74:
            if (r2 == 0) goto L79
            r2.close()     // Catch: java.lang.Throwable -> L79
        L79:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.iv.yq.st(java.lang.String):java.lang.String");
    }

    public static String ix() {
        if (TextUtils.isEmpty(st)) {
            st = new String(Base64.decode("ZGV2aWNlX2lk", 0));
        }
        return st;
    }

    public static boolean st() {
        if (com.byazt.hd.ax.l()) {
            return com.byazt.hv.dm.iy().rt();
        }
        return false;
    }

    public static String st(String str, String str2) {
        return str.contains("https://api-access.pangolin-sdk-toutiao.com") ? str.replace("https://api-access.pangolin-sdk-toutiao.com", str2) : str;
    }

    public static void st(Map<String, String> map) {
        if (st()) {
            map.put("x-app-id", "5001121");
            String b = com.byazt.hv.dm.iy().b();
            if (TextUtils.isEmpty(b)) {
                return;
            }
            map.put("x-device-id", b);
        }
    }
}
