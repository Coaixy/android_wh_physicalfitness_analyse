package com.byazt.zrg;

import android.app.Dialog;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.byazt.hd.ax;
import com.byazt.hv.c;
import com.byazt.hv.jf;
import com.byazt.hv.x;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.tmb.a;
import com.byazt.tmb.an;
import com.byazt.tmb.j;
import com.byazt.tmb.nh;
import com.byazt.tmb.s;
import com.byazt.tmb.zw;
import com.byazt.yt.ix;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INFO_CORE_CHECK_VALIDITY_FALSE, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re extends st {
    public boolean ab;
    public boolean mp;
    public com.byazt.rv.st vr;
    public final AtomicBoolean wy;
    public com.byazt.yt.ix y;

    public re(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar) {
        super(tTBaseVideoActivity, zwVar);
        this.ab = false;
        this.wy = new AtomicBoolean(false);
    }

    public static int ix(zw zwVar) {
        return 2;
    }

    private void k(int i) {
        com.byazt.rv.eb ebVar = this.dm;
        if (ebVar != null) {
            ((com.byazt.sn.st) ebVar.st(com.byazt.sn.st.class)).st(i);
        }
        com.byazt.aji.eb ebVar2 = this.p;
        if (ebVar2 != null) {
            ((com.byazt.sn.st) ebVar2.st(com.byazt.sn.st.class)).st(i);
        }
        com.byazt.aji.re reVar = this.i;
        if (reVar != null) {
            ((com.byazt.sn.st) reVar.st(com.byazt.sn.st.class)).st(i);
        }
    }

    private void vu() {
        if (this.dm == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("is_auto_click", Boolean.TRUE);
        ((com.byazt.cbt.st) this.dm.st(com.byazt.cbt.st.class)).st(hashMap);
        this.dm.st(null, new com.byazt.tmb.m());
    }

    private JSONObject vz() {
        JSONObject jSONObject = new JSONObject();
        j dk = this.ix.dk();
        if (dk == null) {
            return jSONObject;
        }
        String k = dk.k();
        if (TextUtils.isEmpty(k)) {
            return jSONObject;
        }
        try {
            String optString = new JSONObject(k).optString("token");
            jSONObject.put("req_id", dk.re());
            jSONObject.put("token", optString);
            jSONObject.put("action", "query_box");
        } catch (JSONException e) {
            ax.st(e);
        }
        return jSONObject;
    }

    private void wg() {
        com.byazt.rv.eb ebVar;
        if (this.ab || (ebVar = this.dm) == null) {
            return;
        }
        if (((com.byazt.sn.st) ebVar.st(com.byazt.sn.st.class)).ix().v()) {
            this.ab = true;
            ix(8, 0);
            return;
        }
        if (an.st(this.ix)) {
            int eb = an.eb(this.ix);
            if (this.ix.br() == 2) {
                ix(0, -1);
            }
            if (eb != 3) {
                return;
            }
            long mi = an.mi(this.ix) * 1000;
            if (this.q.z() < mi) {
                ix(0, (int) ((mi - this.q.z()) / 1000));
                return;
            }
            ix(8, 0);
            vu();
            this.ab = true;
        }
    }

    @Override // com.byazt.zrg.st
    public int ab() {
        return ix(this.ix);
    }

    @Override // com.byazt.zrg.ix
    public boolean ds() {
        return true;
    }

    @Override // com.byazt.zrg.st
    public void e() {
        super.e();
        this.lg.l(0);
    }

    @Override // com.byazt.zrg.st
    public void g() {
        super.g();
        qm();
        if (this.m.re()) {
            return;
        }
        if (com.byazt.qd.ix.st().ix(this.ix)) {
            wg();
            return;
        }
        if (an.st(this.ix) && this.y == null && !com.byazt.hv.ix.st().get("is_reward_deep_link_to_live", false) && an.eb(this.ix) != 1 && this.q.z() >= an.mi(this.ix) * 1000) {
            this.wy.set(true);
            com.byazt.hb.re reVar = this.q;
            if (reVar != null && reVar.ix()) {
                this.st.uh();
            }
            this.y = new com.byazt.yt.ix(this.st, this.ix, new ix.st() { // from class: com.byazt.zrg.re.2
                @Override // com.byazt.yt.ix.st
                public void ix(Dialog dialog) {
                    if (re.this.vr != null) {
                        HashMap hashMap = new HashMap();
                        hashMap.put("is_auto_click", Boolean.TRUE);
                        ((com.byazt.cbt.st) re.this.vr.st(com.byazt.cbt.st.class)).st(hashMap);
                        re.this.vr.st(null, new com.byazt.tmb.m());
                    }
                }

                @Override // com.byazt.yt.ix.st
                public void st(Dialog dialog) {
                    re.this.y.dismiss();
                    re.this.st.tp();
                    re.this.wy.set(false);
                }
            });
            com.byazt.rv.st stVar = new com.byazt.rv.st(this.st, this.ix, this.sl, 7) { // from class: com.byazt.zrg.re.3
                @Override // com.byazt.rv.ix, com.byazt.rv.k
                public void st(View view, com.byazt.tmb.m mVar) {
                    super.st(view, mVar);
                    re.this.y.dismiss();
                }
            };
            this.vr = stVar;
            this.st.st((com.byazt.cbt.l) stVar.st(com.byazt.cbt.l.class));
            this.y.st(this.vr);
            if (this.st.isFinishing()) {
                return;
            }
            this.y.show();
        }
    }

    @Override // com.byazt.zrg.st
    public boolean iy() {
        if (this.mp) {
            return true;
        }
        return (com.byazt.qd.ix.st().ix(this.ix) || an.l(this.ix)) ? false : true;
    }

    @Override // com.byazt.zrg.st
    public View lg() {
        return this.k != 100.0f ? com.byazt.jm.eb.p(this.st) : this.l == 2 ? com.byazt.jm.eb.ek(this.st) : com.byazt.jm.eb.e(this.st);
    }

    @Override // com.byazt.zrg.ix
    public void n() {
        if (re()) {
            this.f.ix(false);
            this.f.eb(false);
            this.lg.re(8);
            this.lg.eb(8);
            this.lg.l(8);
        } else {
            this.f.ix(this.ix.ye());
            this.f.eb(true);
            this.lg.re(0);
            this.lg.eb(0);
            this.lg.l(0);
        }
        this.st.rt();
    }

    @Override // com.byazt.zrg.ix
    public boolean px() {
        return s.l(this.ix, mi());
    }

    public void qm() {
        if (an.st(this.ix)) {
            j dk = this.ix.dk();
            if (dk != null || com.byazt.qd.ix.st().ix(this.ix)) {
                int by = by();
                if (dk != null) {
                    dk.st(by);
                }
                k(by);
            }
        }
    }

    @Override // com.byazt.zrg.ix
    public boolean s() {
        return sp() && a.st(this.ix) == 1;
    }

    @Override // com.byazt.zrg.ix
    public boolean sp() {
        return true;
    }

    @Override // com.byazt.zrg.st
    public boolean wy() {
        return this.wy.get();
    }

    public static boolean st(zw zwVar) {
        return com.byazt.sqp.st.st(zwVar);
    }

    @Override // com.byazt.zrg.st
    public void ix(boolean z) {
        super.ix(z);
        if (!com.byazt.hv.ix.st().get("is_reward_deep_link_to_live", false) || an.l(this.ix) || z) {
            return;
        }
        jf.st().st(vz(), new x.k() { // from class: com.byazt.zrg.re.1
            @Override // com.byazt.hv.x.k
            public void st(int i, String str) {
                re.this.lg(false);
            }

            @Override // com.byazt.hv.x.k
            public void st(c.l lVar) {
                nh nhVar = lVar.l;
                if (nhVar == null) {
                    return;
                }
                boolean st = nhVar.st();
                re.this.lg(st);
                if (st) {
                    re.this.st.k(0);
                }
            }
        });
    }

    @Override // com.byazt.zrg.st
    public com.byazt.xb.ix st(boolean z) {
        if (this.k != 100.0f) {
            this.lg = new com.byazt.xb.mi(this.st, this.ix, z);
        } else {
            this.lg = new com.byazt.xb.dm(this.st, this.ix, z);
        }
        return this.lg;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lg(boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("showSkip", z);
            com.byazt.xb.eb ebVar = this.m;
            if (ebVar != null) {
                ebVar.st("showSkipInLiveScene", jSONObject);
            }
        } catch (JSONException e) {
            ax.st(e);
        }
    }

    @Override // com.byazt.zrg.st
    public void st(int i, int i2, Intent intent) {
        super.st(i, i2, intent);
        if (an.l(this.ix) || i != 1 || intent == null || intent.getExtras() == null || this.mp) {
            return;
        }
        long j = intent.getExtras().getLong("csj.reward_countdown_duration_ms");
        int by = (int) (by() - j);
        this.st.st(by, false);
        if (j <= 0) {
            lg(true);
            k(0);
            this.mp = true;
            return;
        }
        st(by);
    }

    private void ix(int i, int i2) {
        com.byazt.xb.ix ixVar = this.lg;
        if (ixVar != null && (ixVar instanceof com.byazt.xb.dm)) {
            ((com.byazt.xb.dm) ixVar).st(i, i2);
        }
    }

    private void st(long j) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("showTime", j);
            com.byazt.xb.eb ebVar = this.m;
            if (ebVar == null || !ebVar.re()) {
                return;
            }
            this.m.st("rewardInnerLiveShowTime", jSONObject);
        } catch (JSONException e) {
            ax.st(e);
        }
    }
}
