package com.byazt.ps;

import android.app.Activity;
import com.byazt.ps.ix;
import com.byazt.tmb.gh;
import com.byazt.tmb.s;
import com.byazt.tmb.zw;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 79, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class t extends st {
    public st iy;

    public t(Activity activity, zw zwVar) {
        super(activity, zwVar);
    }

    @Override // com.byazt.ps.st, com.byazt.ps.ix
    public ix.st ix(m mVar) {
        ArrayList<gh> g = s.g(this.mi);
        if (g == null) {
            return new ix.st(false, 0, "");
        }
        Iterator<gh> it = g.iterator();
        while (it.hasNext()) {
            gh next = it.next();
            switch (next.l()) {
                case 1:
                    this.iy = new sl(this.dm, this.mi, next);
                    break;
                case 2:
                    this.iy = new v(this.dm, this.mi, next);
                    break;
                case 3:
                    this.iy = new re(this.dm, this.mi, next);
                    break;
                case 4:
                    this.iy = new mi(this.dm, this.mi, next);
                    break;
                case 5:
                    this.iy = new lg(this.dm, this.mi, next);
                    break;
                case 6:
                    this.iy = new k(this.dm, this.mi, next);
                    break;
            }
            st stVar = this.iy;
            if (stVar != null) {
                stVar.st(this.l);
                this.iy.st(this.st);
                this.iy.ix(this.ix);
                this.iy.ix(this.k);
                this.iy.l(this.sl);
                this.iy.k(this.v);
                this.iy.l(this.re);
                this.iy.k(this.eb);
                this.iy.st(this.e);
                this.iy.ix(dm());
                ix.st ix = this.iy.ix(mVar);
                if (ix.l()) {
                    return ix;
                }
            }
        }
        return new ix.st(false, 0, "");
    }

    @Override // com.byazt.ps.ix
    public String st() {
        st stVar = this.iy;
        if (stVar == null) {
            return null;
        }
        String st = stVar.st();
        try {
            JSONObject jSONObject = new JSONObject(st);
            jSONObject.put("is_need_click", this.eb);
            return jSONObject.toString();
        } catch (JSONException unused) {
            return st;
        }
    }

    @Override // com.byazt.ps.ix
    public void ix(String str) {
        super.ix(str);
        st stVar = this.iy;
        if (stVar == null) {
            return;
        }
        stVar.ix(str);
    }
}
