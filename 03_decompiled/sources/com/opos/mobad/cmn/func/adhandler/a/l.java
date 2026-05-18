package com.opos.mobad.cmn.func.adhandler.a;

import android.text.TextUtils;
import com.opos.mobad.model.data.AdItemData;
import com.opos.mobad.model.data.MaterialData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class l implements e {

    /* renamed from: a, reason: collision with root package name */
    public final String f8107a;
    public final String b;
    public final String c;
    public final String d;

    private l(AdItemData adItemData, MaterialData materialData) {
        this.f8107a = adItemData.d();
        this.b = adItemData.e();
        this.c = materialData.q();
        this.d = materialData.o();
    }

    public static l a(AdItemData adItemData, MaterialData materialData) {
        return new l(adItemData, materialData);
    }

    @Override // com.opos.mobad.cmn.func.adhandler.a.e
    public int b() {
        return 14;
    }

    public boolean a() {
        return !TextUtils.isEmpty(this.c);
    }
}
