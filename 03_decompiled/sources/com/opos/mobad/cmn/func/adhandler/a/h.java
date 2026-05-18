package com.opos.mobad.cmn.func.adhandler.a;

import android.text.TextUtils;
import com.opos.mobad.model.data.MaterialData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class h implements e {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f8103a;
    public final String b;

    public h(MaterialData materialData) {
        this.f8103a = materialData.I() == 3;
        this.b = materialData.J();
    }

    public static h a(MaterialData materialData) {
        if (TextUtils.isEmpty(materialData.J())) {
            return null;
        }
        return new h(materialData);
    }

    @Override // com.opos.mobad.cmn.func.adhandler.a.e
    public int b() {
        return 1;
    }

    public boolean a() {
        return !TextUtils.isEmpty(this.b);
    }
}
