package com.tianmu.e.r.q.a0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class g implements a<byte[]> {
    @Override // com.tianmu.e.r.q.a0.a
    public int b() {
        return 1;
    }

    @Override // com.tianmu.e.r.q.a0.a
    public int a(byte[] bArr) {
        return bArr.length;
    }

    @Override // com.tianmu.e.r.q.a0.a
    public String a() {
        return "ByteArrayPool";
    }

    @Override // com.tianmu.e.r.q.a0.a
    public byte[] a(int i) {
        return new byte[i];
    }
}
