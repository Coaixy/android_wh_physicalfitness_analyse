package com.kwad.components.core.e.d;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.innerEc.logger.InnerEcError;
import com.kwad.components.core.innerEc.logger.InnerEcEvent;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.page.AdWebViewVideoActivityProxy;
import com.kwad.components.core.webview.tachikoma.b.k;
import com.kwad.sdk.core.adlog.a;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.track.AdTrackLog;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.al;
import com.kwad.sdk.wrapper.m;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private static List<WeakReference<k.b>> PS;
    public static InnerEcEvent PT;
    public static InnerEcError PU;

    /* renamed from: com.kwad.components.core.e.d.a$a, reason: collision with other inner class name */
    public static class C0705a {
        private boolean PV;
        private boolean PW;
        private boolean PX;
        private boolean PY;
        private boolean PZ;
        private boolean Qa;
        private boolean Qb;
        private b Qc;
        private d Qd;
        private boolean Qe;
        private boolean Qf;
        private long Qg;
        private boolean Qh;
        private boolean Qi;
        public String Qk;
        public a.C0779a Ql;
        private JSONObject Qo;
        private boolean Qq;
        private int Qr;
        private int Qs;
        private int Qt;
        private int Qu;
        private Callable<String> Qv;
        private String Qw;
        private boolean Qx;
        private boolean Qy;
        private AdTemplate adTemplate;
        private final Context context;
        private int mM;
        private int mO;
        public al.a mQ;
        public long zw;
        public int Qj = -1;
        public int Qm = 0;
        public int Qn = -1;
        private boolean Qp = false;

        public C0705a(Context context) {
            this.context = context;
        }

        public final C0705a A(long j) {
            this.Qg = j;
            return this;
        }

        public final C0705a B(long j) {
            this.zw = j;
            return this;
        }

        public final C0705a a(@Nullable Callable<String> callable) {
            this.Qv = callable;
            return this;
        }

        public final void aA(int i) {
            this.Qs = i;
        }

        public final C0705a aB(int i) {
            this.Qu = i;
            return this;
        }

        public final C0705a aC(int i) {
            this.mO = i;
            return this;
        }

        public final C0705a aD(int i) {
            this.mM = i;
            return this;
        }

        public final C0705a aE(int i) {
            this.Qm = i;
            return this;
        }

        public final C0705a aF(AdTemplate adTemplate) {
            this.adTemplate = adTemplate;
            return this;
        }

        public final C0705a aG(int i) {
            this.Qr = i;
            return this;
        }

        public final C0705a aH(int i) {
            this.Qt = i;
            return this;
        }

        public final C0705a an(String str) {
            this.Qw = str;
            return this;
        }

        public final void ao(boolean z) {
            this.Qf = true;
        }

        public final C0705a ap(boolean z) {
            this.Qa = z;
            return this;
        }

        public final C0705a aq(boolean z) {
            this.Qb = true;
            return this;
        }

        public final C0705a ar(boolean z) {
            this.PZ = true;
            return this;
        }

        public final C0705a as(boolean z) {
            this.Qe = z;
            return this;
        }

        public final C0705a at(boolean z) {
            this.Qh = z;
            return this;
        }

        public final C0705a au(boolean z) {
            this.Qi = z;
            return this;
        }

        public final C0705a av(boolean z) {
            this.Qp = z;
            return this;
        }

        public final C0705a aw(boolean z) {
            this.PW = z;
            return this;
        }

        public final C0705a ax(boolean z) {
            this.PY = true;
            return this;
        }

        public final C0705a ay(boolean z) {
            this.PV = z;
            return this;
        }

        public final C0705a az(boolean z) {
            this.Qq = z;
            return this;
        }

        public final C0705a b(d dVar) {
            this.Qd = dVar;
            return this;
        }

        public final C0705a d(al.a aVar) {
            this.mQ = aVar;
            return this;
        }

        public final int dY() {
            return this.mM;
        }

        public final int eb() {
            return this.mO;
        }

        public final AdTemplate getAdTemplate() {
            return this.adTemplate;
        }

        public final Context getContext() {
            return this.context;
        }

        public final JSONObject iF() {
            return this.Qo;
        }

        public final d iq() {
            return this.Qd;
        }

        public final Callable<String> pA() {
            return this.Qv;
        }

        public final boolean pB() {
            return this.Qf;
        }

        public final int pC() {
            return this.Qs;
        }

        public final b pD() {
            return this.Qc;
        }

        public final boolean pE() {
            return this.PZ;
        }

        public final int pF() {
            return this.Qu;
        }

        public final boolean pG() {
            return this.Qa;
        }

        public final boolean pH() {
            return this.Qb;
        }

        public final boolean pI() {
            return this.Qe;
        }

        public final long pJ() {
            return this.Qg;
        }

        public final boolean pK() {
            return this.Qh;
        }

        public final boolean pL() {
            return this.Qi;
        }

        public final com.kwad.sdk.core.adlog.c.a pM() {
            return com.kwad.sdk.core.adlog.c.a.Jb().dM(this.mO).dZ(this.Qk).e(this.mQ).dN(this.Qm).dO(this.Qn).ax(this.zw).a(this.Ql).dP(this.Qj);
        }

        public final boolean pN() {
            return this.Qp;
        }

        public final boolean pO() {
            return this.PW;
        }

        public final boolean pP() {
            return this.PY;
        }

        public final boolean pQ() {
            return this.PV;
        }

        public final boolean pR() {
            return this.Qq;
        }

        public final int pS() {
            return this.Qr;
        }

        public final int pT() {
            return this.Qt;
        }

        public final boolean pU() {
            return this.PX;
        }

        public final boolean pV() {
            return this.Qx;
        }

        public final boolean pW() {
            return this.Qy;
        }

        public final String pz() {
            return this.Qw;
        }

        public final C0705a a(b bVar) {
            this.Qc = bVar;
            return this;
        }

        public final C0705a aA(boolean z) {
            this.PX = true;
            return this;
        }

        public final void aB(boolean z) {
            this.Qx = true;
        }

        public final void aC(boolean z) {
            this.Qy = true;
        }

        public final C0705a aF(int i) {
            this.Qn = i;
            return this;
        }

        public final C0705a ao(String str) {
            this.Qk = str;
            return this;
        }

        public final C0705a d(JSONObject jSONObject) {
            this.Qo = jSONObject;
            return this;
        }

        public final C0705a a(String str, String str2, com.kwad.sdk.g.a<AdTrackLog> aVar) {
            if (this.Ql == null) {
                this.Ql = new a.C0779a();
            }
            this.Ql.a(this.adTemplate, null, null, null);
            return this;
        }
    }

    public interface b {
        void onAdClicked();
    }

    public static int a(@NonNull Context context, @NonNull AdTemplate adTemplate, @NonNull b bVar, @Nullable d dVar, boolean z, boolean z2, boolean z3, boolean z4) {
        com.kwad.sdk.commercial.convert.a.g(adTemplate, true);
        adTemplate.converted = true;
        e.aD(false);
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        com.kwad.sdk.components.d.f(com.kwad.components.a.a.a.class);
        C0705a av = new C0705a(context).aF(adTemplate).a(bVar).b(dVar).as(z).at(z2).ap(z4).av(false);
        int ar = com.kwad.sdk.core.response.b.a.ar(eM);
        if (!z3 && av.pT() != 2 && av.pT() != 1 && !TextUtils.isEmpty(com.kwad.sdk.core.response.b.a.aW(eM)) && !av.pP()) {
            if (ar == 1) {
                return com.kwad.sdk.core.response.b.a.bm(eM) ? k(av) : l(av);
            }
            if (ar == 2) {
                int h = h(av);
                if (h == 1) {
                    return 13;
                }
                if (h == 2) {
                    return 16;
                }
                return com.kwad.sdk.core.response.b.a.bm(eM) ? k(av) : l(av);
            }
        }
        int h2 = h(av);
        if (h2 == 1) {
            return 13;
        }
        if (h2 == 2) {
            return 16;
        }
        if (!com.kwad.sdk.core.response.b.a.aJ(eM)) {
            if (j(av)) {
                return 11;
            }
            return l(av);
        }
        int m = m(av);
        int i = eM.status;
        if (i != 2 && i != 3) {
            e(av);
        }
        return m;
    }

    private static void aE(AdTemplate adTemplate) {
        AdInfo eM;
        if (adTemplate == null || (eM = com.kwad.sdk.core.response.b.e.eM(adTemplate)) == null) {
            return;
        }
        eM.convertCount++;
    }

    private static int b(C0705a c0705a) {
        Context context = c0705a.getContext();
        AdTemplate adTemplate = c0705a.getAdTemplate();
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        Activity activityFromContext = m.getActivityFromContext(context);
        if (activityFromContext == null || !com.kwad.sdk.core.response.b.a.Y(eM) || c0705a.pB() || c0705a.pG()) {
            AdWebViewActivityProxy.launch(context, new AdWebViewActivityProxy.a.C0726a().aX(com.kwad.sdk.core.response.b.b.dh(adTemplate)).aU(adTemplate).aR(true).tZ());
            d(adTemplate, 20);
            return 20;
        }
        c0705a.aA(2);
        com.kwad.components.core.e.e.e.a(activityFromContext, c0705a);
        d(adTemplate, 19);
        return 19;
    }

    public static boolean c(C0705a c0705a) {
        return com.kwad.sdk.core.response.b.a.aJ(com.kwad.sdk.core.response.b.e.eM(c0705a.getAdTemplate())) ? !c0705a.pR() && d.E(c0705a) == 3 : d(c0705a) == 1;
    }

    private static int d(C0705a c0705a) {
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(c0705a.getAdTemplate());
        if (eM.unDownloadConf.unDownloadRegionConf == null) {
            return 0;
        }
        int dY = c0705a.dY();
        return dY != 2 ? dY != 3 ? eM.unDownloadConf.unDownloadRegionConf.actionBarType : eM.unDownloadConf.unDownloadRegionConf.materialJumpType : eM.unDownloadConf.unDownloadRegionConf.describeBarType;
    }

    private static void e(C0705a c0705a) {
        if (c0705a.pB() || c0705a.pV()) {
            return;
        }
        g(c0705a);
        f(c0705a);
        if (c0705a.pD() != null) {
            try {
                c0705a.pD().onAdClicked();
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }
        com.kwad.sdk.commercial.convert.a.bG(c0705a.getAdTemplate());
        aE(c0705a.getAdTemplate());
    }

    private static void f(C0705a c0705a) {
        if (c0705a.pL()) {
            com.kwad.sdk.core.adlog.c.a(c0705a.adTemplate, c0705a.pM(), c0705a.iF());
        }
    }

    private static void g(C0705a c0705a) {
        k.b bVar;
        List<WeakReference<k.b>> list = PS;
        if (list == null || list.isEmpty() || c0705a.adTemplate == null) {
            return;
        }
        for (WeakReference<k.b> weakReference : PS) {
            if (weakReference != null && (bVar = weakReference.get()) != null) {
                bVar.V(com.kwad.sdk.core.response.b.e.eW(c0705a.adTemplate));
            }
        }
    }

    private static int h(C0705a c0705a) {
        AdTemplate adTemplate = c0705a.getAdTemplate();
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        int a2 = e.a(c0705a, 1);
        if (a2 == 1) {
            e.aD(true);
            e(c0705a);
            if ((com.kwad.sdk.core.response.b.a.cV(eM) || com.kwad.sdk.core.response.b.a.cW(eM)) && !c0705a.pU()) {
                com.kwad.sdk.core.adlog.c.p(c0705a.getAdTemplate(), (int) Math.ceil(c0705a.pJ() / 1000.0f));
            }
            d(adTemplate, 13);
        } else if (a2 == 2) {
            e(c0705a);
            d(adTemplate, 16);
        }
        return a2;
    }

    private static int i(C0705a c0705a) {
        Context context = c0705a.getContext();
        AdTemplate adTemplate = c0705a.getAdTemplate();
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(c0705a.getAdTemplate());
        Activity activityFromContext = m.getActivityFromContext(c0705a.getContext());
        if (activityFromContext == null || !com.kwad.sdk.core.response.b.a.W(eM) || c0705a.pB() || !f.G(eM) || c0705a.pG()) {
            int e = f.e(context, adTemplate);
            if (e == 1) {
                e(c0705a);
                d(adTemplate, 12);
            }
            return e;
        }
        c0705a.aA(1);
        com.kwad.components.core.e.e.e.a(activityFromContext, c0705a);
        e(c0705a);
        d(adTemplate, 17);
        return 2;
    }

    private static boolean j(C0705a c0705a) {
        AdTemplate adTemplate = c0705a.getAdTemplate();
        boolean l = com.kwad.sdk.utils.f.l(c0705a.getContext(), adTemplate);
        if (l) {
            e(c0705a);
            com.kwad.sdk.core.adlog.c.n(adTemplate, 0);
            d(adTemplate, 11);
        }
        return l;
    }

    private static int k(C0705a c0705a) {
        e(c0705a);
        AdTemplate adTemplate = c0705a.getAdTemplate();
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(c0705a.getAdTemplate());
        Activity activityFromContext = m.getActivityFromContext(c0705a.getContext());
        if (activityFromContext == null || !com.kwad.sdk.core.response.b.a.Y(eM) || c0705a.pB() || c0705a.pG()) {
            AdWebViewVideoActivityProxy.launch(c0705a.getContext(), adTemplate);
            d(adTemplate, 15);
            return 15;
        }
        c0705a.aA(2);
        com.kwad.components.core.e.e.e.a(activityFromContext, c0705a);
        d(adTemplate, 19);
        return 19;
    }

    private static int l(C0705a c0705a) {
        e(c0705a);
        Context context = c0705a.getContext();
        AdTemplate adTemplate = c0705a.getAdTemplate();
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        Activity activityFromContext = m.getActivityFromContext(context);
        if (activityFromContext == null || !com.kwad.sdk.core.response.b.a.Y(eM) || c0705a.pB() || c0705a.pG()) {
            AdWebViewActivityProxy.launch(context, new AdWebViewActivityProxy.a.C0726a().aX(com.kwad.sdk.core.response.b.b.dh(adTemplate)).aU(adTemplate).aS(c0705a.pE()).bl(com.kwad.components.core.innerEc.f.aG(adTemplate) ? 2 : 1).tZ());
            d(adTemplate, 14);
            return 14;
        }
        c0705a.aA(2);
        com.kwad.components.core.e.e.e.a(activityFromContext, c0705a);
        d(adTemplate, 19);
        return 19;
    }

    private static int m(C0705a c0705a) {
        d iq = c0705a.iq();
        if (iq == null) {
            iq = new d(c0705a.adTemplate);
            c0705a.b(iq);
        }
        int v = iq.v(c0705a);
        d(c0705a.getAdTemplate(), v);
        return v;
    }

    private static int n(C0705a c0705a) {
        AdTemplate adTemplate = c0705a.getAdTemplate();
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        if (j(c0705a)) {
            return 11;
        }
        return (!com.kwad.sdk.core.response.b.a.b(eM, com.kwad.sdk.core.config.e.JE()) || adTemplate.mAdWebVideoPageShowing) ? l(c0705a) : k(c0705a);
    }

    public static void d(AdTemplate adTemplate, int i) {
        switch (i) {
            case 0:
                com.kwad.sdk.commercial.convert.a.bW(adTemplate);
                break;
            case 1:
                com.kwad.sdk.commercial.convert.a.bL(adTemplate);
                break;
            case 2:
                com.kwad.sdk.commercial.convert.a.bV(adTemplate);
                break;
            case 3:
                com.kwad.sdk.commercial.convert.a.bN(adTemplate);
                break;
            case 4:
                com.kwad.sdk.commercial.convert.a.bT(adTemplate);
                break;
            case 5:
                com.kwad.sdk.commercial.convert.a.bU(adTemplate);
                break;
            case 6:
                com.kwad.sdk.commercial.convert.a.bO(adTemplate);
                break;
            case 7:
                com.kwad.sdk.commercial.convert.a.bP(adTemplate);
                break;
            case 8:
                com.kwad.sdk.commercial.convert.a.bQ(adTemplate);
                break;
            case 9:
                com.kwad.sdk.commercial.convert.a.bS(adTemplate);
                break;
            case 10:
                com.kwad.sdk.commercial.convert.a.bR(adTemplate);
                break;
            case 11:
                com.kwad.sdk.commercial.convert.a.bK(adTemplate);
                break;
            case 12:
                com.kwad.sdk.commercial.convert.a.bJ(adTemplate);
                break;
            case 13:
                com.kwad.sdk.commercial.convert.a.bI(adTemplate);
                break;
            case 14:
                com.kwad.sdk.commercial.convert.a.bH(adTemplate);
                break;
            case 15:
                com.kwad.sdk.commercial.convert.a.bM(adTemplate);
                break;
            case 16:
                com.kwad.sdk.commercial.convert.a.bY(adTemplate);
                break;
            case 17:
                com.kwad.sdk.commercial.convert.a.cb(adTemplate);
                break;
            case 18:
                com.kwad.sdk.commercial.convert.a.bX(adTemplate);
                break;
            case 19:
                com.kwad.sdk.commercial.convert.a.bZ(adTemplate);
                break;
            case 20:
                com.kwad.sdk.commercial.convert.a.ca(adTemplate);
                break;
        }
    }

    public static void b(k.b bVar) {
        if (PS == null) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= PS.size()) {
                i = -1;
                break;
            }
            WeakReference<k.b> weakReference = PS.get(i);
            if (weakReference != null && weakReference.get() != null && bVar == weakReference.get()) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            PS.remove(i);
        }
    }

    public static int a(C0705a c0705a) {
        Context context = c0705a.getContext();
        AdTemplate adTemplate = c0705a.getAdTemplate();
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        e.aD(false);
        if (c0705a.pH()) {
            return b(c0705a);
        }
        if (c0705a.pQ()) {
            return a(context, adTemplate, c0705a.pD(), c0705a.iq(), c0705a.Qe, c0705a.pK(), false, c0705a.pG());
        }
        com.kwad.sdk.commercial.convert.a.g(adTemplate, false);
        if (c(c0705a)) {
            d(adTemplate, 1);
            return 1;
        }
        adTemplate.converted = true;
        com.kwad.sdk.components.d.f(com.kwad.components.a.a.a.class);
        boolean aG = com.kwad.components.core.innerEc.f.aG(adTemplate);
        if (com.kwad.sdk.core.response.b.a.dE(eM)) {
            com.kwad.components.core.innerEc.logger.a.d(adTemplate, c0705a.pW());
        }
        if (aG && !adTemplate.hasInnerEcFailed() && !c0705a.pW()) {
            PU = InnerEcError.createEmptyError(adTemplate);
            PT = InnerEcEvent.createEmptyEvent(adTemplate);
            e(c0705a);
            c0705a.aB(true);
            int a2 = com.kwad.components.core.innerEc.f.a(context, adTemplate, c0705a);
            if (a2 == 1) {
                return 14;
            }
            if (a2 == 2) {
                if (com.kwad.sdk.core.response.b.e.fk(adTemplate)) {
                    com.kwad.components.core.innerEc.live.b.c(com.kwad.sdk.core.c.b.LQ().getApplication());
                    com.kwad.components.core.innerEc.live.b.b(context, adTemplate, c0705a);
                    return 14;
                }
                com.kwad.components.core.innerEc.qcpx.b.h(context, adTemplate);
                com.kwad.components.core.innerEc.f.g(context, adTemplate);
                return 14;
            }
            if (a2 == 3) {
                return com.kwad.components.core.innerEc.f.G(c0705a);
            }
        }
        int ar = com.kwad.sdk.core.response.b.a.ar(eM);
        if (c0705a.pT() != 2 && c0705a.pT() != 1 && !TextUtils.isEmpty(com.kwad.sdk.core.response.b.a.aW(eM)) && !c0705a.pP()) {
            if (ar == 1) {
                if (com.kwad.sdk.core.response.b.a.bm(eM)) {
                    return k(c0705a);
                }
                return l(c0705a);
            }
            if (ar == 2) {
                int h = h(c0705a);
                if (h == 1) {
                    return 13;
                }
                if (h == 2) {
                    return 16;
                }
                if (com.kwad.sdk.core.response.b.a.bm(eM)) {
                    return k(c0705a);
                }
                return l(c0705a);
            }
        }
        int h2 = h(c0705a);
        if (h2 == 1) {
            return 13;
        }
        if (h2 == 2) {
            return 16;
        }
        int i = i(c0705a);
        if (i == 1) {
            return 12;
        }
        if (i == 2) {
            return 17;
        }
        if (c0705a.pO() && !com.kwad.sdk.core.response.b.a.aJ(eM)) {
            return n(c0705a);
        }
        if (!com.kwad.sdk.core.response.b.a.aJ(eM)) {
            if (adTemplate.isWebViewDownload) {
                int m = m(c0705a);
                adTemplate.isWebViewDownload = false;
                return m;
            }
            if (j(c0705a)) {
                return 11;
            }
            return l(c0705a);
        }
        if (c0705a.pT() != 2 && c0705a.pT() != 1) {
            if (c0705a.pO() && com.kwad.sdk.core.response.b.a.b(eM, com.kwad.sdk.core.config.e.JE()) && !TextUtils.isEmpty(com.kwad.sdk.core.response.b.a.aW(eM)) && !AdWebViewVideoActivityProxy.showingAdWebViewVideoActivity) {
                int u = c0705a.iq().u(c0705a);
                if (u == 0) {
                    return k(c0705a);
                }
                e(c0705a);
                d(adTemplate, u);
                return u;
            }
            e(c0705a);
            c0705a.av(true);
            return m(c0705a);
        }
        c0705a.av(false);
        e(c0705a);
        return m(c0705a);
    }

    public static void a(k.b bVar) {
        if (PS == null) {
            PS = new CopyOnWriteArrayList();
        }
        PS.add(new WeakReference<>(bVar));
    }
}
