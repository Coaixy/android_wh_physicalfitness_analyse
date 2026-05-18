package com.jd.ad.sdk.jad_ox;

import android.graphics.PointF;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_fs extends jad_jt<Integer> {
    public jad_fs(List<com.jd.ad.sdk.jad_yh.jad_an<Integer>> list) {
        super(list);
    }

    @Override // com.jd.ad.sdk.jad_ox.jad_an
    public Object jad_an(com.jd.ad.sdk.jad_yh.jad_an jad_anVar, float f) {
        return Integer.valueOf(jad_bo(jad_anVar, f));
    }

    public int jad_bo(com.jd.ad.sdk.jad_yh.jad_an<Integer> jad_anVar, float f) {
        Integer num;
        if (jad_anVar.jad_bo == null || jad_anVar.jad_cp == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        com.jd.ad.sdk.jad_yh.jad_cp<A> jad_cpVar = this.jad_er;
        if (jad_cpVar != 0 && (num = (Integer) jad_cpVar.jad_an(jad_anVar.jad_jt, jad_anVar.jad_hu.floatValue(), jad_anVar.jad_bo, jad_anVar.jad_cp, f, jad_dq(), this.jad_dq)) != null) {
            return num.intValue();
        }
        if (jad_anVar.jad_kx == 784923401) {
            jad_anVar.jad_kx = jad_anVar.jad_bo.intValue();
        }
        int i = jad_anVar.jad_kx;
        if (jad_anVar.jad_ly == 784923401) {
            jad_anVar.jad_ly = jad_anVar.jad_cp.intValue();
        }
        int i2 = jad_anVar.jad_ly;
        PointF pointF = com.jd.ad.sdk.jad_xg.jad_jt.jad_an;
        return (int) ((f * (i2 - i)) + i);
    }
}
