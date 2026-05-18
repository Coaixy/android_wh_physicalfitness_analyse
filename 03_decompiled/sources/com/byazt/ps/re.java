package com.byazt.ps;

import android.app.Activity;
import com.byazt.hd.ax;
import com.byazt.ps.ix;
import com.byazt.tmb.gh;
import com.byazt.tmb.zw;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 79, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re extends st {
    public int f;
    public int iy;

    public re(Activity activity, zw zwVar, gh ghVar) {
        super(activity, zwVar, ghVar);
        JSONObject ix;
        gh ghVar2 = this.lg;
        if (ghVar2 == null || (ix = ghVar2.ix()) == null) {
            return;
        }
        this.iy = ix.optInt("reduce_time");
        this.f = ix.optInt("reduce_duration");
    }

    @Override // com.byazt.ps.st, com.byazt.ps.ix
    public ix.st ix(m mVar) {
        return l(mVar);
    }

    @Override // com.byazt.ps.ix
    public void k(m mVar) {
        if (mVar != null) {
            mVar.st(this.iy);
        }
        this.lg.st(true);
        if (mVar != null) {
            mVar.st();
        }
    }

    @Override // com.byazt.ps.ix
    public int mi() {
        return 3;
    }

    @Override // com.byazt.ps.ix
    public boolean re() {
        int i;
        gh ghVar = this.lg;
        return (ghVar == null || !ghVar.re()) && this.iy > 0 && (i = this.f) > 0 && this.ix < i;
    }

    @Override // com.byazt.ps.ix
    public void st(com.byazt.ax.re reVar) {
    }

    @Override // com.byazt.ps.ix
    public String st() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("alert_title", "恭喜获得加速特权");
            jSONObject.put("reduce_time", this.iy + "s");
        } catch (JSONException e) {
            ax.st(e);
        }
        return jSONObject.toString();
    }
}
