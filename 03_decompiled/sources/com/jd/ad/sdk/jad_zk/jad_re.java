package com.jd.ad.sdk.jad_zk;

import androidx.annotation.Nullable;
import com.alipay.sdk.util.f;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_re {
    public final Set<com.jd.ad.sdk.jad_en.jad_dq> jad_an = Collections.newSetFromMap(new WeakHashMap());
    public final Set<com.jd.ad.sdk.jad_en.jad_dq> jad_bo = new HashSet();
    public boolean jad_cp;

    public boolean jad_an(@Nullable com.jd.ad.sdk.jad_en.jad_dq jad_dqVar) {
        boolean z = true;
        if (jad_dqVar == null) {
            return true;
        }
        boolean remove = this.jad_an.remove(jad_dqVar);
        if (!this.jad_bo.remove(jad_dqVar) && !remove) {
            z = false;
        }
        if (z) {
            jad_dqVar.clear();
        }
        return z;
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.jad_an.size() + ", isPaused=" + this.jad_cp + f.d;
    }
}
