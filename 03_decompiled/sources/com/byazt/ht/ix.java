package com.byazt.ht;

import androidx.annotation.NonNull;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public void st(@NonNull final com.byazt.js.ix ixVar, @NonNull final mi miVar, int i) {
        com.byazt.mk.eb.st().st(new Runnable() { // from class: com.byazt.ht.ix.1
            @Override // java.lang.Runnable
            public void run() {
                if (lg.st(ixVar)) {
                    miVar.st(false);
                } else if (re.st(ixVar)) {
                    re.st(ixVar, new dm() { // from class: com.byazt.ht.ix.1.1
                        @Override // com.byazt.ht.dm
                        public void st(boolean z) {
                            miVar.st(z);
                        }
                    });
                } else {
                    miVar.st(false);
                }
            }
        }, i);
    }
}
