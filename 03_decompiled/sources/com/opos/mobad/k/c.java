package com.opos.mobad.k;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.opos.mobad.ad.d.q;
import com.opos.mobad.ad.d.r;
import com.opos.mobad.cmn.func.adhandler.a;
import com.opos.mobad.cmn.func.b.g;
import com.opos.mobad.cmn.service.pkginstall.c;
import com.opos.mobad.model.b;
import com.opos.mobad.model.data.AdData;
import com.opos.mobad.model.data.AdItemData;
import com.opos.mobad.model.data.MaterialData;
import com.opos.mobad.model.utils.AdHelper;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c extends b implements com.opos.mobad.ad.d.c, c.b {
    private Handler k;

    public c(com.opos.mobad.b bVar, String str, int i, com.opos.mobad.cmn.func.a aVar, com.opos.mobad.ad.d.f fVar, com.opos.mobad.cmn.func.adhandler.f fVar2) {
        super(bVar, str, i, aVar, fVar, fVar2);
        this.k = new Handler(Looper.getMainLooper());
    }

    private List<com.opos.mobad.ad.d.d> a(AdData adData) {
        ArrayList arrayList;
        List<AdItemData> f;
        if (adData == null || (f = adData.f()) == null || f.size() <= 0) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (AdItemData adItemData : f) {
                if (adItemData != null) {
                    arrayList.add(new com.opos.mobad.k.b.a(this.f8406a.b(), this, adItemData));
                }
            }
        }
        com.opos.cmn.an.f.a.b("InterNativeAd", "adDataToINativeAdDataList =", arrayList);
        return arrayList;
    }

    private void b(r rVar) {
        com.opos.cmn.an.f.a.b("InterNativeAd", "fetchNativeAd");
        this.j = com.opos.cmn.i.f.a();
        com.opos.mobad.model.b.a(this.f8406a.b()).a(this.f8406a, this.b, 4, this.j, (int) (rVar != null ? rVar.f7978a : 30000L), new b.a() { // from class: com.opos.mobad.k.c.1
            @Override // com.opos.mobad.model.b.a
            public void a(int i, final AdHelper.AdHelperData adHelperData) {
                com.opos.mobad.d.c.c.a(new Runnable() { // from class: com.opos.mobad.k.c.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        c cVar = c.this;
                        if (cVar.c) {
                            return;
                        }
                        cVar.a(adHelperData);
                    }
                });
            }

            @Override // com.opos.mobad.model.b.a
            public void a(final int i, final String str, AdData adData) {
                com.opos.mobad.d.c.c.a(new Runnable() { // from class: com.opos.mobad.k.c.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        c cVar = c.this;
                        if (cVar.c) {
                            return;
                        }
                        cVar.a(new q(i, str));
                    }
                });
            }
        }, com.opos.mobad.model.b.b);
    }

    private boolean e() {
        boolean a2 = this.f8406a.r().a(this.b);
        if (!a2) {
            this.f8406a.s().a(this.b);
        }
        return a2;
    }

    @Override // com.opos.mobad.cmn.service.pkginstall.c.b
    public void c(AdItemData adItemData, String str) {
        if (adItemData != null && adItemData.i() != null) {
            b(adItemData, adItemData.i().get(0));
        }
        com.opos.cmn.an.f.a.b("InterNativeAd", "notifyLaunchEventFromWeb pkgName:" + str);
    }

    public boolean d() {
        return this.c;
    }

    public c(com.opos.mobad.b bVar, String str, com.opos.mobad.cmn.func.a aVar, com.opos.mobad.ad.d.f fVar, com.opos.mobad.cmn.func.adhandler.f fVar2) {
        super(bVar, str, aVar, fVar, fVar2);
        this.k = new Handler(Looper.getMainLooper());
    }

    @Override // com.opos.mobad.ad.d.c
    public void a() {
        com.opos.cmn.an.f.a.b("InterNativeAd", "destroyAd");
        if (!g.d() || this.c) {
            return;
        }
        this.h = null;
        com.opos.mobad.cmn.service.pkginstall.c.a(this.f8406a.b()).a(this);
        a.c cVar = this.g;
        if (cVar != null) {
            cVar.a();
        }
        this.c = true;
    }

    public void b(AdItemData adItemData) {
        this.f.b(adItemData);
    }

    private void b(final AdItemData adItemData, final MaterialData materialData) {
        if (this.c) {
            return;
        }
        this.k.post(new Runnable() { // from class: com.opos.mobad.k.c.3
            @Override // java.lang.Runnable
            public void run() {
                if (materialData == null || 2 != ((b) c.this).i) {
                    return;
                }
                com.opos.cmn.an.f.a.b("InterNativeAd", "notifyRewardIfNeed pkgNameTime=" + materialData.E());
                if (!c.this.a(materialData.i(), materialData.E())) {
                    c.this.c().b(materialData.i(), 1);
                    return;
                }
                c cVar = c.this;
                com.opos.mobad.cmn.func.b.e.a(cVar.f8406a, cVar.b, adItemData, materialData, 0L, 0L, 4);
                c.this.c().a(materialData.i());
                g.a(c.this.f8406a.b(), materialData.i(), com.opos.cmn.b.a.a.c());
            }
        });
    }

    @Override // com.opos.mobad.model.d.a
    public void a(int i, String str, AdData adData, Object... objArr) {
    }

    @Override // com.opos.mobad.ad.d.c
    public void a(r rVar) {
        com.opos.cmn.an.f.a.b("InterNativeAd", "loadAd nativeAdParams=", rVar);
        if (!g.d()) {
            b().a(new q(11005, b(11005)));
            return;
        }
        if (this.c) {
            return;
        }
        if (!e()) {
            b().a(new q(-1, "inter error request"));
            return;
        }
        int a2 = a(4);
        if (a2 == 0) {
            b(rVar);
        } else {
            a(new q(a2, b(a2)));
        }
    }

    @Override // com.opos.mobad.cmn.service.pkginstall.c.b
    public void b(AdItemData adItemData, String str) {
        if (adItemData != null && adItemData.i() != null) {
            b(adItemData, adItemData.i().get(0));
        }
        com.opos.cmn.an.f.a.b("InterNativeAd", "notifyLaunchEvent pkgName:" + str);
    }

    @Override // com.opos.mobad.cmn.service.pkginstall.c.b
    public void a(final AdItemData adItemData, final String str) {
        if (adItemData != null) {
            try {
                if (com.opos.cmn.an.d.a.a(str)) {
                    return;
                }
                com.opos.cmn.an.f.a.b("InterNativeAd", "notifyInstallCompletedEvent pkgName=" + str);
                if (this.c) {
                    return;
                }
                this.k.post(new Runnable() { // from class: com.opos.mobad.k.c.2
                    @Override // java.lang.Runnable
                    public void run() {
                        com.opos.cmn.an.f.a.b("InterNativeAd", "notifyInstallCompleted pkgName=" + str);
                        try {
                            c.this.c().a(str);
                            if (1 == ((b) c.this).i) {
                                MaterialData materialData = adItemData.i().get(0);
                                if (c.this.a(str, materialData.E())) {
                                    c cVar = c.this;
                                    com.opos.mobad.cmn.func.b.e.a(cVar.f8406a, cVar.b, adItemData, materialData, 0L, 0L, 2);
                                    c.this.c().a(str);
                                    g.a(c.this.f8406a.b(), str, com.opos.cmn.b.a.a.c());
                                } else {
                                    c.this.c().b(str, 1);
                                }
                            }
                        } catch (Exception e) {
                            com.opos.cmn.an.f.a.a("InterNativeAd", "", (Throwable) e);
                        }
                    }
                });
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("InterNativeAd", "", (Throwable) e);
            }
        }
    }

    public void a(AdItemData adItemData, boolean z, int[] iArr, com.opos.mobad.cmn.func.b.a aVar, View view, boolean z2) {
        int i = ((b) this).i;
        if (1 == i) {
            adItemData.g(2);
        } else if (2 == i) {
            adItemData.g(4);
        }
        this.f.a(adItemData, z, iArr, null, aVar, view, z2, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AdHelper.AdHelperData adHelperData) {
        if (adHelperData != null && adHelperData.f8545a.a() == 0) {
            this.f8406a.j().a(this.b, 4, adHelperData.c.f(), adHelperData.c.b(), adHelperData.d.X(), adHelperData.c.a(), adHelperData.c.O());
            a(new q(-1, com.opos.mobad.ad.a.a(-1)));
        } else if (adHelperData == null) {
            b().a(new q(-1, "unknown error."));
        } else if (System.currentTimeMillis() <= adHelperData.f8545a.h()) {
            AdData adData = adHelperData.f8545a;
            a(adData, a(adData));
        } else {
            com.opos.cmn.an.f.a.d("InterNativeAd", "now time over ad expire time.");
            a(new q(10003, "now time over ad expire time."));
        }
    }

    public boolean a(AdItemData adItemData, MaterialData materialData) {
        boolean z = false;
        if (adItemData != null && materialData != null) {
            try {
                if (!com.opos.cmn.an.d.a.a(materialData.i()) && (z = g.a(this.f8406a, adItemData, materialData, (int[]) null))) {
                    b(adItemData, materialData);
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("InterNativeAd", "", (Throwable) e);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("launchApp pkgName=");
        sb.append(materialData != null ? materialData.i() : com.igexin.push.core.b.m);
        sb.append(",result=");
        sb.append(z);
        com.opos.cmn.an.f.a.b("InterNativeAd", sb.toString());
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0029, code lost:
    
        if (com.opos.cmn.b.a.a.c() >= (com.opos.mobad.cmn.func.b.g.d(r8.f8406a.b(), r9) + (r10 * 60000))) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(java.lang.String r9, int r10) {
        /*
            r8 = this;
            java.lang.String r0 = "InterNativeAd"
            r1 = 0
            com.opos.mobad.b r2 = r8.f8406a     // Catch: java.lang.Exception -> L2c
            android.content.Context r2 = r2.b()     // Catch: java.lang.Exception -> L2c
            long r2 = com.opos.mobad.cmn.func.b.g.d(r2, r9)     // Catch: java.lang.Exception -> L2c
            r4 = 0
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 == 0) goto L2e
            long r2 = com.opos.cmn.b.a.a.c()     // Catch: java.lang.Exception -> L2c
            com.opos.mobad.b r4 = r8.f8406a     // Catch: java.lang.Exception -> L2c
            android.content.Context r4 = r4.b()     // Catch: java.lang.Exception -> L2c
            long r4 = com.opos.mobad.cmn.func.b.g.d(r4, r9)     // Catch: java.lang.Exception -> L2c
            r6 = 60000(0xea60, float:8.4078E-41)
            int r10 = r10 * r6
            long r6 = (long) r10
            long r4 = r4 + r6
            int r10 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r10 < 0) goto L35
            goto L2e
        L2c:
            r10 = move-exception
            goto L30
        L2e:
            r1 = 1
            goto L35
        L30:
            java.lang.String r2 = ""
            com.opos.cmn.an.f.a.a(r0, r2, r10)
        L35:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r2 = "canReward pkgName="
            r10.append(r2)
            r10.append(r9)
            java.lang.String r9 = ",result="
            r10.append(r9)
            r10.append(r1)
            java.lang.String r9 = r10.toString()
            com.opos.cmn.an.f.a.b(r0, r9)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.k.c.a(java.lang.String, int):boolean");
    }
}
