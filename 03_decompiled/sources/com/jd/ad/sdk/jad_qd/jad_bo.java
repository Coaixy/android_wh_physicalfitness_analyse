package com.jd.ad.sdk.jad_qd;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_bo implements Runnable {
    public final /* synthetic */ boolean[] jad_an;

    public jad_bo(boolean[] zArr) {
        this.jad_an = zArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.jad_an[0] = jad_cp.jad_er();
    }
}
