package com.byazt.nc;

import android.content.Context;
import android.view.View;
import com.byazt.iv.tp;
import com.byazt.tmb.m;
import com.byazt.tmb.x;
import com.byazt.tmb.zw;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_COUNTS, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends ix {
    public com.byazt.aji.l eb;
    public int re;

    public st() {
    }

    public void st(com.byazt.aji.l lVar) {
        this.eb = lVar;
    }

    public st(zw zwVar, Context context) {
        this.st = zwVar;
        this.ix = context;
    }

    public void st(int i) {
        this.re = i;
    }

    @Override // com.byazt.hmp.st
    public void st(View view) {
        this.k = view;
    }

    @Override // com.byazt.hmp.st
    public int st(Map<String, Object> map, com.byazt.hmp.l lVar) {
        if (this.eb == null) {
            return 0;
        }
        if (this.l == null) {
            this.l = new m();
        }
        View lg = this.l.lg();
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        if (lg != null) {
            iArr = tp.st(lg);
            iArr2 = tp.l(lg);
        }
        this.eb.st(this.k, this.re, new x.st().k(this.l.iy()).l(this.l.f()).ix(this.l.q()).st(this.l.g()).ix(this.l.ek()).st(this.l.e()).st(iArr[0]).ix(iArr[1]).l(iArr2[0]).k(iArr2[1]).st(this.l.dm()).st(this.l.t()).st());
        return 1;
    }
}
