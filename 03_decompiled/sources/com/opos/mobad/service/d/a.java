package com.opos.mobad.service.d;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.opos.cmn.ac.AcTools;
import com.opos.cmn.g.a.b;
import com.opos.cmn.i.a;
import com.opos.mobad.ad.e;
import com.opos.mobad.provider.openId.IdModelIdentify;
import com.opos.mobad.provider.openId.OpenIdData;
import defpackage.uj0;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile a f8677a;
    private volatile com.opos.mobad.provider.openId.a b;
    private Context c;
    private com.opos.cmn.i.a i;
    private com.opos.cmn.i.a j;
    private String d = "";
    private String e = "";
    private String f = "";
    private String g = "";
    private int h = 0;
    private boolean k = true;
    private boolean l = true;
    private String m = "";
    private volatile String n = "";
    private volatile boolean o = false;
    private volatile C0965a p = null;
    private AtomicReference<OpenIdData> q = new AtomicReference<>(null);

    /* renamed from: com.opos.mobad.service.d.a$a, reason: collision with other inner class name */
    public static class C0965a {

        /* renamed from: a, reason: collision with root package name */
        public String f8685a;
        public final int b = 1;

        public C0965a(String str) {
            this.f8685a = str;
        }

        public static C0965a a(e eVar) {
            String b = b(eVar);
            if (TextUtils.isEmpty(b)) {
                return null;
            }
            return new C0965a(b);
        }

        private static String b(e eVar) {
            String str;
            if (eVar == null) {
                return null;
            }
            String a2 = eVar.a();
            com.opos.cmn.an.f.a.b("IdentityIdManager", "parse dev id origin:" + a2);
            if (TextUtils.isEmpty(a2)) {
                str = "isNum id null";
            } else {
                String trim = a2.trim();
                if (trim.length() >= 15 && trim.length() <= 17) {
                    if (a(trim)) {
                        return trim;
                    }
                    return null;
                }
                str = "isNum id over max";
            }
            com.opos.cmn.an.f.a.b("IdentityIdManager", str);
            return null;
        }

        private static final boolean a(String str) {
            if (TextUtils.isEmpty(str)) {
                com.opos.cmn.an.f.a.b("IdentityIdManager", "isNum id null");
                return false;
            }
            char[] charArray = str.toCharArray();
            for (int i = 0; i < str.length(); i++) {
                try {
                    if (!Character.isDigit(charArray[i])) {
                        com.opos.cmn.an.f.a.b("IdentityIdManager", "parse dev id invalid ");
                        return false;
                    }
                } catch (Exception e) {
                    com.opos.cmn.an.f.a.a("IdentityIdManager", "parse dev error", (Throwable) e);
                    return false;
                }
            }
            return true;
        }
    }

    private a() {
    }

    public static boolean o() {
        String str = Build.BRAND;
        try {
            if (com.opos.cmn.biz.a.a.c.equalsIgnoreCase(str) || com.opos.cmn.biz.a.a.f7289a.equalsIgnoreCase(str)) {
                return true;
            }
            return com.opos.cmn.biz.a.a.b.equalsIgnoreCase(str);
        } catch (Exception e) {
            com.opos.cmn.an.f.a.b("IdentityIdManager", "isOwnBrand error", e);
            return false;
        }
    }

    private void p() {
        if (this.c == null) {
            return;
        }
        this.j.a();
    }

    private void q() {
        if (TextUtils.isEmpty(this.d) && TextUtils.isEmpty(this.e) && this.c != null) {
            this.i.a();
        }
    }

    private void r() {
        Context context = this.c;
        if (context == null) {
            return;
        }
        if (b.e(context)) {
            com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.service.d.a.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        a aVar = a.this;
                        aVar.k = aVar.a(aVar.c).b();
                    } catch (Exception e) {
                        com.opos.cmn.an.f.a.a("IdentityIdManager", "update status error" + e);
                    }
                }
            });
        } else {
            this.k = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public OpenIdData s() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            if (o()) {
                com.opos.cmn.an.f.a.b("IdentityIdManager", "getOpenId but own brand");
                if (!a(this.c).d()) {
                    com.opos.cmn.an.f.a.b("IdentityIdManager", "getOpenId but not support");
                    return null;
                }
                CountDownLatch countDownLatch = new CountDownLatch(2);
                a(countDownLatch);
                try {
                    countDownLatch.await(3000L, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e) {
                    e = e;
                    com.opos.cmn.an.f.a.b("IdentityIdManager", "", e);
                    OpenIdData openIdData = this.q.get();
                    com.opos.cmn.an.f.a.b("IdentityIdManager", "getOpenId cost time = " + (SystemClock.elapsedRealtime() - elapsedRealtime) + ",getOpenIdData" + openIdData);
                    return openIdData;
                }
            } else {
                com.opos.cmn.an.f.a.b("IdentityIdManager", "getOpenId but other brand");
                if (!a(this.c).e()) {
                    com.opos.cmn.an.f.a.b("IdentityIdManager", "getOutOpenId but not support");
                    return null;
                }
                CountDownLatch countDownLatch2 = new CountDownLatch(2);
                b(countDownLatch2);
                try {
                    countDownLatch2.await(3000L, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e2) {
                    e = e2;
                    com.opos.cmn.an.f.a.b("IdentityIdManager", "", e);
                    OpenIdData openIdData2 = this.q.get();
                    com.opos.cmn.an.f.a.b("IdentityIdManager", "getOpenId cost time = " + (SystemClock.elapsedRealtime() - elapsedRealtime) + ",getOpenIdData" + openIdData2);
                    return openIdData2;
                }
            }
            OpenIdData openIdData22 = this.q.get();
            com.opos.cmn.an.f.a.b("IdentityIdManager", "getOpenId cost time = " + (SystemClock.elapsedRealtime() - elapsedRealtime) + ",getOpenIdData" + openIdData22);
            return openIdData22;
        } catch (Exception e3) {
            com.opos.cmn.an.f.a.b("IdentityIdManager", "getOpenId error", e3);
            com.opos.mobad.provider.openId.b.f8598a.a(-30090);
            return null;
        }
    }

    public int b() {
        return com.opos.mobad.provider.openId.b.f8598a.a();
    }

    public String c() {
        return AcTools.isSoEnabled() ? AcTools.getBootMark() : "";
    }

    public String d() {
        return AcTools.isSoEnabled() ? AcTools.getUpdateMark() : "";
    }

    public boolean e() {
        return this.l;
    }

    public String f() {
        if (this.o) {
            return "";
        }
        String str = this.n;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        Context context = this.c;
        if (context == null) {
            return "";
        }
        try {
            str = com.opos.cmn.an.c.e.a(context);
        } catch (Throwable th) {
            com.opos.cmn.an.f.a.a("IdentityIdManager", "", th);
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        this.n = str;
        return str;
    }

    public String g() {
        q();
        return this.d;
    }

    public String h() {
        q();
        return this.e;
    }

    public String i() {
        q();
        return this.f;
    }

    public String j() {
        q();
        return this.g;
    }

    public boolean k() {
        r();
        return this.k;
    }

    public C0965a l() {
        return this.p;
    }

    public String m() {
        this.j.a();
        return this.m;
    }

    public String n() {
        if (!TextUtils.isEmpty(this.d) || !TextUtils.isEmpty(this.e) || this.c == null) {
            return this.d;
        }
        s();
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.opos.mobad.provider.openId.a a(Context context) {
        com.opos.mobad.provider.openId.a aVar = this.b;
        if (aVar == null) {
            synchronized (a.class) {
                try {
                    aVar = this.b;
                    if (aVar == null) {
                        aVar = new com.opos.mobad.provider.openId.a(context.getApplicationContext(), new IdModelIdentify(com.opos.cmn.a.a.a(), com.opos.cmn.a.a.b()));
                        this.b = aVar;
                    }
                } finally {
                }
            }
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b(Context context) {
        ContentProviderClient acquireUnstableContentProviderClient;
        ContentResolver contentResolver = context.getContentResolver();
        Uri parse = Uri.parse("content://mk_ex");
        if (Build.VERSION.SDK_INT > 26) {
            ContentProviderClient contentProviderClient = null;
            try {
                try {
                    acquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(parse);
                    if (acquireUnstableContentProviderClient != null) {
                        try {
                            try {
                                String string = acquireUnstableContentProviderClient.call("query_vaid", null, null).getString("vaid_result");
                                try {
                                    acquireUnstableContentProviderClient.close();
                                } catch (Throwable unused) {
                                }
                                return string;
                            } catch (Exception e) {
                                try {
                                    com.opos.cmn.an.f.a.b("IdentityIdManager", "", e);
                                } catch (Exception unused2) {
                                    contentProviderClient = acquireUnstableContentProviderClient;
                                    if (contentProviderClient != null) {
                                        contentProviderClient.close();
                                    }
                                    return "";
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            contentProviderClient = acquireUnstableContentProviderClient;
                            if (contentProviderClient != null) {
                                try {
                                    contentProviderClient.close();
                                } catch (Throwable unused3) {
                                }
                            }
                            throw th;
                        }
                    }
                } catch (Throwable unused4) {
                }
            } catch (Exception unused5) {
            } catch (Throwable th2) {
                th = th2;
            }
            if (acquireUnstableContentProviderClient != null) {
                acquireUnstableContentProviderClient.close();
            }
        }
        return "";
    }

    public static a a() {
        a aVar = f8677a;
        if (aVar == null) {
            synchronized (a.class) {
                try {
                    aVar = f8677a;
                    if (aVar == null) {
                        aVar = new a();
                        f8677a = aVar;
                    }
                } finally {
                }
            }
        }
        return aVar;
    }

    private void b(CountDownLatch countDownLatch) {
        a(new Callable<OpenIdData>() { // from class: com.opos.mobad.service.d.a.5
            @Override // java.util.concurrent.Callable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public OpenIdData call() {
                try {
                    com.opos.cmn.an.f.a.b("IdentityIdManager", "real out call");
                    a aVar = a.this;
                    return aVar.a(aVar.c).c();
                } catch (Exception e) {
                    com.opos.cmn.an.f.a.b("IdentityIdManager", "readOuterOpenId fail", e);
                    com.opos.mobad.provider.openId.b.f8598a.a(-30091);
                    return null;
                }
            }
        }, countDownLatch);
    }

    private String a(String str) {
        return TextUtils.isEmpty(str) ? "" : str;
    }

    public void a(Context context, boolean z, e eVar) {
        this.c = context.getApplicationContext();
        this.o = z;
        this.p = C0965a.a(eVar);
        this.i = new com.opos.cmn.i.a(new a.b() { // from class: com.opos.mobad.service.d.a.1
            @Override // com.opos.cmn.i.a.b
            public void a(final a.InterfaceC0869a interfaceC0869a) {
                com.opos.cmn.an.f.a.b("IdentityIdManager", "init");
                com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.service.d.a.1.1
                    /* JADX WARN: Removed duplicated region for block: B:11:0x005e A[Catch: Exception -> 0x002e, TryCatch #0 {Exception -> 0x002e, blocks: (B:3:0x0002, B:5:0x0014, B:8:0x0027, B:9:0x004c, B:11:0x005e, B:12:0x0065, B:15:0x0030, B:17:0x003a, B:19:0x0043, B:22:0x0047), top: B:2:0x0002 }] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public void run() {
                        /*
                            r4 = this;
                            java.lang.String r0 = "IdentityIdManager"
                            com.opos.mobad.service.d.a$1 r1 = com.opos.mobad.service.d.a.AnonymousClass1.this     // Catch: java.lang.Exception -> L2e
                            com.opos.mobad.service.d.a r1 = com.opos.mobad.service.d.a.this     // Catch: java.lang.Exception -> L2e
                            android.content.Context r2 = com.opos.mobad.service.d.a.a(r1)     // Catch: java.lang.Exception -> L2e
                            com.opos.mobad.provider.openId.a r1 = com.opos.mobad.service.d.a.a(r1, r2)     // Catch: java.lang.Exception -> L2e
                            boolean r1 = r1.d()     // Catch: java.lang.Exception -> L2e
                            if (r1 != 0) goto L30
                            com.opos.mobad.service.d.a$1 r1 = com.opos.mobad.service.d.a.AnonymousClass1.this     // Catch: java.lang.Exception -> L2e
                            com.opos.mobad.service.d.a r1 = com.opos.mobad.service.d.a.this     // Catch: java.lang.Exception -> L2e
                            android.content.Context r2 = com.opos.mobad.service.d.a.a(r1)     // Catch: java.lang.Exception -> L2e
                            com.opos.mobad.provider.openId.a r1 = com.opos.mobad.service.d.a.a(r1, r2)     // Catch: java.lang.Exception -> L2e
                            boolean r1 = r1.e()     // Catch: java.lang.Exception -> L2e
                            if (r1 == 0) goto L27
                            goto L30
                        L27:
                            java.lang.String r1 = "unsupport id"
                            com.opos.cmn.an.f.a.a(r0, r1)     // Catch: java.lang.Exception -> L2e
                            goto L4c
                        L2e:
                            r1 = move-exception
                            goto L79
                        L30:
                            com.opos.mobad.service.d.a$1 r1 = com.opos.mobad.service.d.a.AnonymousClass1.this     // Catch: java.lang.Exception -> L2e
                            com.opos.mobad.service.d.a r1 = com.opos.mobad.service.d.a.this     // Catch: java.lang.Exception -> L2e
                            com.opos.mobad.provider.openId.OpenIdData r1 = com.opos.mobad.service.d.a.b(r1)     // Catch: java.lang.Exception -> L2e
                            if (r1 != 0) goto L47
                            java.lang.String r1 = "openIdData == null"
                            com.opos.cmn.an.f.a.b(r0, r1)     // Catch: java.lang.Exception -> L2e
                            com.opos.cmn.i.a$a r1 = r2     // Catch: java.lang.Exception -> L2e
                            if (r1 == 0) goto L46
                            r1.b()     // Catch: java.lang.Exception -> L2e
                        L46:
                            return
                        L47:
                            java.lang.String r1 = "init succ"
                            com.opos.cmn.an.f.a.b(r0, r1)     // Catch: java.lang.Exception -> L2e
                        L4c:
                            com.opos.mobad.service.d.a$1 r1 = com.opos.mobad.service.d.a.AnonymousClass1.this     // Catch: java.lang.Exception -> L2e
                            com.opos.mobad.service.d.a r1 = com.opos.mobad.service.d.a.this     // Catch: java.lang.Exception -> L2e
                            android.content.Context r2 = com.opos.mobad.service.d.a.a(r1)     // Catch: java.lang.Exception -> L2e
                            java.lang.String r1 = com.opos.mobad.service.d.a.b(r1, r2)     // Catch: java.lang.Exception -> L2e
                            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L2e
                            if (r2 != 0) goto L65
                            com.opos.mobad.service.d.a$1 r2 = com.opos.mobad.service.d.a.AnonymousClass1.this     // Catch: java.lang.Exception -> L2e
                            com.opos.mobad.service.d.a r2 = com.opos.mobad.service.d.a.this     // Catch: java.lang.Exception -> L2e
                            com.opos.mobad.service.d.a.a(r2, r1)     // Catch: java.lang.Exception -> L2e
                        L65:
                            com.opos.mobad.service.d.a$1 r1 = com.opos.mobad.service.d.a.AnonymousClass1.this     // Catch: java.lang.Exception -> L2e
                            com.opos.mobad.service.d.a r1 = com.opos.mobad.service.d.a.this     // Catch: java.lang.Exception -> L2e
                            r1.c()     // Catch: java.lang.Exception -> L2e
                            com.opos.mobad.service.d.a$1 r1 = com.opos.mobad.service.d.a.AnonymousClass1.this     // Catch: java.lang.Exception -> L2e
                            com.opos.mobad.service.d.a r1 = com.opos.mobad.service.d.a.this     // Catch: java.lang.Exception -> L2e
                            r1.d()     // Catch: java.lang.Exception -> L2e
                            com.opos.cmn.i.a$a r1 = r2     // Catch: java.lang.Exception -> L2e
                            r1.a()     // Catch: java.lang.Exception -> L2e
                            goto L92
                        L79:
                            java.lang.StringBuilder r2 = new java.lang.StringBuilder
                            r2.<init>()
                            java.lang.String r3 = "init error"
                            r2.append(r3)
                            r2.append(r1)
                            java.lang.String r1 = r2.toString()
                            com.opos.cmn.an.f.a.a(r0, r1)
                            com.opos.cmn.i.a$a r0 = r2
                            r0.b()
                        L92:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.service.d.a.AnonymousClass1.RunnableC09641.run():void");
                    }
                });
            }
        }, Integer.MAX_VALUE, 0);
        this.j = new com.opos.cmn.i.a(new a.b() { // from class: com.opos.mobad.service.d.a.2
            @Override // com.opos.cmn.i.a.b
            public void a(a.InterfaceC0869a interfaceC0869a) {
            }
        }, Integer.MAX_VALUE, 0);
        q();
        p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(OpenIdData openIdData) {
        if (openIdData != null && uj0.OooO00o(this.q, null, openIdData)) {
            this.d = a(openIdData.f8597a);
            this.e = a(openIdData.b);
            this.f = a(openIdData.c);
        }
    }

    private void a(final Callable<OpenIdData> callable, final CountDownLatch countDownLatch) {
        com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.service.d.a.6
            /* JADX WARN: Removed duplicated region for block: B:8:0x0037  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() {
                /*
                    r5 = this;
                    java.lang.String r0 = "IdentityIdManager"
                    r1 = 0
                    java.util.concurrent.Callable r2 = r2     // Catch: java.lang.Exception -> L2c
                    java.lang.Object r2 = r2.call()     // Catch: java.lang.Exception -> L2c
                    com.opos.mobad.provider.openId.OpenIdData r2 = (com.opos.mobad.provider.openId.OpenIdData) r2     // Catch: java.lang.Exception -> L2c
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L2a
                    r1.<init>()     // Catch: java.lang.Exception -> L2a
                    java.lang.String r3 = "real call:"
                    r1.append(r3)     // Catch: java.lang.Exception -> L2a
                    java.util.concurrent.Callable r3 = r2     // Catch: java.lang.Exception -> L2a
                    r1.append(r3)     // Catch: java.lang.Exception -> L2a
                    java.lang.String r3 = ","
                    r1.append(r3)     // Catch: java.lang.Exception -> L2a
                    r1.append(r2)     // Catch: java.lang.Exception -> L2a
                    java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L2a
                    com.opos.cmn.an.f.a.b(r0, r1)     // Catch: java.lang.Exception -> L2a
                    goto L35
                L2a:
                    r1 = move-exception
                    goto L30
                L2c:
                    r2 = move-exception
                    r4 = r2
                    r2 = r1
                    r1 = r4
                L30:
                    java.lang.String r3 = ""
                    com.opos.cmn.an.f.a.b(r0, r3, r1)
                L35:
                    if (r2 == 0) goto L41
                    com.opos.mobad.service.d.a r0 = com.opos.mobad.service.d.a.this
                    com.opos.mobad.service.d.a.a(r0, r2)
                    java.util.concurrent.CountDownLatch r0 = r3
                    r0.countDown()
                L41:
                    java.util.concurrent.CountDownLatch r0 = r3
                    r0.countDown()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.service.d.a.AnonymousClass6.run():void");
            }
        });
    }

    private void a(CountDownLatch countDownLatch) {
        a(new Callable<OpenIdData>() { // from class: com.opos.mobad.service.d.a.4
            @Override // java.util.concurrent.Callable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public OpenIdData call() {
                try {
                    com.opos.cmn.an.f.a.b("IdentityIdManager", "real op call");
                    a aVar = a.this;
                    return aVar.a(aVar.c).a();
                } catch (Exception e) {
                    com.opos.cmn.an.f.a.b("IdentityIdManager", "", e);
                    return null;
                }
            }
        }, countDownLatch);
    }

    public void a(boolean z) {
        this.l = z;
        com.opos.cmn.an.f.a.b("IdentityIdManager", "app status:" + this.l);
    }
}
