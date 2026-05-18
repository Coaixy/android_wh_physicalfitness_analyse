package com.opos.mobad.cmn.func.adhandler.a;

import android.text.TextUtils;
import com.opos.mobad.model.data.AdItemData;
import com.opos.mobad.model.data.MaterialData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class g implements e {

    /* renamed from: a, reason: collision with root package name */
    public final String f8102a;
    public final String b;
    public final String c;
    public final com.opos.mobad.t.a d;

    private g(AdItemData adItemData, MaterialData materialData, com.opos.mobad.t.a aVar) {
        this.b = adItemData.f();
        this.c = materialData.c();
        this.f8102a = materialData.u();
        this.d = aVar;
    }

    public static g a(AdItemData adItemData, MaterialData materialData, com.opos.mobad.t.a aVar) {
        return new g(adItemData, materialData, aVar);
    }

    @Override // com.opos.mobad.cmn.func.adhandler.a.e
    public int b() {
        return 15;
    }

    public boolean a() {
        return !TextUtils.isEmpty(this.f8102a);
    }
}
