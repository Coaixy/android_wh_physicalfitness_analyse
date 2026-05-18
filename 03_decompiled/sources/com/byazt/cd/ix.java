package com.byazt.cd;

import android.content.Context;
import com.byazt.hd.x;
import com.byazt.hv.dm;
import com.byazt.pvb.ax;
import com.byazt.pvb.i;
import com.byazt.pvb.jf;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 12, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix extends com.byazt.mjh.ix implements i {
    public x v;

    public ix(Context context) {
        super(context);
        this.v = new x(context, 1, dm.iy().eb());
    }

    private int m() {
        JSONObject st;
        com.byazt.lr.l lVar = this.ix;
        if (lVar == null) {
            return 0;
        }
        JSONObject m = lVar.m();
        if (m != null) {
            return m.optInt("meta_hashcode", 0);
        }
        ax ut = this.ix.ut();
        if (ut == null || (st = ut.st()) == null) {
            return 0;
        }
        return st.optInt("meta_hashcode", 0);
    }

    @Override // com.byazt.pvb.i
    public void ix() {
    }

    @Override // com.byazt.pvb.i
    public void l() {
    }

    @Override // com.byazt.pvb.i
    public void st() {
    }

    @Override // com.byazt.pvb.i
    public void eb() {
        x xVar = this.v;
        if (xVar != null) {
            xVar.ix(m());
        }
    }

    @Override // com.byazt.pvb.i
    public void k() {
        if (this.v == null || !this.ix.lg().isShown()) {
            return;
        }
        this.v.st(new x.st() { // from class: com.byazt.cd.ix.1
            @Override // com.byazt.hd.x.st
            public void st(int i) {
                if (ix.this.st == null || i != 1) {
                    return;
                }
                ix.this.st.st(ix.this.ix, ix.this.re, ix.this.l.ix());
            }
        });
        this.v.st(m());
    }

    @Override // com.byazt.pvb.i
    public void st(jf jfVar) {
    }

    @Override // com.byazt.pvb.i
    public void st(JSONObject jSONObject) {
    }

    @Override // com.byazt.mjh.ix
    public boolean st(Object... objArr) {
        Map<String, Object> ix;
        this.ix.st(this);
        if (this.v == null) {
            this.v = new x(this.m, 1, dm.iy().eb());
        }
        ax ut = this.ix.ut();
        if (ut == null || (ix = ut.ix()) == null) {
            return false;
        }
        Object obj = ix.get("shake_value");
        if (obj instanceof Integer) {
            this.v.st(((Integer) obj).floatValue());
        }
        Object obj2 = ix.get("calculation_method");
        if (obj2 instanceof Integer) {
            this.v.eb(((Integer) obj2).intValue());
        }
        Object obj3 = ix.get("shake_interact_conf");
        if (obj3 instanceof JSONObject) {
            this.v.l((JSONObject) obj3);
        }
        Object obj4 = ix.get("rotation_angle");
        if (obj4 instanceof Integer) {
            this.v.ix(((Integer) obj4).floatValue());
        }
        Object obj5 = ix.get("twist_config");
        if (obj5 instanceof JSONObject) {
            this.v.st((JSONObject) obj5);
        }
        Object obj6 = ix.get("twist_interact_conf");
        if (obj6 instanceof JSONObject) {
            this.v.ix((JSONObject) obj6);
        }
        Object obj7 = ix.get("calculation_method_twist");
        if (!(obj7 instanceof Integer)) {
            return false;
        }
        this.v.re(((Integer) obj7).intValue());
        return false;
    }

    @Override // com.byazt.pvb.i
    public void st(boolean z) {
        x xVar = this.v;
        if (xVar != null) {
            if (z) {
                xVar.st(m());
            } else {
                xVar.ix(m());
            }
        }
    }
}
