package com.byazt.ht;

import com.byazt.yah.st;
import com.byazt.yyx.sl;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb implements st.InterfaceC0315st {
    public long st;

    @com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS, 163})
    public static class st {
        public static eb st = new eb();
    }

    @Override // com.byazt.yah.st.InterfaceC0315st
    public void ix() {
        this.st = System.currentTimeMillis();
    }

    @Override // com.byazt.yah.st.InterfaceC0315st
    public void l() {
    }

    private eb() {
        this.st = 0L;
        com.byazt.yah.st.st().st(this);
    }

    public static eb st() {
        return st.st;
    }

    public void ix(k kVar) {
        if (kVar == null) {
            return;
        }
        st(kVar, sl.lg().optInt("check_an_result_delay", 1200) > 0 ? r0 : 1200);
    }

    public void st(final k kVar, final long j) {
        if (kVar == null) {
            return;
        }
        com.byazt.mk.eb.st().st(new Runnable() { // from class: com.byazt.ht.eb.1
            @Override // java.lang.Runnable
            public void run() {
                if (!com.byazt.yah.st.st().l() || System.currentTimeMillis() - eb.this.st <= j) {
                    kVar.st(true);
                } else {
                    kVar.st(false);
                }
            }
        }, j);
    }

    public void st(k kVar) {
        st(kVar, 5000L);
    }
}
