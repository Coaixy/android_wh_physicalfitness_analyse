package com.tianmu.e.r.s.d;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class b0 implements com.tianmu.e.r.m<Bitmap, Bitmap> {

    public static final class a implements com.tianmu.e.r.q.v<Bitmap> {

        /* renamed from: a, reason: collision with root package name */
        private final Bitmap f11030a;

        public a(@NonNull Bitmap bitmap) {
            this.f11030a = bitmap;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tianmu.e.r.q.v
        @NonNull
        public Bitmap a() {
            return this.f11030a;
        }

        @Override // com.tianmu.e.r.q.v
        public int b() {
            return com.tianmu.e.w.l.a(this.f11030a);
        }

        @Override // com.tianmu.e.r.q.v
        @NonNull
        public Class<Bitmap> c() {
            return Bitmap.class;
        }

        @Override // com.tianmu.e.r.q.v
        public void d() {
        }
    }

    @Override // com.tianmu.e.r.m
    public com.tianmu.e.r.q.v<Bitmap> a(@NonNull Bitmap bitmap, int i, int i2, @NonNull com.tianmu.e.r.k kVar) {
        return new a(bitmap);
    }

    @Override // com.tianmu.e.r.m
    public boolean a(@NonNull Bitmap bitmap, @NonNull com.tianmu.e.r.k kVar) {
        return true;
    }
}
