package com.byazt.zrg;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.hd.ax;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.iv.uh;
import com.byazt.ps.ix;
import com.byazt.tmb.ja;
import com.byazt.tmb.z;
import com.byazt.tmb.zw;
import com.huawei.openalliance.ad.constant.ba;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INFO_CORE_CHECK_VALIDITY_FALSE, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m extends st {
    public final List<com.byazt.mj.st> ab;
    public int wy;

    public m(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar) {
        super(tTBaseVideoActivity, zwVar);
        this.ab = new ArrayList();
        this.wy = 0;
    }

    public static int ix(zw zwVar) {
        return 11;
    }

    public static boolean st(zw zwVar) {
        if (zwVar == null || !z.st(zwVar)) {
            return false;
        }
        if (!com.byazt.lw.k.st(String.valueOf(uh.sl(zwVar)))) {
            return true;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ba.D, zwVar.bq());
        } catch (JSONException e) {
            ax.st(e);
        }
        com.byazt.vl.ax.st().st(zwVar, "refresh_max", jSONObject);
        com.byazt.zc.k.mi(zwVar, uh.ix(zwVar), "refresh_max", null);
        return false;
    }

    private int vu() {
        int eb;
        com.byazt.mj.st stVar;
        zw st;
        z ef;
        com.byazt.xb.m mVar = (com.byazt.xb.m) this.lg;
        if (mVar == null || (eb = mVar.eb()) < 0 || eb >= this.ab.size() || (stVar = this.ab.get(eb)) == null || (st = stVar.st()) == null || (ef = st.ef()) == null) {
            return 0;
        }
        return ef.l();
    }

    private com.byazt.xb.m wg() {
        com.byazt.xb.ix ixVar = this.lg;
        if (ixVar instanceof com.byazt.xb.m) {
            return (com.byazt.xb.m) ixVar;
        }
        return null;
    }

    @Override // com.byazt.zrg.st
    public int ab() {
        return ix(this.ix);
    }

    @Override // com.byazt.zrg.st
    public void ax() {
        super.ax();
        ((com.byazt.xb.m) this.lg).ix();
    }

    @Override // com.byazt.zrg.st
    public void dm() {
        super.dm();
        com.byazt.mj.st stVar = new com.byazt.mj.st(this.st, this.ix, this.sl, sp(), true);
        stVar.st(this.t);
        this.ab.add(stVar);
        if (z.l(this.ix)) {
            try {
                JSONArray jSONArray = new JSONArray(this.ix.mn());
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(com.byazt.hv.st.st(jSONArray.getJSONObject(i)));
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(this.ix);
                arrayList2.addAll(arrayList);
                if (z.st(arrayList2)) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        com.byazt.mj.st stVar2 = new com.byazt.mj.st(this.st, (zw) arrayList.get(i2), this.sl, sp(), false);
                        stVar2.st(this.t);
                        this.ab.add(stVar2);
                    }
                }
            } catch (JSONException e) {
                ax.st(e);
            }
        }
    }

    @Override // com.byazt.zrg.st
    public void eb(boolean z) {
        super.eb(z);
    }

    @Override // com.byazt.zrg.st
    public void ek() {
        super.ek();
        this.lg.m();
        List<com.byazt.mj.st> list = this.ab;
        if (list != null) {
            Iterator<com.byazt.mj.st> it = list.iterator();
            while (it.hasNext()) {
                it.next().dm();
            }
        }
    }

    @Override // com.byazt.zrg.st
    public void i() {
        ((com.byazt.xb.m) this.lg).l();
    }

    @Override // com.byazt.zrg.st
    public int j() {
        return ja.l(this.ix) - this.wy;
    }

    @Override // com.byazt.zrg.st
    public void jf() {
        ((com.byazt.xb.m) this.lg).ix();
    }

    @Override // com.byazt.zrg.st, com.byazt.zrg.ix
    public void l() {
        this.lg.l(true);
        if (wg() != null) {
            wg().st(this.ab);
        }
        this.st.ix(false, true);
    }

    @Override // com.byazt.zrg.st
    public View lg() {
        FrameLayout frameLayout = new FrameLayout(this.st);
        frameLayout.setId(2114387959);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setBackgroundColor(0);
        return frameLayout;
    }

    @Override // com.byazt.zrg.st
    public int mi(boolean z) {
        return z ? j() : ja.mi(this.ix) - this.wy;
    }

    @Override // com.byazt.zrg.ix
    public void n() {
        this.f.st(false);
        this.f.ix(false);
        this.f.eb(false);
    }

    @Override // com.byazt.zrg.ix
    public boolean px() {
        return true;
    }

    public void qm() {
        ((com.byazt.xb.m) this.lg).k();
    }

    @Override // com.byazt.zrg.st
    public boolean re() {
        return false;
    }

    @Override // com.byazt.zrg.ix
    public boolean s() {
        return false;
    }

    @Override // com.byazt.zrg.ix
    public boolean sp() {
        return true;
    }

    @Override // com.byazt.zrg.st
    public int uh() {
        return this.wy;
    }

    public void vz() {
        ((com.byazt.xb.m) this.lg).re();
    }

    @Override // com.byazt.zrg.st
    public void x() {
        super.x();
        com.byazt.xb.ix ixVar = this.lg;
        if (ixVar instanceof com.byazt.xb.m) {
            ((com.byazt.xb.m) ixVar).m();
        }
    }

    @Override // com.byazt.zrg.st
    public void y() {
        super.y();
        com.byazt.xb.ix ixVar = this.lg;
        if (ixVar instanceof com.byazt.xb.m) {
            ((com.byazt.xb.m) ixVar).k();
        }
    }

    @Override // com.byazt.zrg.st
    public void ix(boolean z) {
        super.ix(z);
        ((com.byazt.xb.m) this.lg).l();
    }

    @Override // com.byazt.zrg.st
    public void ix(Map<String, Object> map) {
        super.ix(map);
        map.put("refresh_num", Integer.valueOf(vu()));
    }

    @Override // com.byazt.zrg.st
    public com.byazt.xb.ix st(boolean z) {
        com.byazt.xb.m mVar = new com.byazt.xb.m(this.st, this.ix, z);
        mVar.st(new float[]{this.eb, this.re});
        this.lg = mVar;
        return mVar;
    }

    @Override // com.byazt.zrg.st
    public ix.st st(zw zwVar, final com.byazt.ps.m mVar) {
        this.st.uh();
        com.byazt.ps.eb ebVar = new com.byazt.ps.eb(this.st, zwVar);
        ebVar.st(yq());
        return ebVar.ix(new com.byazt.ps.m() { // from class: com.byazt.zrg.m.1
            @Override // com.byazt.ps.m
            public void ix() {
                com.byazt.ps.m mVar2 = mVar;
                if (mVar2 != null) {
                    mVar2.ix();
                }
            }

            @Override // com.byazt.ps.m
            public void l() {
                super.l();
                com.byazt.ps.m mVar2 = mVar;
                if (mVar2 != null) {
                    mVar2.l();
                }
                m.this.st.tp();
                m.this.st.ja().st("reward_retain_dialog_next", 0, "");
            }

            @Override // com.byazt.ps.m
            public void st() {
                super.st();
                com.byazt.ps.m mVar2 = mVar;
                if (mVar2 != null) {
                    mVar2.st();
                }
                m.this.st.tp();
            }
        });
    }

    @Override // com.byazt.zrg.st
    public void st(Map<String, Object> map) {
        super.st(map);
        map.put("refresh_num", Integer.valueOf(vu()));
    }

    @Override // com.byazt.zrg.st
    public void st(JSONObject jSONObject) {
        super.st(jSONObject);
        try {
            jSONObject.put("refresh_num", vu());
        } catch (JSONException e) {
            ax.st(e);
        }
    }

    @Override // com.byazt.zrg.st
    public void st(View view) {
        super.st(view);
    }
}
