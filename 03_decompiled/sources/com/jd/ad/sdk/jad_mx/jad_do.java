package com.jd.ad.sdk.jad_mx;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.jd.ad.sdk.jad_kv.jad_dq;
import com.jd.ad.sdk.jad_mx.jad_fs;
import com.jd.ad.sdk.jad_qb.jad_na;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_do implements jad_dq.jad_an<Object> {
    public final /* synthetic */ jad_na.jad_an jad_an;
    public final /* synthetic */ jad_ep jad_bo;

    public jad_do(jad_ep jad_epVar, jad_na.jad_an jad_anVar) {
        this.jad_bo = jad_epVar;
        this.jad_an = jad_anVar;
    }

    @Override // com.jd.ad.sdk.jad_kv.jad_dq.jad_an
    public void jad_an(@Nullable Object obj) {
        jad_ep jad_epVar = this.jad_bo;
        jad_na.jad_an<?> jad_anVar = this.jad_an;
        jad_na.jad_an<?> jad_anVar2 = jad_epVar.jad_fs;
        if (jad_anVar2 == null || jad_anVar2 != jad_anVar) {
            return;
        }
        jad_ep jad_epVar2 = this.jad_bo;
        jad_na.jad_an jad_anVar3 = this.jad_an;
        jad_ly jad_lyVar = jad_epVar2.jad_an.jad_pc;
        if (obj != null && jad_lyVar.jad_an(jad_anVar3.jad_cp.jad_dq())) {
            jad_epVar2.jad_er = obj;
            jad_epVar2.jad_bo.jad_bo();
        } else {
            jad_fs.jad_an jad_anVar4 = jad_epVar2.jad_bo;
            com.jd.ad.sdk.jad_ju.jad_hu jad_huVar = jad_anVar3.jad_an;
            com.jd.ad.sdk.jad_kv.jad_dq<Data> jad_dqVar = jad_anVar3.jad_cp;
            jad_anVar4.jad_an(jad_huVar, obj, jad_dqVar, jad_dqVar.jad_dq(), jad_epVar2.jad_jt);
        }
    }

    @Override // com.jd.ad.sdk.jad_kv.jad_dq.jad_an
    public void jad_an(@NonNull Exception exc) {
        jad_ep jad_epVar = this.jad_bo;
        jad_na.jad_an<?> jad_anVar = this.jad_an;
        jad_na.jad_an<?> jad_anVar2 = jad_epVar.jad_fs;
        if (jad_anVar2 == null || jad_anVar2 != jad_anVar) {
            return;
        }
        jad_ep jad_epVar2 = this.jad_bo;
        jad_na.jad_an jad_anVar3 = this.jad_an;
        jad_fs.jad_an jad_anVar4 = jad_epVar2.jad_bo;
        com.jd.ad.sdk.jad_ju.jad_hu jad_huVar = jad_epVar2.jad_jt;
        com.jd.ad.sdk.jad_kv.jad_dq<Data> jad_dqVar = jad_anVar3.jad_cp;
        jad_anVar4.jad_an(jad_huVar, exc, jad_dqVar, jad_dqVar.jad_dq());
    }
}
