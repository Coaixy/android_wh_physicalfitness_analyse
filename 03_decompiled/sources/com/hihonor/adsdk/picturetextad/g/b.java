package com.hihonor.adsdk.picturetextad.g;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.picturetextad.h.d;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class b<VH extends com.hihonor.adsdk.picturetextad.h.d> extends com.hihonor.adsdk.base.widget.a.c<VH> {
    public b(BaseAd baseAd) {
        super(baseAd);
    }

    public abstract int a();

    public abstract VH a(@NonNull View view);

    @Override // com.hihonor.adsdk.base.widget.a.c
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void hnadsa(@NonNull VH vh) {
        com.hihonor.adsdk.common.b.b.hnadsc(d(), "onBindDataToHolder", new Object[0]);
        vh.a(this.hnadsa);
    }

    public abstract int b();

    @Nullable
    public View b(@NonNull Context context) {
        try {
            return LayoutInflater.from(context).inflate(c(), (ViewGroup) null);
        } catch (Throwable th) {
            com.hihonor.adsdk.common.b.b.hnadsb(d(), "onCreateView exception:" + th.getMessage(), new Object[0]);
            return null;
        }
    }

    public int c() {
        int a2 = com.hihonor.adsdk.picturetextad.i.a.a(this.hnadsa);
        return a2 == -1 ? com.hihonor.adsdk.base.j.c.hnadsb(this.hnadsa) ? a() : b() : a2;
    }

    public String d() {
        return getClass().getSimpleName();
    }

    @Override // com.hihonor.adsdk.base.widget.a.c
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VH hnadsa(@NonNull Context context) {
        View b = b(context);
        if (b == null) {
            return null;
        }
        return a(b);
    }
}
