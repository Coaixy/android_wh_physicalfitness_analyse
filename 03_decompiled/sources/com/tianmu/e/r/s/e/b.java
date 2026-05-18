package com.tianmu.e.r.s.e;

import androidx.annotation.NonNull;
import com.tianmu.e.r.q.v;
import com.tianmu.e.w.k;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b implements v<byte[]> {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f11060a;

    public b(byte[] bArr) {
        this.f11060a = (byte[]) k.a(bArr);
    }

    @Override // com.tianmu.e.r.q.v
    public int b() {
        return this.f11060a.length;
    }

    @Override // com.tianmu.e.r.q.v
    @NonNull
    public Class<byte[]> c() {
        return byte[].class;
    }

    @Override // com.tianmu.e.r.q.v
    public void d() {
    }

    @Override // com.tianmu.e.r.q.v
    @NonNull
    public byte[] a() {
        return this.f11060a;
    }
}
