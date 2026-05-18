package com.byazt.vs;

import android.text.TextUtils;
import com.byazt.ys.z;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@com.byazt.od.st(st = {0, 1, 965, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m extends ix {
    public final HashSet<String> dm = new HashSet<>();
    public final com.byazt.qjd.ix eb;
    public final List<com.byazt.np.m> mi;
    public final com.byazt.np.ix re;

    public m(com.byazt.qjd.ix ixVar, com.byazt.np.ix ixVar2, List<com.byazt.np.m> list) {
        this.eb = ixVar;
        this.re = ixVar2;
        this.mi = list;
    }

    private com.byazt.np.m re() {
        List<com.byazt.np.m> list = this.mi;
        if (list == null) {
            return null;
        }
        for (com.byazt.np.m mVar : list) {
            if (mVar != null) {
                if (!this.dm.contains(mVar.f())) {
                    return mVar;
                }
            }
        }
        return null;
    }

    @Override // com.byazt.vs.ix
    public boolean ix(com.byazt.np.m mVar, int i) {
        com.byazt.np.m re;
        if (i == 1) {
            com.byazt.np.m re2 = re();
            if (re2 != null && mVar != null && TextUtils.equals(re2.f(), mVar.f())) {
                l();
                return true;
            }
        } else if (i == 2) {
            if (mVar != null) {
                this.dm.add(mVar.f());
                CopyOnWriteArrayList<com.byazt.esl.l> dm = this.eb.dm();
                com.byazt.esl.l lVar = (dm == null || dm.size() <= 0) ? null : dm.get(0);
                if (lVar != null && (re = re()) != null && TextUtils.equals(re.f(), lVar.oy())) {
                    l();
                    return true;
                }
            }
            if (this.ix.dm()) {
                com.byazt.orw.ix.k("TTMediationSDK", com.byazt.orw.k.st(this.re) + "全部广告完成响应...");
                if (z.st(this.eb.dm())) {
                    st(new com.byazt.rc.st(20005, com.byazt.rc.st.st(20005)));
                }
                return true;
            }
        } else if (this.ix.eb()) {
            com.byazt.orw.ix.k("TTMediationSDK", com.byazt.orw.k.st(this.re) + "触发总超时或全部代码位响应结束.....totalTimeout：" + this.ix.eb() + "  allWtfFinish:" + this.ix.dm());
            if (z.st(this.eb.dm())) {
                st(new com.byazt.rc.st(10003, com.byazt.rc.st.st(10003)));
            } else {
                l();
            }
            return true;
        }
        return false;
    }
}
