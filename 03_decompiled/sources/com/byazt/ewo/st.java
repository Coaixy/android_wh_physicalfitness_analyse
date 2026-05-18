package com.byazt.ewo;

import android.content.Context;
import com.byazt.hd.e;
import com.byazt.hd.i;
import com.byazt.hd.z;
import com.byazt.hv.dm;
import com.byazt.tmb.g;
import com.byazt.tmb.zw;

@com.byazt.od.st(st = {0, 1, 2012, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class st {
    public zw ix;
    public Context st;
    public boolean l = true;
    public int k = 0;
    public boolean eb = false;

    public void ix(boolean z) {
        this.eb = z;
    }

    public int k() {
        int l = e.l(this.st);
        zw zwVar = this.ix;
        if (zwVar == null) {
            return -1;
        }
        int e = g.e(zwVar);
        if (e == -1) {
            return !dm.iy().l(l) ? 11 : -1;
        }
        if (e == 0) {
            return -1;
        }
        if (e == 2) {
            return l != 4 ? 12 : -1;
        }
        if (e == 3) {
            return 13;
        }
        if (dm.iy().l(l)) {
            return -1;
        }
        com.byazt.tmb.eb iv = this.ix.iv();
        return ((iv == null || iv.mi() <= 0) ? 104857600 : iv.mi()) > g.iy(this.ix) ? 14 : -1;
    }

    public abstract boolean l();

    public void st(Context context) {
        this.st = context;
    }

    public int ix() {
        return this.k;
    }

    public void st(zw zwVar) {
        this.ix = zwVar;
    }

    public void st(boolean z) {
        this.l = z;
    }

    public boolean st() {
        Context context;
        if (this.ix != null && (context = this.st) != null) {
            if (!this.l) {
                return false;
            }
            if (e.l(context) == 0) {
                try {
                    Context context2 = this.st;
                    z.st(context2, i.st(context2, "tt_no_network"), 0);
                } catch (Throwable unused) {
                }
            }
            boolean l = l();
            if (l) {
                re.st = true;
                re.l = true;
            }
            return l;
        }
        this.k = 10;
        return true;
    }
}
