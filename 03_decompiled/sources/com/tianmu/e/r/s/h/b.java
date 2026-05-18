package com.tianmu.e.r.s.h;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tianmu.e.q.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class b implements a.InterfaceC1106a {

    /* renamed from: a, reason: collision with root package name */
    private final com.tianmu.e.r.q.a0.e f11070a;

    @Nullable
    private final com.tianmu.e.r.q.a0.b b;

    public b(com.tianmu.e.r.q.a0.e eVar, @Nullable com.tianmu.e.r.q.a0.b bVar) {
        this.f11070a = eVar;
        this.b = bVar;
    }

    @Override // com.tianmu.e.q.a.InterfaceC1106a
    @NonNull
    public Bitmap a(int i, int i2, @NonNull Bitmap.Config config) {
        return this.f11070a.b(i, i2, config);
    }

    @Override // com.tianmu.e.q.a.InterfaceC1106a
    @NonNull
    public int[] b(int i) {
        com.tianmu.e.r.q.a0.b bVar = this.b;
        return bVar == null ? new int[i] : (int[]) bVar.a(i, int[].class);
    }

    @Override // com.tianmu.e.q.a.InterfaceC1106a
    public void a(@NonNull Bitmap bitmap) {
        this.f11070a.a(bitmap);
    }

    @Override // com.tianmu.e.q.a.InterfaceC1106a
    public void a(@NonNull byte[] bArr) {
        com.tianmu.e.r.q.a0.b bVar = this.b;
        if (bVar == null) {
            return;
        }
        bVar.a((com.tianmu.e.r.q.a0.b) bArr);
    }

    @Override // com.tianmu.e.q.a.InterfaceC1106a
    public void a(@NonNull int[] iArr) {
        com.tianmu.e.r.q.a0.b bVar = this.b;
        if (bVar == null) {
            return;
        }
        bVar.a((com.tianmu.e.r.q.a0.b) iArr);
    }

    @Override // com.tianmu.e.q.a.InterfaceC1106a
    @NonNull
    public byte[] a(int i) {
        com.tianmu.e.r.q.a0.b bVar = this.b;
        return bVar == null ? new byte[i] : (byte[]) bVar.a(i, byte[].class);
    }
}
