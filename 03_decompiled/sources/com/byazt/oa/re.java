package com.byazt.oa;

import android.text.TextUtils;
import com.byazt.gq.dw;
import com.byazt.gq.g;
import com.byazt.gq.gi;
import com.byazt.gq.i;
import com.byazt.gq.jf;
import com.byazt.gq.k;
import com.byazt.gq.p;
import com.byazt.gq.z;
import com.byazt.lx.ax;
import com.byazt.lx.ek;
import com.byazt.lx.sl;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1271, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re extends sl {
    public p sl;
    public com.byazt.lx.k t;

    public re(sl.st stVar) {
        super(stVar);
        st(stVar);
        this.t = new mi(this.sl);
    }

    private boolean ix(ek ekVar) {
        byte[] bArr;
        return ekVar != null && ekVar.re == ek.st.BYTE_ARRAY_TYPE && (bArr = ekVar.eb) != null && bArr.length > 0;
    }

    private boolean l(ek ekVar) {
        return (ekVar == null || ekVar.re != ek.st.STRING_TYPE || TextUtils.isEmpty(ekVar.k)) ? false : true;
    }

    private void st(sl.st stVar) {
        p.st stVar2 = new p.st();
        stVar2.x = (int) stVar.l;
        stVar2.ab = stVar.k;
        stVar2.c = (int) stVar.eb;
        stVar2.wy = stVar.re;
        stVar2.dw = (int) stVar.mi;
        stVar2.mp = stVar.dm;
        stVar2.z = stVar.m;
        stVar2.qj = stVar.v;
        stVar2.st(new l(stVar.ix));
        List<com.byazt.lx.lg> list = stVar.st;
        if (list != null && !list.isEmpty()) {
            for (final com.byazt.lx.lg lgVar : list) {
                stVar2.st(new g() { // from class: com.byazt.oa.re.1
                    @Override // com.byazt.gq.g
                    public z st(g.st stVar3) throws IOException {
                        return ((lg) lgVar.st(new eb(stVar3))).st;
                    }
                });
            }
        }
        this.sl = stVar2.st();
    }

    @Override // com.byazt.lx.sl
    public com.byazt.lx.k st() {
        return this.t;
    }

    @Override // com.byazt.lx.sl
    public com.byazt.lx.ix st(ax axVar) {
        if (axVar == null) {
            return null;
        }
        dw.st stVar = new dw.st();
        stVar.st(axVar.st());
        if (axVar.ix() != null) {
            stVar.st(axVar.ix().st());
        }
        if (axVar.re() != null) {
            if (l(axVar.re())) {
                stVar.st(axVar.l(), gi.st(jf.st(axVar.re().l.toString()), axVar.re().k));
            } else if (st(axVar.re())) {
                stVar.st(axVar.l(), new i.st().st(i.eb).st(axVar.re().ix(), axVar.re().st(), gi.st(jf.st("multipart/form-data"), axVar.re().eb)).st());
            } else if (ix(axVar.re())) {
                stVar.st(axVar.l(), gi.st(jf.st(axVar.re().l.toString()), axVar.re().eb));
            }
        }
        if (axVar.eb() != null && axVar.eb().st) {
            stVar.st(new k.st().st().l());
        }
        if (axVar.k() != null && axVar.k().size() > 0) {
            for (Map.Entry<String, List<String>> entry : axVar.k().entrySet()) {
                Iterator<String> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    stVar.st(entry.getKey(), it.next());
                }
            }
        }
        return new k(this.sl.st(stVar.st()));
    }

    private boolean st(ek ekVar) {
        byte[] bArr;
        return ekVar != null && ekVar.re == ek.st.FILE_TYPE && (bArr = ekVar.eb) != null && bArr.length > 0;
    }
}
