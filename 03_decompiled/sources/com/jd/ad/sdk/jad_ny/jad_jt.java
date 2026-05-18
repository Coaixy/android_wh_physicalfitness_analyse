package com.jd.ad.sdk.jad_ny;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class jad_jt implements jad_an<byte[]> {
    @Override // com.jd.ad.sdk.jad_ny.jad_an
    public String jad_an() {
        return "ByteArrayPool";
    }

    @Override // com.jd.ad.sdk.jad_ny.jad_an
    public int jad_bo() {
        return 1;
    }

    @Override // com.jd.ad.sdk.jad_ny.jad_an
    public byte[] newArray(int i) {
        return new byte[i];
    }

    @Override // com.jd.ad.sdk.jad_ny.jad_an
    public int jad_an(byte[] bArr) {
        return bArr.length;
    }
}
