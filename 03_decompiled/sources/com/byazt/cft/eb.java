package com.byazt.cft;

import android.content.Context;
import androidx.annotation.NonNull;
import com.byazt.hxk.k;
import com.byazt.ys.wy;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@com.byazt.od.st(st = {0, 1, 37, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb extends ix implements com.byazt.hxk.l {
    public List<com.byazt.np.m> e;
    public k.l ix;
    public final int st;

    public eb(Context context, int i) {
        super(context);
        this.st = i;
    }

    @Override // com.byazt.cft.ix, com.byazt.xvd.st
    public void ix(@NonNull com.byazt.rc.st stVar) {
        super.ix(stVar);
        k.l lVar = this.ix;
        if (lVar != null) {
            int i = 20005;
            if (stVar != null && stVar.st == 10003) {
                i = 10003;
            }
            com.byazt.np.ix ixVar = this.mi;
            lVar.st(ixVar != null ? ixVar.ut() : "", false, i, null);
        }
    }

    @Override // com.byazt.cft.ix
    public com.byazt.vs.mi lg() {
        ArrayList arrayList = new ArrayList();
        int i = this.st;
        if (i == 3) {
            arrayList.add(new com.byazt.vs.lg());
        } else if (i == 4) {
            arrayList.add(new com.byazt.vs.m(this.l, this.mi, this.e));
        } else {
            arrayList.add(new com.byazt.vs.ix());
        }
        com.byazt.vs.mi miVar = new com.byazt.vs.mi(arrayList);
        miVar.st(this.l);
        return miVar;
    }

    @Override // com.byazt.cft.ix, com.byazt.xvd.st
    public void mi() {
        super.mi();
        k.l lVar = this.ix;
        if (lVar != null) {
            com.byazt.np.ix ixVar = this.mi;
            lVar.st(ixVar != null ? ixVar.ut() : "", true, 0, this.l.dm());
        }
    }

    @Override // com.byazt.hxk.l
    public void st(com.byazt.wf.ix ixVar, com.byazt.esl.l lVar, k.l lVar2) {
        this.ix = lVar2;
        st(ixVar);
        this.l.st(true);
        this.l.k(true);
        this.l.q().st(ixVar.st());
        com.byazt.np.ix st = st(this.mi, lVar);
        this.mi = st;
        this.l.st(st);
        this.re.eb(1);
        com.byazt.np.ix st2 = com.byazt.bsy.l.st(this.re, this.mi);
        if (st2 != null) {
            this.mi = st2;
            this.l.st(st2);
        }
        com.byazt.np.ix ixVar2 = this.mi;
        if (ixVar2 == null) {
            com.byazt.orw.ix.st("TTMediationSDK", "--==-- 预缓存补充请求未发起，mRitConfig为null");
            k.l lVar3 = this.ix;
            if (lVar3 != null) {
                lVar3.st(this.eb, false, 0, null);
                return;
            }
            return;
        }
        List<com.byazt.np.m> oj = ixVar2.oj();
        if (oj == null || oj.size() <= 0) {
            com.byazt.orw.ix.st("TTMediationSDK", "--==-- 预缓存补充请求未发起，过滤后的waterfall为空");
            k.l lVar4 = this.ix;
            if (lVar4 != null) {
                lVar4.st(this.eb, false, 0, null);
                return;
            }
            return;
        }
        this.mi.mi((long) (r6.uh() * this.mi.eb()));
        this.mi.re((long) (r6.yq() * this.mi.k()));
        this.mi.ix(false);
        this.mi.st(false);
        List<com.byazt.np.m> oj2 = this.mi.oj();
        this.e = oj2;
        wy.st(oj2, this.ek);
        if (com.byazt.orw.ix.ix()) {
            com.byazt.orw.ix.st("TTMediationSDK", "--==-- 预缓存补充请求，过滤后的waterfall：");
            for (com.byazt.np.m mVar : this.e) {
                com.byazt.orw.ix.st("TTMediationSDK", com.byazt.orw.k.st(this.eb) + "waterfall: " + mVar.ek() + "adnSlotId: " + mVar.f() + ", loadSort: " + mVar.x() + ", showSort: " + mVar.c() + ", eCpm: " + mVar.p());
            }
        }
        lg();
    }

    private com.byazt.np.ix st(com.byazt.np.ix ixVar, com.byazt.esl.l lVar) {
        if (ixVar == null || lVar == null) {
            return null;
        }
        double w = lVar.w();
        com.byazt.orw.ix.ix("TMe", "筛选预缓存 ecpm ".concat(String.valueOf(w)));
        com.byazt.np.ix clone = ixVar.clone();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (com.byazt.np.m mVar : clone.oj()) {
            if (mVar != null && mVar.ut() && mVar.p() > w) {
                copyOnWriteArrayList.add(mVar);
            }
        }
        if (clone.t()) {
            clone.ix(copyOnWriteArrayList);
        } else {
            clone.st(copyOnWriteArrayList);
        }
        return clone;
    }
}
