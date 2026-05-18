package com.opos.mobad.cmn.func.adhandler.a;

import android.text.TextUtils;
import com.opos.mobad.model.data.AdItemData;
import com.opos.mobad.model.data.MaterialData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class i implements e {

    /* renamed from: a, reason: collision with root package name */
    public final String f8104a;
    public final String b;
    public final String c;

    public i(String str, String str2, String str3) {
        this.f8104a = str;
        this.b = str2;
        this.c = str3;
    }

    public static i a(AdItemData adItemData, MaterialData materialData) {
        return new i(materialData.ab(), materialData.ac(), adItemData.ad());
    }

    @Override // com.opos.mobad.cmn.func.adhandler.a.e
    public int b() {
        return 8;
    }

    public boolean a() {
        return (TextUtils.isEmpty(this.c) || TextUtils.isEmpty(this.f8104a)) ? false : true;
    }
}
