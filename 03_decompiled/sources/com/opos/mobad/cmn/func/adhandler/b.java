package com.opos.mobad.cmn.func.adhandler;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.os.RemoteException;
import android.text.TextUtils;
import com.opos.cmn.i.l;
import com.opos.mobad.cmn.func.a;
import com.opos.mobad.cmn.func.adhandler.a.b;
import com.opos.mobad.cmn.func.adhandler.a.d;
import com.opos.mobad.cmn.func.adhandler.a.h;
import com.opos.mobad.cmn.func.adhandler.a.i;
import com.opos.mobad.cmn.func.adhandler.a.j;
import com.opos.mobad.cmn.func.adhandler.a.k;
import com.opos.mobad.cmn.func.adhandler.a.m;
import com.opos.mobad.cmn.func.adhandler.a.n;
import com.opos.mobad.cmn.func.adhandler.f;
import com.opos.mobad.cmn.service.pkginstall.c;
import com.opos.mobad.model.data.ApkSignerData;
import com.opos.mobad.service.f.b;
import com.opos.mobad.t.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private com.opos.mobad.b f8110a;
    private String b;
    private com.opos.mobad.cmn.func.a c;
    private com.opos.mobad.cmn.func.adhandler.f d;
    private com.opos.mobad.ad.f e;

    public interface a {
        void a(int i, int i2, String str, String str2);

        void a(int i, int i2, String str, String str2, String str3);

        void b(int i, int i2, String str, String str2);
    }

    /* renamed from: com.opos.mobad.cmn.func.adhandler.b$b, reason: collision with other inner class name */
    public interface InterfaceC0923b {
        void a(c cVar);
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public final int f8119a;
        public final int b;
        public int c;

        public c(int i, int i2) {
            this.b = i2;
            this.f8119a = i;
        }

        public c a(int i) {
            this.c = i;
            return this;
        }

        public String toString() {
            return "Result{resultType=" + this.f8119a + ", resultCode=" + this.b + '}';
        }

        public boolean a() {
            return this.b == 1;
        }
    }

    public interface d {
        void a(e eVar);
    }

    public static class e {

        /* renamed from: a, reason: collision with root package name */
        public com.opos.mobad.cmn.func.adhandler.d f8120a;
        public c b;
        public c c;
        private List<c> d = new ArrayList();

        public e a(c cVar) {
            this.b = cVar;
            this.c = cVar;
            return this;
        }

        public e b(c cVar) {
            this.d.add(cVar);
            this.c = cVar;
            return this;
        }

        public boolean c() {
            return a() || b();
        }

        public String toString() {
            return "ResultObject{, targetResult=" + this.b + ", lastResult=" + this.c + ", mBaseResult=" + this.d + '}';
        }

        public e a(com.opos.mobad.cmn.func.adhandler.d dVar) {
            this.f8120a = dVar;
            return this;
        }

        public boolean b() {
            c cVar = this.c;
            return cVar != null && cVar.a();
        }

        public boolean a() {
            c cVar = this.b;
            return cVar != null && cVar.a();
        }
    }

    public static class f {

        /* renamed from: a, reason: collision with root package name */
        private String f8121a;
        private String b;
        private String c;
        private Signature d;

        public f(Signature signature) {
            this.d = signature;
        }

        public String a() {
            if (!TextUtils.isEmpty(this.f8121a)) {
                return this.f8121a;
            }
            try {
                this.f8121a = l.a("md5", this.d);
            } catch (Exception e) {
                com.opos.cmn.an.f.a.b("AdHandlerCombination", "", e);
            }
            return this.f8121a;
        }

        public String b() {
            if (!TextUtils.isEmpty(this.b)) {
                return this.b;
            }
            try {
                this.b = l.a("sha1", this.d);
            } catch (Exception e) {
                com.opos.cmn.an.f.a.b("AdHandlerCombination", "", e);
            }
            return this.b;
        }

        public String c() {
            if (!TextUtils.isEmpty(this.c)) {
                return this.c;
            }
            try {
                this.c = l.a("sha256", this.d);
            } catch (Exception e) {
                com.opos.cmn.an.f.a.b("AdHandlerCombination", "", e);
            }
            return this.c;
        }
    }

    public class g extends a.AbstractBinderC0973a {
        private com.opos.mobad.t.a b;

        public g(com.opos.mobad.t.a aVar) {
            this.b = aVar;
        }

        @Override // com.opos.mobad.t.a
        public void a() throws RemoteException {
            com.opos.mobad.t.a aVar = this.b;
            if (aVar != null) {
                aVar.a();
            }
        }

        @Override // com.opos.mobad.t.a
        public void a(com.opos.mobad.t.b bVar) throws RemoteException {
            com.opos.mobad.t.a aVar = this.b;
            if (aVar != null) {
                aVar.a(bVar);
            }
        }

        @Override // com.opos.mobad.t.a
        public void a(final Map map) throws RemoteException {
            com.opos.cmn.an.f.a.a("AdHandlerCombination", "web onDlClick=" + map + ",mDlClickListener=" + b.this.e);
            com.opos.mobad.service.c.a(new Runnable() { // from class: com.opos.mobad.cmn.func.adhandler.b.g.1
                @Override // java.lang.Runnable
                public void run() {
                    if (b.this.e != null) {
                        b.this.e.a(map);
                    }
                }
            });
        }
    }

    public b(com.opos.mobad.b bVar, String str, com.opos.mobad.cmn.func.a aVar, com.opos.mobad.cmn.func.adhandler.f fVar) {
        this.f8110a = bVar;
        this.b = str;
        this.c = aVar;
        this.d = fVar;
    }

    private int a(ApkSignerData apkSignerData, List<f> list) {
        if (TextUtils.isEmpty(apkSignerData.f8517a) && TextUtils.isEmpty(apkSignerData.b) && TextUtils.isEmpty(apkSignerData.c)) {
            return -1;
        }
        for (int i = 0; i < list.size(); i++) {
            f fVar = list.get(i);
            if ((TextUtils.isEmpty(apkSignerData.f8517a) || apkSignerData.f8517a.equals(fVar.a())) && ((TextUtils.isEmpty(apkSignerData.b) || apkSignerData.b.equals(fVar.b())) && (TextUtils.isEmpty(apkSignerData.c) || apkSignerData.c.equals(fVar.c())))) {
                return i;
            }
        }
        return -1;
    }

    private void c(com.opos.mobad.cmn.func.adhandler.d dVar) {
        if (dVar == null) {
            return;
        }
        com.opos.mobad.cmn.func.adhandler.a.a aVar = (com.opos.mobad.cmn.func.adhandler.a.a) dVar.f;
        if (aVar == null || !aVar.a()) {
            a(dVar, 16, 2, dVar.d);
        } else if (a(dVar, aVar, dVar.d)) {
            a(dVar, aVar.b, aVar.f8095a, dVar.d);
        }
    }

    private void d(com.opos.mobad.cmn.func.adhandler.d dVar) {
        if (dVar == null) {
            return;
        }
        com.opos.mobad.cmn.func.adhandler.a.g gVar = (com.opos.mobad.cmn.func.adhandler.a.g) dVar.f;
        if (gVar == null || !gVar.a()) {
            a(dVar, 15, -1, dVar.d);
            return;
        }
        String str = gVar.f8102a;
        try {
            com.opos.cmn.an.f.a.b("AdHandlerCombination", "loadWebPage url=" + str);
            String a2 = -1 != com.opos.mobad.cmn.func.b.g.c(str) ? com.opos.mobad.cmn.func.b.g.a(gVar.b, gVar.c, str, this.b) : "";
            String a3 = com.opos.mobad.cmn.func.b.g.a(this.f8110a.b(), str, (int[]) null, 0L);
            c.b bVar = dVar.c;
            if (bVar != null) {
                com.opos.mobad.cmn.func.b.g.a(bVar);
            }
            this.c.a(this.f8110a, this.b, a3, dVar.a(), a2, gVar.d);
            a(dVar, 15, 1, dVar.d);
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.a("AdHandlerCombination", "", (Throwable) e2);
            a(dVar, 15, -2, dVar.d);
        }
    }

    private void e(com.opos.mobad.cmn.func.adhandler.d dVar) {
        int i;
        if (dVar == null) {
            return;
        }
        com.opos.mobad.cmn.func.adhandler.a.l lVar = (com.opos.mobad.cmn.func.adhandler.a.l) dVar.f;
        if (lVar == null || !lVar.a()) {
            i = -1;
        } else {
            this.c.a(this.f8110a.b(), lVar.f8107a, lVar.b, lVar.c, lVar.d);
            i = 1;
        }
        a(dVar, 14, i, dVar.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(com.opos.mobad.cmn.func.adhandler.d dVar) {
        com.opos.mobad.cmn.func.adhandler.a.e eVar = dVar.f;
        if (eVar instanceof com.opos.mobad.cmn.func.adhandler.a.a) {
            c(dVar);
            return;
        }
        if (eVar instanceof com.opos.mobad.cmn.func.adhandler.a.l) {
            e(dVar);
            return;
        }
        if (eVar instanceof com.opos.mobad.cmn.func.adhandler.a.g) {
            d(dVar);
        } else if (com.opos.mobad.cmn.func.adhandler.b.a.a(eVar)) {
            a(dVar, dVar.d);
        } else {
            a(dVar, 0, -1, dVar.d);
        }
    }

    private void c(com.opos.mobad.cmn.func.adhandler.d dVar, n nVar, InterfaceC0923b interfaceC0923b) {
        int i;
        dVar.e.a(b.EnumC0969b.BROWSER).a("1");
        String str = nVar.f8109a;
        int i2 = nVar instanceof n.b ? 12 : 2;
        if (nVar.a()) {
            String a2 = com.opos.mobad.service.f.c.a(this.f8110a.b(), str, dVar.e);
            com.opos.cmn.an.f.a.b("AdHandlerCombination", "loadWebPageByBrowser url=" + a2);
            this.c.c(this.f8110a.b(), a2);
            i = 1;
        } else {
            i = -1;
        }
        a(dVar, i2, i, interfaceC0923b);
    }

    private void b(com.opos.mobad.cmn.func.adhandler.d dVar, n nVar, InterfaceC0923b interfaceC0923b) {
        String a2;
        String a3;
        String str;
        String str2;
        String str3 = "";
        String str4 = "AdHandlerCombination";
        int i = nVar instanceof n.c ? 13 : 3;
        if (nVar == null || !nVar.a()) {
            a(dVar, i, -1, interfaceC0923b);
            return;
        }
        dVar.e.a(b.EnumC0969b.WEB_VIEW).a("1");
        try {
            com.opos.cmn.an.f.a.b("AdHandlerCombination", "loadWebPage url=" + nVar.f8109a);
            if (-1 != com.opos.mobad.cmn.func.b.g.c(nVar.f8109a)) {
                try {
                    a2 = com.opos.mobad.cmn.func.b.g.a(nVar.b, nVar.c, nVar.f8109a, this.b);
                } catch (Exception e2) {
                    e = e2;
                    com.opos.cmn.an.f.a.a(str4, str3, (Throwable) e);
                    a(dVar, i, -2, interfaceC0923b);
                }
            } else {
                a2 = "";
            }
            a3 = com.opos.mobad.service.f.c.a(this.f8110a.b(), nVar.f8109a, dVar.e);
            c.b bVar = dVar.c;
            if (bVar != null) {
                com.opos.mobad.cmn.func.b.g.a(bVar);
            }
        } catch (Exception e3) {
            e = e3;
        }
        try {
            if (!TextUtils.isEmpty(nVar.f)) {
                str = "";
                str2 = "AdHandlerCombination";
                this.c.a(this.f8110a, this.b, a3, dVar.f8125a, a2, nVar.f, new g(nVar.d), nVar.e, nVar.g);
            } else {
                str = "";
                str2 = "AdHandlerCombination";
                this.c.a(this.f8110a, this.b, a3, dVar.f8125a, a2, new g(null));
            }
            a(dVar, i, 1, interfaceC0923b);
        } catch (Exception e4) {
            e = e4;
            str3 = str;
            str4 = str2;
            com.opos.cmn.an.f.a.a(str4, str3, (Throwable) e);
            a(dVar, i, -2, interfaceC0923b);
        }
    }

    public com.opos.mobad.cmn.func.adhandler.a.e a(List<com.opos.mobad.cmn.func.adhandler.a.e> list, int i) {
        if (list == null || list.size() <= 0 || i >= list.size()) {
            return null;
        }
        return list.get(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, int i2, int i3, InterfaceC0923b interfaceC0923b) {
        if (interfaceC0923b != null) {
            c cVar = new c(i, i2);
            cVar.a(i3);
            interfaceC0923b.a(cVar);
        }
    }

    public void a(com.opos.mobad.ad.f fVar) {
        this.e = fVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(com.opos.mobad.cmn.func.adhandler.a.e r3, final com.opos.mobad.cmn.func.adhandler.f r4, final com.opos.mobad.cmn.func.adhandler.f.a r5) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof com.opos.mobad.cmn.func.adhandler.a.b.d
            java.lang.String r1 = "AdHandlerCombination"
            if (r0 != 0) goto L4f
            boolean r0 = r3 instanceof com.opos.mobad.cmn.func.adhandler.a.b.C0922b
            if (r0 != 0) goto L4f
            boolean r0 = r3 instanceof com.opos.mobad.cmn.func.adhandler.a.a.a
            if (r0 != 0) goto L4f
            boolean r0 = r3 instanceof com.opos.mobad.cmn.func.adhandler.a.d.a
            if (r0 != 0) goto L4f
            boolean r0 = r3 instanceof com.opos.mobad.cmn.func.adhandler.a.i
            if (r0 != 0) goto L4f
            boolean r0 = r3 instanceof com.opos.mobad.cmn.func.adhandler.a.d
            if (r0 != 0) goto L4f
            boolean r0 = r3 instanceof com.opos.mobad.cmn.func.adhandler.a.b.a
            if (r0 != 0) goto L4f
            boolean r0 = r3 instanceof com.opos.mobad.cmn.func.adhandler.a.n.b
            if (r0 != 0) goto L4f
            boolean r0 = r3 instanceof com.opos.mobad.cmn.func.adhandler.a.n.a
            if (r0 == 0) goto L27
            goto L4f
        L27:
            boolean r0 = r3 instanceof com.opos.mobad.cmn.func.adhandler.a.h
            if (r0 != 0) goto L33
            boolean r0 = r3 instanceof com.opos.mobad.cmn.func.adhandler.a.c
            if (r0 != 0) goto L33
            boolean r3 = r3 instanceof com.opos.mobad.cmn.func.adhandler.a.j
            if (r3 == 0) goto L62
        L33:
            java.lang.String r3 = "Type to request verify"
            com.opos.cmn.an.f.a.b(r1, r3)
            if (r4 == 0) goto L62
            boolean r3 = r4.b()
            if (r3 == 0) goto L62
            boolean r3 = r4.a()
            if (r3 == 0) goto L62
            com.opos.mobad.cmn.func.adhandler.b$3 r3 = new com.opos.mobad.cmn.func.adhandler.b$3
            r3.<init>()
        L4b:
            com.opos.cmn.an.j.b.c(r3)
            return
        L4f:
            java.lang.String r3 = "Type to request keyGuard"
            com.opos.cmn.an.f.a.b(r1, r3)
            if (r4 == 0) goto L62
            boolean r3 = r4.b()
            if (r3 == 0) goto L62
            com.opos.mobad.cmn.func.adhandler.b$2 r3 = new com.opos.mobad.cmn.func.adhandler.b$2
            r3.<init>()
            goto L4b
        L62:
            java.lang.String r3 = "Type to default"
            com.opos.cmn.an.f.a.b(r1, r3)
            if (r5 == 0) goto L6c
            r5.a()
        L6c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.cmn.func.adhandler.b.a(com.opos.mobad.cmn.func.adhandler.a.e, com.opos.mobad.cmn.func.adhandler.f, com.opos.mobad.cmn.func.adhandler.f$a):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(e eVar, d dVar) {
        if (dVar != null) {
            dVar.a(eVar);
        }
    }

    public void a(final com.opos.mobad.cmn.func.adhandler.d dVar) {
        if (dVar == null) {
            return;
        }
        com.opos.mobad.cmn.func.adhandler.f fVar = this.d;
        if (fVar != null && fVar.b()) {
            a(dVar.f, fVar, new f.a() { // from class: com.opos.mobad.cmn.func.adhandler.b.1
                @Override // com.opos.mobad.cmn.func.adhandler.f.a
                public void a() {
                    com.opos.cmn.an.f.a.b("AdHandlerCombination", "execute keyguard success");
                    b.this.b(dVar);
                }

                @Override // com.opos.mobad.cmn.func.adhandler.f.a
                public void b() {
                    com.opos.cmn.an.f.a.b("AdHandlerCombination", "execute keyguard fail");
                    b bVar = b.this;
                    com.opos.mobad.cmn.func.adhandler.d dVar2 = dVar;
                    bVar.a(dVar2, dVar2.f.b(), -4, dVar.d);
                }
            });
        } else {
            com.opos.cmn.an.f.a.b("AdHandlerCombination", "execute without lock Handler");
            b(dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.opos.mobad.cmn.func.adhandler.d dVar, int i, int i2, InterfaceC0923b interfaceC0923b) {
        if (interfaceC0923b != null) {
            interfaceC0923b.a(new c(i, i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.opos.mobad.cmn.func.adhandler.d dVar, int i, int i2, d dVar2) {
        if (dVar2 != null) {
            dVar2.a(new e().a(dVar).a(new c(i, i2)));
        }
    }

    private void a(com.opos.mobad.cmn.func.adhandler.d dVar, b.c cVar, InterfaceC0923b interfaceC0923b) {
        String str;
        if (cVar != null) {
            try {
                if (cVar.a() && this.c.b(this.f8110a.b(), cVar.f8096a)) {
                    a(dVar, 18, 1, interfaceC0923b);
                    str = "handleGoogleMarket open deeplink success.extraUrl = " + cVar.f8096a;
                    com.opos.cmn.an.f.a.b("AdHandlerCombination", str);
                }
            } catch (Exception e2) {
                com.opos.cmn.an.f.a.a("AdHandlerCombination", "", (Throwable) e2);
                return;
            }
        }
        a(dVar, 18, -1, interfaceC0923b);
        str = "handleGoogleMarket open deeplink fail.";
        com.opos.cmn.an.f.a.b("AdHandlerCombination", str);
    }

    private void a(com.opos.mobad.cmn.func.adhandler.d dVar, b.d dVar2, InterfaceC0923b interfaceC0923b) {
        String str;
        if (dVar2 != null) {
            try {
                if (dVar2.a() && this.c.b(this.f8110a.b(), dVar2.f8096a)) {
                    a(dVar, 5, 1, interfaceC0923b);
                    str = "handleDeepLink open deeplink success.extraUrl = " + dVar2.f8096a;
                    com.opos.cmn.an.f.a.b("AdHandlerCombination", str);
                }
            } catch (Exception e2) {
                com.opos.cmn.an.f.a.a("AdHandlerCombination", "", (Throwable) e2);
                return;
            }
        }
        a(dVar, 5, -1, interfaceC0923b);
        str = "handleDeepLink open deeplink fail.open homepage";
        com.opos.cmn.an.f.a.b("AdHandlerCombination", str);
    }

    private void a(com.opos.mobad.cmn.func.adhandler.d dVar, com.opos.mobad.cmn.func.adhandler.a.b bVar, InterfaceC0923b interfaceC0923b) {
        if (bVar != null) {
            try {
                if (!TextUtils.isEmpty(bVar.f8096a) && this.c.b(this.f8110a.b(), bVar.f8096a)) {
                    com.opos.cmn.an.f.a.b("AdHandlerCombination", "handleDetailPage targetUrl=" + bVar.f8096a + " success.");
                    a(dVar, 11, 1, interfaceC0923b);
                    return;
                }
            } catch (Exception e2) {
                com.opos.cmn.an.f.a.a("AdHandlerCombination", "", (Throwable) e2);
                return;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("handleDetailPage targetUrl=");
        sb.append(bVar != null ? bVar.f8096a : com.igexin.push.core.b.m);
        sb.append(" fail.");
        com.opos.cmn.an.f.a.b("AdHandlerCombination", sb.toString());
        a(dVar, 11, -1, interfaceC0923b);
    }

    private void a(com.opos.mobad.cmn.func.adhandler.d dVar, final com.opos.mobad.cmn.func.adhandler.a.c cVar, InterfaceC0923b interfaceC0923b) {
        if (cVar != null) {
            try {
                if (cVar.a()) {
                    String str = cVar.f8097a;
                    String str2 = cVar.b;
                    String str3 = cVar.d;
                    String str4 = cVar.c;
                    com.opos.cmn.an.f.a.b("AdHandlerCombination", "handleDownloader pkgName=" + str2 + ",appName=" + str3 + ",md5=" + str4 + ",url=" + str);
                    if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                        a(dVar, 7, -1, interfaceC0923b);
                        return;
                    }
                    this.f8110a.l().a(this.f8110a.n().b(), this.f8110a.n().c());
                    this.f8110a.l().a(str, str2, str4, str3, new com.opos.mobad.cmn.service.a.c() { // from class: com.opos.mobad.cmn.func.adhandler.b.7
                        @Override // com.opos.mobad.cmn.service.a.c
                        public void a(int i, int i2, String str5, String str6) {
                            a aVar = cVar.f;
                            if (aVar != null) {
                                aVar.a(i, i2, str5, str6);
                            }
                        }

                        @Override // com.opos.mobad.cmn.service.a.c
                        public void b(int i, int i2, String str5, String str6) {
                        }

                        @Override // com.opos.mobad.cmn.service.a.c
                        public void c(int i, int i2, String str5, String str6) {
                        }

                        @Override // com.opos.mobad.cmn.service.a.c
                        public void d(int i, int i2, String str5, String str6) {
                        }

                        @Override // com.opos.mobad.cmn.service.a.c
                        public void e(int i, int i2, String str5, String str6) {
                        }

                        public boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (obj == null || obj.hashCode() != hashCode()) {
                                return super.equals(obj);
                            }
                            return true;
                        }

                        @Override // com.opos.mobad.cmn.service.a.c
                        public void f(int i, int i2, String str5, String str6) {
                            a aVar = cVar.f;
                            if (aVar != null) {
                                aVar.b(i, i2, str5, str6);
                            }
                        }

                        public int hashCode() {
                            String str5 = cVar.e;
                            return TextUtils.isEmpty(str5) ? super.hashCode() : str5.hashCode();
                        }

                        @Override // com.opos.mobad.cmn.service.a.c
                        public void a(int i, int i2, String str5, String str6, String str7) {
                            a aVar = cVar.f;
                            if (aVar != null) {
                                aVar.a(i, i2, str5, str6, str7);
                            }
                        }
                    });
                    a(dVar, 7, 1, interfaceC0923b);
                    return;
                }
            } catch (Exception e2) {
                com.opos.cmn.an.f.a.a("AdHandlerCombination", "", (Throwable) e2);
                return;
            }
        }
        a(dVar, 7, -1, interfaceC0923b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.opos.mobad.cmn.func.adhandler.d dVar, com.opos.mobad.cmn.func.adhandler.a.e eVar, InterfaceC0923b interfaceC0923b) {
        com.opos.cmn.an.f.a.b("AdHandlerCombination", "handlerClickAction dataType: " + eVar.getClass().getName());
        if (eVar instanceof b.d) {
            a(dVar, (b.d) eVar, interfaceC0923b);
            return;
        }
        if (eVar instanceof b.C0922b) {
            a(dVar, (b.C0922b) eVar, interfaceC0923b);
            return;
        }
        if (eVar instanceof com.opos.mobad.cmn.func.adhandler.a.a.a) {
            ((com.opos.mobad.cmn.func.adhandler.a.a.a) eVar).a(this.f8110a, dVar, interfaceC0923b);
            return;
        }
        if (eVar instanceof d.a) {
            a(dVar, (d.a) eVar, interfaceC0923b);
            return;
        }
        if (eVar instanceof h) {
            a(dVar, (h) eVar, interfaceC0923b);
            return;
        }
        if (eVar instanceof com.opos.mobad.cmn.func.adhandler.a.c) {
            a(dVar, (com.opos.mobad.cmn.func.adhandler.a.c) eVar, interfaceC0923b);
            return;
        }
        if (eVar instanceof j) {
            a(dVar, (j) eVar, interfaceC0923b);
            return;
        }
        if (eVar instanceof b.c) {
            a(dVar, (b.c) eVar, interfaceC0923b);
            return;
        }
        if (eVar instanceof k) {
            a(dVar, (k) eVar, interfaceC0923b);
            return;
        }
        if (eVar instanceof n) {
            a(dVar, (n) eVar, interfaceC0923b);
            return;
        }
        if (eVar instanceof com.opos.mobad.cmn.func.adhandler.a.d) {
            a(dVar, (com.opos.mobad.cmn.func.adhandler.a.d) eVar, interfaceC0923b);
            return;
        }
        if (eVar instanceof b.a) {
            a(dVar, (com.opos.mobad.cmn.func.adhandler.a.b) eVar, interfaceC0923b);
            return;
        }
        if (eVar instanceof com.opos.mobad.cmn.func.adhandler.a.f) {
            a(dVar, (com.opos.mobad.cmn.func.adhandler.a.f) eVar, interfaceC0923b);
            return;
        }
        if (eVar instanceof i) {
            a(dVar, (i) eVar, interfaceC0923b);
        } else if (eVar instanceof m) {
            a(dVar, (m) eVar, interfaceC0923b);
        } else {
            a(dVar, 0, -2, interfaceC0923b);
        }
    }

    private void a(final com.opos.mobad.cmn.func.adhandler.d dVar, com.opos.mobad.cmn.func.adhandler.a.f fVar, final InterfaceC0923b interfaceC0923b) {
        if (fVar != null) {
            try {
                if (fVar.a()) {
                    this.c.a(this.f8110a.b(), fVar.f8101a, fVar.b, fVar.c, new a.InterfaceC0919a() { // from class: com.opos.mobad.cmn.func.adhandler.b.6
                        @Override // com.opos.mobad.cmn.func.a.InterfaceC0919a
                        public void a() {
                            b.this.a(dVar, 6, 1, interfaceC0923b);
                            com.opos.cmn.an.f.a.a("AdHandlerCombination", "handleInstant open instant success.");
                        }

                        @Override // com.opos.mobad.cmn.func.a.InterfaceC0919a
                        public void a(int i, String str) {
                            b.this.a(6, -3, i, interfaceC0923b);
                            com.opos.cmn.an.f.a.a("AdHandlerCombination", "handleInstant open instant fail.open web, code:" + i + ",msg:" + str);
                        }
                    }, fVar.d);
                }
            } catch (Exception e2) {
                com.opos.cmn.an.f.a.a("AdHandlerCombination", "", (Throwable) e2);
                return;
            }
        }
        a(dVar, 6, -1, interfaceC0923b);
        com.opos.cmn.an.f.a.b("AdHandlerCombination", "handleInstant open instant fail.open web");
    }

    private void a(com.opos.mobad.cmn.func.adhandler.d dVar, h hVar, InterfaceC0923b interfaceC0923b) {
        com.opos.cmn.an.f.a.b("AdHandlerCombination", "handleDeeplinkDLApk posId=" + this.b);
        if (hVar == null || !hVar.a()) {
            com.opos.cmn.an.f.a.b("AdHandlerCombination", "handleDeeplinkDLApk null data");
            a(dVar, 1, -1, interfaceC0923b);
            return;
        }
        if (hVar.f8103a ? this.c.e(this.f8110a.b(), hVar.b) : this.c.d(this.f8110a.b(), hVar.b)) {
            com.opos.cmn.an.f.a.b("AdHandlerCombination", "handleDeeplinkDLApk deepLinkUrl=" + hVar.b + " = true ,isSafeJump = " + hVar.f8103a);
            a(dVar, 1, 1, interfaceC0923b);
            return;
        }
        com.opos.cmn.an.f.a.b("AdHandlerCombination", "handleDeeplinkDLApk deepLinkUrl=" + hVar.b + " = false ,isSafeJump = " + hVar.f8103a);
        a(dVar, 1, -1, interfaceC0923b);
    }

    private void a(com.opos.mobad.cmn.func.adhandler.d dVar, i iVar, InterfaceC0923b interfaceC0923b) {
        String str;
        if (iVar != null) {
            try {
                if (iVar.a()) {
                    if (this.c.a(this.f8110a.b(), iVar.c, iVar.f8104a, iVar.b)) {
                        a(dVar, 8, 1, interfaceC0923b);
                        str = "handleMiniProgram open success.";
                    } else {
                        a(dVar, 8, -3, interfaceC0923b);
                        str = "handleMiniProgram open fail.open web";
                    }
                    com.opos.cmn.an.f.a.a("AdHandlerCombination", str);
                    return;
                }
            } catch (Exception e2) {
                com.opos.cmn.an.f.a.a("AdHandlerCombination", "", (Throwable) e2);
                return;
            }
        }
        a(dVar, 8, -1, interfaceC0923b);
        com.opos.cmn.an.f.a.b("AdHandlerCombination", "handleMiniProgram error param instant fail.open web");
    }

    private void a(com.opos.mobad.cmn.func.adhandler.d dVar, j jVar, InterfaceC0923b interfaceC0923b) {
        if (jVar == null || !jVar.a()) {
            com.opos.cmn.an.f.a.a("AdHandlerCombination", "handleDLApk null data");
            a(dVar, 1, -1, interfaceC0923b);
            return;
        }
        if (this.c.a(this.f8110a.b(), jVar.f8105a, this.b, jVar.b, jVar.c, jVar.d, jVar.e, jVar.f)) {
            com.opos.cmn.an.f.a.a("AdHandlerCombination", "handleDLApk pkgName" + jVar.f8105a + " = true");
            a(dVar, 1, 1, interfaceC0923b);
            return;
        }
        com.opos.cmn.an.f.a.a("AdHandlerCombination", "handleDLApk pkgName=" + jVar.f8105a + " = false");
        a(dVar, 1, -2, interfaceC0923b);
    }

    private void a(com.opos.mobad.cmn.func.adhandler.d dVar, k kVar, InterfaceC0923b interfaceC0923b) {
        int i;
        com.opos.cmn.an.f.a.b("AdHandlerCombination", "handleOverseaOPPOMarket posId=" + this.b);
        if (kVar == null || !kVar.a()) {
            com.opos.cmn.an.f.a.b("AdHandlerCombination", "handleOverseaOPPOMarket null data");
            a(dVar, 17, -1, interfaceC0923b);
            return;
        }
        if (this.c.e(this.f8110a.b(), kVar.b)) {
            com.opos.cmn.an.f.a.b("AdHandlerCombination", "handleOverseaOPPOMarket deepLinkUrl=" + kVar.b + " = true ");
            i = 1;
        } else {
            com.opos.cmn.an.f.a.b("AdHandlerCombination", "handleOverseaOPPOMarket deepLinkUrl=" + kVar.b + " = false ");
            i = -3;
        }
        a(dVar, 17, i, interfaceC0923b);
    }

    private void a(com.opos.mobad.cmn.func.adhandler.d dVar, m mVar, InterfaceC0923b interfaceC0923b) {
        String str;
        if (mVar != null) {
            try {
                if (mVar.a()) {
                    if (this.c.b(this.f8110a.b(), mVar.f8108a, mVar.b, mVar.c)) {
                        a(dVar, 19, 1, interfaceC0923b);
                        str = "handleWeChatNativePage open success.";
                    } else {
                        a(dVar, 19, -3, interfaceC0923b);
                        str = "handleWeChatNativePage open fail.";
                    }
                    com.opos.cmn.an.f.a.a("AdHandlerCombination", str);
                    return;
                }
            } catch (Throwable th) {
                com.opos.cmn.an.f.a.a("AdHandlerCombination", "handleWeChatNativePage exception", th);
                return;
            }
        }
        a(dVar, 19, -1, interfaceC0923b);
        com.opos.cmn.an.f.a.b("AdHandlerCombination", "handleWeChatNativePage error param instant fail.");
    }

    private void a(com.opos.mobad.cmn.func.adhandler.d dVar, n nVar, InterfaceC0923b interfaceC0923b) {
        if ((nVar instanceof n.b) || (nVar instanceof n.a)) {
            c(dVar, nVar, interfaceC0923b);
        } else {
            b(dVar, nVar, interfaceC0923b);
        }
    }

    private void a(final com.opos.mobad.cmn.func.adhandler.d dVar, final d dVar2) {
        if (dVar == null) {
            return;
        }
        com.opos.cmn.an.j.b.d(new Runnable() { // from class: com.opos.mobad.cmn.func.adhandler.b.4
            @Override // java.lang.Runnable
            public void run() {
                final e eVar = new e();
                eVar.a(dVar);
                com.opos.cmn.an.f.a.b("AdHandlerCombination", "handleAdClickAction adItemData=", dVar.a());
                b bVar = b.this;
                com.opos.mobad.cmn.func.adhandler.d dVar3 = dVar;
                bVar.a(dVar3, dVar3.f, new InterfaceC0923b() { // from class: com.opos.mobad.cmn.func.adhandler.b.4.1
                    @Override // com.opos.mobad.cmn.func.adhandler.b.InterfaceC0923b
                    public void a(c cVar) {
                        if (cVar != null) {
                            eVar.a(cVar);
                            if (cVar.a()) {
                                AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                                b.this.a(eVar, dVar2);
                                return;
                            }
                        }
                        AnonymousClass4 anonymousClass42 = AnonymousClass4.this;
                        b.this.a(dVar, eVar, dVar2, 0);
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final com.opos.mobad.cmn.func.adhandler.d dVar, final e eVar, final d dVar2, final int i) {
        com.opos.mobad.cmn.func.adhandler.a.e a2 = a(dVar.g, i);
        if (a2 == null) {
            a(eVar, dVar2);
        } else {
            a(dVar, a2, new InterfaceC0923b() { // from class: com.opos.mobad.cmn.func.adhandler.b.5
                @Override // com.opos.mobad.cmn.func.adhandler.b.InterfaceC0923b
                public void a(c cVar) {
                    if (cVar != null) {
                        eVar.b(cVar);
                        if (cVar.a()) {
                            b.this.a(eVar, dVar2);
                        } else {
                            b.this.a(dVar, eVar, dVar2, i + 1);
                        }
                    }
                }
            });
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
    
        a(r3, 16, 6, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(com.opos.mobad.cmn.func.adhandler.d r3, java.lang.String r4, java.lang.String r5, com.opos.mobad.cmn.func.adhandler.b.d r6) {
        /*
            r2 = this;
            r0 = 16
            android.content.Intent r1 = new android.content.Intent     // Catch: java.lang.Exception -> L43
            r1.<init>(r4)     // Catch: java.lang.Exception -> L43
            r1.setPackage(r5)     // Catch: java.lang.Exception -> L43
            com.opos.mobad.b r4 = r2.f8110a     // Catch: java.lang.Exception -> L43
            android.content.Context r4 = r4.b()     // Catch: java.lang.Exception -> L43
            android.content.pm.PackageManager r4 = r4.getPackageManager()     // Catch: java.lang.Exception -> L43
            r5 = 128(0x80, float:1.8E-43)
            java.util.List r4 = r4.queryIntentServices(r1, r5)     // Catch: java.lang.Exception -> L43
            if (r4 == 0) goto L45
            int r4 = r4.size()     // Catch: java.lang.Exception -> L43
            r5 = 1
            if (r4 == r5) goto L24
            goto L45
        L24:
            java.lang.String r4 = "from"
            com.opos.mobad.b r5 = r2.f8110a     // Catch: java.lang.Exception -> L43
            android.content.Context r5 = r5.b()     // Catch: java.lang.Exception -> L43
            java.lang.String r5 = r5.getPackageName()     // Catch: java.lang.Exception -> L43
            r1.putExtra(r4, r5)     // Catch: java.lang.Exception -> L43
            com.opos.mobad.b r4 = r2.f8110a     // Catch: java.lang.Exception -> L43
            android.content.Context r4 = r4.b()     // Catch: java.lang.Exception -> L43
            r4.startService(r1)     // Catch: java.lang.Exception -> L43
            if (r6 == 0) goto L59
            r4 = 0
            r2.a(r3, r0, r4, r6)     // Catch: java.lang.Exception -> L43
            goto L59
        L43:
            r4 = move-exception
            goto L4c
        L45:
            if (r6 == 0) goto L4b
            r4 = 6
            r2.a(r3, r0, r4, r6)     // Catch: java.lang.Exception -> L43
        L4b:
            return
        L4c:
            java.lang.String r5 = "AdHandlerCombination"
            java.lang.String r1 = ""
            com.opos.cmn.an.f.a.b(r5, r1, r4)
            if (r6 == 0) goto L59
            r4 = 7
            r2.a(r3, r0, r4, r6)
        L59:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.cmn.func.adhandler.b.a(com.opos.mobad.cmn.func.adhandler.d, java.lang.String, java.lang.String, com.opos.mobad.cmn.func.adhandler.b$d):void");
    }

    public static boolean a(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 17:
            case 18:
            case 19:
            case 20:
                return true;
            case 14:
            case 15:
            case 16:
            default:
                return false;
        }
    }

    private boolean a(com.opos.mobad.cmn.func.adhandler.d dVar, com.opos.mobad.cmn.func.adhandler.a.a aVar, d dVar2) {
        PackageInfo packageInfo;
        Signature[] signatureArr;
        SigningInfo signingInfo;
        PackageManager packageManager = this.f8110a.b().getPackageManager();
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                packageInfo = packageManager.getPackageInfo(aVar.f8095a, 134217856);
                if (packageInfo == null) {
                    if (dVar2 != null) {
                        a(dVar, 16, 3, dVar2);
                    }
                    return false;
                }
                signingInfo = packageInfo.signingInfo;
                signatureArr = signingInfo.getApkContentsSigners();
            } else {
                packageInfo = packageManager.getPackageInfo(aVar.f8095a, 192);
                if (packageInfo == null) {
                    if (dVar2 != null) {
                        a(dVar, 16, 3, dVar2);
                    }
                    return false;
                }
                signatureArr = packageInfo.signatures;
            }
            if (aVar.d > packageInfo.versionCode) {
                if (dVar2 != null) {
                    a(dVar, 16, 4, dVar2);
                }
                return false;
            }
            List<ApkSignerData> list = aVar.c;
            if (list == null || signatureArr == null) {
                if (dVar2 != null) {
                    a(dVar, 16, 5, dVar2);
                }
                return false;
            }
            if (list.size() <= 0 || aVar.c.size() != signatureArr.length) {
                if (dVar2 != null) {
                    a(dVar, 16, 5, dVar2);
                }
                return false;
            }
            ArrayList arrayList = new ArrayList(signatureArr.length);
            for (Signature signature : signatureArr) {
                arrayList.add(new f(signature));
            }
            Iterator<ApkSignerData> it = aVar.c.iterator();
            while (it.hasNext()) {
                int a2 = a(it.next(), arrayList);
                if (a2 < 0) {
                    if (dVar2 != null) {
                        a(dVar, 16, 5, dVar2);
                    }
                    return false;
                }
                arrayList.remove(a2);
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            com.opos.cmn.an.f.a.b("AdHandlerCombination", "activation fail not install");
            if (dVar2 != null) {
                a(dVar, 16, 3, dVar2);
            }
            return false;
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.b("AdHandlerCombination", "activation fail", e2);
            if (dVar2 != null) {
                a(dVar, 16, 1, dVar2);
            }
            return false;
        }
    }

    private boolean a(com.opos.mobad.cmn.func.adhandler.d dVar, b.C0922b c0922b, InterfaceC0923b interfaceC0923b) {
        boolean z = false;
        if (c0922b != null) {
            try {
            } catch (Exception e2) {
                e = e2;
            }
            if (c0922b.a() && this.c.b(this.f8110a.b(), c0922b.f8096a)) {
                a(dVar, 9, 1, interfaceC0923b);
                try {
                    com.opos.cmn.an.f.a.b("AdHandlerCombination", "handleForInstalledDeepLink open deeplink success.extraUrl = " + c0922b.f8096a);
                    z = true;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                    com.opos.cmn.an.f.a.a("AdHandlerCombination", "", (Throwable) e);
                    return z;
                }
                return z;
            }
        }
        a(dVar, 9, -1, interfaceC0923b);
        com.opos.cmn.an.f.a.b("AdHandlerCombination", "handleForInstalledDeepLink open deeplink fail.open homepage");
        return z;
    }

    private boolean a(com.opos.mobad.cmn.func.adhandler.d dVar, d.a aVar, InterfaceC0923b interfaceC0923b) {
        boolean z = false;
        if (aVar != null) {
            try {
                if (aVar.a() && this.c.a(this.f8110a.b(), aVar.f8098a)) {
                    a(dVar, 10, 1, interfaceC0923b);
                    try {
                        com.opos.cmn.an.f.a.b("AdHandlerCombination", "handleHomePage pkgName=" + aVar.f8098a + " success.");
                        return true;
                    } catch (Exception e2) {
                        e = e2;
                        z = true;
                        com.opos.cmn.an.f.a.a("AdHandlerCombination", "", (Throwable) e);
                        return z;
                    }
                }
            } catch (Exception e3) {
                e = e3;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("handleHomePage pkgName=");
        sb.append(aVar != null ? aVar.f8098a : com.igexin.push.core.b.m);
        sb.append(" fail.");
        com.opos.cmn.an.f.a.b("AdHandlerCombination", sb.toString());
        a(dVar, 10, -1, interfaceC0923b);
        return false;
    }

    private boolean a(com.opos.mobad.cmn.func.adhandler.d dVar, com.opos.mobad.cmn.func.adhandler.a.d dVar2, InterfaceC0923b interfaceC0923b) {
        boolean z = false;
        if (dVar2 != null) {
            try {
                if (dVar2.a() && this.c.a(this.f8110a.b(), dVar2.f8098a)) {
                    a(dVar, 4, 1, interfaceC0923b);
                    try {
                        com.opos.cmn.an.f.a.b("AdHandlerCombination", "handleHomePage pkgName=" + dVar2.f8098a + " success.");
                        return true;
                    } catch (Exception e2) {
                        e = e2;
                        z = true;
                        com.opos.cmn.an.f.a.a("AdHandlerCombination", "", (Throwable) e);
                        return z;
                    }
                }
            } catch (Exception e3) {
                e = e3;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("handleHomePage pkgName=");
        sb.append(dVar2 != null ? dVar2.f8098a : com.igexin.push.core.b.m);
        sb.append(" fail.");
        com.opos.cmn.an.f.a.b("AdHandlerCombination", sb.toString());
        a(dVar, 4, -1, interfaceC0923b);
        return false;
    }
}
