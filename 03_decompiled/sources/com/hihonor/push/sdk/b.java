package com.hihonor.push.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.hihonor.push.framework.aidl.entity.RequestHeader;
import com.hihonor.push.sdk.bean.RemoteServiceBean;
import com.hihonor.push.sdk.common.data.ApiException;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;
import com.hihonor.push.sdk.ipc.HonorApiAvailability$PackageStates;
import java.io.Closeable;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b {
    public static String a(byte[] bArr) {
        if (bArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    public static int b(Context context) {
        HonorApiAvailability$PackageStates honorApiAvailability$PackageStates;
        if (context == null) {
            throw new NullPointerException("context must not be null.");
        }
        RemoteServiceBean a2 = a(context);
        String packageName = a2.getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            honorApiAvailability$PackageStates = HonorApiAvailability$PackageStates.NOT_INSTALLED;
        } else {
            try {
                honorApiAvailability$PackageStates = context.getPackageManager().getApplicationInfo(packageName, 0).enabled ? HonorApiAvailability$PackageStates.ENABLED : HonorApiAvailability$PackageStates.DISABLED;
            } catch (PackageManager.NameNotFoundException unused) {
                honorApiAvailability$PackageStates = HonorApiAvailability$PackageStates.NOT_INSTALLED;
            }
        }
        if (HonorApiAvailability$PackageStates.NOT_INSTALLED.equals(honorApiAvailability$PackageStates)) {
            return 8002008;
        }
        if (HonorApiAvailability$PackageStates.DISABLED.equals(honorApiAvailability$PackageStates)) {
            return 8002007;
        }
        if (!TextUtils.equals(packageName, "android") || TextUtils.isEmpty(a2.getPackageSignature())) {
            return 8002006;
        }
        return HonorPushErrorEnum.SUCCESS.statusCode;
    }

    public static byte[] a(String str) {
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        String upperCase = str.toUpperCase(Locale.ENGLISH);
        int length = upperCase.length() / 2;
        byte[] bArr = new byte[length];
        try {
            byte[] bytes = upperCase.getBytes(StandardCharsets.UTF_8);
            for (int i = 0; i < length; i++) {
                StringBuilder sb = new StringBuilder();
                sb.append("0x");
                int i2 = i * 2;
                byte[] bArr2 = {bytes[i2]};
                Charset charset = StandardCharsets.UTF_8;
                sb.append(new String(bArr2, charset));
                bArr[i] = (byte) (((byte) (Byte.decode(sb.toString()).byteValue() << 4)) ^ Byte.decode("0x" + new String(new byte[]{bytes[i2 + 1]}, charset)).byteValue());
            }
        } catch (NumberFormatException e) {
            e.getMessage();
        }
        return bArr;
    }

    public static byte[] a(byte[] bArr, int i) {
        if (bArr == null) {
            return bArr;
        }
        for (int i2 = 0; i2 < bArr.length; i2++) {
            if (i < 0) {
                bArr[i2] = (byte) (bArr[i2] << (-i));
            } else {
                bArr[i2] = (byte) (bArr[i2] >> i);
            }
        }
        return bArr;
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = null;
        if (bArr != null) {
            int length = bArr.length;
            if (bArr2.length != length) {
                return null;
            }
            bArr3 = new byte[length];
            for (int i = 0; i < length; i++) {
                bArr3[i] = (byte) (bArr[i] ^ bArr2[i]);
            }
        }
        return bArr3;
    }

    public static void a(Closeable closeable) {
        try {
            closeable.close();
        } catch (Exception e) {
            c.a("DeflateUtil", "close", e);
        }
    }

    public static <TResult> a1<TResult> a(Callable<TResult> callable) {
        ExecutorService executorService = o0.c.b;
        n0 n0Var = new n0();
        try {
            executorService.execute(new z0(n0Var, callable));
        } catch (Exception e) {
            n0Var.a(e);
        }
        return n0Var.f5193a;
    }

    public static void a(Handler handler) {
        if (Looper.myLooper() != handler.getLooper()) {
            throw new IllegalStateException("Must be called on the handler thread");
        }
    }

    public static <TResult> TResult a(a1<TResult> a1Var) throws ExecutionException, InterruptedException {
        boolean z;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            synchronized (a1Var.f5169a) {
                z = a1Var.b;
            }
            if (!z) {
                y0 y0Var = new y0();
                o0 o0Var = o0.c;
                a1Var.a(new x0(o0Var.f5195a, y0Var)).a(new v0(o0Var.f5195a, y0Var)).a(new r0(o0Var.f5195a, y0Var));
                y0Var.f5216a.await();
            }
            if (a1Var.e()) {
                return a1Var.c();
            }
            throw new ExecutionException(a1Var.b());
        }
        throw new IllegalStateException("await must not be called on the UI thread");
    }

    public static RequestHeader a() throws ApiException {
        String string;
        Context a2 = l.e.a();
        String str = null;
        try {
            Object obj = a2.getPackageManager().getApplicationInfo(a2.getPackageName(), 128).metaData.get("com.hihonor.push.app_id");
            if (obj != null) {
                str = String.valueOf(obj);
            }
        } catch (PackageManager.NameNotFoundException e) {
            c.a("ConfigUtils", "getPushAppId", e);
        }
        if (!TextUtils.isEmpty(str)) {
            String a3 = a(a2, a2.getPackageName());
            if (!TextUtils.isEmpty(a3)) {
                RequestHeader requestHeader = new RequestHeader();
                requestHeader.setPackageName(a2.getPackageName());
                requestHeader.setAppId(str);
                requestHeader.setCertificateFingerprint(a3);
                d dVar = d.b;
                requestHeader.setPushToken(dVar.b(a2));
                synchronized (dVar) {
                    dVar.a(a2);
                    SharedPreferences sharedPreferences = d.f5172a.f5183a;
                    string = sharedPreferences != null ? sharedPreferences.getString("key_aaid", "") : "";
                    if (TextUtils.isEmpty(string)) {
                        string = UUID.randomUUID().toString().replace("-", "");
                        d.f5172a.a("key_aaid", string);
                    }
                }
                requestHeader.setAAID(string);
                requestHeader.setSdkVersion(70061303);
                return requestHeader;
            }
            c.a("checkPushConfig Parameter is missing.");
            throw HonorPushErrorEnum.ERROR_CERT_FINGERPRINT_EMPTY.toApiException();
        }
        c.a("checkPushConfig Parameter is missing");
        throw HonorPushErrorEnum.ERROR_NO_APPID.toApiException();
    }

    public static ApiException a(Exception exc) {
        if (exc.getCause() instanceof ApiException) {
            return (ApiException) exc.getCause();
        }
        if (exc instanceof ApiException) {
            return (ApiException) exc;
        }
        return new ApiException(-1, exc.getMessage());
    }

    public static RemoteServiceBean a(Context context) {
        RemoteServiceBean remoteServiceBean = new RemoteServiceBean();
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("android", "com.hihonor.android.pushagentproxy.HiPushService"));
        List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 128);
        if (queryIntentServices.size() > 0) {
            Iterator<ResolveInfo> it = queryIntentServices.iterator();
            if (it.hasNext()) {
                ResolveInfo next = it.next();
                String str = next.serviceInfo.applicationInfo.packageName;
                String a2 = a(context, str);
                remoteServiceBean.setPackageName(str);
                remoteServiceBean.setPackageServiceName(next.serviceInfo.name);
                remoteServiceBean.setPackageSignature(a2);
            }
        }
        return remoteServiceBean;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
    
        r11 = r11.signingInfo;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0039 -> B:12:0x003a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(android.content.Context r11, java.lang.String r12) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            android.content.pm.PackageManager r11 = r11.getPackageManager()
            r1 = 0
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L39
            r3 = 30
            if (r2 < r3) goto L2e
            r2 = 134217728(0x8000000, float:3.85186E-34)
            android.content.pm.PackageInfo r11 = r11.getPackageInfo(r12, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L39
            if (r11 == 0) goto L39
            android.content.pm.SigningInfo r11 = defpackage.yg0.OooO00o(r11)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L39
            if (r11 == 0) goto L39
            boolean r12 = defpackage.jf1.OooO00o(r11)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L39
            if (r12 == 0) goto L29
            android.content.pm.Signature[] r11 = defpackage.mf1.OooO00o(r11)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L39
            goto L3a
        L29:
            android.content.pm.Signature[] r11 = defpackage.nf1.OooO00o(r11)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L39
            goto L3a
        L2e:
            r2 = 64
            android.content.pm.PackageInfo r11 = r11.getPackageInfo(r12, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L39
            if (r11 == 0) goto L39
            android.content.pm.Signature[] r11 = r11.signatures     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L39
            goto L3a
        L39:
            r11 = r1
        L3a:
            r12 = 0
            if (r11 == 0) goto L8c
            int r2 = r11.length
            if (r2 <= 0) goto L8c
            int r2 = r11.length
            r3 = r12
        L42:
            if (r3 >= r2) goto L8c
            r4 = r11[r3]
            byte[] r4 = r4.toByteArray()
            java.lang.String r5 = "SHA256"
            java.security.MessageDigest r5 = java.security.MessageDigest.getInstance(r5)     // Catch: java.security.NoSuchAlgorithmException -> L82
            byte[] r4 = r5.digest(r4)     // Catch: java.security.NoSuchAlgorithmException -> L82
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.security.NoSuchAlgorithmException -> L82
            r5.<init>()     // Catch: java.security.NoSuchAlgorithmException -> L82
            int r6 = r4.length     // Catch: java.security.NoSuchAlgorithmException -> L82
            r7 = r12
        L5b:
            if (r7 >= r6) goto L7d
            r8 = r4[r7]     // Catch: java.security.NoSuchAlgorithmException -> L82
            r8 = r8 & 255(0xff, float:3.57E-43)
            java.lang.String r8 = java.lang.Integer.toHexString(r8)     // Catch: java.security.NoSuchAlgorithmException -> L82
            java.util.Locale r9 = java.util.Locale.ENGLISH     // Catch: java.security.NoSuchAlgorithmException -> L82
            java.lang.String r8 = r8.toUpperCase(r9)     // Catch: java.security.NoSuchAlgorithmException -> L82
            int r9 = r8.length()     // Catch: java.security.NoSuchAlgorithmException -> L82
            r10 = 1
            if (r9 != r10) goto L77
            java.lang.String r9 = "0"
            r5.append(r9)     // Catch: java.security.NoSuchAlgorithmException -> L82
        L77:
            r5.append(r8)     // Catch: java.security.NoSuchAlgorithmException -> L82
            int r7 = r7 + 1
            goto L5b
        L7d:
            java.lang.String r4 = r5.toString()     // Catch: java.security.NoSuchAlgorithmException -> L82
            goto L83
        L82:
            r4 = r1
        L83:
            if (r4 == 0) goto L89
            r0.add(r4)
            goto L8c
        L89:
            int r3 = r3 + 1
            goto L42
        L8c:
            boolean r11 = r0.isEmpty()
            if (r11 == 0) goto L93
            goto L9a
        L93:
            java.lang.Object r11 = r0.get(r12)
            r1 = r11
            java.lang.String r1 = (java.lang.String) r1
        L9a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.push.sdk.b.a(android.content.Context, java.lang.String):java.lang.String");
    }
}
