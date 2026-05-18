package com.opos.exoplayer.core.c.d;

import androidx.annotation.Nullable;
import com.opos.exoplayer.core.Format;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final int f7633a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;
    public final Format f;
    public final int g;

    @Nullable
    public final long[] h;

    @Nullable
    public final long[] i;
    public final int j;

    @Nullable
    private final f[] k;

    public e(int i, int i2, long j, long j2, long j3, Format format, int i3, @Nullable f[] fVarArr, int i4, @Nullable long[] jArr, @Nullable long[] jArr2) {
        this.f7633a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = format;
        this.g = i3;
        this.k = fVarArr;
        this.j = i4;
        this.h = jArr;
        this.i = jArr2;
    }

    public f a(int i) {
        f[] fVarArr = this.k;
        if (fVarArr == null) {
            return null;
        }
        return fVarArr[i];
    }
}
