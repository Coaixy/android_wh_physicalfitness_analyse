package com.opos.mobad.cmn.func.adhandler.a;

import android.text.TextUtils;
import com.opos.mobad.model.data.AdItemData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class m implements e {

    /* renamed from: a, reason: collision with root package name */
    public String f8108a;
    public String b;
    public String c;

    public m(String str, String str2, String str3) {
        this.f8108a = str;
        this.b = str2;
        this.c = str3;
    }

    public static m a(AdItemData adItemData) {
        return new m(adItemData.ad(), "nativeOpenAdCanvas", adItemData.ah());
    }

    @Override // com.opos.mobad.cmn.func.adhandler.a.e
    public int b() {
        return 19;
    }

    public boolean a() {
        return (TextUtils.isEmpty(this.f8108a) || TextUtils.isEmpty(this.b) || TextUtils.isEmpty(this.c)) ? false : true;
    }
}
