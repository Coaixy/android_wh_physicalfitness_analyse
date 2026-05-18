package com.byazt.xn;

import android.graphics.Bitmap;
import com.byazt.hv.mi;
import com.byazt.mr.e;
import com.byazt.mr.x;
import com.byazt.vl.ax;

@com.byazt.od.st(st = {0, 1, 937, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements x<Bitmap> {
    public com.byazt.ir.ix ix;
    public boolean st;

    public l(boolean z) {
        this.st = z;
        if (z) {
            this.ix = com.byazt.ir.ix.ix();
        }
    }

    public void ix(String str) {
        com.byazt.ir.ix ixVar;
        if (!this.st || (ixVar = this.ix) == null) {
            return;
        }
        ixVar.re(str);
    }

    public void k(String str) {
        com.byazt.ir.ix ixVar;
        if (!this.st || (ixVar = this.ix) == null) {
            return;
        }
        ixVar.dm(str);
    }

    public void l(String str) {
        com.byazt.ir.ix ixVar;
        if (!this.st || (ixVar = this.ix) == null) {
            return;
        }
        ixVar.k(str);
    }

    @Override // com.byazt.mr.x
    public void onFailed(int i, String str, Throwable th) {
        com.byazt.ir.ix ixVar;
        if (!this.st || (ixVar = this.ix) == null) {
            return;
        }
        ixVar.ix(201).mi(mi.st(201));
        ax.st().st(this.ix);
    }

    @Override // com.byazt.mr.x
    public void onSuccess(e<Bitmap> eVar) {
        if (!this.st || this.ix == null) {
            return;
        }
        if (eVar == null || eVar.getResult() == null) {
            this.ix.ix(202).mi(mi.st(202));
            ax.st().st(this.ix);
        }
    }

    public void st(String str) {
        com.byazt.ir.ix ixVar;
        if (!this.st || (ixVar = this.ix) == null) {
            return;
        }
        ixVar.l(str);
    }

    public void st(int i) {
        com.byazt.ir.ix ixVar;
        if (!this.st || (ixVar = this.ix) == null) {
            return;
        }
        ixVar.st(i);
    }
}
