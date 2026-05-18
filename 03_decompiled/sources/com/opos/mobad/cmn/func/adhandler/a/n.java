package com.opos.mobad.cmn.func.adhandler.a;

import android.text.TextUtils;
import com.opos.mobad.model.data.AdItemData;
import com.opos.mobad.model.data.MaterialData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class n implements e {

    /* renamed from: a, reason: collision with root package name */
    public final String f8109a;
    public final String b;
    public final String c;
    public com.opos.mobad.t.a d;
    public com.opos.mobad.t.c e;
    public final String f;
    public final long g;

    public static class a extends n {
        public a(AdItemData adItemData, MaterialData materialData, com.opos.mobad.t.a aVar, com.opos.mobad.t.c cVar, String str) {
            super(adItemData, materialData, aVar, cVar, str);
        }

        @Override // com.opos.mobad.cmn.func.adhandler.a.n, com.opos.mobad.cmn.func.adhandler.a.e
        public int b() {
            return 2;
        }
    }

    public static class b extends n {
        public b(AdItemData adItemData, MaterialData materialData, com.opos.mobad.t.a aVar, com.opos.mobad.t.c cVar, String str) {
            super(adItemData, materialData, aVar, cVar, str);
        }

        @Override // com.opos.mobad.cmn.func.adhandler.a.n, com.opos.mobad.cmn.func.adhandler.a.e
        public int b() {
            return 12;
        }
    }

    public static class c extends n {
        public c(AdItemData adItemData, MaterialData materialData, com.opos.mobad.t.a aVar, com.opos.mobad.t.c cVar, String str) {
            super(adItemData, materialData, aVar, cVar, str);
        }

        @Override // com.opos.mobad.cmn.func.adhandler.a.n, com.opos.mobad.cmn.func.adhandler.a.e
        public int b() {
            return 13;
        }
    }

    private n(AdItemData adItemData, MaterialData materialData, com.opos.mobad.t.a aVar, com.opos.mobad.t.c cVar, String str) {
        this.b = adItemData.f();
        this.c = materialData.c();
        this.f8109a = materialData.k();
        this.d = aVar;
        this.e = cVar;
        this.f = str;
        this.g = -1L;
    }

    public static n a(AdItemData adItemData, MaterialData materialData, com.opos.mobad.t.a aVar, com.opos.mobad.t.c cVar, String str) {
        return materialData.B() == 1 ? new a(adItemData, materialData, aVar, cVar, str) : new n(adItemData, materialData, aVar, cVar, str);
    }

    @Override // com.opos.mobad.cmn.func.adhandler.a.e
    public int b() {
        return 3;
    }

    public static n b(AdItemData adItemData, MaterialData materialData, com.opos.mobad.t.a aVar, com.opos.mobad.t.c cVar, String str) {
        return materialData.B() == 1 ? new b(adItemData, materialData, aVar, cVar, str) : new c(adItemData, materialData, aVar, cVar, str);
    }

    public boolean a() {
        return !TextUtils.isEmpty(this.f8109a);
    }
}
