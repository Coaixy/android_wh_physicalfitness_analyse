package com.byazt.iv;

import com.google.android.exoplayer2.ExoPlayer;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 111, TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ab {
    public static void st(JSONObject jSONObject, com.byazt.tmb.zw zwVar) {
        if (jSONObject == null || zwVar == null) {
            return;
        }
        try {
            JSONObject st = com.byazt.hd.p.st().st(zwVar.dm());
            if (st != null && st.has("click_calculation_type")) {
                r1 = Math.abs(System.currentTimeMillis() - st.optLong("click_calculation_time", 0L)) <= ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS ? st.optInt("click_calculation_type", 0) : 0;
                com.byazt.hd.p.st().ix(zwVar.dm());
            }
            int eu = zwVar.eu();
            int wd = zwVar.wd();
            jSONObject.put("calculation_method", eu);
            jSONObject.put("calculation_method_twist", wd);
            jSONObject.put("click_calculation_type", r1);
        } catch (Throwable unused) {
        }
    }
}
