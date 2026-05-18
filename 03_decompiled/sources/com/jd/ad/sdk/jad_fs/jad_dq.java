package com.jd.ad.sdk.jad_fs;

import androidx.annotation.NonNull;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_dq implements Cloneable {
    public final long jad_an;
    public final int jad_bo;
    public final int jad_cp;

    public jad_dq(int i, int i2, long j) {
        this.jad_bo = i;
        this.jad_cp = i2;
        this.jad_an = j;
    }

    @NonNull
    public Object clone() {
        return new jad_dq(this.jad_bo, this.jad_cp, this.jad_an);
    }
}
