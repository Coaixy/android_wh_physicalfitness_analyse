package com.jd.ad.sdk.jad_zk;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class jad_vi implements jad_mz {
    public final Set<com.jd.ad.sdk.jad_fo.jad_er<?>> jad_an = Collections.newSetFromMap(new WeakHashMap());

    @Override // com.jd.ad.sdk.jad_zk.jad_mz
    public void jad_an() {
        Iterator it = ((ArrayList) com.jd.ad.sdk.jad_ir.jad_ly.jad_an(this.jad_an)).iterator();
        while (it.hasNext()) {
            ((com.jd.ad.sdk.jad_fo.jad_er) it.next()).jad_an();
        }
    }

    @Override // com.jd.ad.sdk.jad_zk.jad_mz
    public void jad_cp() {
        Iterator it = ((ArrayList) com.jd.ad.sdk.jad_ir.jad_ly.jad_an(this.jad_an)).iterator();
        while (it.hasNext()) {
            ((com.jd.ad.sdk.jad_fo.jad_er) it.next()).jad_cp();
        }
    }

    @Override // com.jd.ad.sdk.jad_zk.jad_mz
    public void jad_dq() {
        Iterator it = ((ArrayList) com.jd.ad.sdk.jad_ir.jad_ly.jad_an(this.jad_an)).iterator();
        while (it.hasNext()) {
            ((com.jd.ad.sdk.jad_fo.jad_er) it.next()).jad_dq();
        }
    }
}
