package com.tencent.smtt.sdk.stat;

import MTT.ThirdAppInfoNew;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.igexin.push.g.s;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsDownloadUpload;
import com.tencent.smtt.sdk.TbsDownloader;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.sdk.TbsPVConfig;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.g;
import com.tencent.smtt.utils.k;
import com.tencent.smtt.utils.n;
import com.tianmu.http.constant.HttpConstant;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.TimeZone;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public static byte[] f10224a;
    private static ThirdAppInfoNew b;

    static {
        try {
            f10224a = "65dRa93L".getBytes(s.b);
        } catch (UnsupportedEncodingException unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0092 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String a(android.content.Context r4) {
        /*
            r0 = 0
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L8f
            r1.<init>()     // Catch: java.lang.Throwable -> L8f
            java.lang.String r0 = "cpuabi"
            boolean r2 = com.tencent.smtt.utils.b.c()     // Catch: java.lang.Throwable -> L11
            if (r2 == 0) goto L14
            java.lang.String r2 = "64"
            goto L16
        L11:
            r0 = r1
            goto L8f
        L14:
            java.lang.String r2 = "32"
        L16:
            r1.put(r0, r2)     // Catch: java.lang.Throwable -> L11
            java.lang.String r0 = "ex5i"
            boolean r2 = com.tencent.smtt.utils.r.n(r4)     // Catch: java.lang.Throwable -> L11
            r1.put(r0, r2)     // Catch: java.lang.Throwable -> L11
            boolean r0 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r4)     // Catch: java.lang.Throwable -> L11
            if (r0 == 0) goto L4e
            java.lang.String r0 = "canReadSDCard"
            boolean r2 = com.tencent.smtt.utils.b.l(r4)     // Catch: java.lang.Throwable -> L11
            r1.put(r0, r2)     // Catch: java.lang.Throwable -> L11
            boolean r0 = com.tencent.smtt.utils.r.c(r4)     // Catch: java.lang.Throwable -> L11
            if (r0 == 0) goto L4e
            java.lang.String r0 = com.tencent.smtt.utils.r.b()     // Catch: java.lang.Throwable -> L11
            java.lang.String r2 = ","
            java.lang.String r3 = "-"
            java.lang.String r0 = r0.replace(r2, r3)     // Catch: java.lang.Throwable -> L11
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L11
            if (r2 != 0) goto L4e
            java.lang.String r2 = "coreUpdate"
            r1.put(r2, r0)     // Catch: java.lang.Throwable -> L11
        L4e:
            com.tencent.smtt.utils.r.c()     // Catch: java.lang.Throwable -> L11
            boolean r0 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r4)     // Catch: java.lang.Throwable -> L11
            if (r0 == 0) goto L6c
            boolean r0 = com.tencent.smtt.utils.r.i(r4)     // Catch: java.lang.Throwable -> L11
            if (r0 == 0) goto L6c
            java.lang.String r0 = com.tencent.smtt.utils.r.d()     // Catch: java.lang.Throwable -> L11
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L11
            if (r2 != 0) goto L6c
            java.lang.String r2 = "destroyCode"
            r1.put(r2, r0)     // Catch: java.lang.Throwable -> L11
        L6c:
            boolean r0 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r4)     // Catch: java.lang.Throwable -> L11
            if (r0 == 0) goto L90
            boolean r0 = com.tencent.smtt.utils.r.h(r4)     // Catch: java.lang.Throwable -> L11
            if (r0 == 0) goto L90
            java.lang.String r0 = com.tencent.smtt.utils.r.j(r4)     // Catch: java.lang.Throwable -> L11
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L11
            if (r2 != 0) goto L90
            java.lang.String r2 = "coreSource"
            r1.put(r2, r0)     // Catch: java.lang.Throwable -> L11
            int r4 = com.tencent.smtt.sdk.QbSdk.getTbsVersion(r4)     // Catch: java.lang.Throwable -> L11
            com.tencent.smtt.utils.r.a(r4)     // Catch: java.lang.Throwable -> L11
            goto L90
        L8f:
            r1 = r0
        L90:
            if (r1 != 0) goto L95
            java.lang.String r4 = ""
            goto L99
        L95:
            java.lang.String r4 = r1.toString()
        L99:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.stat.b.a(android.content.Context):java.lang.String");
    }

    private static String b(Context context) {
        try {
            byte[] byteArray = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures[0].toByteArray();
            if (byteArray != null) {
                MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_1);
                messageDigest.update(byteArray);
                byte[] digest = messageDigest.digest();
                if (digest != null) {
                    StringBuilder sb = new StringBuilder("");
                    if (digest.length <= 0) {
                        return null;
                    }
                    for (int i = 0; i < digest.length; i++) {
                        String upperCase = Integer.toHexString(digest[i] & 255).toUpperCase();
                        if (i > 0) {
                            sb.append(":");
                        }
                        if (upperCase.length() < 2) {
                            sb.append(0);
                        }
                        sb.append(upperCase);
                    }
                    return sb.toString();
                }
            }
        } catch (Exception e) {
            TbsLog.i(e);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(24:0|1|2|3|4|(18:11|(1:13)|14|15|(1:17)|18|19|(2:21|(1:23))(1:49)|24|25|(1:27)(1:48)|28|(1:30)|31|33|34|(4:36|37|(1:39)(2:42|(1:44))|40)|45)|50|14|15|(0)|18|19|(0)(0)|24|25|(0)(0)|28|(0)|31|33|34|(0)|45|(1:(0))) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00f0 A[Catch: Exception -> 0x0194, TryCatch #0 {Exception -> 0x0194, blocks: (B:3:0x0006, B:6:0x0079, B:8:0x0081, B:11:0x008c, B:14:0x0092, B:15:0x00d2, B:17:0x00f0, B:18:0x00f5, B:21:0x010a, B:23:0x011c, B:24:0x0134, B:27:0x014a, B:30:0x015c, B:31:0x0161, B:48:0x0156, B:49:0x0124, B:50:0x0096), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x010a A[Catch: Exception -> 0x0194, TRY_ENTER, TryCatch #0 {Exception -> 0x0194, blocks: (B:3:0x0006, B:6:0x0079, B:8:0x0081, B:11:0x008c, B:14:0x0092, B:15:0x00d2, B:17:0x00f0, B:18:0x00f5, B:21:0x010a, B:23:0x011c, B:24:0x0134, B:27:0x014a, B:30:0x015c, B:31:0x0161, B:48:0x0156, B:49:0x0124, B:50:0x0096), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x014a A[Catch: Exception -> 0x0194, TRY_ENTER, TryCatch #0 {Exception -> 0x0194, blocks: (B:3:0x0006, B:6:0x0079, B:8:0x0081, B:11:0x008c, B:14:0x0092, B:15:0x00d2, B:17:0x00f0, B:18:0x00f5, B:21:0x010a, B:23:0x011c, B:24:0x0134, B:27:0x014a, B:30:0x015c, B:31:0x0161, B:48:0x0156, B:49:0x0124, B:50:0x0096), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x015c A[Catch: Exception -> 0x0194, TryCatch #0 {Exception -> 0x0194, blocks: (B:3:0x0006, B:6:0x0079, B:8:0x0081, B:11:0x008c, B:14:0x0092, B:15:0x00d2, B:17:0x00f0, B:18:0x00f5, B:21:0x010a, B:23:0x011c, B:24:0x0134, B:27:0x014a, B:30:0x015c, B:31:0x0161, B:48:0x0156, B:49:0x0124, B:50:0x0096), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x016e A[Catch: Exception -> 0x0193, TRY_LEAVE, TryCatch #1 {Exception -> 0x0193, blocks: (B:34:0x0168, B:36:0x016e, B:39:0x017b, B:40:0x017f, B:42:0x0186, B:44:0x018e), top: B:33:0x0168 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0156 A[Catch: Exception -> 0x0194, TryCatch #0 {Exception -> 0x0194, blocks: (B:3:0x0006, B:6:0x0079, B:8:0x0081, B:11:0x008c, B:14:0x0092, B:15:0x00d2, B:17:0x00f0, B:18:0x00f5, B:21:0x010a, B:23:0x011c, B:24:0x0134, B:27:0x014a, B:30:0x015c, B:31:0x0161, B:48:0x0156, B:49:0x0124, B:50:0x0096), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0124 A[Catch: Exception -> 0x0194, TryCatch #0 {Exception -> 0x0194, blocks: (B:3:0x0006, B:6:0x0079, B:8:0x0081, B:11:0x008c, B:14:0x0092, B:15:0x00d2, B:17:0x00f0, B:18:0x00f5, B:21:0x010a, B:23:0x011c, B:24:0x0134, B:27:0x014a, B:30:0x015c, B:31:0x0161, B:48:0x0156, B:49:0x0124, B:50:0x0096), top: B:2:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject c(MTT.ThirdAppInfoNew r12, android.content.Context r13) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.stat.b.c(MTT.ThirdAppInfoNew, android.content.Context):org.json.JSONObject");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(14:(14:(1:75)|9|10|11|12|13|(2:14|(1:16)(1:17))|(1:19)(2:33|34)|20|21|22|23|24|25)(1:7)|9|10|11|12|13|(3:14|(0)(0)|16)|(0)(0)|20|21|22|23|24|25) */
    /* JADX WARN: Can't wrap try/catch for region: R(19:0|1|(2:2|3)|(14:(1:75)|9|10|11|12|13|(2:14|(1:16)(1:17))|(1:19)(2:33|34)|20|21|22|23|24|25)(1:7)|8|9|10|11|12|13|(3:14|(0)(0)|16)|(0)(0)|20|21|22|23|24|25|(1:(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(20:0|1|2|3|(14:(1:75)|9|10|11|12|13|(2:14|(1:16)(1:17))|(1:19)(2:33|34)|20|21|22|23|24|25)(1:7)|8|9|10|11|12|13|(3:14|(0)(0)|16)|(0)(0)|20|21|22|23|24|25|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0084, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0085, code lost:
    
        com.tencent.smtt.utils.TbsLog.i(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007c, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007d, code lost:
    
        com.tencent.smtt.utils.TbsLog.i(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0052, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0053, code lost:
    
        r0 = r4;
        r4 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008c, code lost:
    
        com.tencent.smtt.utils.TbsLog.i(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008f, code lost:
    
        if (r0 != null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0099, code lost:
    
        if (r1 != null) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a3, code lost:
    
        r5 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009b, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009f, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a0, code lost:
    
        com.tencent.smtt.utils.TbsLog.i(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0091, code lost:
    
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0095, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0096, code lost:
    
        com.tencent.smtt.utils.TbsLog.i(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x004d, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x004e, code lost:
    
        r0 = r4;
        r4 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00c4, code lost:
    
        if (r0 != null) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ce, code lost:
    
        if (r1 != null) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00d0, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:?, code lost:
    
        throw r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00d4, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00d5, code lost:
    
        com.tencent.smtt.utils.TbsLog.i(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d8, code lost:
    
        throw r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:?, code lost:
    
        throw r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00c6, code lost:
    
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00ca, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00cb, code lost:
    
        com.tencent.smtt.utils.TbsLog.i(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x008b, code lost:
    
        r4 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0048 A[Catch: all -> 0x004d, Exception -> 0x0052, LOOP:0: B:14:0x0041->B:16:0x0048, LOOP_END, TryCatch #11 {Exception -> 0x0052, all -> 0x004d, blocks: (B:13:0x003f, B:14:0x0041, B:16:0x0048, B:19:0x0058, B:33:0x006a), top: B:12:0x003f }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056 A[EDGE_INSN: B:17:0x0056->B:18:0x0056 BREAK  A[LOOP:0: B:14:0x0041->B:16:0x0048], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0058 A[Catch: all -> 0x004d, Exception -> 0x0052, TryCatch #11 {Exception -> 0x0052, all -> 0x004d, blocks: (B:13:0x003f, B:14:0x0041, B:16:0x0048, B:19:0x0058, B:33:0x006a), top: B:12:0x003f }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006a A[Catch: all -> 0x004d, Exception -> 0x0052, TRY_LEAVE, TryCatch #11 {Exception -> 0x0052, all -> 0x004d, blocks: (B:13:0x003f, B:14:0x0041, B:16:0x0048, B:19:0x0058, B:33:0x006a), top: B:12:0x003f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String b(java.net.HttpURLConnection r4, java.lang.String r5, boolean r6) {
        /*
            Method dump skipped, instructions count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.stat.b.b(java.net.HttpURLConnection, java.lang.String, boolean):java.lang.String");
    }

    public static void a(ThirdAppInfoNew thirdAppInfoNew, Context context) {
        a(thirdAppInfoNew, context, null, null);
    }

    public static void a(final ThirdAppInfoNew thirdAppInfoNew, final Context context, final String str, final String str2) {
        new Thread("HttpUtils") { // from class: com.tencent.smtt.sdk.stat.b.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                String str3;
                String str4;
                String str5;
                String str6;
                com.tencent.smtt.utils.b.b(context, thirdAppInfoNew.sGuid);
                thirdAppInfoNew.sCpu = com.tencent.smtt.utils.b.a();
                JSONObject jSONObject = null;
                if (b.f10224a == null) {
                    try {
                        b.f10224a = "65dRa93L".getBytes(s.b);
                    } catch (UnsupportedEncodingException unused) {
                        b.f10224a = null;
                        TbsLog.e("sdkreport", "Post failed -- get POST_DATA_KEY failed!");
                    }
                }
                if (b.f10224a == null) {
                    TbsLog.e("sdkreport", "Post failed -- POST_DATA_KEY is null!");
                    return;
                }
                String string = TbsDownloadConfig.getInstance(context).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_DESkEY_TOKEN, "");
                if (TextUtils.isEmpty(string)) {
                    str3 = "";
                    str4 = str3;
                } else {
                    str4 = string.substring(0, string.indexOf("&"));
                    str3 = string.substring(string.indexOf("&") + 1, string.length());
                }
                boolean z = TextUtils.isEmpty(str4) || str4.length() != 96 || TextUtils.isEmpty(str3) || str3.length() != 24;
                try {
                    n a2 = n.a();
                    if (z) {
                        str5 = a2.b() + g.a().b();
                    } else {
                        str5 = a2.i() + str4;
                    }
                    TbsLog.i("sdkreport", "Post post_url is " + str5);
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str5).openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setConnectTimeout(20000);
                    httpURLConnection.setRequestProperty("Connection", "close");
                    try {
                        jSONObject = b.c(thirdAppInfoNew, context);
                    } catch (Exception e) {
                        TbsLog.i(e);
                    }
                    if (jSONObject == null) {
                        TbsLog.e("sdkreport", "post -- jsonData is null!");
                        return;
                    }
                    try {
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                            try {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put(str, str2);
                                str6 = jSONObject2.toString();
                            } catch (Throwable unused2) {
                                str6 = "";
                            }
                            jSONObject.put("EXT_INFO", str6);
                            jSONObject.put("PV", 0);
                        }
                    } catch (Exception e2) {
                        TbsLog.i(e2);
                    }
                    try {
                        TbsLog.i("sdkreport", "Post jsonData.toString() is " + jSONObject.toString());
                        byte[] bytes = jSONObject.toString().getBytes(s.b);
                        byte[] a3 = z ? g.a().a(bytes) : g.a(bytes, str3);
                        httpURLConnection.setRequestProperty("Content-Type", HttpConstant.DEFAULT_CONTENT_TYPE);
                        httpURLConnection.setRequestProperty("Content-Length", String.valueOf(a3.length));
                        try {
                            OutputStream outputStream = httpURLConnection.getOutputStream();
                            outputStream.write(a3);
                            outputStream.flush();
                            if (httpURLConnection.getResponseCode() == 200) {
                                TbsLog.i("sdkreport", "Post successful!");
                                TbsLog.i("sdkreport", "SIGNATURE is " + jSONObject.getString("SIGNATURE"));
                                b.b(context, b.b(httpURLConnection, str3, z));
                                new TbsDownloadUpload(context).clearUploadCode();
                                return;
                            }
                            TbsLog.e("sdkreport", "Post failed -- not 200 code is " + httpURLConnection.getResponseCode());
                            TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(context).tbsLogInfo();
                            tbsLogInfo.setErrorCode(126);
                            tbsLogInfo.setFailDetail("" + httpURLConnection.getResponseCode());
                            TbsLogReport.getInstance(context).eventReport(TbsLogReport.EventType.TYPE_DOWNLOAD, tbsLogInfo);
                        } catch (Throwable th) {
                            TbsLog.e("sdkreport", "Post failed -- exceptions:" + th.getMessage());
                            TbsLogReport.TbsLogInfo tbsLogInfo2 = TbsLogReport.getInstance(context).tbsLogInfo();
                            tbsLogInfo2.setErrorCode(126);
                            tbsLogInfo2.setFailDetail(th);
                            TbsLogReport.getInstance(context).eventReport(TbsLogReport.EventType.TYPE_DOWNLOAD, tbsLogInfo2);
                        }
                    } catch (Throwable unused3) {
                    }
                } catch (IOException e3) {
                    TbsLog.e("sdkreport", "Post failed -- IOException:" + e3);
                } catch (AssertionError e4) {
                    TbsLog.e("sdkreport", "Post failed -- AssertionError:" + e4);
                } catch (Exception e5) {
                    TbsLog.e("sdkreport", "Post failed -- Exception:" + e5);
                } catch (NoClassDefFoundError e6) {
                    TbsLog.e("sdkreport", "Post failed -- NoClassDefFoundError:" + e6);
                }
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, String str) {
        try {
            TbsPVConfig.releaseInstance();
            TbsPVConfig.getInstance(context).clear();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            for (String str2 : str.split("\\|")) {
                try {
                    String[] split = str2.split(ContainerUtils.KEY_VALUE_DELIMITER);
                    if (split.length == 2) {
                        b(context, split[0], split[1]);
                    }
                } catch (Exception e) {
                    TbsLog.i(e);
                }
            }
            TbsPVConfig.getInstance(context).commit();
        } catch (Exception e2) {
            TbsLog.i(e2);
        }
    }

    private static void b(Context context, String str, String str2) {
        if ("reset".equals(str) && "true".equals(str2)) {
            QbSdk.reset(context);
            return;
        }
        if (!str.startsWith("rmfile")) {
            TbsPVConfig.getInstance(context).putData(str, str2);
            return;
        }
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("tbs_status", 0);
            if (sharedPreferences.getBoolean(str, false)) {
                return;
            }
            File file = new File(str2);
            if (str2 != null && file.exists()) {
                TbsLog.i("HttpUtils", "received command,delete" + str2);
                FileUtil.b(file);
            }
            sharedPreferences.edit().putBoolean(str, true).apply();
        } catch (Exception e) {
            TbsLog.i(e);
        }
    }

    public static void a(Context context, String str, String str2) {
        if (b == null) {
            ThirdAppInfoNew thirdAppInfoNew = new ThirdAppInfoNew();
            thirdAppInfoNew.sAppName = context.getApplicationContext().getApplicationInfo().packageName;
            n.a(context);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+08"));
            thirdAppInfoNew.sTime = simpleDateFormat.format(Calendar.getInstance().getTime());
            thirdAppInfoNew.sVersionCode = com.tencent.smtt.utils.b.e(context);
            String a2 = com.tencent.smtt.utils.b.a(context, TbsDownloader.TBS_METADATA);
            if (!TextUtils.isEmpty(a2)) {
                thirdAppInfoNew.sMetaData = a2;
            }
            thirdAppInfoNew.sGuid = "";
            thirdAppInfoNew.sQua2 = k.a(context, "" + QbSdk.getTbsVersion(context));
            thirdAppInfoNew.sLc = "";
            String j = com.tencent.smtt.utils.b.j(context);
            String h = com.tencent.smtt.utils.b.h(context);
            String i = com.tencent.smtt.utils.b.i(context);
            String k = com.tencent.smtt.utils.b.k(context);
            if (h != null && !"".equals(h)) {
                thirdAppInfoNew.sImei = h;
            }
            if (i != null && !"".equals(i)) {
                thirdAppInfoNew.sImsi = i;
            }
            if (!TextUtils.isEmpty(k)) {
                thirdAppInfoNew.sAndroidID = k;
            }
            if (j != null && !"".equals(j)) {
                thirdAppInfoNew.sMac = j;
            }
            thirdAppInfoNew.iPv = 0L;
            if (QbSdk.getTbsVersion(context) > 0) {
                thirdAppInfoNew.iCoreType = 1;
            } else {
                thirdAppInfoNew.iCoreType = 0;
                thirdAppInfoNew.localCoreVersion = QbSdk.getTbsVersion(context);
            }
            thirdAppInfoNew.sAppVersionName = context.getApplicationInfo().packageName;
            thirdAppInfoNew.sAppSignature = b(context);
            b = thirdAppInfoNew;
        }
        a(b, context, str, str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x014d, code lost:
    
        if (r21 != false) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c0 A[Catch: all -> 0x00c4, TryCatch #0 {all -> 0x00c4, blocks: (B:22:0x007b, B:24:0x00c0, B:26:0x00c7, B:28:0x00cb, B:30:0x00da, B:32:0x010e, B:34:0x0114, B:36:0x0118, B:38:0x011e, B:39:0x0120, B:41:0x0126, B:43:0x012a, B:45:0x0130, B:46:0x0132, B:49:0x0141, B:51:0x0147, B:53:0x014f, B:54:0x015c, B:56:0x0166, B:57:0x0170, B:60:0x014b, B:61:0x0152, B:62:0x0155, B:66:0x00d3), top: B:21:0x007b }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cb A[Catch: all -> 0x00c4, TryCatch #0 {all -> 0x00c4, blocks: (B:22:0x007b, B:24:0x00c0, B:26:0x00c7, B:28:0x00cb, B:30:0x00da, B:32:0x010e, B:34:0x0114, B:36:0x0118, B:38:0x011e, B:39:0x0120, B:41:0x0126, B:43:0x012a, B:45:0x0130, B:46:0x0132, B:49:0x0141, B:51:0x0147, B:53:0x014f, B:54:0x015c, B:56:0x0166, B:57:0x0170, B:60:0x014b, B:61:0x0152, B:62:0x0155, B:66:0x00d3), top: B:21:0x007b }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0126 A[Catch: all -> 0x00c4, TryCatch #0 {all -> 0x00c4, blocks: (B:22:0x007b, B:24:0x00c0, B:26:0x00c7, B:28:0x00cb, B:30:0x00da, B:32:0x010e, B:34:0x0114, B:36:0x0118, B:38:0x011e, B:39:0x0120, B:41:0x0126, B:43:0x012a, B:45:0x0130, B:46:0x0132, B:49:0x0141, B:51:0x0147, B:53:0x014f, B:54:0x015c, B:56:0x0166, B:57:0x0170, B:60:0x014b, B:61:0x0152, B:62:0x0155, B:66:0x00d3), top: B:21:0x007b }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0166 A[Catch: all -> 0x00c4, TryCatch #0 {all -> 0x00c4, blocks: (B:22:0x007b, B:24:0x00c0, B:26:0x00c7, B:28:0x00cb, B:30:0x00da, B:32:0x010e, B:34:0x0114, B:36:0x0118, B:38:0x011e, B:39:0x0120, B:41:0x0126, B:43:0x012a, B:45:0x0130, B:46:0x0132, B:49:0x0141, B:51:0x0147, B:53:0x014f, B:54:0x015c, B:56:0x0166, B:57:0x0170, B:60:0x014b, B:61:0x0152, B:62:0x0155, B:66:0x00d3), top: B:21:0x007b }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0155 A[Catch: all -> 0x00c4, TryCatch #0 {all -> 0x00c4, blocks: (B:22:0x007b, B:24:0x00c0, B:26:0x00c7, B:28:0x00cb, B:30:0x00da, B:32:0x010e, B:34:0x0114, B:36:0x0118, B:38:0x011e, B:39:0x0120, B:41:0x0126, B:43:0x012a, B:45:0x0130, B:46:0x0132, B:49:0x0141, B:51:0x0147, B:53:0x014f, B:54:0x015c, B:56:0x0166, B:57:0x0170, B:60:0x014b, B:61:0x0152, B:62:0x0155, B:66:0x00d3), top: B:21:0x007b }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d3 A[Catch: all -> 0x00c4, TryCatch #0 {all -> 0x00c4, blocks: (B:22:0x007b, B:24:0x00c0, B:26:0x00c7, B:28:0x00cb, B:30:0x00da, B:32:0x010e, B:34:0x0114, B:36:0x0118, B:38:0x011e, B:39:0x0120, B:41:0x0126, B:43:0x012a, B:45:0x0130, B:46:0x0132, B:49:0x0141, B:51:0x0147, B:53:0x014f, B:54:0x015c, B:56:0x0166, B:57:0x0170, B:60:0x014b, B:61:0x0152, B:62:0x0155, B:66:0x00d3), top: B:21:0x007b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(android.content.Context r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, int r17, boolean r18, long r19, boolean r21) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.stat.b.a(android.content.Context, java.lang.String, java.lang.String, java.lang.String, int, boolean, long, boolean):void");
    }
}
