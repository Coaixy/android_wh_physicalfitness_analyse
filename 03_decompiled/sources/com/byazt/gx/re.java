package com.byazt.gx;

import android.content.Context;
import com.byazt.hd.x;
import com.byazt.lib.k;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 685, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re implements k.st {
    public com.byazt.lr.l ix;
    public x st;

    public re(Context context, com.byazt.lr.l lVar) {
        this.st = new x(context, 1, com.byazt.hv.dm.iy().eb());
        this.ix = lVar;
    }

    private int l() {
        JSONObject m;
        com.byazt.lr.l lVar = this.ix;
        if (lVar == null || (m = lVar.m()) == null) {
            return 0;
        }
        return m.optInt("meta_hashcode", 0);
    }

    @Override // com.byazt.lib.k.st
    public void ix() {
        x xVar = this.st;
        if (xVar != null) {
            xVar.ix(l());
        }
    }

    @Override // com.byazt.lib.k.st
    public void st() {
        x xVar = this.st;
        if (xVar != null) {
            xVar.st(l());
        }
    }

    @Override // com.byazt.lib.k.st
    public void st(float f) {
        x xVar = this.st;
        if (xVar != null) {
            xVar.st(f);
        }
    }

    @Override // com.byazt.lib.k.st
    public void st(final k.ix ixVar) {
        x xVar = this.st;
        if (xVar != null) {
            xVar.st(new x.st() { // from class: com.byazt.gx.re.1
                @Override // com.byazt.hd.x.st
                public void st(int i) {
                    k.ix ixVar2 = ixVar;
                    if (ixVar2 != null) {
                        ixVar2.st(i);
                    }
                }
            });
        }
    }
}
