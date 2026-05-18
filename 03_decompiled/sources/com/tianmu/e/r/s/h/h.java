package com.tianmu.e.r.s.h;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.tianmu.e.r.k;
import com.tianmu.e.r.m;
import com.tianmu.e.r.q.v;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class h implements m<com.tianmu.e.q.a, Bitmap> {

    /* renamed from: a, reason: collision with root package name */
    private final com.tianmu.e.r.q.a0.e f11075a;

    public h(com.tianmu.e.r.q.a0.e eVar) {
        this.f11075a = eVar;
    }

    @Override // com.tianmu.e.r.m
    public v<Bitmap> a(@NonNull com.tianmu.e.q.a aVar, int i, int i2, @NonNull k kVar) {
        return com.tianmu.e.r.s.d.e.a(aVar.f(), this.f11075a);
    }

    @Override // com.tianmu.e.r.m
    public boolean a(@NonNull com.tianmu.e.q.a aVar, @NonNull k kVar) {
        return true;
    }
}
