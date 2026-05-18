package com.byazt.on;

import android.content.Context;
import com.byazt.iv.tp;
import com.byazt.uj.re;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_ISNOTX5CORE, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static com.byazt.pep.k ix;
    public static com.byazt.pep.l st;

    public static void st() {
        if (ix == null) {
            ix = new com.byazt.pep.k() { // from class: com.byazt.on.ix.1
                @Override // com.byazt.pep.k
                public int st(Context context, float f) {
                    return tp.l(context, f);
                }
            };
        }
        if (st == null) {
            st = new com.byazt.pep.l() { // from class: com.byazt.on.ix.2
                @Override // com.byazt.pep.l
                public void st(com.byazt.su.ix ixVar, re reVar) {
                    com.byazt.zc.k.st(ixVar, reVar);
                }

                @Override // com.byazt.pep.l
                public void st(Context context, com.byazt.su.ix ixVar, String str) {
                    com.byazt.zc.k.st(ixVar.k(), ixVar.eb(), ixVar.dm(), str);
                }
            };
        }
        com.byazt.pep.st.st(st, ix);
    }
}
