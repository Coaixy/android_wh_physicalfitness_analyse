package com.opos.mobad.model.a;

import com.google.android.exoplayer2.C;
import com.opos.cmn.i.n;
import com.opos.mobad.model.data.AdData;
import com.opos.mobad.model.data.AdItemData;
import com.opos.mobad.model.e.g;
import com.opos.mobad.model.e.h;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class j extends com.opos.mobad.model.e.a {

    /* renamed from: a, reason: collision with root package name */
    private c f8489a;
    private m b;
    private com.opos.mobad.model.e.g c;
    private com.opos.mobad.model.c.c d;
    private int e;
    private int f;
    private AdData g;
    private AdData h;
    private CountDownLatch i;
    private CountDownLatch j;
    private n k;
    private boolean l;
    private com.opos.mobad.model.e.f m;
    private com.opos.mobad.b n;

    public static class a implements g.a {

        /* renamed from: a, reason: collision with root package name */
        private final h.a f8494a;

        public a(h.a aVar) {
            this.f8494a = aVar;
        }

        @Override // com.opos.mobad.model.e.g.a
        public void a(AdData adData) {
            h.a aVar = this.f8494a;
            if (aVar != null) {
                aVar.a();
            }
        }

        @Override // com.opos.mobad.model.e.g.a
        public void b(AdData adData) {
            h.a aVar = this.f8494a;
            if (aVar != null) {
                aVar.a(adData);
            }
        }

        @Override // com.opos.mobad.model.e.g.a
        public void c(AdData adData) {
            h.a aVar = this.f8494a;
            if (aVar != null) {
                aVar.b(adData);
            }
        }

        @Override // com.opos.mobad.model.e.g.a
        public void d(AdData adData) {
            h.a aVar = this.f8494a;
            if (aVar != null) {
                aVar.c(adData);
            }
        }
    }

    public j(com.opos.mobad.b bVar, String str, String str2, com.opos.mobad.model.c.c cVar, boolean z, com.opos.mobad.model.b.c cVar2, int i, int i2, h.a aVar) {
        super(new a(aVar));
        this.i = new CountDownLatch(2);
        this.j = new CountDownLatch(2);
        this.l = false;
        this.n = bVar;
        this.d = cVar;
        this.m = new com.opos.mobad.model.e.f(str, str2);
        this.e = i;
        this.f = Math.max(i2, 0);
        this.k = new n(com.opos.mobad.service.c.a(), new Runnable() { // from class: com.opos.mobad.model.a.j.1
            @Override // java.lang.Runnable
            public void run() {
                com.opos.cmn.an.f.a.b("mLoader", "total timeout");
                j.this.l = true;
                j.this.l();
            }
        });
        this.f8489a = new c(bVar, str, str2, cVar, z, new g.a() { // from class: com.opos.mobad.model.a.j.2
            @Override // com.opos.mobad.model.e.g.a
            public void a(AdData adData) {
                j.this.h = adData;
                j.this.i.countDown();
                com.opos.cmn.an.f.a.b("mLoader", "cache loaded");
                j.this.j.countDown();
                j.this.j.countDown();
            }

            @Override // com.opos.mobad.model.e.g.a
            public void b(AdData adData) {
                j.this.i.countDown();
                com.opos.cmn.an.f.a.b("mLoader", "cache load fail");
                j.this.h = adData;
                j.this.j.countDown();
            }

            @Override // com.opos.mobad.model.e.g.a
            public void c(AdData adData) {
                if (j.this.c == j.this.f8489a) {
                    j.this.k.a();
                    j.this.d(adData);
                }
            }

            @Override // com.opos.mobad.model.e.g.a
            public void d(AdData adData) {
                if (j.this.c == j.this.f8489a) {
                    j.this.k.a();
                    j.this.c(adData);
                }
            }
        });
        this.b = new m(bVar, str, str2, cVar, z, new g.a() { // from class: com.opos.mobad.model.a.j.3
            @Override // com.opos.mobad.model.e.g.a
            public void a(AdData adData) {
                com.opos.cmn.an.f.a.b("mLoader", "sync loaded");
                j.this.g = adData;
                j.this.i.countDown();
                j.this.j.countDown();
                j.this.j.countDown();
            }

            @Override // com.opos.mobad.model.e.g.a
            public void b(AdData adData) {
                com.opos.cmn.an.f.a.b("mLoader", "sync load fail");
                j.this.g = adData;
                j.this.i.countDown();
                j.this.j.countDown();
            }

            @Override // com.opos.mobad.model.e.g.a
            public void c(AdData adData) {
                if (j.this.c == j.this.b) {
                    j.this.k.a();
                    j.this.d(adData);
                }
            }

            @Override // com.opos.mobad.model.e.g.a
            public void d(AdData adData) {
                com.opos.mobad.model.e.f fVar;
                int i3;
                if (j.this.c == j.this.b) {
                    j.this.k.a();
                    if (j.this.l || !j.this.m()) {
                        if (j.this.l) {
                            fVar = j.this.m;
                            i3 = 4;
                        } else {
                            fVar = j.this.m;
                            i3 = 3;
                        }
                        fVar.c(i3);
                        j.this.c(adData);
                    }
                }
            }
        }, cVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean m() {
        if (j() != 5 || this.f8489a.j() != 3) {
            return false;
        }
        com.opos.cmn.an.f.a.b("mLoader", "change to cache");
        this.m.c(2);
        k();
        return true;
    }

    public int a(AdData adData) {
        if (adData == null || adData.f().size() <= 0 || adData.f().get(0) == null) {
            return 0;
        }
        return adData.f().get(0).ab();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        com.opos.cmn.an.f.a.b("mLoader", "select sync");
        if (!e(this.g)) {
            com.opos.cmn.an.f.a.c("mLoader", "select fail");
        } else {
            this.c = this.b;
            h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        com.opos.cmn.an.f.a.b("mLoader", "select cache");
        if (!e(this.h)) {
            com.opos.cmn.an.f.a.c("mLoader", "select fail");
        } else {
            this.c = this.f8489a;
            h();
        }
    }

    private void k() {
        c cVar = this.f8489a;
        this.c = cVar;
        cVar.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        com.opos.mobad.model.e.f fVar;
        int i;
        if (j() == 5) {
            i = 3;
            if (this.f8489a.j() == 3 && this.f8489a.d()) {
                com.opos.cmn.an.f.a.b("mLoader", "timeout to use cache");
                k();
                fVar = this.m;
                i = 2;
            } else {
                fVar = this.m;
            }
        } else {
            fVar = this.m;
            i = 4;
        }
        fVar.b(i);
    }

    @Override // com.opos.mobad.model.e.a
    public void c(AdData adData) {
        com.opos.cmn.an.f.a.b("mLoader", "onLoadResourceFail");
        this.m.a(this.n, adData.d(), adData.e(), this.c == this.f8489a, this.d.i(), this.d.k(), this.d.j());
        super.c(adData);
        i();
    }

    @Override // com.opos.mobad.model.e.a
    public void e() {
        if (this.e >= 30) {
            this.k.a(r0 - 30);
        }
        com.opos.cmn.an.f.a.b("mLoader", "request:" + this.f + ",total:" + this.e);
        com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.model.a.j.4
            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                com.opos.mobad.model.e.f fVar;
                int i;
                j jVar;
                AdData adData;
                j.this.f8489a.g();
                j.this.b.g();
                try {
                    z = j.this.i.await(j.this.f <= j.this.e ? j.this.f : j.this.e, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e) {
                    com.opos.cmn.an.f.a.b("mLoader", "request await", e);
                    z = false;
                }
                com.opos.cmn.an.f.a.b("mLoader", "request priority timeout:" + z);
                boolean c = j.this.c();
                if (c) {
                    return;
                }
                try {
                    c = j.this.j.await(C.DEFAULT_SEEK_FORWARD_INCREMENT_MS, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e2) {
                    com.opos.cmn.an.f.a.b("mLoader", "total await", e2);
                }
                com.opos.cmn.an.f.a.b("mLoader", "request timeout:" + c);
                j jVar2 = j.this;
                if (c) {
                    i = 3;
                    if (jVar2.b.j() == 3) {
                        j.this.m.a(1);
                        j.this.d();
                        return;
                    } else {
                        if (j.this.f8489a.j() == 3) {
                            j.this.m.a(2);
                            j.this.f();
                            return;
                        }
                        fVar = j.this.m;
                    }
                } else {
                    fVar = jVar2.m;
                    i = 4;
                }
                fVar.a(i);
                if (j.this.g != null) {
                    jVar = j.this;
                    adData = jVar.g;
                } else if (j.this.h != null) {
                    jVar = j.this;
                    adData = jVar.h;
                } else {
                    jVar = j.this;
                    adData = null;
                }
                jVar.b(adData);
                j.this.i();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c() {
        if (this.b.j() == 3 && this.f8489a.j() == 3) {
            com.opos.cmn.an.f.a.b("mLoader", "bid between sync and cache");
            if (a(this.g) >= a(this.h)) {
                this.m.d(1);
                d();
                return true;
            }
            this.m.d(2);
            f();
            return true;
        }
        if (this.b.j() == 3) {
            this.m.a(1);
            d();
            return true;
        }
        if (this.f8489a.j() != 3) {
            this.m.d(4);
            return false;
        }
        this.m.a(2);
        f();
        return true;
    }

    @Override // com.opos.mobad.model.e.a
    public void a() {
        com.opos.mobad.model.e.g gVar = this.c;
        if (gVar != null) {
            gVar.h();
        } else {
            com.opos.cmn.an.f.a.b("mLoader", "load with target null");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0074, code lost:
    
        if (r8.f8489a.d() != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007c, code lost:
    
        if (r8.f8489a.j() == 6) goto L27;
     */
    @Override // com.opos.mobad.model.e.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b() {
        /*
            r8 = this;
            com.opos.cmn.i.n r0 = r8.k
            r0.a()
            int r0 = r8.j()
            r1 = 6
            if (r0 != r1) goto L1b
            com.opos.mobad.model.e.g r0 = r8.c
            com.opos.mobad.model.a.m r2 = r8.b
            if (r0 != r2) goto L16
        L12:
            r2.c()
            goto L1b
        L16:
            com.opos.mobad.model.a.c r2 = r8.f8489a
            if (r0 != r2) goto L1b
            goto L12
        L1b:
            int r0 = r8.j()
            r2 = 7
            r3 = 0
            r4 = 3
            if (r0 == r1) goto L5f
            int r0 = r8.j()
            if (r0 != r2) goto L2b
            goto L5f
        L2b:
            com.opos.mobad.model.a.c r0 = r8.f8489a
            int r0 = r0.j()
            if (r0 == r4) goto L59
            com.opos.mobad.model.a.c r0 = r8.f8489a
            int r0 = r0.j()
            if (r0 != r1) goto L3c
            goto L59
        L3c:
            com.opos.mobad.model.a.m r0 = r8.b
            int r0 = r0.j()
            if (r0 == r4) goto L53
            com.opos.mobad.model.a.m r0 = r8.b
            int r0 = r0.j()
            if (r0 != r1) goto L4d
            goto L53
        L4d:
            com.opos.mobad.model.a.c r0 = r8.f8489a
            r0.f()
            goto La6
        L53:
            com.opos.mobad.model.a.m r0 = r8.b
            r0.a(r3)
            goto La6
        L59:
            com.opos.mobad.model.a.c r0 = r8.f8489a
            r0.a(r3)
            goto La6
        L5f:
            com.opos.mobad.model.e.g r0 = r8.c
            com.opos.mobad.model.a.m r5 = r8.b
            r6 = 1
            if (r0 != r5) goto L85
            com.opos.mobad.model.a.c r0 = r8.f8489a
            int r0 = r0.j()
            if (r0 != r4) goto L76
            com.opos.mobad.model.a.c r0 = r8.f8489a
            boolean r0 = r0.d()
            if (r0 != 0) goto L59
        L76:
            com.opos.mobad.model.a.c r0 = r8.f8489a
            int r0 = r0.j()
            if (r0 != r1) goto L7f
            goto L59
        L7f:
            com.opos.mobad.model.a.m r0 = r8.b
            r0.a(r6)
            goto La6
        L85:
            com.opos.mobad.model.a.c r7 = r8.f8489a
            if (r0 != r7) goto La6
            int r0 = r5.j()
            if (r0 != r2) goto L90
            goto L7f
        L90:
            com.opos.mobad.model.a.m r0 = r8.b
            int r0 = r0.j()
            if (r0 == r4) goto L53
            com.opos.mobad.model.a.m r0 = r8.b
            int r0 = r0.j()
            if (r0 != r1) goto La1
            goto L53
        La1:
            com.opos.mobad.model.a.c r0 = r8.f8489a
            r0.a(r6)
        La6:
            com.opos.mobad.model.a.c r0 = r8.f8489a
            if (r0 == 0) goto Lad
            r0.i()
        Lad:
            com.opos.mobad.model.a.m r0 = r8.b
            if (r0 == 0) goto Lb4
            r0.i()
        Lb4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.model.a.j.b():void");
    }

    @Override // com.opos.mobad.model.e.a
    public void d(AdData adData) {
        String str;
        int i;
        com.opos.cmn.an.f.a.b("mLoader", "onLoadResourceSucc");
        if (adData == null || adData.f().size() <= 0 || adData.f().get(0) == null) {
            str = "";
            i = 0;
        } else {
            AdItemData adItemData = adData.f().get(0);
            str = adItemData.c();
            i = adItemData.ab();
        }
        this.m.a(this.n, str, this.c == this.f8489a, this.d.i(), i, this.d.k(), this.d.j());
        super.d(adData);
        i();
    }

    @Override // com.opos.mobad.model.e.a
    public boolean b(AdData adData) {
        com.opos.cmn.an.f.a.b("mLoader", "onLoadFail");
        if (adData == null) {
            adData = new AdData(-1, "unknown error.");
        }
        this.m.a(this.n, adData.d(), adData.e(), this.c == this.f8489a, this.d.i(), this.d.k(), this.d.j());
        return super.b(adData);
    }
}
