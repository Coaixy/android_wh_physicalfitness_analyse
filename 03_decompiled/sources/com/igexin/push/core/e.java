package com.igexin.push.core;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.hms.framework.common.ContainerUtils;
import com.igexin.push.config.SDKUrlConfig;
import com.igexin.push.extension.mod.PushTaskBean;
import com.igexin.push.g.o;
import com.igexin.push.g.q;
import com.igexin.sdk.main.SdkInitSwitch;
import com.igexin.sdk.main.SdkPushSwitch;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class e {
    public static String A = null;
    public static String B = null;
    public static String C = null;
    public static String D = null;
    public static String E = null;
    public static String F = null;
    public static String G = null;
    public static String H = null;
    public static String I = null;
    public static String K = null;
    public static String L = null;
    public static String M = null;
    public static String Z = null;

    /* renamed from: a, reason: collision with root package name */
    public static String f6143a = "";
    public static int aA = 0;
    public static byte[] aB = null;
    public static long aH = 0;
    public static String aN = null;
    private static final String aP = "CoreRuntimeInfo";
    private static Map<String, Integer> aQ = null;
    public static String ac = null;
    public static byte[] ad = null;
    public static boolean ae = false;
    public static boolean af = false;
    public static boolean ag = false;
    public static volatile Map<String, PushTaskBean> ah = null;
    public static Map<String, Integer> ai = null;
    public static Map<String, HashSet<String>> aj = null;
    public static Map<String, Integer> ak = null;
    public static HashMap<String, Long> al = null;
    public static String an = null;
    public static long ao = 0;
    public static String ap = null;
    public static String aq = null;
    public static String ar = null;
    public static String as = null;
    public static String at = null;
    public static String au = null;
    public static long av = 0;
    public static long aw = 0;
    public static volatile long ax = 0;
    public static long ay = 0;
    public static boolean az = false;
    public static String b = "";
    public static long c = 0;
    public static String d = null;
    public static String e = null;
    public static String f = "";
    public static String g = "";
    public static String h = null;
    public static String i = "";
    public static int j;
    public static int k;
    public static Context l;
    public static volatile boolean s;
    public static volatile boolean u;
    public static volatile boolean v;
    public static AtomicBoolean m = new AtomicBoolean(false);
    public static boolean n = true;
    public static HashMap<String, ClassLoader> o = new HashMap<>();
    public static volatile boolean p = true;
    public static volatile boolean q = false;
    public static int r = 0;
    public static boolean t = true;
    public static AtomicBoolean w = new AtomicBoolean(true);
    public static int x = 0;
    public static int y = 0;
    public static long z = 0;
    public static int J = -1;
    public static String N = "";
    public static long O = -1;
    public static long P = -1;
    public static long Q = 0;
    public static long R = 0;
    public static long S = 0;
    public static long T = 0;
    public static long U = 0;
    public static String V = null;
    public static boolean W = false;
    public static long X = 0;
    public static long Y = 0;
    public static long aa = 0;
    public static int ab = 0;
    public static int am = 0;
    public static String aC = null;
    public static int aD = 3600;
    public static boolean aE = false;
    public static long aF = com.heytap.mcssdk.constant.a.n;
    public static long aG = com.heytap.mcssdk.constant.a.n;
    public static String aI = "oppo r9";
    public static int aJ = 200;
    public static String aK = "";
    public static String aL = "";
    private static String aR = "";
    public static boolean aM = false;
    public static String aO = "";

    public static int a(String str) {
        int intValue;
        synchronized (e.class) {
            try {
                if (aQ.get(str) == null) {
                    aQ.put(str, 0);
                }
                intValue = aQ.get(str).intValue() - 1;
                aQ.put(str, Integer.valueOf(intValue));
                if (intValue == 0) {
                    aQ.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return intValue;
    }

    public static Boolean b() {
        return Boolean.valueOf(aR.equals("*"));
    }

    private static void c() {
        if (new SdkInitSwitch(l).isSwitchOn()) {
            com.igexin.push.core.d.d.a().a("i", Boolean.TRUE);
            new SdkInitSwitch(l).delete();
        }
        if (new SdkPushSwitch(l).isSwitchOn()) {
            s = true;
            com.igexin.push.core.d.d.a().a("p", Boolean.TRUE);
            new SdkPushSwitch(l).delete();
        }
    }

    private static String d() {
        return SDKUrlConfig.getConfigServiceUrl();
    }

    private static boolean e() {
        try {
            ApplicationInfo b2 = o.b(l);
            if (b2 == null || b2.metaData == null) {
                return false;
            }
            String a2 = com.igexin.push.g.d.a(b2);
            if (TextUtils.isEmpty(a2)) {
                a2 = b2.metaData.getString(b.b);
            }
            if (TextUtils.isEmpty(a2)) {
                a2 = b2.metaData.getString("GETUI_APPID");
            }
            if (a2 != null) {
                a2 = a2.trim();
            }
            b = b2.metaData.getString(b.d);
            String string = b2.metaData.getString(b.e);
            if (string != null) {
                aR = string;
            }
            try {
                String valueOf = String.valueOf(b2.metaData.get("com.huawei.hms.client.appid"));
                aO = valueOf;
                if (!TextUtils.isEmpty(valueOf) && aO.contains(ContainerUtils.KEY_VALUE_DELIMITER)) {
                    String str = aO;
                    aO = str.substring(str.lastIndexOf(ContainerUtils.KEY_VALUE_DELIMITER) + 1);
                }
            } catch (Throwable th) {
                com.igexin.c.a.c.a.a(th);
            }
            if (TextUtils.isEmpty(a2)) {
                com.igexin.c.a.c.a.a(aP, "getui sdk init error, missing parm ######");
                com.igexin.c.a.c.a.a("CoreRuntimeInfo|getui sdk init error, missing parm #####", new Object[0]);
                return false;
            }
            f6143a = a2;
            f = SDKUrlConfig.getLocation();
            return true;
        } catch (Throwable th2) {
            com.igexin.c.a.c.a.a(th2);
            return false;
        }
    }

    private static void f() {
        if (Build.VERSION.SDK_INT < 29) {
            System.currentTimeMillis();
            D = o.g();
            System.currentTimeMillis();
            E = o.f();
            System.currentTimeMillis();
        }
        F = o.e();
        G = o.d();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0024, code lost:
    
        if (com.igexin.sdk.PushService.class.isAssignableFrom(r2) != false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a() {
        /*
            com.igexin.push.core.ServiceManager.getInstance()
            android.content.Context r0 = com.igexin.push.core.e.l
            java.lang.String r0 = com.igexin.push.core.ServiceManager.d(r0)
            com.igexin.push.core.ServiceManager.getInstance()
            android.content.Context r1 = com.igexin.push.core.e.l
            java.lang.String r1 = com.igexin.push.core.ServiceManager.e(r1)
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L27
            if (r2 != 0) goto L2e
            java.lang.Class r2 = java.lang.Class.forName(r1)     // Catch: java.lang.Throwable -> L27
            java.lang.Class<com.igexin.sdk.PushService> r3 = com.igexin.sdk.PushService.class
            if (r2 == r3) goto L29
            boolean r2 = r3.isAssignableFrom(r2)     // Catch: java.lang.Throwable -> L27
            if (r2 == 0) goto L2e
            goto L29
        L27:
            r2 = move-exception
            goto L2b
        L29:
            r1 = 0
            goto L2e
        L2b:
            com.igexin.c.a.c.a.a(r2)
        L2e:
            java.lang.Class<com.igexin.sdk.GService> r2 = com.igexin.sdk.GService.class
            java.lang.String r2 = r2.getName()
            java.lang.String[] r0 = new java.lang.String[]{r0, r1, r2}
            int r1 = com.igexin.push.config.e.b()
            r2 = 0
        L3d:
            r3 = 3
            if (r2 >= r3) goto L6a
            r3 = r0[r2]
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 != 0) goto L67
            android.content.ComponentName r4 = new android.content.ComponentName     // Catch: java.lang.Throwable -> L63
            android.content.Context r5 = com.igexin.push.core.e.l     // Catch: java.lang.Throwable -> L63
            r4.<init>(r5, r3)     // Catch: java.lang.Throwable -> L63
            android.content.Context r3 = com.igexin.push.core.e.l     // Catch: java.lang.Throwable -> L63
            android.content.pm.PackageManager r3 = r3.getPackageManager()     // Catch: java.lang.Throwable -> L63
            r5 = -1
            r6 = 1
            if (r1 == r5) goto L5e
            if (r1 != r6) goto L5c
            goto L5e
        L5c:
            r5 = 2
            goto L5f
        L5e:
            r5 = r6
        L5f:
            r3.setComponentEnabledSetting(r4, r5, r6)     // Catch: java.lang.Throwable -> L63
            goto L67
        L63:
            r3 = move-exception
            com.igexin.c.a.c.a.a(r3)
        L67:
            int r2 = r2 + 1
            goto L3d
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.igexin.push.core.e.a():void");
    }

    public static ClassLoader b(String str) {
        String str2 = str.split(BundleUtil.UNDERLINE_TAG)[0];
        if (o.containsKey(str2)) {
            return o.get(str2);
        }
        return null;
    }

    public static void a(long j2) {
        z = j2;
        A = com.igexin.c.b.a.b(String.valueOf(j2));
    }

    public static void a(String str, long j2) {
        com.igexin.c.a.c.a.b(str, " set delayTime = ".concat(String.valueOf(j2)));
        O = j2;
    }

    public static boolean a(Context context) {
        l = context;
        g = context.getPackageName();
        i = q.b(context, q.e, "").toString();
        ac = "getui.permission.GetuiService." + g;
        if (!e()) {
            com.igexin.c.a.c.a.a(aP, "parseManifests failed");
            com.igexin.c.a.c.a.a("CoreRuntimeInfo|parseManifests failed", new Object[0]);
            throw new IllegalArgumentException("parseManifests failed");
        }
        ad = com.igexin.c.b.a.b(f6143a + context.getPackageName()).getBytes();
        com.igexin.push.g.k.a();
        com.igexin.push.config.e.a();
        a();
        if (Build.VERSION.SDK_INT < 29) {
            System.currentTimeMillis();
            D = o.g();
            System.currentTimeMillis();
            E = o.f();
            System.currentTimeMillis();
        }
        F = o.e();
        G = o.d();
        n = com.igexin.push.g.c.e();
        ah = new ConcurrentHashMap();
        ai = new ConcurrentHashMap();
        aj = new HashMap();
        ak = new HashMap();
        al = new HashMap<>();
        Charset charset = StandardCharsets.UTF_8;
        com.igexin.push.g.g.c = new String(com.igexin.push.a.j.getBytes(charset), charset);
        s = com.igexin.push.core.d.d.a().b("p");
        aQ = new HashMap();
        az = true;
        com.igexin.c.a.c.a.a("CoreRuntimeInfo|getui sdk init success ##########", new Object[0]);
        if (new SdkInitSwitch(l).isSwitchOn()) {
            com.igexin.push.core.d.d.a().a("i", Boolean.TRUE);
            new SdkInitSwitch(l).delete();
        }
        if (new SdkPushSwitch(l).isSwitchOn()) {
            s = true;
            com.igexin.push.core.d.d.a().a("p", Boolean.TRUE);
            new SdkPushSwitch(l).delete();
        }
        return true;
    }

    public static boolean a(String str, Integer num) {
        synchronized (e.class) {
            try {
                int intValue = num.intValue();
                if (aQ.get(str) == null || (intValue = aQ.get(str).intValue() + num.intValue()) != 0) {
                    aQ.put(str, Integer.valueOf(intValue));
                    return true;
                }
                aQ.remove(str);
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
