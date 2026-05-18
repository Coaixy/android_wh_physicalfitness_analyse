package com.tianmu.e.r.s.d;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class x implements com.tianmu.e.r.m<Uri, Bitmap> {

    /* renamed from: a, reason: collision with root package name */
    private final com.tianmu.e.r.s.f.e f11056a;
    private final com.tianmu.e.r.q.a0.e b;

    public x(com.tianmu.e.r.s.f.e eVar, com.tianmu.e.r.q.a0.e eVar2) {
        this.f11056a = eVar;
        this.b = eVar2;
    }

    @Override // com.tianmu.e.r.m
    @Nullable
    public com.tianmu.e.r.q.v<Bitmap> a(@NonNull Uri uri, int i, int i2, @NonNull com.tianmu.e.r.k kVar) {
        com.tianmu.e.r.q.v<Drawable> a2 = this.f11056a.a(uri, i, i2, kVar);
        if (a2 == null) {
            return null;
        }
        return n.a(this.b, a2.a(), i, i2);
    }

    @Override // com.tianmu.e.r.m
    public boolean a(@NonNull Uri uri, @NonNull com.tianmu.e.r.k kVar) {
        return "android.resource".equals(uri.getScheme());
    }
}
