package com.byazt.sq;

import android.content.Context;
import android.view.ViewGroup;
import com.byazt.tmb.zw;

@com.byazt.od.st(st = {0, 1, 509, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends k {
    public l(Context context, ViewGroup viewGroup, zw zwVar, String str, boolean z, boolean z2, boolean z3) {
        super(context, viewGroup, zwVar, str, z, z2, z3);
    }

    @Override // com.byazt.sq.k
    public com.byazt.u.ix p() {
        re reVar = this.eb;
        if (reVar != null) {
            return reVar.iy();
        }
        return null;
    }

    @Override // com.byazt.sq.k
    public void st(int i, int i2) {
        super.st(i, i2);
        re reVar = this.eb;
        if (reVar == null || i <= 0 || i2 <= 0) {
            return;
        }
        reVar.l(i, i2);
        this.eb.st(i, i2);
        ix(-1, -1);
    }
}
