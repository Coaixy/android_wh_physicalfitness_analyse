package com.xiaomi.push.service;

import android.content.SharedPreferences;
import android.util.Base64;
import com.xiaomi.push.ag;
import com.xiaomi.push.cj;
import com.xiaomi.push.dp;
import com.xiaomi.push.dq;
import com.xiaomi.push.fz;
import java.io.BufferedOutputStream;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ax {

    /* renamed from: a, reason: collision with root package name */
    private static ax f12372a = new ax();

    /* renamed from: a, reason: collision with other field name */
    private static String f987a;

    /* renamed from: a, reason: collision with other field name */
    private ag.b f988a;

    /* renamed from: a, reason: collision with other field name */
    private dp.a f989a;

    /* renamed from: a, reason: collision with other field name */
    private List<a> f990a = new ArrayList();

    public static abstract class a {
        public void a(dp.a aVar) {
        }

        public void a(dq.b bVar) {
        }
    }

    private ax() {
    }

    private void b() {
        if (this.f989a == null) {
            d();
        }
    }

    private void c() {
        if (this.f988a != null) {
            return;
        }
        ag.b bVar = new ag.b() { // from class: com.xiaomi.push.service.ax.1

            /* renamed from: a, reason: collision with other field name */
            boolean f991a = false;

            @Override // com.xiaomi.push.ag.b
            public void b() {
                try {
                    dp.a a2 = dp.a.a(Base64.decode(cj.a(com.xiaomi.push.s.m720a(), "https://resolver.msg.xiaomi.net/psc/?t=a", (List<com.xiaomi.push.au>) null), 10));
                    if (a2 != null) {
                        ax.this.f989a = a2;
                        this.f991a = true;
                        ax.this.e();
                    }
                } catch (Exception e) {
                    com.xiaomi.channel.commonutils.logger.b.m131a("fetch config failure: " + e.getMessage());
                }
            }

            @Override // com.xiaomi.push.ag.b
            /* renamed from: c */
            public void mo348c() {
                a[] aVarArr;
                ax.this.f988a = null;
                if (this.f991a) {
                    synchronized (ax.this) {
                        aVarArr = (a[]) ax.this.f990a.toArray(new a[ax.this.f990a.size()]);
                    }
                    for (a aVar : aVarArr) {
                        aVar.a(ax.this.f989a);
                    }
                }
            }
        };
        this.f988a = bVar;
        fz.a(bVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void d() {
        /*
            r4 = this;
            r0 = 0
            android.content.Context r1 = com.xiaomi.push.s.m720a()     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L29
            java.lang.String r2 = "XMCloudCfg"
            java.io.FileInputStream r1 = r1.openFileInput(r2)     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L29
            java.io.BufferedInputStream r2 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L29
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L29
            com.xiaomi.push.b r0 = com.xiaomi.push.b.a(r2)     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            com.xiaomi.push.dp$a r0 = com.xiaomi.push.dp.a.b(r0)     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            r4.f989a = r0     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            r2.close()     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
        L1d:
            com.xiaomi.push.x.a(r2)
            goto L42
        L21:
            r0 = move-exception
            goto L4e
        L23:
            r0 = move-exception
            goto L2c
        L25:
            r1 = move-exception
            r2 = r0
            r0 = r1
            goto L4e
        L29:
            r1 = move-exception
            r2 = r0
            r0 = r1
        L2c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L21
            java.lang.String r3 = "load config failure: "
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L21
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L21
            r1.append(r0)     // Catch: java.lang.Throwable -> L21
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L21
            com.xiaomi.channel.commonutils.logger.b.m131a(r0)     // Catch: java.lang.Throwable -> L21
            goto L1d
        L42:
            com.xiaomi.push.dp$a r0 = r4.f989a
            if (r0 != 0) goto L4d
            com.xiaomi.push.dp$a r0 = new com.xiaomi.push.dp$a
            r0.<init>()
            r4.f989a = r0
        L4d:
            return
        L4e:
            com.xiaomi.push.x.a(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.ax.d():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        try {
            if (this.f989a != null) {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(com.xiaomi.push.s.m720a().openFileOutput("XMCloudCfg", 0));
                com.xiaomi.push.c a2 = com.xiaomi.push.c.a(bufferedOutputStream);
                this.f989a.a(a2);
                a2.m279a();
                bufferedOutputStream.close();
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m131a("save config failure: " + e.getMessage());
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public int m792a() {
        b();
        dp.a aVar = this.f989a;
        if (aVar != null) {
            return aVar.c();
        }
        return 0;
    }

    /* renamed from: a, reason: collision with other method in class */
    public dp.a m793a() {
        b();
        return this.f989a;
    }

    public static ax a() {
        return f12372a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static synchronized String m789a() {
        String str;
        synchronized (ax.class) {
            try {
                if (f987a == null) {
                    SharedPreferences sharedPreferences = com.xiaomi.push.s.m720a().getSharedPreferences("XMPushServiceConfig", 0);
                    String string = sharedPreferences.getString("DeviceUUID", null);
                    f987a = string;
                    if (string == null) {
                        String a2 = com.xiaomi.push.i.a(com.xiaomi.push.s.m720a(), false);
                        f987a = a2;
                        if (a2 != null) {
                            sharedPreferences.edit().putString("DeviceUUID", f987a).commit();
                        }
                    }
                }
                str = f987a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized void m794a() {
        this.f990a.clear();
    }

    public void a(dq.b bVar) {
        a[] aVarArr;
        if (bVar.m383d() && bVar.d() > m792a()) {
            c();
        }
        synchronized (this) {
            List<a> list = this.f990a;
            aVarArr = (a[]) list.toArray(new a[list.size()]);
        }
        for (a aVar : aVarArr) {
            aVar.a(bVar);
        }
    }

    public synchronized void a(a aVar) {
        this.f990a.add(aVar);
    }
}
