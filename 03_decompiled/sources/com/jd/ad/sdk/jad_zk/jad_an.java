package com.jd.ad.sdk.jad_zk;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_an implements jad_ly {
    public final Set<jad_mz> jad_an = Collections.newSetFromMap(new WeakHashMap());
    public boolean jad_bo;
    public boolean jad_cp;

    public void jad_an() {
        this.jad_cp = true;
        Iterator it = ((ArrayList) com.jd.ad.sdk.jad_ir.jad_ly.jad_an(this.jad_an)).iterator();
        while (it.hasNext()) {
            ((jad_mz) it.next()).jad_dq();
        }
    }

    public void jad_bo() {
        this.jad_bo = true;
        Iterator it = ((ArrayList) com.jd.ad.sdk.jad_ir.jad_ly.jad_an(this.jad_an)).iterator();
        while (it.hasNext()) {
            ((jad_mz) it.next()).jad_cp();
        }
    }

    public void jad_cp() {
        this.jad_bo = false;
        Iterator it = ((ArrayList) com.jd.ad.sdk.jad_ir.jad_ly.jad_an(this.jad_an)).iterator();
        while (it.hasNext()) {
            ((jad_mz) it.next()).jad_an();
        }
    }

    @Override // com.jd.ad.sdk.jad_zk.jad_ly
    public void jad_an(@NonNull jad_mz jad_mzVar) {
        this.jad_an.remove(jad_mzVar);
    }

    @Override // com.jd.ad.sdk.jad_zk.jad_ly
    public void jad_bo(@NonNull jad_mz jad_mzVar) {
        this.jad_an.add(jad_mzVar);
        if (this.jad_cp) {
            jad_mzVar.jad_dq();
        } else if (this.jad_bo) {
            jad_mzVar.jad_cp();
        } else {
            jad_mzVar.jad_an();
        }
    }
}
