package com.byazt.ha;

import android.content.Context;
import com.byazt.nc.eb;
import com.byazt.tmb.id;
import com.byazt.tmb.zw;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 736, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class dm implements com.byazt.vma.st {
    public com.byazt.rd.st dm;
    public String eb;
    public zw ix;
    public boolean k;
    public Context l;
    public int lg;
    public Map<String, Object> mi;
    public id re;
    public com.byazt.vma.st st;

    public dm(id idVar, Context context, boolean z, String str, Map<String, Object> map, com.byazt.rd.st stVar, int i) {
        this.re = idVar;
        this.l = context;
        this.k = z;
        this.eb = str;
        this.mi = map;
        this.dm = stVar;
        this.lg = i;
    }

    public void st(zw zwVar) {
        this.ix = zwVar;
    }

    @Override // com.byazt.vma.st
    public boolean st(final Map<String, Object> map) {
        boolean st = !com.byazt.nc.eb.st() ? new com.byazt.nc.eb(this.ix, this.l).st(this.eb).st(this.lg).ix(this.k).st(new eb.st() { // from class: com.byazt.ha.dm.1
            @Override // com.byazt.nc.eb.st
            public void ix() {
                if (dm.this.st != null ? dm.this.st.st(map) : false) {
                    return;
                }
                dm.this.dm.ix(dm.this.mi);
            }

            @Override // com.byazt.nc.eb.st
            public void st() {
            }
        }) : false;
        com.byazt.nc.eb.st(false);
        if (st) {
            return true;
        }
        com.byazt.vma.st stVar = this.st;
        return stVar != null && stVar.st(map);
    }
}
