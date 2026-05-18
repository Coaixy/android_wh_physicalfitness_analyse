package com.opos.mobad.ad.d;

import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface o extends a<p> {

    /* renamed from: a, reason: collision with root package name */
    public static final o f7976a = new o() { // from class: com.opos.mobad.ad.d.o.1
        @Override // com.opos.mobad.ad.d.a
        public void a(int i, String str) {
            com.opos.cmn.an.f.a.b("INativeTempletAdListener", "onAdFailed ret=" + i + ",msg=" + str);
        }

        @Override // com.opos.mobad.ad.d.o
        public void b(p pVar) {
            StringBuilder sb = new StringBuilder();
            sb.append("onAdClick iNativeTempletAdView=");
            Object obj = pVar;
            if (pVar == null) {
                obj = com.igexin.push.core.b.m;
            }
            sb.append(obj);
            com.opos.cmn.an.f.a.b("INativeTempletAdListener", sb.toString());
        }

        @Override // com.opos.mobad.ad.d.o
        public void c(p pVar) {
            StringBuilder sb = new StringBuilder();
            sb.append("onAdShow iNativeTempletAdView=");
            Object obj = pVar;
            if (pVar == null) {
                obj = com.igexin.push.core.b.m;
            }
            sb.append(obj);
            com.opos.cmn.an.f.a.b("INativeTempletAdListener", sb.toString());
        }

        @Override // com.opos.mobad.ad.d.o
        public void d(p pVar) {
            StringBuilder sb = new StringBuilder();
            sb.append("onAdClose iNativeTempletAdView=");
            Object obj = pVar;
            if (pVar == null) {
                obj = com.igexin.push.core.b.m;
            }
            sb.append(obj);
            com.opos.cmn.an.f.a.b("INativeTempletAdListener", sb.toString());
        }

        @Override // com.opos.mobad.ad.d.o
        public void e(p pVar) {
            StringBuilder sb = new StringBuilder();
            sb.append("onRenderSuccess iNativeTempletAdView=");
            Object obj = pVar;
            if (pVar == null) {
                obj = com.igexin.push.core.b.m;
            }
            sb.append(obj);
            com.opos.cmn.an.f.a.b("INativeTempletAdListener", sb.toString());
        }

        @Override // com.opos.mobad.ad.d.o
        public void a(q qVar, p pVar) {
            StringBuilder sb = new StringBuilder();
            sb.append("onRenderFailed nativeAdError=");
            sb.append(qVar != null ? qVar.toString() : com.igexin.push.core.b.m);
            sb.append("iNativeTempletAdView=");
            Object obj = pVar;
            if (pVar == null) {
                obj = com.igexin.push.core.b.m;
            }
            sb.append(obj);
            com.opos.cmn.an.f.a.b("INativeTempletAdListener", sb.toString());
        }

        @Override // com.opos.mobad.ad.d.a
        public void a(List<p> list) {
            com.opos.cmn.an.f.a.b("INativeTempletAdListener", "onAdReady iNativeTempletAdViewList=", list);
        }
    };

    void a(q qVar, p pVar);

    void b(p pVar);

    void c(p pVar);

    void d(p pVar);

    void e(p pVar);
}
