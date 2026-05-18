package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.xiaomi.push.gg;
import com.xiaomi.push.gk;
import com.xiaomi.push.gt;
import com.xiaomi.push.hf;
import com.xiaomi.push.service.az;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class MiTinyDataClient {
    public static final String PENDING_REASON_APPID = "com.xiaomi.xmpushsdk.tinydataPending.appId";
    public static final String PENDING_REASON_CHANNEL = "com.xiaomi.xmpushsdk.tinydataPending.channel";
    public static final String PENDING_REASON_INIT = "com.xiaomi.xmpushsdk.tinydataPending.init";

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static volatile a f11798a;

        /* renamed from: a, reason: collision with other field name */
        private Context f58a;

        /* renamed from: a, reason: collision with other field name */
        private Boolean f60a;

        /* renamed from: a, reason: collision with other field name */
        private String f61a;

        /* renamed from: a, reason: collision with other field name */
        private C1164a f59a = new C1164a();

        /* renamed from: a, reason: collision with other field name */
        private final ArrayList<gk> f62a = new ArrayList<>();

        /* renamed from: com.xiaomi.mipush.sdk.MiTinyDataClient$a$a, reason: collision with other inner class name */
        public class C1164a {

            /* renamed from: a, reason: collision with other field name */
            private ScheduledFuture<?> f65a;

            /* renamed from: a, reason: collision with other field name */
            private ScheduledThreadPoolExecutor f66a = new ScheduledThreadPoolExecutor(1);

            /* renamed from: a, reason: collision with other field name */
            public final ArrayList<gk> f64a = new ArrayList<>();

            /* renamed from: a, reason: collision with other field name */
            private final Runnable f63a = new Runnable() { // from class: com.xiaomi.mipush.sdk.MiTinyDataClient.a.a.2
                @Override // java.lang.Runnable
                public void run() {
                    if (C1164a.this.f64a.size() != 0) {
                        C1164a.this.b();
                    } else if (C1164a.this.f65a != null) {
                        C1164a.this.f65a.cancel(false);
                        C1164a.this.f65a = null;
                    }
                }
            };

            public C1164a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void b() {
                gk remove = this.f64a.remove(0);
                for (hf hfVar : az.a(Arrays.asList(remove), a.this.f58a.getPackageName(), b.m158a(a.this.f58a).m159a(), 30720)) {
                    com.xiaomi.channel.commonutils.logger.b.c("MiTinyDataClient Send item by PushServiceClient.sendMessage(XmActionNotification)." + remove.d());
                    u.a(a.this.f58a).a((u) hfVar, gg.Notification, true, (gt) null);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void a() {
                if (this.f65a == null) {
                    this.f65a = this.f66a.scheduleAtFixedRate(this.f63a, 1000L, 1000L, TimeUnit.MILLISECONDS);
                }
            }

            public void a(final gk gkVar) {
                this.f66a.execute(new Runnable() { // from class: com.xiaomi.mipush.sdk.MiTinyDataClient.a.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C1164a.this.f64a.add(gkVar);
                        C1164a.this.a();
                    }
                });
            }
        }

        public void b(String str) {
            com.xiaomi.channel.commonutils.logger.b.c("MiTinyDataClient.processPendingList(" + str + ")");
            ArrayList arrayList = new ArrayList();
            synchronized (this.f62a) {
                arrayList.addAll(this.f62a);
                this.f62a.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m152a((gk) it.next());
            }
        }

        public static a a() {
            if (f11798a == null) {
                synchronized (a.class) {
                    try {
                        if (f11798a == null) {
                            f11798a = new a();
                        }
                    } finally {
                    }
                }
            }
            return f11798a;
        }

        private boolean b(Context context) {
            return b.m158a(context).m159a() == null && !a(this.f58a);
        }

        private boolean b(gk gkVar) {
            if (az.a(gkVar, false)) {
                return false;
            }
            if (!this.f60a.booleanValue()) {
                this.f59a.a(gkVar);
                return true;
            }
            com.xiaomi.channel.commonutils.logger.b.c("MiTinyDataClient Send item by PushServiceClient.sendTinyData(ClientUploadDataItem)." + gkVar.d());
            u.a(this.f58a).a(gkVar);
            return true;
        }

        /* renamed from: a, reason: collision with other method in class */
        public void m150a(Context context) {
            if (context == null) {
                com.xiaomi.channel.commonutils.logger.b.m131a("context is null, MiTinyDataClientImp.init() failed.");
                return;
            }
            this.f58a = context;
            this.f60a = Boolean.valueOf(a(context));
            b(MiTinyDataClient.PENDING_REASON_INIT);
        }

        private void a(gk gkVar) {
            synchronized (this.f62a) {
                try {
                    if (!this.f62a.contains(gkVar)) {
                        this.f62a.add(gkVar);
                        if (this.f62a.size() > 100) {
                            this.f62a.remove(0);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public synchronized void a(String str) {
            if (TextUtils.isEmpty(str)) {
                com.xiaomi.channel.commonutils.logger.b.m131a("channel is null, MiTinyDataClientImp.setChannel(String) failed.");
            } else {
                this.f61a = str;
                b(MiTinyDataClient.PENDING_REASON_CHANNEL);
            }
        }

        /* renamed from: a, reason: collision with other method in class */
        public boolean m151a() {
            return this.f58a != null;
        }

        private boolean a(Context context) {
            if (!u.a(context).m203a()) {
                return true;
            }
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4);
                if (packageInfo == null) {
                    return false;
                }
                return packageInfo.versionCode >= 108;
            } catch (Exception unused) {
                return false;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:42:0x009f, code lost:
        
            r0 = "MiTinyDataClient Pending " + r6.b() + " reason is com.xiaomi.xmpushsdk.tinydataPending.channel";
         */
        /* renamed from: a, reason: collision with other method in class */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public synchronized boolean m152a(com.xiaomi.push.gk r6) {
            /*
                r5 = this;
                monitor-enter(r5)
                r0 = 0
                if (r6 != 0) goto L6
                monitor-exit(r5)
                return r0
            L6:
                r1 = 1
                boolean r2 = com.xiaomi.push.service.az.a(r6, r1)     // Catch: java.lang.Throwable -> L23
                if (r2 == 0) goto Lf
                monitor-exit(r5)
                return r0
            Lf:
                java.lang.String r2 = r6.m545a()     // Catch: java.lang.Throwable -> L23
                boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L23
                if (r2 == 0) goto L26
                java.lang.String r2 = r5.f61a     // Catch: java.lang.Throwable -> L23
                boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L23
                if (r2 == 0) goto L26
                r2 = r1
                goto L27
            L23:
                r6 = move-exception
                goto Lf3
            L26:
                r2 = r0
            L27:
                boolean r3 = r5.m151a()     // Catch: java.lang.Throwable -> L23
                r3 = r3 ^ r1
                android.content.Context r4 = r5.f58a     // Catch: java.lang.Throwable -> L23
                if (r4 == 0) goto L36
                boolean r4 = r5.b(r4)     // Catch: java.lang.Throwable -> L23
                if (r4 == 0) goto L37
            L36:
                r0 = r1
            L37:
                if (r3 != 0) goto L9d
                if (r2 != 0) goto L9d
                if (r0 == 0) goto L3e
                goto L9d
            L3e:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L23
                java.lang.String r1 = "MiTinyDataClient Send item immediately."
                r0.<init>(r1)     // Catch: java.lang.Throwable -> L23
                java.lang.String r1 = r6.d()     // Catch: java.lang.Throwable -> L23
                r0.append(r1)     // Catch: java.lang.Throwable -> L23
                java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L23
                com.xiaomi.channel.commonutils.logger.b.c(r0)     // Catch: java.lang.Throwable -> L23
                java.lang.String r0 = r6.d()     // Catch: java.lang.Throwable -> L23
                boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L23
                if (r0 == 0) goto L64
                java.lang.String r0 = com.xiaomi.push.service.aj.a()     // Catch: java.lang.Throwable -> L23
                r6.f(r0)     // Catch: java.lang.Throwable -> L23
            L64:
                java.lang.String r0 = r6.m545a()     // Catch: java.lang.Throwable -> L23
                boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L23
                if (r0 == 0) goto L73
                java.lang.String r0 = r5.f61a     // Catch: java.lang.Throwable -> L23
                r6.a(r0)     // Catch: java.lang.Throwable -> L23
            L73:
                java.lang.String r0 = r6.c()     // Catch: java.lang.Throwable -> L23
                boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L23
                if (r0 == 0) goto L86
                android.content.Context r0 = r5.f58a     // Catch: java.lang.Throwable -> L23
                java.lang.String r0 = r0.getPackageName()     // Catch: java.lang.Throwable -> L23
                r6.e(r0)     // Catch: java.lang.Throwable -> L23
            L86:
                long r0 = r6.a()     // Catch: java.lang.Throwable -> L23
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 > 0) goto L97
                long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L23
                r6.b(r0)     // Catch: java.lang.Throwable -> L23
            L97:
                boolean r6 = r5.b(r6)     // Catch: java.lang.Throwable -> L23
                monitor-exit(r5)
                return r6
            L9d:
                if (r2 == 0) goto Lba
                java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L23
                java.lang.String r2 = "MiTinyDataClient Pending "
                r0.<init>(r2)     // Catch: java.lang.Throwable -> L23
                java.lang.String r2 = r6.b()     // Catch: java.lang.Throwable -> L23
                r0.append(r2)     // Catch: java.lang.Throwable -> L23
                java.lang.String r2 = " reason is com.xiaomi.xmpushsdk.tinydataPending.channel"
                r0.append(r2)     // Catch: java.lang.Throwable -> L23
                java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L23
            Lb6:
                com.xiaomi.channel.commonutils.logger.b.c(r0)     // Catch: java.lang.Throwable -> L23
                goto Lee
            Lba:
                if (r3 == 0) goto Ld4
                java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L23
                java.lang.String r2 = "MiTinyDataClient Pending "
                r0.<init>(r2)     // Catch: java.lang.Throwable -> L23
                java.lang.String r2 = r6.b()     // Catch: java.lang.Throwable -> L23
                r0.append(r2)     // Catch: java.lang.Throwable -> L23
                java.lang.String r2 = " reason is com.xiaomi.xmpushsdk.tinydataPending.init"
                r0.append(r2)     // Catch: java.lang.Throwable -> L23
                java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L23
                goto Lb6
            Ld4:
                if (r0 == 0) goto Lee
                java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L23
                java.lang.String r2 = "MiTinyDataClient Pending "
                r0.<init>(r2)     // Catch: java.lang.Throwable -> L23
                java.lang.String r2 = r6.b()     // Catch: java.lang.Throwable -> L23
                r0.append(r2)     // Catch: java.lang.Throwable -> L23
                java.lang.String r2 = " reason is com.xiaomi.xmpushsdk.tinydataPending.appId"
                r0.append(r2)     // Catch: java.lang.Throwable -> L23
                java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L23
                goto Lb6
            Lee:
                r5.a(r6)     // Catch: java.lang.Throwable -> L23
                monitor-exit(r5)
                return r1
            Lf3:
                monitor-exit(r5)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.mipush.sdk.MiTinyDataClient.a.m152a(com.xiaomi.push.gk):boolean");
        }
    }

    public static void init(Context context, String str) {
        if (context == null) {
            com.xiaomi.channel.commonutils.logger.b.m131a("context is null, MiTinyDataClient.init(Context, String) failed.");
            return;
        }
        a.a().m150a(context);
        if (TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.m131a("channel is null or empty, MiTinyDataClient.init(Context, String) failed.");
        } else {
            a.a().a(str);
        }
    }

    public static boolean upload(Context context, gk gkVar) {
        com.xiaomi.channel.commonutils.logger.b.c("MiTinyDataClient.upload " + gkVar.d());
        if (!a.a().m151a()) {
            a.a().m150a(context);
        }
        return a.a().m152a(gkVar);
    }

    public static boolean upload(Context context, String str, String str2, long j, String str3) {
        gk gkVar = new gk();
        gkVar.d(str);
        gkVar.c(str2);
        gkVar.a(j);
        gkVar.b(str3);
        gkVar.a(true);
        gkVar.a("push_sdk_channel");
        return upload(context, gkVar);
    }

    public static boolean upload(String str, String str2, long j, String str3) {
        gk gkVar = new gk();
        gkVar.d(str);
        gkVar.c(str2);
        gkVar.a(j);
        gkVar.b(str3);
        return a.a().m152a(gkVar);
    }
}
