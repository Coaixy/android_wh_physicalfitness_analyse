package com.byazt.xsv;

import com.byazt.dn.re;
import com.byazt.lr.l;
import com.byazt.pvb.e;
import com.byazt.pvb.f;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 2140, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class ix implements f {
    public String ix;
    public JSONObject k;
    public f st;
    public boolean l = true;
    public boolean eb = false;

    public ix(f fVar) {
        this.st = fVar;
    }

    public void ix(boolean z) {
        this.eb = z;
    }

    public abstract void l(e eVar, f.ix ixVar, f.st stVar);

    public void st(JSONObject jSONObject) {
        this.k = jSONObject;
    }

    public void ix(e eVar, f.ix ixVar, f.st stVar) {
        f fVar = this.st;
        if (fVar == null) {
            return;
        }
        fVar.st(eVar, ixVar, stVar);
    }

    public void st(String str) {
        this.ix = str;
    }

    public void st(boolean z) {
        this.l = z;
    }

    public boolean st() {
        String str;
        return this.l && (str = this.ix) != null && "3".compareTo(str) <= 0 && this.k != null;
    }

    @Override // com.byazt.pvb.f
    public void st(e eVar, f.ix ixVar, f.st stVar) {
        if (st()) {
            l(eVar, ixVar, stVar);
        } else {
            ix(eVar, ixVar, stVar);
        }
    }

    @Override // com.byazt.pvb.f
    public void st(l lVar, String str, re.st stVar) {
        f fVar = this.st;
        if (fVar == null) {
            return;
        }
        fVar.st(lVar, str, stVar);
    }
}
