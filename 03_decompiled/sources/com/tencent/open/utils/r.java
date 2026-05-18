package com.tencent.open.utils;

import androidx.core.view.MotionEventCompat;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class r implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    private int f10074a;

    public r(byte[] bArr) {
        this(bArr, 0);
    }

    public byte[] a() {
        int i = this.f10074a;
        return new byte[]{(byte) (i & 255), (byte) ((i & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8)};
    }

    public int b() {
        return this.f10074a;
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof r) && this.f10074a == ((r) obj).b();
    }

    public int hashCode() {
        return this.f10074a;
    }

    public r(byte[] bArr, int i) {
        this.f10074a = ((bArr[i + 1] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) + (bArr[i] & 255);
    }

    public r(int i) {
        this.f10074a = i;
    }
}
