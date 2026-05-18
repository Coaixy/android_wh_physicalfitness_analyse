package com.jd.ad.sdk.jad_ny;

import com.jd.ad.sdk.jad_ny.jad_mz;
import java.util.Queue;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class jad_dq<T extends jad_mz> {
    public final Queue<T> jad_an = com.jd.ad.sdk.jad_ir.jad_ly.jad_an(20);

    public abstract T jad_an();

    public T jad_bo() {
        T poll = this.jad_an.poll();
        return poll == null ? jad_an() : poll;
    }
}
