package com.xiaomi.push;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f12031a = new a(new byte[0]);

    /* renamed from: a, reason: collision with other field name */
    private volatile int f122a = 0;

    /* renamed from: a, reason: collision with other field name */
    private final byte[] f123a;

    private a(byte[] bArr) {
        this.f123a = bArr;
    }

    public final int a() {
        return this.f123a.length;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        byte[] bArr = this.f123a;
        int length = bArr.length;
        byte[] bArr2 = ((a) obj).f123a;
        if (length != bArr2.length) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int i = this.f122a;
        if (i == 0) {
            byte[] bArr = this.f123a;
            int length = bArr.length;
            for (byte b : bArr) {
                length = (length * 31) + b;
            }
            i = length == 0 ? 1 : length;
            this.f122a = i;
        }
        return i;
    }

    public static a a(byte[] bArr) {
        return a(bArr, 0, bArr.length);
    }

    public static a a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new a(bArr2);
    }

    /* renamed from: a, reason: collision with other method in class */
    public final byte[] m210a() {
        byte[] bArr = this.f123a;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }
}
