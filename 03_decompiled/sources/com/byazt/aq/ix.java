package com.byazt.aq;

import android.text.TextUtils;
import com.byazt.iv.vr;
import com.byazt.iv.wy;
import com.byazt.yk.l;

@com.byazt.od.st(st = {0, 1, 150, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public static final l st = vr.st("full_reward_adslot");

    public com.byazt.cy.ix st(String str) {
        try {
            return wy.st(st.get(str, (String) null));
        } catch (Throwable unused) {
            return null;
        }
    }

    public void st(String str, com.byazt.cy.ix ixVar) {
        if (ixVar != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                st.put(str, wy.st(ixVar, str).toString());
            } catch (Throwable unused) {
            }
        }
    }
}
