package com.vivo.push.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.database.Cursor;
import android.os.Bundle;
import android.text.TextUtils;
import com.acse.ottn.p3;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ah {
    private static String[] b;

    /* renamed from: a, reason: collision with root package name */
    private static String[] f11716a = {"com.vivo.push.sdk.RegistrationReceiver", "com.vivo.push.sdk.service.PushService", "com.vivo.push.sdk.service.CommonJobService"};
    private static String[] c = {"com.vivo.push.sdk.service.CommandService", "com.vivo.push.sdk.service.CommonJobService"};
    private static String[] d = {"com.vivo.push.sdk.RegistrationReceiver"};
    private static String[] e = new String[0];
    private static Map<String, Bundle> f = new ConcurrentHashMap();

    public static long a(Context context) {
        String a2 = aa.a(context);
        if (!TextUtils.isEmpty(a2)) {
            return a(context, a2);
        }
        t.a("Utility", "systemPushPkgName is null");
        return -1L;
    }

    public static String b(Context context, String str) {
        Object a2 = a(context, str, "verification_status");
        return a2 != null ? a2.toString() : "";
    }

    public static int c(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            t.a("Utility", "getClientSdkVersionCode() error, context is null or pkgName is empty");
            return 0;
        }
        int a2 = (int) a(context, str);
        return a2 <= 0 ? d(context, str) : a2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0031 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0032 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int d(android.content.Context r3, java.lang.String r4) {
        /*
            java.lang.String r0 = "Utility"
            r1 = 0
            if (r3 == 0) goto L46
            boolean r2 = android.text.TextUtils.isEmpty(r4)
            if (r2 == 0) goto Lc
            goto L46
        Lc:
            java.lang.String r2 = "sdk_version_vivo"
            java.lang.Object r3 = a(r3, r4, r2)
            boolean r4 = r3 instanceof java.lang.String
            if (r4 == 0) goto L1b
            java.lang.String r3 = (java.lang.String) r3
        L18:
            r4 = r3
            r3 = r1
            goto L2f
        L1b:
            boolean r4 = r3 instanceof java.lang.Integer
            if (r4 == 0) goto L28
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            java.lang.String r4 = ""
            goto L2f
        L28:
            if (r3 == 0) goto L45
            java.lang.String r3 = r3.toString()
            goto L18
        L2f:
            if (r3 <= 0) goto L32
            return r3
        L32:
            int r1 = java.lang.Integer.parseInt(r4)     // Catch: java.lang.Exception -> L37
            goto L45
        L37:
            r3 = move-exception
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "getClientSdkVersion: "
            java.lang.String r3 = r4.concat(r3)
            com.vivo.push.util.t.a(r0, r3)
        L45:
            return r1
        L46:
            java.lang.String r3 = "getClientSdkVersion() error, context is null or pkgName is empty"
            com.vivo.push.util.t.a(r0, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.push.util.ah.d(android.content.Context, java.lang.String):int");
    }

    public static long a(Context context, String str) {
        Object a2 = a(context, str, "com.vivo.push.sdk_version");
        if (a2 == null) {
            a2 = a(context, str, "sdk_version");
        }
        if (a2 == null) {
            t.a("Utility", "getSdkVersionCode sdk version is null");
            return -1L;
        }
        try {
            return Long.parseLong(a2.toString());
        } catch (Exception e2) {
            e2.printStackTrace();
            t.a("Utility", "getSdkVersionCode error ", e2);
            return -1L;
        }
    }

    public static String b(String str, String str2) {
        String str3;
        try {
            str3 = (String) Class.forName("android.os.SystemProperties").getMethod(p3.f, String.class).invoke(null, str);
        } catch (Exception e2) {
            e2.printStackTrace();
            str3 = str2;
        }
        return (str3 == null || str3.length() == 0) ? str2 : str3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x009f, code lost:
    
        if (r1 == null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008d, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x008b, code lost:
    
        if (r1 != null) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009c A[Catch: Exception -> 0x00a2, TRY_ENTER, TRY_LEAVE, TryCatch #9 {Exception -> 0x00a2, blocks: (B:53:0x0088, B:31:0x008d, B:28:0x009c), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00aa A[Catch: Exception -> 0x00ad, TRY_LEAVE, TryCatch #2 {Exception -> 0x00ad, blocks: (B:43:0x00a5, B:38:0x00aa), top: B:42:0x00a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.security.PublicKey c(android.content.Context r11) {
        /*
            r0 = 0
            android.content.ContentResolver r1 = r11.getContentResolver()     // Catch: java.lang.Throwable -> L91 java.lang.Exception -> L94
            android.net.Uri r8 = com.vivo.push.x.f11732a     // Catch: java.lang.Throwable -> L91 java.lang.Exception -> L94
            android.content.ContentProviderClient r1 = r1.acquireUnstableContentProviderClient(r8)     // Catch: java.lang.Throwable -> L91 java.lang.Exception -> L94
            java.lang.String r9 = "Utility"
            if (r1 == 0) goto L27
            java.lang.String r2 = "client is null"
            com.vivo.push.util.t.a(r9, r2)     // Catch: java.lang.Throwable -> L20 java.lang.Exception -> L23
            r6 = 0
            r7 = 0
            r4 = 0
            r5 = 0
            r2 = r1
            r3 = r8
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L20 java.lang.Exception -> L23
            r10 = r2
            goto L28
        L20:
            r11 = move-exception
            goto La3
        L23:
            r11 = move-exception
            r10 = r0
            goto L97
        L27:
            r10 = r0
        L28:
            if (r10 != 0) goto L3e
            android.content.ContentResolver r2 = r11.getContentResolver()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            r6 = 0
            r7 = 0
            r4 = 0
            r5 = 0
            r3 = r8
            android.database.Cursor r10 = r2.query(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            goto L3e
        L38:
            r11 = move-exception
            r0 = r10
            goto La3
        L3c:
            r11 = move-exception
            goto L97
        L3e:
            if (r10 != 0) goto L4b
            if (r10 == 0) goto L45
            r10.close()     // Catch: java.lang.Exception -> L4a
        L45:
            if (r1 == 0) goto L4a
            r1.close()     // Catch: java.lang.Exception -> L4a
        L4a:
            return r0
        L4b:
            boolean r11 = r10.moveToNext()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            if (r11 == 0) goto L88
            java.lang.String r11 = "pushkey"
            java.lang.String r2 = "name"
            int r2 = r10.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            java.lang.String r2 = r10.getString(r2)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            boolean r11 = r11.equals(r2)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            if (r11 == 0) goto L4b
            java.lang.String r11 = "value"
            int r11 = r10.getColumnIndex(r11)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            java.lang.String r11 = r10.getString(r11)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            java.lang.String r2 = "result key : "
            java.lang.String r3 = java.lang.String.valueOf(r11)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            java.lang.String r2 = r2.concat(r3)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            com.vivo.push.util.t.d(r9, r2)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            java.security.PublicKey r11 = com.vivo.push.util.ab.a(r11)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            r10.close()     // Catch: java.lang.Exception -> L87
            if (r1 == 0) goto L87
            r1.close()     // Catch: java.lang.Exception -> L87
        L87:
            return r11
        L88:
            r10.close()     // Catch: java.lang.Exception -> La2
            if (r1 == 0) goto La2
        L8d:
            r1.close()     // Catch: java.lang.Exception -> La2
            goto La2
        L91:
            r11 = move-exception
            r1 = r0
            goto La3
        L94:
            r11 = move-exception
            r1 = r0
            r10 = r1
        L97:
            r11.printStackTrace()     // Catch: java.lang.Throwable -> L38
            if (r10 == 0) goto L9f
            r10.close()     // Catch: java.lang.Exception -> La2
        L9f:
            if (r1 == 0) goto La2
            goto L8d
        La2:
            return r0
        La3:
            if (r0 == 0) goto La8
            r0.close()     // Catch: java.lang.Exception -> Lad
        La8:
            if (r1 == 0) goto Lad
            r1.close()     // Catch: java.lang.Exception -> Lad
        Lad:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.push.util.ah.c(android.content.Context):java.security.PublicKey");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ca A[Catch: Exception -> 0x00c6, TRY_LEAVE, TryCatch #3 {Exception -> 0x00c6, blocks: (B:63:0x00c2, B:56:0x00ca), top: B:62:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean d(android.content.Context r15) {
        /*
            r0 = 0
            java.lang.String r1 = "close"
            java.lang.String r2 = "Utility"
            r3 = 0
            if (r15 != 0) goto L16
            java.lang.String r15 = "context is null"
            com.vivo.push.util.t.a(r2, r15)     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L12
            return r0
        Le:
            r15 = move-exception
            r6 = r3
            goto Lc0
        L12:
            r15 = move-exception
            r6 = r3
            goto Lb0
        L16:
            java.lang.String r4 = r15.getPackageName()     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L12
            android.content.pm.PackageManager r5 = r15.getPackageManager()     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L12
            android.content.pm.PackageInfo r5 = r5.getPackageInfo(r4, r0)     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L12
            int r5 = r5.versionCode     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L12
            android.content.ContentResolver r6 = r15.getContentResolver()     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L12
            android.net.Uri r13 = com.vivo.push.x.b     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L12
            android.content.ContentProviderClient r6 = r6.acquireUnstableContentProviderClient(r13)     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L12
            java.lang.String r14 = "356"
            if (r6 == 0) goto L4f
            java.lang.String r7 = "client is null"
            com.vivo.push.util.t.a(r2, r7)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            java.lang.String r10 = "pushVersion = ? and appPkgName = ? and appCode = ? "
            java.lang.String r7 = java.lang.String.valueOf(r5)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            java.lang.String[] r11 = new java.lang.String[]{r14, r4, r7}     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            r12 = 0
            r9 = 0
            r7 = r6
            r8 = r13
            android.database.Cursor r3 = r7.query(r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            goto L4f
        L4a:
            r15 = move-exception
            goto Lc0
        L4d:
            r15 = move-exception
            goto Lb0
        L4f:
            if (r3 != 0) goto L67
            android.content.ContentResolver r7 = r15.getContentResolver()     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            java.lang.String r10 = "pushVersion = ? and appPkgName = ? and appCode = ? "
            java.lang.String r15 = java.lang.String.valueOf(r5)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            java.lang.String[] r11 = new java.lang.String[]{r14, r4, r15}     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            r12 = 0
            r9 = 0
            r8 = r13
            android.database.Cursor r15 = r7.query(r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            r3 = r15
        L67:
            if (r3 != 0) goto L80
            java.lang.String r15 = "cursor is null"
            com.vivo.push.util.t.a(r2, r15)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            if (r3 == 0) goto L76
            r3.close()     // Catch: java.lang.Exception -> L74
            goto L76
        L74:
            r15 = move-exception
            goto L7c
        L76:
            if (r6 == 0) goto L7f
            r6.close()     // Catch: java.lang.Exception -> L74
            goto L7f
        L7c:
            com.vivo.push.util.t.a(r2, r1, r15)
        L7f:
            return r0
        L80:
            boolean r15 = r3.moveToFirst()     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            if (r15 == 0) goto La2
            java.lang.String r15 = "permission"
            int r15 = r3.getColumnIndex(r15)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            int r15 = r3.getInt(r15)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4d
            r4 = 1
            r15 = r15 & r4
            if (r15 == 0) goto La2
            r3.close()     // Catch: java.lang.Exception -> L9d
            if (r6 == 0) goto La1
            r6.close()     // Catch: java.lang.Exception -> L9d
            goto La1
        L9d:
            r15 = move-exception
            com.vivo.push.util.t.a(r2, r1, r15)
        La1:
            return r4
        La2:
            r3.close()     // Catch: java.lang.Exception -> Lab
            if (r6 == 0) goto Lbf
            r6.close()     // Catch: java.lang.Exception -> Lab
            goto Lbf
        Lab:
            r15 = move-exception
            com.vivo.push.util.t.a(r2, r1, r15)
            goto Lbf
        Lb0:
            java.lang.String r4 = "isSupport"
            com.vivo.push.util.t.a(r2, r4, r15)     // Catch: java.lang.Throwable -> L4a
            if (r3 == 0) goto Lba
            r3.close()     // Catch: java.lang.Exception -> Lab
        Lba:
            if (r6 == 0) goto Lbf
            r6.close()     // Catch: java.lang.Exception -> Lab
        Lbf:
            return r0
        Lc0:
            if (r3 == 0) goto Lc8
            r3.close()     // Catch: java.lang.Exception -> Lc6
            goto Lc8
        Lc6:
            r0 = move-exception
            goto Lce
        Lc8:
            if (r6 == 0) goto Ld1
            r6.close()     // Catch: java.lang.Exception -> Lc6
            goto Ld1
        Lce:
            com.vivo.push.util.t.a(r2, r1, r0)
        Ld1:
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.push.util.ah.d(android.content.Context):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.database.Cursor a(android.net.Uri r11, java.lang.String r12, java.lang.String[] r13, android.content.Context r14) {
        /*
            java.lang.String r0 = "close"
            java.lang.String r1 = "Utility"
            r2 = 0
            if (r14 != 0) goto L13
            java.lang.String r11 = "context is null"
            com.vivo.push.util.t.a(r1, r11)     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L10
            return r2
        Ld:
            r11 = move-exception
            goto L6f
        L10:
            r11 = move-exception
            r3 = r2
            goto L5f
        L13:
            android.content.ContentResolver r3 = r14.getContentResolver()     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L10
            android.content.ContentProviderClient r3 = r3.acquireUnstableContentProviderClient(r11)     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L10
            if (r3 == 0) goto L32
            java.lang.String r4 = "client is null"
            com.vivo.push.util.t.a(r1, r4)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L30
            r6 = 0
            r9 = 0
            r4 = r3
            r5 = r11
            r7 = r12
            r8 = r13
            android.database.Cursor r4 = r4.query(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L30
            goto L33
        L2d:
            r11 = move-exception
            r2 = r3
            goto L6f
        L30:
            r11 = move-exception
            goto L5f
        L32:
            r4 = r2
        L33:
            if (r4 != 0) goto L42
            android.content.ContentResolver r5 = r14.getContentResolver()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L30
            r7 = 0
            r10 = 0
            r6 = r11
            r8 = r12
            r9 = r13
            android.database.Cursor r4 = r5.query(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L30
        L42:
            if (r4 != 0) goto L54
            java.lang.String r11 = "cursor is null"
            com.vivo.push.util.t.a(r1, r11)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L30
            if (r3 == 0) goto L53
            r3.close()     // Catch: java.lang.Exception -> L4f
            goto L53
        L4f:
            r11 = move-exception
            com.vivo.push.util.t.a(r1, r0, r11)
        L53:
            return r2
        L54:
            if (r3 == 0) goto L5e
            r3.close()     // Catch: java.lang.Exception -> L5a
            goto L5e
        L5a:
            r11 = move-exception
            com.vivo.push.util.t.a(r1, r0, r11)
        L5e:
            return r4
        L5f:
            java.lang.String r12 = "queryContentResolver"
            com.vivo.push.util.t.a(r1, r12, r11)     // Catch: java.lang.Throwable -> L2d
            if (r3 == 0) goto L6e
            r3.close()     // Catch: java.lang.Exception -> L6a
            goto L6e
        L6a:
            r11 = move-exception
            com.vivo.push.util.t.a(r1, r0, r11)
        L6e:
            return r2
        L6f:
            if (r2 == 0) goto L79
            r2.close()     // Catch: java.lang.Exception -> L75
            goto L79
        L75:
            r12 = move-exception
            com.vivo.push.util.t.a(r1, r0, r12)
        L79:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.push.util.ah.a(android.net.Uri, java.lang.String, java.lang.String[], android.content.Context):android.database.Cursor");
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c8, code lost:
    
        r10 = r10 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void b(android.content.Context r15) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.push.util.ah.b(android.content.Context):void");
    }

    public static Object a(Context context, String str, String str2) {
        Object obj;
        Bundle bundle;
        if (context == null || str2 == null || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Map<String, Bundle> map = f;
            Object obj2 = (map == null || map.size() <= 0 || (bundle = f.get(str)) == null) ? null : bundle.get(str2);
            if (obj2 != null) {
                return obj2;
            }
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 128);
                r0 = applicationInfo != null ? applicationInfo.metaData : null;
                obj = r0 != null ? r0.get(str2) : obj2;
            } catch (Exception e2) {
                e = e2;
                r0 = obj2;
            }
            try {
                if (f.size() > 300) {
                    return obj;
                }
                f.put(str, r0);
                return obj;
            } catch (Exception e3) {
                r0 = obj;
                e = e3;
                t.a("Utility", "getMetaValue::".concat(String.valueOf(e)));
                return r0;
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    public static Object a(String str, String str2) {
        Class<?> cls = Class.forName(str);
        return cls.getField(str2).get(cls);
    }

    private static void a(ComponentInfo componentInfo, String str) {
        if (componentInfo.applicationInfo.packageName.equals(str)) {
            return;
        }
        for (String str2 : f11716a) {
            if (str2.equals(componentInfo.name) && !componentInfo.processName.contains(":pushservice")) {
                throw new VivoPushException("module : " + componentInfo.name + " process :" + componentInfo.processName + "  check process fail");
            }
        }
    }

    private static void a(String str, ComponentInfo[] componentInfoArr, String str2) {
        for (ComponentInfo componentInfo : componentInfoArr) {
            if (str.equals(componentInfo.name)) {
                if (componentInfo.enabled) {
                    a(componentInfo, str2);
                    return;
                }
                throw new VivoPushException(componentInfo.name + " module Push-SDK need is illegitmacy !");
            }
        }
        throw new VivoPushException(str + " module Push-SDK need is not exist");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bf A[Catch: Exception -> 0x00bb, TRY_LEAVE, TryCatch #2 {Exception -> 0x00bb, blocks: (B:62:0x00b7, B:53:0x00bf), top: B:61:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(android.content.Context r14, java.lang.String r15, java.lang.String r16, long r17) {
        /*
            r0 = r15
            r1 = r16
            r2 = 0
            java.lang.String r3 = "close"
            java.lang.String r4 = "Utility"
            r5 = 0
            if (r14 != 0) goto L1a
            java.lang.String r0 = "context is null"
            com.vivo.push.util.t.a(r4, r0)     // Catch: java.lang.Throwable -> L11 java.lang.Exception -> L16
            return r2
        L11:
            r0 = move-exception
            r1 = r0
            r6 = r5
            goto Lb5
        L16:
            r0 = move-exception
            r6 = r5
            goto La5
        L1a:
            android.content.ContentResolver r6 = r14.getContentResolver()     // Catch: java.lang.Throwable -> L11 java.lang.Exception -> L16
            android.net.Uri r13 = com.vivo.push.x.c     // Catch: java.lang.Throwable -> L11 java.lang.Exception -> L16
            android.content.ContentProviderClient r6 = r6.acquireUnstableContentProviderClient(r13)     // Catch: java.lang.Throwable -> L11 java.lang.Exception -> L16
            if (r6 == 0) goto L44
            java.lang.String r7 = "client is null"
            com.vivo.push.util.t.a(r4, r7)     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L42
            java.lang.String r10 = "appPkgName = ? and regId = ? sdkVersion = ? "
            java.lang.String r7 = java.lang.String.valueOf(r17)     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L42
            java.lang.String[] r11 = new java.lang.String[]{r15, r1, r7}     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L42
            r12 = 0
            r9 = 0
            r7 = r6
            r8 = r13
            android.database.Cursor r5 = r7.query(r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L42
            goto L44
        L3e:
            r0 = move-exception
            r1 = r0
            goto Lb5
        L42:
            r0 = move-exception
            goto La5
        L44:
            if (r5 != 0) goto L5c
            android.content.ContentResolver r7 = r14.getContentResolver()     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L42
            java.lang.String r10 = "appPkgName = ? and regId = ? sdkVersion = ? "
            java.lang.String r8 = java.lang.String.valueOf(r17)     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L42
            java.lang.String[] r11 = new java.lang.String[]{r15, r1, r8}     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L42
            r12 = 0
            r9 = 0
            r8 = r13
            android.database.Cursor r0 = r7.query(r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L42
            r5 = r0
        L5c:
            if (r5 != 0) goto L75
            java.lang.String r0 = "cursor is null"
            com.vivo.push.util.t.a(r4, r0)     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L42
            if (r5 == 0) goto L6b
            r5.close()     // Catch: java.lang.Exception -> L69
            goto L6b
        L69:
            r0 = move-exception
            goto L71
        L6b:
            if (r6 == 0) goto L74
            r6.close()     // Catch: java.lang.Exception -> L69
            goto L74
        L71:
            com.vivo.push.util.t.a(r4, r3, r0)
        L74:
            return r2
        L75:
            boolean r0 = r5.moveToFirst()     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L42
            if (r0 == 0) goto L97
            java.lang.String r0 = "clientState"
            int r0 = r5.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L42
            java.lang.String r0 = r5.getString(r0)     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L42
            boolean r1 = java.lang.Boolean.parseBoolean(r0)     // Catch: java.lang.Throwable -> L3e java.lang.Exception -> L42
            r5.close()     // Catch: java.lang.Exception -> L92
            if (r6 == 0) goto L96
            r6.close()     // Catch: java.lang.Exception -> L92
            goto L96
        L92:
            r0 = move-exception
            com.vivo.push.util.t.a(r4, r3, r0)
        L96:
            return r1
        L97:
            r5.close()     // Catch: java.lang.Exception -> La0
            if (r6 == 0) goto Lb4
            r6.close()     // Catch: java.lang.Exception -> La0
            goto Lb4
        La0:
            r0 = move-exception
            com.vivo.push.util.t.a(r4, r3, r0)
            goto Lb4
        La5:
            java.lang.String r1 = "isOverdue"
            com.vivo.push.util.t.a(r4, r1, r0)     // Catch: java.lang.Throwable -> L3e
            if (r5 == 0) goto Laf
            r5.close()     // Catch: java.lang.Exception -> La0
        Laf:
            if (r6 == 0) goto Lb4
            r6.close()     // Catch: java.lang.Exception -> La0
        Lb4:
            return r2
        Lb5:
            if (r5 == 0) goto Lbd
            r5.close()     // Catch: java.lang.Exception -> Lbb
            goto Lbd
        Lbb:
            r0 = move-exception
            goto Lc3
        Lbd:
            if (r6 == 0) goto Lc6
            r6.close()     // Catch: java.lang.Exception -> Lbb
            goto Lc6
        Lc3:
            com.vivo.push.util.t.a(r4, r3, r0)
        Lc6:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.push.util.ah.a(android.content.Context, java.lang.String, java.lang.String, long):boolean");
    }

    public static boolean a(Context context, String str, boolean z) {
        Cursor a2;
        Cursor cursor = null;
        try {
            try {
                try {
                    a2 = a(com.vivo.push.x.e, "appPkgName = ? and agreePrivacyStatement = ? ", new String[]{str, z ? "1" : "0"}, context);
                } catch (Exception e2) {
                    t.a("Utility", "close", e2);
                }
            } catch (Exception e3) {
                t.a("Utility", "syncAgreePrivacyStatement", e3);
                if (0 != 0) {
                    cursor.close();
                }
            }
            if (a2 == null) {
                t.a("Utility", "cursor is null");
                if (a2 != null) {
                    try {
                        a2.close();
                    } catch (Exception e4) {
                        t.a("Utility", "close", e4);
                    }
                }
                return false;
            }
            if (!a2.moveToFirst()) {
                a2.close();
                return false;
            }
            boolean parseBoolean = Boolean.parseBoolean(a2.getString(a2.getColumnIndex("agreePrivacyStatement")));
            try {
                a2.close();
            } catch (Exception e5) {
                t.a("Utility", "close", e5);
            }
            return parseBoolean;
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    cursor.close();
                } catch (Exception e6) {
                    t.a("Utility", "close", e6);
                }
            }
            throw th;
        }
    }

    public static boolean a(Collection<?> collection) {
        return collection == null || collection.size() <= 0;
    }
}
