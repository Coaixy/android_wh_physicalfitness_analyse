package com.tianmu.e.u.k;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tianmu.e.w.l;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class c<T> implements j<T> {

    /* renamed from: a, reason: collision with root package name */
    private final int f11100a;
    private final int b;

    @Nullable
    private com.tianmu.e.u.d c;

    public c() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // com.tianmu.glide.manager.l
    public void a() {
    }

    @Override // com.tianmu.glide.manager.l
    public void b() {
    }

    @Override // com.tianmu.glide.manager.l
    public void c() {
    }

    @Override // com.tianmu.e.u.k.j
    @Nullable
    public final com.tianmu.e.u.d d() {
        return this.c;
    }

    public c(int i, int i2) {
        if (l.b(i, i2)) {
            this.f11100a = i;
            this.b = i2;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i + " and height: " + i2);
    }

    @Override // com.tianmu.e.u.k.j
    public final void a(@Nullable com.tianmu.e.u.d dVar) {
        this.c = dVar;
    }

    @Override // com.tianmu.e.u.k.j
    public void b(@Nullable Drawable drawable) {
    }

    @Override // com.tianmu.e.u.k.j
    public void c(@Nullable Drawable drawable) {
    }

    @Override // com.tianmu.e.u.k.j
    public final void a(@NonNull i iVar) {
    }

    @Override // com.tianmu.e.u.k.j
    public final void b(@NonNull i iVar) {
        iVar.a(this.f11100a, this.b);
    }
}
