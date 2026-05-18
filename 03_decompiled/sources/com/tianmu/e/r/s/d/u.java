package com.tianmu.e.r.s.d;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class u implements com.tianmu.e.r.q.v<BitmapDrawable>, com.tianmu.e.r.q.r {

    /* renamed from: a, reason: collision with root package name */
    private final Resources f11053a;
    private final com.tianmu.e.r.q.v<Bitmap> b;

    private u(@NonNull Resources resources, @NonNull com.tianmu.e.r.q.v<Bitmap> vVar) {
        this.f11053a = (Resources) com.tianmu.e.w.k.a(resources);
        this.b = (com.tianmu.e.r.q.v) com.tianmu.e.w.k.a(vVar);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tianmu.e.r.q.v
    @NonNull
    public BitmapDrawable a() {
        return new BitmapDrawable(this.f11053a, this.b.a());
    }

    @Override // com.tianmu.e.r.q.v
    public int b() {
        return this.b.b();
    }

    @Override // com.tianmu.e.r.q.v
    @NonNull
    public Class<BitmapDrawable> c() {
        return BitmapDrawable.class;
    }

    @Override // com.tianmu.e.r.q.v
    public void d() {
        this.b.d();
    }

    @Override // com.tianmu.e.r.q.r
    public void e() {
        com.tianmu.e.r.q.v<Bitmap> vVar = this.b;
        if (vVar instanceof com.tianmu.e.r.q.r) {
            ((com.tianmu.e.r.q.r) vVar).e();
        }
    }

    @Nullable
    public static com.tianmu.e.r.q.v<BitmapDrawable> a(@NonNull Resources resources, @Nullable com.tianmu.e.r.q.v<Bitmap> vVar) {
        if (vVar == null) {
            return null;
        }
        return new u(resources, vVar);
    }
}
