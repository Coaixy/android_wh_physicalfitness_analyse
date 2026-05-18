package com.opos.mobad.model;

import android.content.Context;
import android.os.SystemClock;
import com.baidu.mobads.sdk.api.SplashAd;
import com.opos.mobad.cmn.func.b.g;
import com.opos.mobad.model.a.e;
import com.opos.mobad.model.a.f;
import com.opos.mobad.model.b.c;
import com.opos.mobad.model.data.AdData;
import com.opos.mobad.model.e.h;
import com.opos.mobad.model.utils.AdHelper;
import com.opos.mobad.model.utils.d;
import java.util.List;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public static int f8497a = -1;
    public static int b = 0;
    public static int c = 1;
    public static int d = 2;
    public static int e = 3;
    private static volatile b f;
    private final e g;
    private volatile h i;
    private c j;
    private AtomicBoolean k = new AtomicBoolean(false);
    private com.opos.mobad.model.utils.a h = new com.opos.mobad.model.utils.a();

    public interface a {
        void a(int i, AdHelper.AdHelperData adHelperData);

        void a(int i, String str, AdData adData);
    }

    private b(Context context) {
        f fVar = new f(context);
        this.j = fVar;
        this.i = new com.opos.mobad.model.a.h(fVar);
        this.g = e.a(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(long j, int i) {
        long max = Math.max(SystemClock.elapsedRealtime() - j, 0L);
        long j2 = i;
        if (j2 > max) {
            return (int) Math.max((j2 - max) - 100, 0L);
        }
        return 0;
    }

    public void b() {
        this.k.compareAndSet(true, false);
    }

    private int a(com.opos.mobad.b bVar, int i) {
        switch (i) {
            case 1:
                return bVar.n().f();
            case 2:
                return bVar.n().g();
            case 3:
            case 6:
                return bVar.n().h();
            case 4:
                return bVar.n().j();
            case 5:
                return bVar.n().i();
            default:
                return 0;
        }
    }

    public static b a(Context context) {
        if (f == null) {
            synchronized (b.class) {
                try {
                    if (f == null) {
                        f = new b(context);
                    }
                } finally {
                }
            }
        }
        return f;
    }

    private FutureTask<Integer> a(com.opos.mobad.b bVar, String str, int i) {
        if (i == 5) {
            return null;
        }
        return bVar.j().a(bVar.b(), str, i);
    }

    public void a() {
        this.k.compareAndSet(false, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, String str, int i, String str2, AdData adData, int i2, a aVar) {
        int i3;
        String str3;
        if (adData != null && adData.g() > 0) {
            int g = adData.g() * 1000;
            com.opos.cmn.an.f.a.b("MobModel", "setReqAdInterval=" + g);
            this.h.a(str, g);
        }
        if (10000 != i || adData == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("code=");
            sb.append(i);
            sb.append(",msg=");
            sb.append(str2 != null ? str2 : "");
            com.opos.cmn.an.f.a.a("MobModel", sb.toString());
            if (aVar != null) {
                aVar.a(i, str2, adData);
                return;
            }
            return;
        }
        AdHelper.AdHelperData a2 = AdHelper.a(adData);
        if (a2 != null) {
            int c2 = adData.c();
            a2.f8545a.a(i2);
            com.opos.mobad.service.b.b.a().a(a2.d.b());
            if (aVar != null) {
                aVar.a(c2, a2);
                return;
            }
            return;
        }
        if (d.a(context, adData)) {
            i3 = 10401;
            str3 = com.opos.mobad.ad.a.a(10401);
        } else {
            i3 = -1;
            str3 = "ad data is null";
        }
        if (aVar != null) {
            aVar.a(i3, str3, adData);
        }
    }

    public void a(com.opos.mobad.b bVar, String str, int i, String str2, int i2, a aVar) {
        a(bVar, str, i, str2, i2, aVar, (List<String>) null);
    }

    public void a(com.opos.mobad.b bVar, String str, int i, String str2, int i2, a aVar, int i3) {
        a(bVar, str, i, str2, i2, aVar, i3, -1, (List<String>) null);
    }

    public void a(final com.opos.mobad.b bVar, final String str, final int i, String str2, final int i2, final a aVar, int i3, int i4, List<String> list) {
        com.opos.cmn.an.f.a.b("MobModel", SplashAd.KEY_FETCHAD);
        if (a(str, aVar)) {
            this.h.a(str);
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            com.opos.cmn.an.f.a.b("MobModel", "fetchAd start:" + elapsedRealtime);
            final FutureTask<Integer> a2 = a(bVar, str, i);
            a(bVar, str, i, str2, i2, new com.opos.mobad.model.d.a() { // from class: com.opos.mobad.model.b.3
                @Override // com.opos.mobad.model.d.a
                public void a(int i5, String str3, AdData adData, Object... objArr) {
                    int i6;
                    int intValue;
                    FutureTask futureTask = a2;
                    if (futureTask != null) {
                        try {
                            intValue = ((Integer) futureTask.get(b.this.a(elapsedRealtime, i2), TimeUnit.MILLISECONDS)).intValue();
                        } catch (Exception e2) {
                            int a3 = bVar.j().a(i);
                            com.opos.cmn.an.f.a.b("MobModel", "check future fail", e2);
                            i6 = a3;
                        }
                    } else {
                        intValue = 1;
                    }
                    i6 = intValue;
                    b.this.a(bVar.b(), str, i5, str3, adData, i6, aVar);
                }
            }, i3, i4, list);
        }
    }

    public void a(com.opos.mobad.b bVar, String str, int i, String str2, int i2, a aVar, int i3, List<String> list) {
        a(bVar, str, i, str2, i2, aVar, i3, -1, list);
    }

    public void a(final com.opos.mobad.b bVar, final String str, final int i, String str2, final int i2, final a aVar, List<String> list) {
        com.opos.cmn.an.f.a.b("MobModel", SplashAd.KEY_FETCHAD);
        if (a(str, aVar)) {
            this.h.a(str);
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            com.opos.cmn.an.f.a.b("MobModel", "fetchAd start:" + elapsedRealtime);
            final FutureTask<Integer> a2 = a(bVar, str, i);
            a(bVar, str, i, str2, i2, new com.opos.mobad.model.d.a() { // from class: com.opos.mobad.model.b.1
                @Override // com.opos.mobad.model.d.a
                public void a(int i3, String str3, AdData adData, Object... objArr) {
                    int i4;
                    int intValue;
                    FutureTask futureTask = a2;
                    if (futureTask != null) {
                        try {
                            intValue = ((Integer) futureTask.get(b.this.a(elapsedRealtime, i2), TimeUnit.MILLISECONDS)).intValue();
                        } catch (Exception e2) {
                            int a3 = bVar.j().a(i);
                            com.opos.cmn.an.f.a.b("MobModel", "check future fail", e2);
                            i4 = a3;
                        }
                    } else {
                        intValue = 1;
                    }
                    i4 = intValue;
                    b.this.a(bVar.b(), str, i3, str3, adData, i4, aVar);
                }
            }, list);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a(com.opos.mobad.b bVar, String str, int i, String str2, int i2, final com.opos.mobad.model.d.a aVar, int i3, int i4, List<String> list) {
        int i5;
        com.opos.mobad.model.c.c a2 = g.a(bVar, str, i, str2, list);
        if (i3 == b || i3 == c) {
            a2.a(i3 == c ? 2 : 1);
            i5 = i4;
            r10 = 0;
        } else {
            i5 = i4;
        }
        a2.f(i5);
        int a3 = a(bVar, i);
        h hVar = this.i;
        if (hVar != null && this.k.get()) {
            hVar.a(bVar, str, str2, a2, r10, i2, a3, new h.a() { // from class: com.opos.mobad.model.b.4
                @Override // com.opos.mobad.model.e.h.a
                public void a() {
                }

                @Override // com.opos.mobad.model.e.h.a
                public void b(AdData adData) {
                    aVar.a(adData.d(), adData.e(), adData, new Object[0]);
                }

                @Override // com.opos.mobad.model.e.h.a
                public void c(AdData adData) {
                    aVar.a(adData.d(), adData.e(), adData, new Object[0]);
                }

                @Override // com.opos.mobad.model.e.h.a
                public void a(AdData adData) {
                    aVar.a(adData.d(), adData.e(), adData, new Object[0]);
                }
            }).g();
        } else {
            AdData adData = new AdData(-1, "load but destroy");
            aVar.a(adData.d(), adData.e(), adData, new Object[0]);
        }
    }

    private void a(com.opos.mobad.b bVar, String str, int i, String str2, int i2, final com.opos.mobad.model.d.a aVar, List<String> list) {
        com.opos.mobad.model.c.c a2 = g.a(bVar, str, i, str2, list);
        int a3 = a(bVar, i);
        com.opos.cmn.an.f.a.b("MobModel", "fetch ad with sync timeout:" + a3);
        h hVar = this.i;
        if (hVar != null && this.k.get()) {
            hVar.a(bVar, str, str2, a2, true, i2, a3, new h.a() { // from class: com.opos.mobad.model.b.5
                @Override // com.opos.mobad.model.e.h.a
                public void a() {
                }

                @Override // com.opos.mobad.model.e.h.a
                public void b(AdData adData) {
                    aVar.a(adData.d(), adData.e(), adData, new Object[0]);
                }

                @Override // com.opos.mobad.model.e.h.a
                public void c(AdData adData) {
                    aVar.a(adData.d(), adData.e(), adData, new Object[0]);
                }

                @Override // com.opos.mobad.model.e.h.a
                public void a(AdData adData) {
                    aVar.a(adData.d(), adData.e(), adData, new Object[0]);
                }
            }).g();
        } else {
            AdData adData = new AdData(-1, "load but destroy");
            aVar.a(adData.d(), adData.e(), adData, new Object[0]);
        }
    }

    public void a(com.opos.mobad.b bVar, String str, a aVar) {
        a(bVar, str, aVar, false);
    }

    public void a(final com.opos.mobad.b bVar, final String str, final a aVar, boolean z) {
        com.opos.cmn.an.f.a.b("MobModel", "fetchFallbackAd");
        if (g.d()) {
            com.opos.mobad.model.c.c a2 = g.a(bVar, str, 5, com.opos.cmn.i.f.a(), (List<String>) null, true);
            com.opos.mobad.model.d.a aVar2 = new com.opos.mobad.model.d.a() { // from class: com.opos.mobad.model.b.2
                @Override // com.opos.mobad.model.d.a
                public void a(int i, String str2, AdData adData, Object... objArr) {
                    b.this.a(bVar.b(), str, i, str2, adData, 1, aVar);
                }
            };
            if (!this.k.get()) {
                AdData adData = new AdData(-1, "load but destroy");
                aVar2.a(adData.d(), adData.e(), adData, new Object[0]);
            } else {
                try {
                    this.g.a(bVar, this.j, str, a2, aVar2, z);
                } catch (Exception e2) {
                    com.opos.cmn.an.f.a.d("MobModel", "fetchFallbackAd", e2);
                }
            }
        }
    }

    private boolean a(String str, a aVar) {
        int i;
        if (!g.d()) {
            i = 11005;
        } else {
            if (this.h.b(str)) {
                return true;
            }
            i = 11003;
        }
        aVar.a(i, com.opos.mobad.ad.a.a(i), null);
        return false;
    }

    public byte[] a(com.opos.mobad.b bVar, com.opos.mobad.model.c.c cVar) {
        if (cVar == null) {
            return null;
        }
        return this.j.a(bVar, cVar);
    }
}
