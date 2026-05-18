package com.byazt.cft;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.byazt.cft.m;
import com.byazt.ys.e;
import com.byazt.ys.q;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 37, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class dm extends k implements com.byazt.per.ix {
    public com.byazt.rnh.st ix;
    public com.byazt.rnh.ix st;

    public dm(Context context) {
        super(context);
    }

    @Override // com.byazt.cft.ix, com.byazt.xvd.st
    public void dm() {
        com.byazt.rnh.ix ixVar = this.st;
        if (ixVar != null) {
            ixVar.ix();
        }
    }

    @Override // com.byazt.rnh.st
    public void eb() {
        String str;
        long j;
        long currentTimeMillis = System.currentTimeMillis();
        if (q.st(this.k)) {
            str = q.ix();
            j = System.currentTimeMillis() - currentTimeMillis;
        } else {
            str = null;
            j = -1;
        }
        com.byazt.vmi.re.st(this.k, this.re, (com.byazt.rc.st) null, 2, jf() ? 1 : 0, str, j);
        com.byazt.rnh.st stVar = this.ix;
        if (stVar != null) {
            stVar.eb();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f3  */
    @Override // com.byazt.rnh.st
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void g_() {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.cft.dm.g_():void");
    }

    @Override // com.byazt.rnh.st
    public void h_() {
        String str;
        String str2;
        long j;
        String str3;
        com.byazt.rnh.st stVar;
        x();
        if (e.st()) {
            com.byazt.esl.l lVar = this.k;
            if (lVar != null && MediationConstant.ADN_PANGLE.equals(lVar.px())) {
                if (!e.l()) {
                    com.byazt.vmi.re.st(this.k, this.re, 5, 1, jf() ? 1 : 0, q.st());
                    return;
                } else if (e.dm()) {
                    str3 = q.st();
                    if (!c() && (stVar = this.ix) != null) {
                        stVar.h_();
                    }
                    str = str3;
                }
            }
            str3 = null;
            if (!c()) {
                stVar.h_();
            }
            str = str3;
        } else {
            com.byazt.rnh.st stVar2 = this.ix;
            if (stVar2 != null) {
                stVar2.h_();
            }
            str = null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (q.st(this.k)) {
            String ix = q.ix();
            j = System.currentTimeMillis() - currentTimeMillis;
            str2 = ix;
        } else {
            str2 = null;
            j = -1;
        }
        com.byazt.wq.st.eb(this.re.q());
        com.byazt.vmi.re.ix(this.k, this.re, jf() ? 1 : 0, str2, j, str, this.k.mp());
    }

    public void ix(Activity activity, Object obj, String str) {
        st(activity, obj, str);
    }

    @Override // com.byazt.rnh.st
    public void k() {
        if (!e.st()) {
            dw();
            com.byazt.rnh.st stVar = this.ix;
            if (stVar != null) {
                stVar.k();
                return;
            }
            return;
        }
        com.byazt.esl.l lVar = this.k;
        if (lVar != null && MediationConstant.ADN_PANGLE.equals(lVar.px())) {
            if (!e.l()) {
                com.byazt.vmi.re.st(this.k, this.re, 1, 1, jf() ? 1 : 0, q.st());
                return;
            }
            com.byazt.vmi.re.st(this.k, this.re, 1, 0, jf() ? 1 : 0, (String) null);
        }
        if (c()) {
            return;
        }
        dw();
        com.byazt.rnh.st stVar2 = this.ix;
        if (stVar2 != null) {
            stVar2.k();
        }
    }

    @Override // com.byazt.rnh.st
    public void l() {
        p();
        if (this.e) {
            if (!e.st()) {
                dw();
                com.byazt.rnh.st stVar = this.ix;
                if (stVar != null) {
                    stVar.l();
                    return;
                }
                return;
            }
            com.byazt.esl.l lVar = this.k;
            if (lVar != null && MediationConstant.ADN_PANGLE.equals(lVar.px())) {
                if (!e.l()) {
                    com.byazt.vmi.re.st(this.k, this.re, 2, 1, jf() ? 1 : 0, q.st());
                    return;
                }
                com.byazt.vmi.re.st(this.k, this.re, 2, 0, jf() ? 1 : 0, (String) null);
            }
            if (c()) {
                return;
            }
            dw();
            com.byazt.rnh.st stVar2 = this.ix;
            if (stVar2 != null) {
                stVar2.l();
            }
        }
    }

    @Override // com.byazt.cft.ix, com.byazt.xvd.st
    public void mi() {
        com.byazt.rnh.ix ixVar = this.st;
        if (ixVar != null) {
            ixVar.st();
        }
    }

    @Override // com.byazt.rnh.st
    public void re() {
        if (!e.st()) {
            dw();
            com.byazt.rnh.st stVar = this.ix;
            if (stVar != null) {
                stVar.re();
                return;
            }
            return;
        }
        com.byazt.esl.l lVar = this.k;
        if (lVar != null && MediationConstant.ADN_PANGLE.equals(lVar.px())) {
            if (!e.l()) {
                com.byazt.vmi.re.st(this.k, this.re, 3, 1, jf() ? 1 : 0, q.st());
                return;
            }
            com.byazt.vmi.re.st(this.k, this.re, 3, 0, jf() ? 1 : 0, (String) null);
        }
        if (c()) {
            return;
        }
        dw();
        com.byazt.rnh.st stVar2 = this.ix;
        if (stVar2 != null) {
            stVar2.re();
        }
    }

    @Override // com.byazt.cft.ix, com.byazt.xvd.st
    public void ix(com.byazt.rc.st stVar) {
        com.byazt.rnh.ix ixVar = this.st;
        if (ixVar != null) {
            ixVar.st(stVar);
        }
    }

    public void st(com.byazt.wf.ix ixVar, @NonNull com.byazt.rnh.ix ixVar2) {
        super.ix(ixVar);
        this.st = ixVar2;
        this.re = ixVar;
        this.lg = this;
        lg();
    }

    public void st(Activity activity) {
        ix(activity, null, null);
    }

    @Override // com.byazt.cft.k
    @MainThread
    public void st(Activity activity, Object obj, String str) {
        super.st(activity, obj, str, new m.st() { // from class: com.byazt.cft.dm.1
            @Override // com.byazt.cft.m.st
            public void st() {
                dm.this.l(new com.byazt.rc.st(40052, com.byazt.rc.st.st(40052)));
            }
        });
        if (this.ix == null) {
            com.byazt.orw.ix.st("TTMediationSDK", "注意：未设置GMFullVideoAdListener，将收不到广告播放/点击/关闭等回调信息");
        }
        st(this.k);
    }

    public void st(com.byazt.rnh.st stVar) {
        this.ix = stVar;
    }

    @Override // com.byazt.cft.m, com.byazt.cft.ix
    public void st() {
        if (this.k == null) {
            com.byazt.jkx.st.st().st(this.l.g(), this.eb, this.re, q(), this.k);
        }
        super.st();
        this.ix = null;
        this.st = null;
    }

    @Override // com.byazt.rnh.st
    public void st(com.byazt.rc.st stVar) {
        String str;
        long j;
        long currentTimeMillis = System.currentTimeMillis();
        if (q.st(this.k)) {
            str = q.ix();
            j = System.currentTimeMillis() - currentTimeMillis;
        } else {
            str = null;
            j = -1;
        }
        com.byazt.vmi.re.st(this.k, this.re, stVar, 1, jf() ? 1 : 0, str, j);
        l(stVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(final com.byazt.rc.st stVar) {
        com.byazt.orw.eb.l(new Runnable() { // from class: com.byazt.cft.dm.2
            @Override // java.lang.Runnable
            public void run() {
                if (dm.this.ix != null) {
                    dm.this.ix.st(stVar);
                }
            }
        });
    }

    @Override // com.byazt.rnh.st
    public void st(@NonNull com.byazt.ucq.st stVar) {
        com.byazt.rnh.st stVar2 = this.ix;
        if (stVar2 != null) {
            stVar2.st(sl.st(this.re, stVar, this.k, (Map<String, Object>) null));
        }
    }
}
