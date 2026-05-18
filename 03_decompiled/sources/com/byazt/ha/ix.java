package com.byazt.ha;

import android.content.Context;
import com.byazt.gx.m;
import com.byazt.nc.l;
import com.byazt.tmb.zw;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 736, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class ix implements com.byazt.vma.st {
    public com.byazt.rd.st eb;
    public zw ix;
    public com.byazt.vma.st k;
    public String l;
    public Map<String, Object> re;
    public Context st;

    public ix(com.byazt.vma.st stVar, Context context, zw zwVar, String str, Map<String, Object> map, com.byazt.rd.st stVar2) {
        this.k = stVar;
        this.st = context;
        this.ix = zwVar;
        this.l = str;
        this.eb = stVar2;
        this.re = map;
    }

    @Override // com.byazt.vma.st
    public boolean st(final Map<String, Object> map) {
        if (!com.byazt.nc.l.st(this.ix, false)) {
            com.byazt.vma.st stVar = this.k;
            return stVar != null && stVar.st(map);
        }
        if (m.eb(this.ix)) {
            com.byazt.vma.st stVar2 = this.k;
            return stVar2 != null && stVar2.st(map);
        }
        if (m.k(this.ix)) {
            com.byazt.vma.st stVar3 = this.k;
            return stVar3 != null && stVar3.st(map);
        }
        new com.byazt.nc.l(this.ix, this.st).st(this.l).st(new l.st() { // from class: com.byazt.ha.ix.1
            @Override // com.byazt.nc.l.st
            public void st() {
                if (ix.this.k.st(map)) {
                    return;
                }
                ix.this.eb.ix(ix.this.re);
            }
        });
        return true;
    }
}
