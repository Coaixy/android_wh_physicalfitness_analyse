package com.byazt.gx;

import com.byazt.pvb.e;
import com.byazt.pvb.f;
import com.byazt.rd.ix;
import com.huawei.openalliance.ad.constant.ai;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 685, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class lg extends com.byazt.xsv.ix {
    public volatile st re;

    @com.byazt.od.st(st = {0, 1, 685, ai.s})
    public class st implements com.byazt.ds.ix {
        public f.ix k;
        public e l;
        public f.st st;

        public st() {
        }

        public void st(e eVar) {
            this.l = eVar;
        }

        public void st(f.ix ixVar) {
            this.k = ixVar;
        }

        public void st(f.st stVar) {
            this.st = stVar;
        }

        @Override // com.byazt.ds.ix
        public void st() {
            lg.this.ix(this.l, this.k, this.st);
        }
    }

    public lg(f fVar) {
        super(fVar);
    }

    private st ix() {
        if (this.re != null) {
            return this.re;
        }
        synchronized (st.class) {
            try {
                if (this.re != null) {
                    return this.re;
                }
                this.re = new st();
                return this.re;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.byazt.xsv.ix
    public void l(e eVar, f.ix ixVar, f.st stVar) {
        if (this.re == null) {
            this.re = ix();
        }
        this.re.st(eVar);
        this.re.st(ixVar);
        this.re.st(stVar);
        JSONObject l = eVar.l();
        if (l == null) {
            return;
        }
        new ix.st(l.optString("type")).ix(this.k).st(new com.byazt.ds.l() { // from class: com.byazt.gx.lg.1
            @Override // com.byazt.ds.l
            public void st(com.byazt.rd.st stVar2) {
                lg.this.st(stVar2);
            }
        }).st().st();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(com.byazt.rd.st stVar) {
        if (this.eb) {
            return;
        }
        st ix = ix();
        ix.st(st(ix.l, stVar));
        stVar.st(ix);
    }

    public e st(e eVar, com.byazt.rd.st stVar) {
        com.byazt.we.st stVar2;
        if (eVar == null || stVar == null) {
            return eVar;
        }
        e eVar2 = new e();
        com.byazt.lr.l st2 = eVar.st();
        if (st2 == null) {
            return eVar;
        }
        eVar2.st(eVar.ix());
        com.byazt.we.st mi = stVar.mi();
        JSONObject st3 = st(st2, eVar2, mi);
        com.byazt.we.l st4 = com.byazt.we.ix.INSTANCE.st(stVar.k());
        List<com.byazt.we.st> st5 = st4.st(mi, st2.m(), new HashMap());
        eVar2.st(st3);
        if (!st5.isEmpty()) {
            com.byazt.we.st stVar3 = st5.get(0);
            if (stVar3 == null) {
                return eVar2;
            }
            e eVar3 = new e();
            eVar3.st(st(st2, eVar3, stVar3));
            eVar3.st(st2);
            eVar2.st(eVar3);
        }
        List<com.byazt.we.st> ix = st4.ix(mi, st2.m(), new HashMap());
        if (ix.isEmpty() || (stVar2 = ix.get(0)) == null) {
            return eVar2;
        }
        e eVar4 = new e();
        eVar4.st(st(st2, eVar4, stVar2));
        eVar4.st(st2);
        eVar2.ix(eVar4);
        return eVar2;
    }

    private JSONObject st(com.byazt.lr.l lVar, e eVar, com.byazt.we.st stVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (stVar == null) {
                return jSONObject;
            }
            Map<String, String> l = stVar.l();
            String st2 = stVar.st();
            eVar.st(lVar);
            jSONObject.put("type", st2);
            if (l != null && !l.isEmpty()) {
                for (Map.Entry<String, String> entry : l.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            return jSONObject;
        } catch (JSONException unused) {
            return new JSONObject();
        }
    }
}
