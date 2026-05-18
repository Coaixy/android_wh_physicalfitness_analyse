package com.byazt.aw;

import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 207, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class m implements com.byazt.zle.st {
    public String ix;
    public boolean k;
    public com.byazt.wi.st l;
    public com.byazt.zle.st[] st;

    public m(String str) {
        this.ix = str;
    }

    @Override // com.byazt.zle.st
    public String ix() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.ix);
        sb.append("(");
        com.byazt.zle.st[] stVarArr = this.st;
        if (stVarArr != null && stVarArr.length > 0) {
            int i = 0;
            while (true) {
                com.byazt.zle.st[] stVarArr2 = this.st;
                if (i >= stVarArr2.length) {
                    break;
                }
                sb.append(stVarArr2[i].ix());
                sb.append(",");
                i++;
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public boolean l() {
        return this.k;
    }

    public void st(com.byazt.zle.st[] stVarArr) {
        this.st = stVarArr;
    }

    public void st(boolean z) {
        this.k = z;
    }

    @Override // com.byazt.zle.st
    public Object st(Map<String, JSONObject> map) {
        com.byazt.wi.st stVar = new com.byazt.wi.st();
        this.l = stVar;
        stVar.st(this.ix);
        Object[] objArr = new Object[this.st.length];
        int i = 0;
        while (true) {
            com.byazt.zle.st[] stVarArr = this.st;
            if (i < stVarArr.length) {
                com.byazt.zle.st stVar2 = stVarArr[i];
                if (stVar2 != null) {
                    objArr[i] = stVar2.st(map);
                }
                i++;
            } else {
                this.l.st(objArr);
                return com.byazt.dq.e.st(this.ix).st(map.get("default_key"), objArr);
            }
        }
    }

    @Override // com.byazt.zle.st
    public com.byazt.pob.eb st() {
        return com.byazt.pob.ix.METHOD;
    }
}
