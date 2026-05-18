package com.hihonor.adsdk.banner.api;

import android.content.Context;
import androidx.annotation.NonNull;
import com.hihonor.adsdk.base.api.BaseAd;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class b extends com.hihonor.adsdk.base.widget.a.c<e> {
    private static final String c = "BannerAdapter";

    /* renamed from: a, reason: collision with root package name */
    private int f4936a;
    private int b;

    public b(@NonNull BaseAd baseAd) {
        super(baseAd);
    }

    @Override // com.hihonor.adsdk.base.widget.a.c
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public e hnadsa(@NonNull Context context) {
        return d.a(this.hnadsa);
    }

    @Override // com.hihonor.adsdk.base.widget.a.c
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void hnadsa(@NonNull e eVar) {
        eVar.a(this.f4936a, this.b);
        eVar.a(this.hnadsa);
    }

    public void a(int i, int i2) {
        this.f4936a = i;
        this.b = i2;
    }
}
