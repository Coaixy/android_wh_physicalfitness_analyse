package com.byazt.ys;

import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 999, TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ab {
    public static void st(com.byazt.esl.l lVar, com.byazt.np.m mVar, com.byazt.wf.ix ixVar, boolean z) {
        if (lVar == null || !lVar.hu()) {
            return;
        }
        if (mVar == null) {
            lVar.st(0.0d);
        }
        String a2 = lVar.a();
        Map<String, String> z2 = mVar.z();
        if (TextUtils.isEmpty(a2)) {
            if (z) {
                com.byazt.vmi.re.st(mVar, ixVar, lVar, 40061, com.byazt.rc.st.st(40061));
            }
            lVar.t(com.byazt.rc.st.st(40061));
            lVar.st(0.0d);
            return;
        }
        if (z2 == null) {
            if (z) {
                com.byazt.vmi.re.st(mVar, ixVar, lVar, 40062, com.byazt.rc.st.st(40062));
            }
            lVar.t(com.byazt.rc.st.st(40062));
            lVar.st(0.0d);
            return;
        }
        String str = z2.get(a2);
        if (TextUtils.isEmpty(str)) {
            if (z) {
                com.byazt.vmi.re.st(mVar, ixVar, lVar, 40062, com.byazt.rc.st.st(40062));
            }
            lVar.st(0.0d);
        } else {
            try {
                lVar.st(Double.valueOf(str).doubleValue());
            } catch (Exception unused) {
                lVar.st(0.0d);
            }
        }
    }
}
