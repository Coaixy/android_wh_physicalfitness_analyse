package com.tencent.open.utils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class q implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    private long f10073a;

    public q(long j) {
        this.f10073a = j;
    }

    public byte[] a() {
        long j = this.f10073a;
        return new byte[]{(byte) (255 & j), (byte) ((65280 & j) >> 8), (byte) ((16711680 & j) >> 16), (byte) ((j & 4278190080L) >> 24)};
    }

    public long b() {
        return this.f10073a;
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof q) && this.f10073a == ((q) obj).b();
    }

    public int hashCode() {
        return (int) this.f10073a;
    }
}
