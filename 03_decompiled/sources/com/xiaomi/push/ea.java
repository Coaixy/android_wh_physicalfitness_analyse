package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.push.service.XMJobService;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ea {

    /* renamed from: a, reason: collision with other field name */
    private static a f389a;

    /* renamed from: a, reason: collision with other field name */
    private static final String f390a = XMJobService.class.getCanonicalName();

    /* renamed from: a, reason: collision with root package name */
    private static int f12165a = 0;

    public interface a {
        void a();

        void a(boolean z);

        /* renamed from: a, reason: collision with other method in class */
        boolean mo457a();
    }

    public static synchronized void a() {
        synchronized (ea.class) {
            if (f389a == null) {
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.m131a("[Alarm] stop alarm.");
            f389a.a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0059, code lost:
    
        if (r6.equals(com.xiaomi.push.s.a(r9, r5.name).getSuperclass().getCanonicalName()) != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(android.content.Context r9) {
        /*
            java.lang.String r0 = "android.permission.BIND_JOB_SERVICE"
            android.content.Context r9 = r9.getApplicationContext()
            java.lang.String r1 = r9.getPackageName()
            java.lang.String r2 = "com.xiaomi.xmsf"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L1a
            com.xiaomi.push.eb r0 = new com.xiaomi.push.eb
            r0.<init>(r9)
        L17:
            com.xiaomi.push.ea.f389a = r0
            return
        L1a:
            android.content.pm.PackageManager r1 = r9.getPackageManager()
            r2 = 0
            java.lang.String r3 = r9.getPackageName()     // Catch: java.lang.Exception -> L7a
            r4 = 4
            android.content.pm.PackageInfo r1 = r1.getPackageInfo(r3, r4)     // Catch: java.lang.Exception -> L7a
            android.content.pm.ServiceInfo[] r1 = r1.services     // Catch: java.lang.Exception -> L7a
            if (r1 == 0) goto L7c
            int r3 = r1.length     // Catch: java.lang.Exception -> L7a
            r4 = r2
        L2e:
            if (r2 >= r3) goto L5f
            r5 = r1[r2]     // Catch: java.lang.Exception -> L61
            java.lang.String r6 = r5.permission     // Catch: java.lang.Exception -> L61
            boolean r6 = r0.equals(r6)     // Catch: java.lang.Exception -> L61
            r7 = 1
            if (r6 == 0) goto L64
            java.lang.String r6 = com.xiaomi.push.ea.f390a     // Catch: java.lang.Exception -> L61
            java.lang.String r8 = r5.name     // Catch: java.lang.Exception -> L61
            boolean r8 = r6.equals(r8)     // Catch: java.lang.Exception -> L61
            if (r8 == 0) goto L47
        L45:
            r4 = r7
            goto L5c
        L47:
            java.lang.String r8 = r5.name     // Catch: java.lang.Exception -> L5c
            java.lang.Class r8 = com.xiaomi.push.s.a(r9, r8)     // Catch: java.lang.Exception -> L5c
            java.lang.Class r8 = r8.getSuperclass()     // Catch: java.lang.Exception -> L5c
            java.lang.String r8 = r8.getCanonicalName()     // Catch: java.lang.Exception -> L5c
            boolean r6 = r6.equals(r8)     // Catch: java.lang.Exception -> L5c
            if (r6 == 0) goto L5c
            goto L45
        L5c:
            if (r4 == r7) goto L5f
            goto L64
        L5f:
            r2 = r4
            goto L7c
        L61:
            r0 = move-exception
            r2 = r4
            goto L7e
        L64:
            java.lang.String r6 = com.xiaomi.push.ea.f390a     // Catch: java.lang.Exception -> L61
            java.lang.String r8 = r5.name     // Catch: java.lang.Exception -> L61
            boolean r6 = r6.equals(r8)     // Catch: java.lang.Exception -> L61
            if (r6 == 0) goto L77
            java.lang.String r5 = r5.permission     // Catch: java.lang.Exception -> L61
            boolean r5 = r0.equals(r5)     // Catch: java.lang.Exception -> L61
            if (r5 == 0) goto L77
            goto L94
        L77:
            int r2 = r2 + 1
            goto L2e
        L7a:
            r0 = move-exception
            goto L7e
        L7c:
            r7 = r2
            goto L94
        L7e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "check service err : "
            r1.<init>(r3)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.xiaomi.channel.commonutils.logger.b.m131a(r0)
            goto L7c
        L94:
            if (r7 != 0) goto Lb8
            boolean r0 = com.xiaomi.push.s.m723a(r9)
            if (r0 != 0) goto L9d
            goto Lb8
        L9d:
            java.lang.RuntimeException r9 = new java.lang.RuntimeException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Should export service: "
            r0.<init>(r1)
            java.lang.String r1 = com.xiaomi.push.ea.f390a
            r0.append(r1)
            java.lang.String r1 = " with permission android.permission.BIND_JOB_SERVICE in AndroidManifest.xml file"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r9.<init>(r0)
            throw r9
        Lb8:
            com.xiaomi.push.eb r0 = new com.xiaomi.push.eb
            r0.<init>(r9)
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.ea.a(android.content.Context):void");
    }

    public static synchronized void a(Context context, int i) {
        synchronized (ea.class) {
            try {
                int i2 = f12165a;
                if (!"com.xiaomi.xmsf".equals(context.getPackageName())) {
                    if (i == 2) {
                        f12165a = 2;
                    } else {
                        f12165a = 0;
                    }
                }
                int i3 = f12165a;
                if (i2 != i3 && i3 == 2) {
                    a();
                    f389a = new ed(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized void a(boolean z) {
        synchronized (ea.class) {
            if (f389a == null) {
                com.xiaomi.channel.commonutils.logger.b.m131a("timer is not initialized");
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.m131a("[Alarm] register alarm. (" + z + ")");
            f389a.a(z);
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static synchronized boolean m456a() {
        synchronized (ea.class) {
            a aVar = f389a;
            if (aVar == null) {
                return false;
            }
            return aVar.mo457a();
        }
    }
}
