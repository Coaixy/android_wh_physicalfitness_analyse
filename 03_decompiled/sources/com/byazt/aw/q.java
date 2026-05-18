package com.byazt.aw;

import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 207, 105})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class q implements com.byazt.zle.ix {
    public com.byazt.zle.st ix;
    public com.byazt.zle.st l;
    public com.byazt.zle.st st;

    @Override // com.byazt.zle.ix
    public void ix(com.byazt.zle.st stVar) {
        this.ix = stVar;
    }

    @Override // com.byazt.zle.ix
    public void l(com.byazt.zle.st stVar) {
        this.l = stVar;
    }

    @Override // com.byazt.zle.st
    public Object st(Map<String, JSONObject> map) {
        Object st = this.st.st(map);
        if (st == null) {
            return null;
        }
        return ((Boolean) st).booleanValue() ? this.ix.st(map) : this.l.st(map);
    }

    public String toString() {
        return ix();
    }

    @Override // com.byazt.zle.st
    public String ix() {
        return this.st.ix() + "?" + this.ix.ix() + ":" + this.l.ix();
    }

    @Override // com.byazt.zle.st
    public com.byazt.pob.eb st() {
        return com.byazt.pob.re.OPERATOR_RESULT;
    }

    @Override // com.byazt.zle.ix
    public void st(com.byazt.zle.st stVar) {
        this.st = stVar;
    }
}
