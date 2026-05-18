package com.byazt.vt;

import com.alipay.sdk.util.e;
import com.byazt.mr.x;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 901, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm extends st {
    public int ix;
    public String l;
    public Throwable st;

    public dm(int i, String str, Throwable th) {
        this.ix = i;
        this.l = str;
        this.st = th;
    }

    private void ix(com.byazt.gg.l lVar) {
        x l = lVar.l();
        if (l != null) {
            l.onFailed(this.ix, this.l, this.st);
        }
    }

    @Override // com.byazt.vt.lg
    public void st(com.byazt.gg.l lVar) {
        lVar.st(new com.byazt.gg.st(this.ix, this.l, this.st));
        String e = lVar.e();
        Map<String, List<com.byazt.gg.l>> mi = lVar.sl().mi();
        List<com.byazt.gg.l> list = mi.get(e);
        if (list == null) {
            ix(lVar);
            return;
        }
        synchronized (list) {
            try {
                Iterator<com.byazt.gg.l> it = list.iterator();
                while (it.hasNext()) {
                    ix(it.next());
                }
                list.clear();
                mi.remove(e);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.byazt.vt.lg
    public String st() {
        return e.f2397a;
    }
}
