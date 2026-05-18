package com.tianmu.e.r.s.i;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tianmu.e.r.k;
import com.tianmu.e.r.q.v;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class c implements e<Drawable, byte[]> {

    /* renamed from: a, reason: collision with root package name */
    private final com.tianmu.e.r.q.a0.e f11080a;
    private final e<Bitmap, byte[]> b;
    private final e<com.tianmu.e.r.s.h.c, byte[]> c;

    public c(@NonNull com.tianmu.e.r.q.a0.e eVar, @NonNull e<Bitmap, byte[]> eVar2, @NonNull e<com.tianmu.e.r.s.h.c, byte[]> eVar3) {
        this.f11080a = eVar;
        this.b = eVar2;
        this.c = eVar3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    private static v<com.tianmu.e.r.s.h.c> a(@NonNull v<Drawable> vVar) {
        return vVar;
    }

    @Override // com.tianmu.e.r.s.i.e
    @Nullable
    public v<byte[]> a(@NonNull v<Drawable> vVar, @NonNull k kVar) {
        Drawable a2 = vVar.a();
        if (a2 instanceof BitmapDrawable) {
            return this.b.a(com.tianmu.e.r.s.d.e.a(((BitmapDrawable) a2).getBitmap(), this.f11080a), kVar);
        }
        if (a2 instanceof com.tianmu.e.r.s.h.c) {
            return this.c.a(a(vVar), kVar);
        }
        return null;
    }
}
