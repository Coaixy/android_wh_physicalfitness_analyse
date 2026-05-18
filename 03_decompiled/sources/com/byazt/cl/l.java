package com.byazt.cl;

import android.view.View;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.ps.m;
import com.byazt.tmb.q;
import com.byazt.tmb.s;
import com.byazt.tmb.zw;
import com.byazt.vl.ax;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 22, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class l implements ix {
    public com.byazt.hb.eb eb;
    public zw ix;
    public com.byazt.hb.ix k;
    public zw l;
    public int mi = 0;
    public TTBaseVideoActivity re;
    public boolean st;

    public l(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar, com.byazt.hb.ix ixVar, com.byazt.hb.eb ebVar, boolean z) {
        this.re = tTBaseVideoActivity;
        this.ix = zwVar;
        this.k = ixVar;
        this.eb = ebVar;
        this.st = z;
    }

    @Override // com.byazt.cl.ix
    public void eb(View view) {
        st(5);
        this.re.dm(3);
    }

    @Override // com.byazt.cl.ix
    public void ix(View view) {
        st(3);
    }

    @Override // com.byazt.cl.ix
    public void k(View view) {
        st(4);
    }

    @Override // com.byazt.cl.ix
    public void l(View view) {
        st(1);
    }

    @Override // com.byazt.cl.ix
    public void mi(View view) {
        st(7);
    }

    @Override // com.byazt.cl.ix
    public void re(View view) {
        st(6);
    }

    @Override // com.byazt.cl.ix
    public void st(View view) {
        st(2);
    }

    public boolean st() {
        if (q.t(this.ix) || s.ix() <= 0) {
            return false;
        }
        int i = this.mi;
        this.mi = i + 1;
        if (i < s.ix()) {
            return false;
        }
        ax.st().st(this.ix, "stats_reward_full_close_force", this.re.ja().st(new JSONObject()));
        this.re.finish();
        return true;
    }

    public void st(int i) {
        this.re.px();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("topImpl", getClass().getName());
            jSONObject.put("topType", i);
        } catch (Throwable unused) {
        }
        ax.st().st(this.ix, "stats_reward_full_top_handle", jSONObject);
    }

    public void st(zw zwVar) {
        this.l = zwVar;
    }

    public boolean st(m mVar) {
        zw zwVar = this.l;
        if (zwVar != null) {
            return this.re.st(zwVar, mVar);
        }
        return this.re.st(this.ix, mVar);
    }
}
