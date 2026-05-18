package com.byazt.ht;

import android.os.Build;
import androidx.annotation.NonNull;
import com.byazt.cvx.t;
import com.byazt.yah.st;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public static void st(final com.byazt.js.ix ixVar, @NonNull final com.byazt.up.st stVar) {
        boolean ix = com.byazt.yah.st.st().ix();
        if (!ix && Build.VERSION.SDK_INT >= 29) {
            t.l();
        }
        boolean ix2 = com.byazt.yah.st.st().ix();
        if (!ix && ix2 && ixVar != null) {
            ixVar.sl(true);
        }
        stVar.st();
        com.byazt.vej.st.ix("AppInstallOptimiseHelper", "AppInstallOptimiseHelper-->isAppForegroundSecond:::".concat(String.valueOf(ix2)));
        if (ix2) {
            return;
        }
        com.byazt.yah.st.st().st(new st.InterfaceC0315st() { // from class: com.byazt.ht.l.1
            @Override // com.byazt.yah.st.InterfaceC0315st
            public void ix() {
                com.byazt.vej.st.ix("AppInstallOptimiseHelper", "AppInstallOptimiseHelper-->onAppForeground");
                com.byazt.yah.st.st().ix(this);
                if (t.ix(com.byazt.js.ix.this)) {
                    return;
                }
                com.byazt.js.ix.this.t(true);
                com.byazt.lt.st.st().st("install_delay_invoke", com.byazt.js.ix.this);
                stVar.st();
            }

            @Override // com.byazt.yah.st.InterfaceC0315st
            public void l() {
            }
        });
    }
}
