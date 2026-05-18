package com.byazt.ua;

import android.app.Activity;
import com.byazt.ps.ix;
import com.byazt.ps.m;
import com.byazt.tmb.gh;
import com.byazt.tmb.jz;
import com.byazt.tmb.zw;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Iterator;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INSTALL_FROM_UNZIP, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends st {
    public st ix;

    public k(Activity activity, zw zwVar) {
        super(activity, zwVar);
    }

    @Override // com.byazt.ps.ix
    public void ix(String str) {
        super.ix(str);
        st stVar = this.ix;
        if (stVar == null) {
            return;
        }
        stVar.ix(str);
    }

    @Override // com.byazt.ua.st, com.byazt.ps.ix
    public ix.st st(m mVar) {
        ArrayList<gh> eb = jz.eb(this.mi);
        if (eb == null) {
            return new ix.st(false, 0, "");
        }
        Iterator<gh> it = eb.iterator();
        while (it.hasNext()) {
            gh next = it.next();
            if (next.l() == 1) {
                this.ix = new l(this.dm, this.mi, next);
            }
            st stVar = this.ix;
            if (stVar != null) {
                stVar.l(this.sl);
                this.ix.k(this.v);
                this.ix.st(this.st);
                this.ix.ix(dm());
                this.ix.st(this.e);
                ix.st st = this.ix.st(mVar);
                if (st.l()) {
                    return st;
                }
            }
        }
        return new ix.st(false, 0, "");
    }

    @Override // com.byazt.ps.ix
    public String st() {
        st stVar = this.ix;
        if (stVar == null) {
            return null;
        }
        return stVar.st();
    }
}
