package com.igexin.assist.sdk;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.heytap.msp.push.HeytapPushManager;
import com.igexin.assist.control.AbstractPushManager;
import com.igexin.assist.util.AssistUtils;
import com.igexin.c.a.c.a.d;
import com.igexin.push.core.e;
import com.igexin.push.core.e.f;
import com.igexin.push.g.o;
import com.meizu.cloud.pushsdk.PushManager;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final String f5929a = "AssistMangerFactory";
    private static final String c = "com.igexin.assist.control.fcm.ManufacturePushManager";
    private static a d;
    private static final String[] e = {"com.igexin.assist.control.xiaomi.MiuiPushManager", "com.igexin.assist.control.meizu.FlymePushManager", "com.igexin.assist.control.huawei.HmsPushManager", "com.igexin.assist.control.oppo.OppoPushManager", "com.igexin.assist.control.vivo.VivoPushManager", "com.igexin.assist.control.st.SmartisanPushManager", "com.igexin.assist.control.fcm.FcmPushManager"};
    public AbstractPushManager b;

    private void b(Context context) {
        AbstractPushManager abstractPushManager = this.b;
        if (abstractPushManager != null && abstractPushManager.isSupport()) {
            if (this.b.getBrandCode().equals("3")) {
                try {
                    Class.forName("com.xiaomi.mipush.sdk.MiPushClient").getDeclaredMethod("clearNotification", Context.class).invoke(null, context);
                } catch (Throwable th) {
                    com.igexin.c.a.c.a.a(th);
                    com.igexin.c.a.c.a.a("AssistMangerFactory | cancelAllAssistNotification() err " + th.toString(), new Object[0]);
                }
                com.igexin.c.a.c.a.b(f5929a, " cancelAllAssistNotification() XM ");
                return;
            }
            if (this.b.getBrandCode().equals("4")) {
                try {
                    PushManager.class.getDeclaredMethod("clearNotification", Context.class).invoke(null, context);
                } catch (Throwable th2) {
                    com.igexin.c.a.c.a.a(th2);
                    com.igexin.c.a.c.a.a("AssistMangerFactory | cancelAllAssistNotification() err " + th2.toString(), new Object[0]);
                }
                com.igexin.c.a.c.a.b(f5929a, " cancelAllAssistNotification() MZ ");
            }
        }
    }

    private static void c(Context context) {
        try {
            Class.forName("com.xiaomi.mipush.sdk.MiPushClient").getDeclaredMethod("clearNotification", Context.class).invoke(null, context);
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
            com.igexin.c.a.c.a.a("AssistMangerFactory | cancelAllAssistNotification() err " + th.toString(), new Object[0]);
        }
        com.igexin.c.a.c.a.b(f5929a, " cancelAllAssistNotification() XM ");
    }

    private static void d() {
        for (String str : e) {
            try {
                Class.forName(str);
                d.a().a("UnSupport plugin [" + str + "]. Please change plugin to 3.0.");
                return;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    private String e() {
        AbstractPushManager abstractPushManager = this.b;
        return abstractPushManager == null ? "" : abstractPushManager.getBrandCode();
    }

    private String f() {
        Object invoke;
        AbstractPushManager abstractPushManager = this.b;
        String str = "";
        if (abstractPushManager == null) {
            return "";
        }
        String name = abstractPushManager.getClass().getName();
        try {
            if (!name.contains("fcm")) {
                if (name.contains("xiaomi")) {
                    Field declaredField = this.b.getClass().getDeclaredField("XIAOMI_VERSION");
                    boolean isAccessible = declaredField.isAccessible();
                    declaredField.setAccessible(true);
                    String str2 = (String) declaredField.get(this.b.getClass());
                    try {
                        declaredField.setAccessible(isAccessible);
                        return str2;
                    } catch (Throwable th) {
                        th = th;
                        str = str2;
                        com.igexin.c.a.c.a.a(th);
                        return str;
                    }
                }
                if (name.contains(AssistUtils.BRAND_HW)) {
                    return ((String) o.b(e.l).metaData.get("com.huawei.hms.client.service.name:push")).split(":")[1];
                }
                if (name.contains(AssistUtils.BRAND_OPPO)) {
                    invoke = HeytapPushManager.class.getDeclaredMethod("getSDKVersionName", null).invoke(HeytapPushManager.class, null);
                } else if (name.contains(AssistUtils.BRAND_STP)) {
                    invoke = com.gtups.sdk.PushManager.class.getDeclaredMethod("getVersion", Context.class).invoke(com.gtups.sdk.PushManager.class.getDeclaredMethod("getInstance", null).invoke(com.gtups.sdk.PushManager.class, null), e.l);
                } else {
                    if (name.contains(AssistUtils.BRAND_VIVO)) {
                        ApplicationInfo b = o.b(e.l);
                        StringBuilder sb = new StringBuilder();
                        sb.append(b.metaData.getInt("sdk_version_vivo"));
                        return sb.toString();
                    }
                    if (name.contains(AssistUtils.BRAND_MZ)) {
                        for (Field field : PushManager.class.getDeclaredFields()) {
                            if (Modifier.isFinal(field.getModifiers()) && "TAG".equals(field.getName())) {
                                str = (String) field.get(null);
                            }
                        }
                    }
                }
                return (String) invoke;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return str;
    }

    public final AbstractPushManager a(Context context) {
        String lowerCase = AssistUtils.getDeviceBrand().toLowerCase();
        if (com.igexin.push.config.d.M.contains(lowerCase)) {
            com.igexin.c.a.c.a.a("AssistMangerFactory|getPushManager = null, setToken = false", new Object[0]);
            f.a().b("false");
            return null;
        }
        try {
            this.b = (AbstractPushManager) Class.forName("com.igexin.assist.control." + lowerCase + ".ManufacturePushManager").getConstructor(Context.class).newInstance(context);
        } catch (Throwable th) {
            d.a().a(lowerCase + " PushManager = null " + th.toString());
        }
        if (this.b == null) {
            try {
                com.igexin.c.a.c.a.a("AssistMangerFactory|try init fcm push", new Object[0]);
                AbstractPushManager abstractPushManager = (AbstractPushManager) Class.forName(c).getConstructor(Context.class).newInstance(context);
                this.b = abstractPushManager;
                if (!abstractPushManager.isSupport()) {
                    this.b = null;
                }
            } catch (Throwable th2) {
                d.a().a(lowerCase + " Fcm PushManager = null");
                StringBuilder sb = new StringBuilder("|Fcm ManufacturePushManager = null ");
                sb.append(th2.toString());
                com.igexin.c.a.c.a.b(f5929a, sb.toString());
                if (!e.b().booleanValue()) {
                    f.a().b("false");
                }
                if (th2 instanceof ClassNotFoundException) {
                    d();
                }
            }
        }
        if (this.b == null && !e.b().booleanValue()) {
            f.a().b("false");
        }
        StringBuilder sb2 = new StringBuilder("AssistMangerFactory|ManufacturePushManager is null = ");
        sb2.append(this.b == null);
        com.igexin.c.a.c.a.a(sb2.toString(), new Object[0]);
        return this.b;
    }

    public static a a() {
        if (d == null) {
            synchronized (AbstractPushManager.class) {
                try {
                    if (d == null) {
                        d = new a();
                    }
                } finally {
                }
            }
        }
        return d;
    }

    private static void d(Context context) {
        try {
            PushManager.class.getDeclaredMethod("clearNotification", Context.class).invoke(null, context);
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
            com.igexin.c.a.c.a.a("AssistMangerFactory | cancelAllAssistNotification() err " + th.toString(), new Object[0]);
        }
        com.igexin.c.a.c.a.b(f5929a, " cancelAllAssistNotification() MZ ");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:6|7|(2:9|10)|11|12|13|14) */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004c, code lost:
    
        com.igexin.c.a.c.a.a(com.igexin.assist.sdk.a.f5929a, r0.getMessage());
        r0 = f();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String[] b() {
        /*
            r4 = this;
            com.igexin.assist.control.AbstractPushManager r0 = r4.b
            java.lang.String r1 = ""
            if (r0 != 0) goto Lb
            java.lang.String[] r0 = new java.lang.String[]{r1, r1}
            return r0
        Lb:
            java.lang.Class r0 = r0.getClass()     // Catch: java.lang.Throwable -> L30
            java.lang.String r2 = "PLUGIN_VERSION"
            java.lang.reflect.Field r0 = r0.getDeclaredField(r2)     // Catch: java.lang.Throwable -> L30
            boolean r2 = r0.isAccessible()     // Catch: java.lang.Throwable -> L30
            r3 = 1
            r0.setAccessible(r3)     // Catch: java.lang.Throwable -> L30
            com.igexin.assist.control.AbstractPushManager r3 = r4.b     // Catch: java.lang.Throwable -> L30
            java.lang.Class r3 = r3.getClass()     // Catch: java.lang.Throwable -> L30
            java.lang.Object r3 = r0.get(r3)     // Catch: java.lang.Throwable -> L30
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L30
            r0.setAccessible(r2)     // Catch: java.lang.Throwable -> L2d
            goto L35
        L2d:
            r0 = move-exception
            r1 = r3
            goto L31
        L30:
            r0 = move-exception
        L31:
            com.igexin.c.a.c.a.a(r0)
            r3 = r1
        L35:
            com.igexin.assist.control.AbstractPushManager r0 = r4.b     // Catch: java.lang.Throwable -> L4b
            java.lang.Class r0 = r0.getClass()     // Catch: java.lang.Throwable -> L4b
            java.lang.String r1 = "getBrandSdkVersion"
            r2 = 0
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r1, r2)     // Catch: java.lang.Throwable -> L4b
            com.igexin.assist.control.AbstractPushManager r1 = r4.b     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r0 = r0.invoke(r1, r2)     // Catch: java.lang.Throwable -> L4b
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L4b
            goto L59
        L4b:
            r0 = move-exception
            java.lang.String r1 = "AssistMangerFactory"
            java.lang.String r0 = r0.getMessage()
            com.igexin.c.a.c.a.a(r1, r0)
            java.lang.String r0 = r4.f()
        L59:
            java.lang.String[] r0 = new java.lang.String[]{r3, r0}
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.igexin.assist.sdk.a.b():java.lang.String[]");
    }

    public final boolean c() {
        AbstractPushManager abstractPushManager;
        if (com.igexin.push.config.d.M.contains(AssistUtils.getDeviceBrand().toLowerCase()) || (abstractPushManager = this.b) == null) {
            return false;
        }
        return abstractPushManager.isSupport();
    }
}
