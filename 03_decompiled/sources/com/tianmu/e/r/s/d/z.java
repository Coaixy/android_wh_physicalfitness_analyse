package com.tianmu.e.r.s.d;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.tianmu.e.r.s.d.m;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class z implements com.tianmu.e.r.m<InputStream, Bitmap> {

    /* renamed from: a, reason: collision with root package name */
    private final m f11057a;
    private final com.tianmu.e.r.q.a0.b b;

    public static class a implements m.b {

        /* renamed from: a, reason: collision with root package name */
        private final w f11058a;
        private final com.tianmu.e.w.d b;

        public a(w wVar, com.tianmu.e.w.d dVar) {
            this.f11058a = wVar;
            this.b = dVar;
        }

        @Override // com.tianmu.e.r.s.d.m.b
        public void a() {
            this.f11058a.a();
        }

        @Override // com.tianmu.e.r.s.d.m.b
        public void a(com.tianmu.e.r.q.a0.e eVar, Bitmap bitmap) {
            IOException a2 = this.b.a();
            if (a2 != null) {
                if (bitmap == null) {
                    throw a2;
                }
                eVar.a(bitmap);
                throw a2;
            }
        }
    }

    public z(m mVar, com.tianmu.e.r.q.a0.b bVar) {
        this.f11057a = mVar;
        this.b = bVar;
    }

    @Override // com.tianmu.e.r.m
    public com.tianmu.e.r.q.v<Bitmap> a(@NonNull InputStream inputStream, int i, int i2, @NonNull com.tianmu.e.r.k kVar) {
        boolean z;
        w wVar;
        if (inputStream instanceof w) {
            wVar = (w) inputStream;
            z = false;
        } else {
            z = true;
            wVar = new w(inputStream, this.b);
        }
        com.tianmu.e.w.d b = com.tianmu.e.w.d.b(wVar);
        try {
            com.tianmu.e.r.q.v<Bitmap> a2 = this.f11057a.a(new com.tianmu.e.w.i(b), i, i2, kVar, new a(wVar, b));
            b.b();
            if (z) {
                wVar.b();
            }
            return a2;
        } catch (Throwable th) {
            b.b();
            if (z) {
                wVar.b();
            }
            throw th;
        }
    }

    @Override // com.tianmu.e.r.m
    public boolean a(@NonNull InputStream inputStream, @NonNull com.tianmu.e.r.k kVar) {
        return this.f11057a.a(inputStream);
    }
}
