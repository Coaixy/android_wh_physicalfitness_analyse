package com.umeng.umzid;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.uyumao.sdk.UYMManager;
import java.lang.reflect.Method;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ZIDManager {
    public static ZIDManager d;

    /* renamed from: a, reason: collision with root package name */
    public boolean f11567a = false;
    public boolean b = false;
    public boolean c;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f11568a;
        public final /* synthetic */ IZIDCompletionCallback b;

        public a(Context context, IZIDCompletionCallback iZIDCompletionCallback) {
            this.f11568a = context;
            this.b = iZIDCompletionCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            String a2 = ZIDManager.a(ZIDManager.this, this.f11568a);
            if (TextUtils.isEmpty(a2)) {
                IZIDCompletionCallback iZIDCompletionCallback = this.b;
                if (iZIDCompletionCallback != null) {
                    iZIDCompletionCallback.onFailure("1002", "获取zid失败");
                    return;
                }
                return;
            }
            IZIDCompletionCallback iZIDCompletionCallback2 = this.b;
            if (iZIDCompletionCallback2 != null) {
                iZIDCompletionCallback2.onSuccess(a2);
            }
        }
    }

    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f11569a;

        public b(Context context) {
            this.f11569a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            ZIDManager.this.b(this.f11569a);
        }
    }

    public class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f11570a;

        public c(Context context) {
            this.f11570a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            ZIDManager.a(ZIDManager.this, this.f11570a);
        }
    }

    public static void configureDomain(Context context, String str) {
        SharedPreferences a2;
        SharedPreferences.Editor edit;
        String b2 = d.b(str);
        if (context == null || b2 == null || TextUtils.isEmpty(b2) || (a2 = com.umeng.umzid.a.a(context)) == null || (edit = a2.edit()) == null) {
            return;
        }
        edit.putString("inputDomain", b2).commit();
    }

    public static synchronized ZIDManager getInstance() {
        ZIDManager zIDManager;
        synchronized (ZIDManager.class) {
            try {
                if (d == null) {
                    d = new ZIDManager();
                }
                zIDManager = d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zIDManager;
    }

    public static String getSDKVersion() {
        return "1.8.0";
    }

    public final void a(Context context) {
        Object invoke;
        Method declaredMethod;
        try {
            Method declaredMethod2 = UYMManager.class.getDeclaredMethod("getInstance", null);
            if (declaredMethod2 == null || (invoke = declaredMethod2.invoke(UYMManager.class, null)) == null || (declaredMethod = UYMManager.class.getDeclaredMethod("init", Context.class)) == null) {
                return;
            }
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(invoke, context);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(31:11|(3:77|78|(27:80|14|(1:76)(2:18|(1:20))|21|(1:75)(2:25|(1:27))|28|29|(1:33)|34|(1:36)|37|38|39|40|41|42|43|44|45|(1:47)|48|(1:50)|51|(2:53|(6:55|(1:57)|58|(1:60)|61|(1:63)))|64|65|66))|13|14|(1:16)|76|21|(1:23)|75|28|29|(2:31|33)|34|(0)|37|38|39|40|41|42|43|44|45|(0)|48|(0)|51|(0)|64|65|66) */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00ee, code lost:
    
        r11 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00f3, code lost:
    
        r11.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00f0, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00f1, code lost:
    
        r11 = r6;
        r6 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c6 A[Catch: all -> 0x0169, TRY_LEAVE, TryCatch #1 {all -> 0x0169, blocks: (B:78:0x0033, B:80:0x0039, B:14:0x0042, B:16:0x0053, B:18:0x0059, B:20:0x0065, B:21:0x006b, B:23:0x007b, B:25:0x0081, B:27:0x008d, B:28:0x0093, B:31:0x00b6, B:33:0x00bc, B:34:0x00c0, B:36:0x00c6, B:47:0x00f8, B:48:0x00fd, B:51:0x010a, B:53:0x0129, B:55:0x0136, B:57:0x0149, B:58:0x014c, B:60:0x0156, B:61:0x0159, B:63:0x0163, B:64:0x0166, B:71:0x00f3), top: B:77:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f8 A[Catch: all -> 0x0169, TryCatch #1 {all -> 0x0169, blocks: (B:78:0x0033, B:80:0x0039, B:14:0x0042, B:16:0x0053, B:18:0x0059, B:20:0x0065, B:21:0x006b, B:23:0x007b, B:25:0x0081, B:27:0x008d, B:28:0x0093, B:31:0x00b6, B:33:0x00bc, B:34:0x00c0, B:36:0x00c6, B:47:0x00f8, B:48:0x00fd, B:51:0x010a, B:53:0x0129, B:55:0x0136, B:57:0x0149, B:58:0x014c, B:60:0x0156, B:61:0x0159, B:63:0x0163, B:64:0x0166, B:71:0x00f3), top: B:77:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0129 A[Catch: all -> 0x0169, TryCatch #1 {all -> 0x0169, blocks: (B:78:0x0033, B:80:0x0039, B:14:0x0042, B:16:0x0053, B:18:0x0059, B:20:0x0065, B:21:0x006b, B:23:0x007b, B:25:0x0081, B:27:0x008d, B:28:0x0093, B:31:0x00b6, B:33:0x00bc, B:34:0x00c0, B:36:0x00c6, B:47:0x00f8, B:48:0x00fd, B:51:0x010a, B:53:0x0129, B:55:0x0136, B:57:0x0149, B:58:0x014c, B:60:0x0156, B:61:0x0159, B:63:0x0163, B:64:0x0166, B:71:0x00f3), top: B:77:0x0033 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String b(android.content.Context r14) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.umzid.ZIDManager.b(android.content.Context):java.lang.String");
    }

    public synchronized String getZID(Context context) {
        if (context == null) {
            return "";
        }
        Context applicationContext = context.getApplicationContext();
        String d2 = d.d(applicationContext);
        if (!TextUtils.isEmpty(d2)) {
            return d2;
        }
        com.umeng.umzid.c.a(new c(applicationContext));
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x007d A[Catch: all -> 0x0018, TryCatch #0 {, blocks: (B:3:0x0001, B:10:0x000f, B:13:0x001d, B:16:0x0025, B:19:0x002f, B:22:0x0037, B:24:0x003d, B:26:0x0043, B:28:0x0049, B:29:0x0052, B:31:0x0058, B:34:0x005f, B:36:0x0069, B:37:0x0075, B:39:0x007d, B:40:0x0086, B:42:0x008c, B:46:0x009c, B:51:0x006d), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008c A[Catch: all -> 0x0018, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:10:0x000f, B:13:0x001d, B:16:0x0025, B:19:0x002f, B:22:0x0037, B:24:0x003d, B:26:0x0043, B:28:0x0049, B:29:0x0052, B:31:0x0058, B:34:0x005f, B:36:0x0069, B:37:0x0075, B:39:0x007d, B:40:0x0086, B:42:0x008c, B:46:0x009c, B:51:0x006d), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void init(android.content.Context r4, java.lang.String r5, com.umeng.umzid.IZIDCompletionCallback r6) {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = com.umeng.umzid.d.h(r4)     // Catch: java.lang.Throwable -> L18
            r3.c = r0     // Catch: java.lang.Throwable -> L18
            if (r0 != 0) goto Lb
            monitor-exit(r3)
            return
        Lb:
            if (r4 != 0) goto L1d
            if (r6 == 0) goto L1b
            java.lang.String r4 = "1001"
            java.lang.String r5 = "传入参数Context为null"
            r6.onFailure(r4, r5)     // Catch: java.lang.Throwable -> L18
            goto L1b
        L18:
            r4 = move-exception
            goto Lac
        L1b:
            monitor-exit(r3)
            return
        L1d:
            boolean r0 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L18
            if (r0 == 0) goto L2f
            if (r6 == 0) goto L2d
            java.lang.String r4 = "1003"
            java.lang.String r5 = "传入参数appkey为空"
            r6.onFailure(r4, r5)     // Catch: java.lang.Throwable -> L18
        L2d:
            monitor-exit(r3)
            return
        L2f:
            android.content.Context r0 = r4.getApplicationContext()     // Catch: java.lang.Throwable -> L18
            if (r0 == 0) goto L52
            if (r5 == 0) goto L52
            boolean r1 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L18
            if (r1 != 0) goto L52
            android.content.SharedPreferences r1 = com.umeng.umzid.a.a(r0)     // Catch: java.lang.Throwable -> L18
            if (r1 == 0) goto L52
            android.content.SharedPreferences$Editor r1 = r1.edit()     // Catch: java.lang.Throwable -> L18
            if (r1 == 0) goto L52
            java.lang.String r2 = "appkey"
            android.content.SharedPreferences$Editor r5 = r1.putString(r2, r5)     // Catch: java.lang.Throwable -> L18
            r5.commit()     // Catch: java.lang.Throwable -> L18
        L52:
            java.lang.String r5 = com.umeng.umzid.d.d(r0)     // Catch: java.lang.Throwable -> L18
            if (r5 == 0) goto L6d
            boolean r1 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L18
            if (r1 == 0) goto L5f
            goto L6d
        L5f:
            com.umeng.umzid.ZIDManager$b r1 = new com.umeng.umzid.ZIDManager$b     // Catch: java.lang.Throwable -> L18
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L18
            com.umeng.umzid.c.a(r1)     // Catch: java.lang.Throwable -> L18
            if (r6 == 0) goto L75
            r6.onSuccess(r5)     // Catch: java.lang.Throwable -> L18
            goto L75
        L6d:
            com.umeng.umzid.ZIDManager$a r5 = new com.umeng.umzid.ZIDManager$a     // Catch: java.lang.Throwable -> L18
            r5.<init>(r0, r6)     // Catch: java.lang.Throwable -> L18
            com.umeng.umzid.c.a(r5)     // Catch: java.lang.Throwable -> L18
        L75:
            java.lang.String r5 = ""
            android.content.SharedPreferences r6 = com.umeng.umzid.a.a(r4)     // Catch: java.lang.Throwable -> L18
            if (r6 == 0) goto L86
            java.lang.String r5 = "uuid"
            java.lang.String r0 = ""
            java.lang.String r5 = r6.getString(r5, r0)     // Catch: java.lang.Throwable -> L18
        L86:
            boolean r5 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L18
            if (r5 == 0) goto Laa
            java.lang.String r5 = ""
            android.content.SharedPreferences r4 = com.umeng.umzid.a.a(r4)     // Catch: java.lang.Throwable -> L18
            java.util.UUID r6 = java.util.UUID.randomUUID()     // Catch: java.lang.Throwable -> L18
            java.lang.String r5 = r6.toString()     // Catch: java.lang.Throwable -> L9a
        L9a:
            if (r4 == 0) goto Laa
            android.content.SharedPreferences$Editor r4 = r4.edit()     // Catch: java.lang.Throwable -> L18
            java.lang.String r6 = "uuid"
            android.content.SharedPreferences$Editor r4 = r4.putString(r6, r5)     // Catch: java.lang.Throwable -> L18
            r4.commit()     // Catch: java.lang.Throwable -> L18
        Laa:
            monitor-exit(r3)
            return
        Lac:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.umzid.ZIDManager.init(android.content.Context, java.lang.String, com.umeng.umzid.IZIDCompletionCallback):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[Catch: all -> 0x005f, TryCatch #3 {all -> 0x005f, blocks: (B:5:0x0010, B:16:0x0059, B:17:0x0062, B:20:0x0072, B:22:0x0091, B:24:0x009e, B:26:0x00b3, B:27:0x00b6, B:29:0x00c2, B:30:0x00c5, B:32:0x00d1, B:33:0x00d4, B:38:0x0054), top: B:4:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0091 A[Catch: all -> 0x005f, TryCatch #3 {all -> 0x005f, blocks: (B:5:0x0010, B:16:0x0059, B:17:0x0062, B:20:0x0072, B:22:0x0091, B:24:0x009e, B:26:0x00b3, B:27:0x00b6, B:29:0x00c2, B:30:0x00c5, B:32:0x00d1, B:33:0x00d4, B:38:0x0054), top: B:4:0x0010 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.String a(com.umeng.umzid.ZIDManager r10, android.content.Context r11) {
        /*
            boolean r0 = r10.f11567a
            r1 = 0
            if (r0 == 0) goto L7
            goto Ldd
        L7:
            r0 = 1
            r10.f11567a = r0
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            r3 = 0
            java.lang.String r4 = com.umeng.umzid.Spy.getID()     // Catch: java.lang.Throwable -> L5f
            java.lang.String r5 = "z"
            r2.put(r5, r4)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r5 = com.umeng.umzid.d.e(r11)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r6 = "mc"
            r2.put(r6, r5)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r6 = com.umeng.umzid.d.f(r11)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r7 = "o"
            r2.put(r7, r6)     // Catch: java.lang.Throwable -> L5f
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L51
            r7.<init>()     // Catch: java.lang.Throwable -> L51
            java.lang.String r8 = "vpn_pxy"
            boolean r9 = com.umeng.umzid.d.i(r11)     // Catch: java.lang.Throwable -> L4f
            r7.put(r8, r9)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r8 = "wifi_pxy"
            boolean r9 = com.umeng.umzid.d.j(r11)     // Catch: java.lang.Throwable -> L4f
            r7.put(r8, r9)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r8 = "double"
            boolean r9 = com.umeng.umzid.d.g(r11)     // Catch: java.lang.Throwable -> L4f
            r7.put(r8, r9)     // Catch: java.lang.Throwable -> L4f
            goto L57
        L4f:
            r8 = move-exception
            goto L54
        L51:
            r7 = move-exception
            r8 = r7
            r7 = r1
        L54:
            r8.printStackTrace()     // Catch: java.lang.Throwable -> L5f
        L57:
            if (r7 == 0) goto L62
            java.lang.String r8 = "anti"
            r2.put(r8, r7)     // Catch: java.lang.Throwable -> L5f
            goto L62
        L5f:
            r11 = move-exception
            goto Ld8
        L62:
            r10.a(r11, r2)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r7 = com.umeng.umzid.d.b(r11)     // Catch: java.lang.Throwable -> L5f
            int r8 = r7.length()     // Catch: java.lang.Throwable -> L5f
            if (r8 <= 0) goto L70
            goto L72
        L70:
            java.lang.String r7 = "https://utoken.umeng.com"
        L72:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5f
            r8.<init>()     // Catch: java.lang.Throwable -> L5f
            r8.append(r7)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r7 = "/anti/postZdata"
            r8.append(r7)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r7 = r8.toString()     // Catch: java.lang.Throwable -> L5f
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L5f
            java.lang.String r2 = com.umeng.umzid.a.a(r7, r2)     // Catch: java.lang.Throwable -> L5f
            boolean r7 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L5f
            if (r7 != 0) goto Ld4
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L5f
            r7.<init>(r2)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r2 = "suc"
            boolean r2 = r7.optBoolean(r2)     // Catch: java.lang.Throwable -> L5f
            if (r2 != r0) goto Ld4
            com.umeng.umzid.d.f(r11, r4)     // Catch: java.lang.Throwable -> L5f
            com.umeng.umzid.d.a(r11, r5)     // Catch: java.lang.Throwable -> L5f
            com.umeng.umzid.d.b(r11, r6)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r0 = "aaid"
            java.lang.String r1 = r7.optString(r0)     // Catch: java.lang.Throwable -> L5f
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L5f
            if (r0 != 0) goto Lb6
            com.umeng.umzid.d.e(r11, r1)     // Catch: java.lang.Throwable -> L5f
        Lb6:
            java.lang.String r0 = "uabc"
            java.lang.String r0 = r7.optString(r0)     // Catch: java.lang.Throwable -> L5f
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L5f
            if (r2 != 0) goto Lc5
            com.umeng.umzid.d.d(r11, r0)     // Catch: java.lang.Throwable -> L5f
        Lc5:
            java.lang.String r0 = "resetToken"
            java.lang.String r0 = r7.optString(r0)     // Catch: java.lang.Throwable -> L5f
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L5f
            if (r2 != 0) goto Ld4
            com.umeng.umzid.d.c(r11, r0)     // Catch: java.lang.Throwable -> L5f
        Ld4:
            r10.a(r11)     // Catch: java.lang.Throwable -> L5f
            goto Ldb
        Ld8:
            r11.printStackTrace()     // Catch: java.lang.Throwable -> Lde
        Ldb:
            r10.f11567a = r3
        Ldd:
            return r1
        Lde:
            r11 = move-exception
            r10.f11567a = r3
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.umzid.ZIDManager.a(com.umeng.umzid.ZIDManager, android.content.Context):java.lang.String");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(40:0|1|(5:88|89|(2:96|97)|91|(37:93|4|5|6|7|8|(2:10|(30:14|15|16|17|18|19|(3:69|70|(5:72|73|(2:76|74)|77|78))|21|(1:23)(1:68)|24|(1:26)(1:67)|27|28|29|30|31|32|33|34|35|36|(1:40)|41|42|43|44|45|(2:47|(2:51|52))|54|55))|86|15|16|17|18|19|(0)|21|(0)(0)|24|(0)(0)|27|28|29|30|31|32|33|34|35|36|(2:38|40)|41|42|43|44|45|(0)|54|55))|3|4|5|6|7|8|(0)|86|15|16|17|18|19|(0)|21|(0)(0)|24|(0)(0)|27|28|29|30|31|32|33|34|35|36|(0)|41|42|43|44|45|(0)|54|55) */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x016a, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x016b, code lost:
    
        r5.printStackTrace();
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0151, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0152, code lost:
    
        r5.printStackTrace();
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x012e, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x012f, code lost:
    
        r6.printStackTrace();
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x00e3, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0073 A[Catch: all -> 0x0087, TryCatch #4 {all -> 0x0087, blocks: (B:6:0x0063, B:8:0x0069, B:10:0x0073, B:12:0x0080, B:14:0x0084), top: B:5:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0197 A[Catch: all -> 0x01ab, TryCatch #6 {all -> 0x01ab, blocks: (B:43:0x0187, B:45:0x018d, B:47:0x0197, B:49:0x01a4, B:51:0x01a8), top: B:42:0x0187 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject a(android.content.Context r11, org.json.JSONObject r12) {
        /*
            Method dump skipped, instructions count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.umzid.ZIDManager.a(android.content.Context, org.json.JSONObject):org.json.JSONObject");
    }
}
