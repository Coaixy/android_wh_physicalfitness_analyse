package com.opos.mobad.cmn.func.adhandler;

import android.content.Context;
import com.opos.mobad.cmn.func.adhandler.b;
import com.opos.mobad.cmn.service.pkginstall.c;
import com.opos.mobad.model.data.AdItemData;
import com.opos.mobad.model.data.MaterialData;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public AdItemData f8125a;
    public MaterialData b;
    public c.b c;
    public b.d d;
    public com.opos.mobad.service.f.b e;
    public com.opos.mobad.cmn.func.adhandler.a.e f;
    public List<com.opos.mobad.cmn.func.adhandler.a.e> g;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final com.opos.mobad.cmn.func.adhandler.a.e f8126a;
        public final List<com.opos.mobad.cmn.func.adhandler.a.e> b;

        public a(com.opos.mobad.cmn.func.adhandler.a.e eVar, List<com.opos.mobad.cmn.func.adhandler.a.e> list) {
            this.f8126a = eVar;
            this.b = list;
        }
    }

    private d(AdItemData adItemData, com.opos.mobad.cmn.func.adhandler.a.e eVar, List<com.opos.mobad.cmn.func.adhandler.a.e> list) {
        this.g = null;
        this.f8125a = adItemData;
        this.b = adItemData.i().get(0);
        this.f = eVar;
        this.g = list;
    }

    public static int a(int i) {
        switch (i) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            case 9:
                return 12;
            case 10:
                return 13;
            default:
                return 0;
        }
    }

    public MaterialData b() {
        return this.b;
    }

    public static int a(MaterialData materialData, com.opos.mobad.cmn.func.b.a aVar) {
        return a((aVar == com.opos.mobad.cmn.func.b.a.SHAKE || aVar == com.opos.mobad.cmn.func.b.a.CLICK_BT || aVar == com.opos.mobad.cmn.func.b.a.LIGHT_INTERACTIVE || aVar == com.opos.mobad.cmn.func.b.a.FORWARD || aVar == com.opos.mobad.cmn.func.b.a.TILT || aVar == com.opos.mobad.cmn.func.b.a.FLOAT_LAYER_INTERSTITIAL_RETAIN || aVar == com.opos.mobad.cmn.func.b.a.OUT_COUPONS) ? materialData.d() : aVar == com.opos.mobad.cmn.func.b.a.NON_CLICK_BT ? materialData.G() : (aVar == com.opos.mobad.cmn.func.b.a.FLOAT_LAYER_CLICK_BT || aVar == com.opos.mobad.cmn.func.b.a.FLOAT_LAYER_SHAKE) ? materialData.S() : aVar == com.opos.mobad.cmn.func.b.a.FLOAT_LAYER_NON_CLICK_BT ? materialData.T() : aVar == com.opos.mobad.cmn.func.b.a.VIDEO ? materialData.H() : 0);
    }

    private static a a(Context context, AdItemData adItemData, MaterialData materialData, int i) {
        return a(context, adItemData, materialData, i, null, null, null, null, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0063, code lost:
    
        if (r5.F() == 2) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0065, code lost:
    
        r1 = com.opos.mobad.cmn.func.adhandler.a.b.b(r5.q());
        r3 = com.opos.mobad.cmn.func.adhandler.a.d.b(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0072, code lost:
    
        r3 = com.opos.mobad.cmn.func.adhandler.a.d.b(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008a, code lost:
    
        if (r5.F() == 2) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.opos.mobad.cmn.func.adhandler.d.a a(android.content.Context r3, com.opos.mobad.model.data.AdItemData r4, com.opos.mobad.model.data.MaterialData r5, int r6, com.opos.mobad.cmn.func.adhandler.b.a r7, com.opos.mobad.t.a r8, com.opos.mobad.t.c r9, java.lang.String r10, java.lang.String r11) {
        /*
            r0 = 2
            r1 = 0
            switch(r6) {
                case 1: goto Lb8;
                case 2: goto L7c;
                case 3: goto L55;
                case 4: goto L50;
                case 5: goto L47;
                case 6: goto L42;
                case 7: goto L34;
                case 8: goto L2f;
                case 9: goto L2a;
                case 10: goto L25;
                case 11: goto L20;
                case 12: goto L16;
                case 13: goto L8;
                default: goto L5;
            }
        L5:
            r3 = r1
            goto Ldb
        L8:
            com.opos.mobad.cmn.func.adhandler.a.b$c r3 = new com.opos.mobad.cmn.func.adhandler.a.b$c
            java.lang.String r4 = r5.J()
            r3.<init>(r4)
        L11:
            r2 = r1
            r1 = r3
            r3 = r2
            goto Ldb
        L16:
            com.opos.mobad.cmn.func.adhandler.a.k r3 = new com.opos.mobad.cmn.func.adhandler.a.k
            java.lang.String r4 = r5.i()
            r3.<init>(r4, r11)
            goto L11
        L20:
            com.opos.mobad.cmn.func.adhandler.a.l r3 = com.opos.mobad.cmn.func.adhandler.a.l.a(r4, r5)
            goto L11
        L25:
            com.opos.mobad.cmn.func.adhandler.a.a r3 = com.opos.mobad.cmn.func.adhandler.a.a.a(r4)
            goto L11
        L2a:
            com.opos.mobad.cmn.func.adhandler.a.g r3 = com.opos.mobad.cmn.func.adhandler.a.g.a(r4, r5, r8)
            goto L11
        L2f:
            com.opos.mobad.cmn.func.adhandler.a.m r3 = com.opos.mobad.cmn.func.adhandler.a.m.a(r4)
            goto L11
        L34:
            com.opos.mobad.cmn.func.adhandler.a.i r1 = com.opos.mobad.cmn.func.adhandler.a.i.a(r4, r5)
        L38:
            com.opos.mobad.cmn.func.adhandler.a.n r3 = com.opos.mobad.cmn.func.adhandler.a.n.a(r4, r5, r8, r9, r10)
        L3c:
            java.util.List r3 = a(r3)
            goto Ldb
        L42:
            com.opos.mobad.cmn.func.adhandler.a.f r1 = com.opos.mobad.cmn.func.adhandler.a.f.a(r4, r5)
            goto L38
        L47:
            java.lang.String r3 = r5.k()
            com.opos.mobad.cmn.func.adhandler.a.b$a r3 = com.opos.mobad.cmn.func.adhandler.a.b.c(r3)
            goto L11
        L50:
            com.opos.mobad.cmn.func.adhandler.a.d r3 = com.opos.mobad.cmn.func.adhandler.a.d.a(r5)
            goto L11
        L55:
            java.lang.String r6 = r5.i()
            boolean r3 = com.opos.cmn.an.h.d.a.d(r3, r6)
            if (r3 == 0) goto L77
            int r3 = r5.F()
            if (r3 != r0) goto L72
        L65:
            java.lang.String r3 = r5.q()
            com.opos.mobad.cmn.func.adhandler.a.b$b r1 = com.opos.mobad.cmn.func.adhandler.a.b.b(r3)
            com.opos.mobad.cmn.func.adhandler.a.d$a r3 = com.opos.mobad.cmn.func.adhandler.a.d.b(r5)
            goto L3c
        L72:
            com.opos.mobad.cmn.func.adhandler.a.d$a r3 = com.opos.mobad.cmn.func.adhandler.a.d.b(r5)
            goto L11
        L77:
            com.opos.mobad.cmn.func.adhandler.a.n r3 = com.opos.mobad.cmn.func.adhandler.a.n.b(r4, r5, r8, r9, r10)
            goto L11
        L7c:
            java.lang.String r6 = r5.i()
            boolean r3 = com.opos.cmn.an.h.d.a.d(r3, r6)
            if (r3 == 0) goto L8d
            int r3 = r5.F()
            if (r3 != r0) goto L72
            goto L65
        L8d:
            r3 = 1
            int r6 = r5.I()
            if (r3 == r6) goto Lb2
            r3 = 3
            int r6 = r5.I()
            if (r3 != r6) goto L9c
            goto Lb2
        L9c:
            int r3 = r5.I()
            if (r0 != r3) goto La8
            com.opos.mobad.cmn.func.adhandler.a.c r3 = com.opos.mobad.cmn.func.adhandler.a.c.a(r5, r7)
            goto L11
        La8:
            java.lang.String r3 = r4.af()
            com.opos.mobad.cmn.func.adhandler.a.j r3 = com.opos.mobad.cmn.func.adhandler.a.j.a(r5, r3)
            goto L11
        Lb2:
            com.opos.mobad.cmn.func.adhandler.a.h r3 = com.opos.mobad.cmn.func.adhandler.a.h.a(r5)
            goto L11
        Lb8:
            java.lang.String r3 = r5.q()
            com.opos.mobad.cmn.func.adhandler.a.b$d r1 = com.opos.mobad.cmn.func.adhandler.a.b.a(r3)
            com.opos.mobad.cmn.func.adhandler.a.n r3 = com.opos.mobad.cmn.func.adhandler.a.n.a(r4, r5, r8, r9, r10)
            java.lang.String r4 = r5.ag()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L3c
            com.opos.mobad.cmn.func.adhandler.a.a.a r4 = com.opos.mobad.cmn.func.adhandler.a.b.a(r5)
            java.util.List r1 = a(r1)
            r1.add(r3)
            r3 = r1
            r1 = r4
        Ldb:
            java.lang.String r4 = "createActionData() actionData="
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r1}
            java.lang.String r5 = "AdHandler_HandlerParams"
            com.opos.cmn.an.f.a.b(r5, r4)
            com.opos.mobad.cmn.func.adhandler.d$a r4 = new com.opos.mobad.cmn.func.adhandler.d$a
            r4.<init>(r1, r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.cmn.func.adhandler.d.a(android.content.Context, com.opos.mobad.model.data.AdItemData, com.opos.mobad.model.data.MaterialData, int, com.opos.mobad.cmn.func.adhandler.b$a, com.opos.mobad.t.a, com.opos.mobad.t.c, java.lang.String, java.lang.String):com.opos.mobad.cmn.func.adhandler.d$a");
    }

    public static final d a(Context context, AdItemData adItemData, int i) {
        if (adItemData == null || adItemData.i() == null || adItemData.i().get(0) == null) {
            return null;
        }
        a a2 = a(context, adItemData, adItemData.i().get(0), i);
        return new d(adItemData, a2.f8126a, a2.b);
    }

    public static final d a(Context context, AdItemData adItemData, int i, b.a aVar, com.opos.mobad.t.a aVar2, com.opos.mobad.t.c cVar, String str) {
        return a(context, adItemData, i, aVar, aVar2, cVar, str, "");
    }

    public static final d a(Context context, AdItemData adItemData, int i, b.a aVar, com.opos.mobad.t.a aVar2, com.opos.mobad.t.c cVar, String str, String str2) {
        if (adItemData == null || adItemData.i() == null || adItemData.i().get(0) == null) {
            return null;
        }
        a a2 = a(context, adItemData, adItemData.i().get(0), i, aVar, aVar2, cVar, str, str2);
        return new d(adItemData, a2.f8126a, a2.b);
    }

    public static final d a(Context context, AdItemData adItemData, com.opos.mobad.cmn.func.b.a aVar, b.a aVar2, com.opos.mobad.t.a aVar3, com.opos.mobad.t.c cVar, String str, String str2) {
        if (adItemData == null || adItemData.i() == null || adItemData.i().get(0) == null) {
            return null;
        }
        return a(context, adItemData, a(adItemData.i().get(0), aVar), aVar2, aVar3, cVar, str, str2);
    }

    public d a(b.d dVar) {
        this.d = dVar;
        return this;
    }

    public d a(c.b bVar) {
        this.c = bVar;
        return this;
    }

    public d a(com.opos.mobad.service.f.b bVar) {
        this.e = bVar;
        return this;
    }

    public AdItemData a() {
        return this.f8125a;
    }

    private static List<com.opos.mobad.cmn.func.adhandler.a.e> a(com.opos.mobad.cmn.func.adhandler.a.e eVar) {
        if (eVar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(eVar);
        return arrayList;
    }
}
