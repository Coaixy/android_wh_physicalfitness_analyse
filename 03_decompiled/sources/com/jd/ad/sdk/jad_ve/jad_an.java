package com.jd.ad.sdk.jad_ve;

import android.graphics.PointF;
import com.jd.ad.sdk.jad_wf.jad_cp;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_an {
    public static final jad_cp.jad_an jad_an = jad_cp.jad_an.jad_an("k", "x", "y");

    public static com.jd.ad.sdk.jad_ra.jad_er jad_an(com.jd.ad.sdk.jad_wf.jad_cp jad_cpVar, com.jd.ad.sdk.jad_lu.jad_jt jad_jtVar) {
        ArrayList arrayList = new ArrayList();
        if (jad_cpVar.jad_mz() == 1) {
            jad_cpVar.jad_bo();
            while (jad_cpVar.jad_jt()) {
                arrayList.add(new com.jd.ad.sdk.jad_ox.jad_iv(jad_jtVar, jad_tg.jad_an(jad_cpVar, jad_jtVar, com.jd.ad.sdk.jad_xg.jad_hu.jad_an(), jad_yl.jad_an, jad_cpVar.jad_mz() == 3, false)));
            }
            jad_cpVar.jad_dq();
            jad_uh.jad_an(arrayList);
        } else {
            arrayList.add(new com.jd.ad.sdk.jad_yh.jad_an(jad_sf.jad_an(jad_cpVar, com.jd.ad.sdk.jad_xg.jad_hu.jad_an())));
        }
        return new com.jd.ad.sdk.jad_ra.jad_er(arrayList);
    }

    public static com.jd.ad.sdk.jad_ra.jad_mz<PointF, PointF> jad_bo(com.jd.ad.sdk.jad_wf.jad_cp jad_cpVar, com.jd.ad.sdk.jad_lu.jad_jt jad_jtVar) {
        jad_cpVar.jad_cp();
        com.jd.ad.sdk.jad_ra.jad_er jad_erVar = null;
        com.jd.ad.sdk.jad_ra.jad_bo jad_boVar = null;
        boolean z = false;
        com.jd.ad.sdk.jad_ra.jad_bo jad_boVar2 = null;
        while (jad_cpVar.jad_mz() != 4) {
            int jad_an2 = jad_cpVar.jad_an(jad_an);
            if (jad_an2 == 0) {
                jad_erVar = jad_an(jad_cpVar, jad_jtVar);
            } else if (jad_an2 != 1) {
                if (jad_an2 != 2) {
                    jad_cpVar.jad_na();
                    jad_cpVar.jad_ob();
                } else if (jad_cpVar.jad_mz() == 6) {
                    jad_cpVar.jad_ob();
                    z = true;
                } else {
                    jad_boVar = jad_dq.jad_an(jad_cpVar, jad_jtVar, true);
                }
            } else if (jad_cpVar.jad_mz() == 6) {
                jad_cpVar.jad_ob();
                z = true;
            } else {
                jad_boVar2 = jad_dq.jad_an(jad_cpVar, jad_jtVar, true);
            }
        }
        jad_cpVar.jad_er();
        if (z) {
            jad_jtVar.jad_an("Lottie doesn't support expressions.");
        }
        return jad_erVar != null ? jad_erVar : new com.jd.ad.sdk.jad_ra.jad_iv(jad_boVar2, jad_boVar);
    }
}
