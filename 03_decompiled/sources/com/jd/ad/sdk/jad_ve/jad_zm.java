package com.jd.ad.sdk.jad_ve;

import android.graphics.PointF;
import com.jd.ad.sdk.a.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_zm implements jad_mx<PointF> {
    public static final jad_zm jad_an = new jad_zm();

    @Override // com.jd.ad.sdk.jad_ve.jad_mx
    public PointF jad_an(com.jd.ad.sdk.jad_wf.jad_cp jad_cpVar, float f) {
        int jad_mz = jad_cpVar.jad_mz();
        if (jad_mz == 1 || jad_mz == 3) {
            return jad_sf.jad_an(jad_cpVar, f);
        }
        if (jad_mz != 7) {
            StringBuilder a2 = a.a("Cannot convert json to point. Next token is ");
            a2.append(com.jd.ad.sdk.jad_wf.jad_dq.jad_an(jad_mz));
            throw new IllegalArgumentException(a2.toString());
        }
        PointF pointF = new PointF(((float) jad_cpVar.jad_iv()) * f, ((float) jad_cpVar.jad_iv()) * f);
        while (jad_cpVar.jad_jt()) {
            jad_cpVar.jad_ob();
        }
        return pointF;
    }
}
