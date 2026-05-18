package com.jd.ad.sdk.jad_ny;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class jad_iv implements jad_an<int[]> {
    @Override // com.jd.ad.sdk.jad_ny.jad_an
    public String jad_an() {
        return "IntegerArrayPool";
    }

    @Override // com.jd.ad.sdk.jad_ny.jad_an
    public int jad_bo() {
        return 4;
    }

    @Override // com.jd.ad.sdk.jad_ny.jad_an
    public int[] newArray(int i) {
        return new int[i];
    }

    @Override // com.jd.ad.sdk.jad_ny.jad_an
    public int jad_an(int[] iArr) {
        return iArr.length;
    }
}
