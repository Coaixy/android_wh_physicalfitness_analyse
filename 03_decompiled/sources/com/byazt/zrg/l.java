package com.byazt.zrg;

import android.text.TextUtils;
import android.view.View;
import com.byazt.hd.ax;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.ps.ix;
import com.byazt.ti.l;
import com.byazt.tmb.ez;
import com.byazt.tmb.ja;
import com.byazt.tmb.zw;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INFO_CORE_CHECK_VALIDITY_FALSE, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends com.byazt.zrg.st {
    public final List<com.byazt.ti.ix> ab;
    public int by;
    public com.byazt.ti.eb gu;
    public final AtomicBoolean j;
    public int mp;
    public com.byazt.ut.st oj;
    public com.byazt.il.st rt;
    public final AtomicBoolean tp;
    public final AtomicBoolean uh;
    public int ut;
    public int vr;
    public int wy;
    public int y;
    public final AtomicBoolean yq;
    public final AtomicBoolean zw;

    public interface st {
        void ix();

        void k();

        Map<String, Object> l();

        void st();

        void st(int i);

        void st(long j, long j2);
    }

    public l(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar) {
        super(tTBaseVideoActivity, zwVar);
        this.ab = new ArrayList();
        this.wy = 0;
        this.mp = 0;
        this.y = 0;
        this.vr = 0;
        this.ut = 0;
        this.by = 0;
        this.j = new AtomicBoolean(false);
        this.yq = new AtomicBoolean(false);
        this.uh = new AtomicBoolean(true);
        this.tp = new AtomicBoolean(false);
        this.zw = new AtomicBoolean(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ez() {
        if (this.vr < this.ab.size() - 1) {
            this.ab.get(this.vr + 1).sl();
            this.ab.get(this.vr + 1).st(this.eb, this.re);
        }
    }

    private void gh() {
        int i;
        String str;
        String sb;
        String str2;
        if (ja.dm(this.ix)) {
            int i2 = this.vr;
            int i3 = i2 + 1;
            int size = this.ab.size();
            boolean z = this.vr + 1 >= this.ab.size();
            boolean z2 = this.vr == 0;
            int qm = qm();
            boolean z3 = this.z.eb() - this.y < ja.ek(this.ix);
            if (this.uh.get()) {
                if (!z3) {
                    i3 = Math.min(i2 + 2, size);
                }
                int i4 = i3;
                String str3 = i4 + "/" + size;
                if (z3) {
                    StringBuilder sb2 = new StringBuilder();
                    if (z2) {
                        str2 = "可看" + size + "个视频,当前 ";
                    } else {
                        str2 = "正在播放 ";
                    }
                    sb2.append(str2);
                    sb2.append(str3);
                    sb = sb2.toString();
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    if (z) {
                        str = "";
                    } else {
                        str = qm + "秒后播放 ";
                    }
                    sb3.append(str);
                    sb3.append(str3);
                    sb = sb3.toString();
                }
                this.f.st(sb, this.tp.get() ? "取消" : null, this.tp.get());
                com.byazt.ut.st stVar = this.oj;
                if (stVar != null) {
                    stVar.st(qm, z, i4, size, true, z3, this.tp.get());
                }
            } else {
                this.f.st((String) null, (String) null, false);
                com.byazt.ut.st stVar2 = this.oj;
                if (stVar2 != null) {
                    i = qm;
                    stVar2.st(0, z, 0, 0, false, false, false);
                    if (i == 0 && !vz()) {
                        lg(false);
                    }
                }
            }
            i = qm;
            if (i == 0) {
                lg(false);
            }
        }
        if (this.z.eb() <= ja.lg(this.ix) || this.yq.get() || wg() == null) {
            return;
        }
        wg().eb();
    }

    public static int ix(zw zwVar) {
        return 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jn() {
        com.byazt.o.re reVar;
        com.byazt.ti.eb ebVar = this.gu;
        zw zwVar = null;
        com.byazt.r.l ut = ebVar != null ? ebVar.ut() : null;
        com.byazt.ti.ix ixVar = this.ab.get(this.vr);
        if (ixVar != null) {
            zwVar = ixVar.st();
            reVar = ixVar.m();
        } else {
            reVar = null;
        }
        this.q.st(zwVar, ut, reVar);
        this.q.ix(this.st.dm());
    }

    private void uj() {
        String str;
        boolean z;
        String str2;
        boolean z2 = Math.max(0, this.z.l() - c()) == 0;
        int k = ja.k(this.ix);
        int eb = ja.eb(this.ix);
        int re = re(false);
        if (ja.dm(this.ix)) {
            if (re > 0) {
                str2 = re + "s";
            } else {
                str2 = "奖励已领取";
            }
            z = false;
            str = str2;
        } else {
            str = "领取成功";
            if (k == 0) {
                if (re > 0) {
                    str = re + "s后可领取奖励";
                }
                z = true;
            } else {
                if (re > 0) {
                    str = re + "s";
                }
                z = false;
            }
        }
        ix(re(true));
        this.f.st(z, str, (z2 && eb == 1) ? "跳过" : null, z2 && eb == 0, z2);
        com.byazt.ut.st stVar = this.oj;
        if (stVar != null) {
            stVar.st((int) (this.z.st() / 1000), this.z.eb(), this.z.ix(), re(false));
        }
    }

    private void vu() {
        com.byazt.ti.eb ebVar = this.gu;
        if (ebVar == null || !ebVar.by()) {
            int k = this.ab.get(this.vr).k();
            if (k > 0) {
                this.wy += k;
            }
            if (ja.l(this.ix) <= this.mp && !this.j.get()) {
                this.st.k(0);
                this.st.sl();
                this.j.set(true);
            }
            int i = this.mp;
            if (i < this.wy) {
                this.mp = i + 1;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.byazt.xb.k wg() {
        com.byazt.xb.ix ixVar = this.lg;
        if (ixVar instanceof com.byazt.xb.k) {
            return (com.byazt.xb.k) ixVar;
        }
        return null;
    }

    @Override // com.byazt.zrg.st
    public void a() {
        this.uh.set(false);
        this.zw.set(false);
        aa();
    }

    @Override // com.byazt.zrg.ix
    public void aa() {
        uj();
        vu();
        gh();
    }

    @Override // com.byazt.zrg.st
    public int ab() {
        return ix(this.ix);
    }

    @Override // com.byazt.zrg.st
    public void ek() {
        super.ek();
        List<com.byazt.ti.ix> list = this.ab;
        if (list != null) {
            Iterator<com.byazt.ti.ix> it = list.iterator();
            while (it.hasNext()) {
                it.next().dm();
            }
        }
        if (wg() != null) {
            wg().l().k();
        }
    }

    @Override // com.byazt.zrg.st
    public void i() {
        if (this.g.vr()) {
            return;
        }
        try {
            com.byazt.ti.eb ebVar = (com.byazt.ti.eb) wg().ix().l(this.ut);
            if (ebVar != null) {
                ebVar.qj();
            }
        } catch (Exception e) {
            ax.l("cubic  resume exception:" + e.getMessage());
        }
    }

    @Override // com.byazt.zrg.st
    public int j() {
        return ja.l(this.ix) - this.mp;
    }

    @Override // com.byazt.zrg.st, com.byazt.zrg.ix
    public boolean ja() {
        return ja.dm(this.ix);
    }

    @Override // com.byazt.zrg.st
    public void jf() {
        try {
            com.byazt.ti.eb ebVar = (com.byazt.ti.eb) wg().ix().l(this.ut);
            if (ebVar != null) {
                ebVar.gi();
            }
        } catch (Exception e) {
            ax.l("cubic pause exception:" + e.getMessage());
        }
    }

    @Override // com.byazt.zrg.ix
    public void n() {
        this.f.st(true);
        this.f.ix(this.ix.ye());
        this.f.l(true);
        this.f.eb(true);
        if (!TextUtils.isEmpty(ja.v(this.ix))) {
            this.f.st(false);
            com.byazt.il.st stVar = new com.byazt.il.st(this.ix);
            this.rt = stVar;
            stVar.st(new com.byazt.ty.mi() { // from class: com.byazt.zrg.l.1
                public boolean st = false;

                @Override // com.byazt.ty.mi
                public void st(final View view, final com.byazt.ty.ax axVar) {
                    if (this.st) {
                        return;
                    }
                    l.this.st.y().post(new Runnable() { // from class: com.byazt.zrg.l.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            l.this.st.y().getTopFrameContainer().removeAllViews();
                            l.this.st.y().getTopFrameContainer().addView(view);
                            l.this.f.st(true);
                            com.byazt.ty.ax axVar2 = axVar;
                            if (axVar2 instanceof com.byazt.qw.l) {
                                l.this.oj = ((com.byazt.qw.l) axVar2).f();
                                l.this.oj.st((int) (l.this.z.st() / 1000), l.this.z.eb(), l.this.z.ix(), l.this.re(false));
                                l.this.aa();
                            }
                        }
                    });
                }

                @Override // com.byazt.ty.mi
                public void st(int i, String str) {
                    this.st = true;
                    l.this.f.st(true);
                }
            });
            this.rt.st(new com.byazt.ty.dm() { // from class: com.byazt.zrg.l.2
                @Override // com.byazt.ty.dm
                public void ix(View view, int i, com.byazt.xf.l lVar, int i2) {
                }

                @Override // com.byazt.ty.dm
                public void st(View view, int i, com.byazt.xf.l lVar, int i2) {
                    if (i == 3) {
                        l.this.rt().lg();
                    } else if (i == 5) {
                        l.this.rt().st(!l.this.t);
                    } else {
                        if (i != 6) {
                            return;
                        }
                        l.this.rt().re();
                    }
                }
            });
            this.rt.st(new com.byazt.md.ix() { // from class: com.byazt.zrg.l.3
                @Override // com.byazt.md.ix
                public void st() {
                    l.this.a();
                }
            });
            this.rt.st(ja.v(this.ix), ja.sl(this.ix), this.eb, 0, ja.t(this.ix));
        }
        aa();
    }

    @Override // com.byazt.zrg.ix
    public boolean oy() {
        if (ja.e(this.ix)) {
            return this.e;
        }
        return false;
    }

    @Override // com.byazt.zrg.ix
    public boolean px() {
        return true;
    }

    public int qm() {
        return Math.max(0, ((((int) Math.min(Math.round(ez.mi(this.ab.get(this.vr).st())), ja.ix(r0))) + (vz() ? 1 : 0)) + this.y) - this.z.eb());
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
        return this.ix.dp() == 2 || this.ix.dp() == 3 || this.ix.dp() == 7;
    }

    @Override // com.byazt.zrg.st
    public int uh() {
        return this.mp;
    }

    public boolean vz() {
        zw st2 = this.ab.get(this.vr).st();
        return Math.round(ez.mi(st2)) <= ((long) ja.ix(st2));
    }

    @Override // com.byazt.zrg.st
    public void x() {
        super.x();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("visible", false);
        } catch (JSONException e) {
            ax.st(e);
        }
        this.g.st(jSONObject);
        if (!ja()) {
            jf();
        }
        this.uh.set(false);
        this.f.st((String) null, (String) null, false);
        com.byazt.ut.st stVar = this.oj;
        if (stVar != null) {
            stVar.st(0, true, 0, 0, false, false, false);
            this.oj.st((int) (this.z.st() / 1000), this.z.eb(), this.z.ix(), re(false));
        }
    }

    @Override // com.byazt.zrg.st
    public void dm() {
        super.dm();
        this.ab.add(new com.byazt.ti.ix(this.st, this.ix, this.sl, sp(), true));
        try {
            JSONArray jSONArray = new JSONArray(this.ix.mn());
            for (int i = 0; i < jSONArray.length(); i++) {
                this.ab.add(new com.byazt.ti.ix(this.st, com.byazt.hv.st.st(jSONArray.getJSONObject(i)), this.sl, sp(), false));
            }
        } catch (JSONException e) {
            ax.st(e);
        }
        Iterator<com.byazt.ti.ix> it = this.ab.iterator();
        while (it.hasNext()) {
            it.next().st(this.t);
        }
        this.tp.set(ja.ax(this.ix));
    }

    @Override // com.byazt.zrg.st
    public View lg() {
        return com.byazt.jm.eb.m(this.st);
    }

    @Override // com.byazt.zrg.st
    public int mi(boolean z) {
        return z ? j() : ja.mi(this.ix) - this.mp;
    }

    @Override // com.byazt.zrg.st
    public void eb(boolean z) {
        super.eb(z);
        com.byazt.ti.eb ebVar = this.gu;
        if (ebVar != null) {
            ebVar.l(z);
        }
        Iterator<com.byazt.ti.ix> it = this.ab.iterator();
        while (it.hasNext()) {
            it.next().st(z);
        }
    }

    @Override // com.byazt.zrg.st, com.byazt.zrg.ix
    public void l() {
        this.lg.l(true);
        if (wg() != null) {
            wg().l().st(this.ab);
            wg().k().st(new l.st() { // from class: com.byazt.zrg.l.4
                @Override // com.byazt.ti.l.st
                public void st() {
                    l lVar = l.this;
                    lVar.e = true;
                    lVar.vr = 0;
                    st((com.byazt.ti.eb) l.this.wg().ix().l(0));
                    l.this.jn();
                    l.this.ez();
                    l.this.st.ix(false, true);
                }

                @Override // com.byazt.ti.l.st
                public void st(boolean z, int i, boolean z2) {
                    int i2 = l.this.ut;
                    if (l.this.gu != null) {
                        l.this.st.ja().st(z, i2 + 1, l.this.gu.wy());
                    }
                    l.this.ut = i;
                    l lVar = l.this;
                    lVar.by = Math.max(lVar.by, i + 1);
                    l lVar2 = l.this;
                    lVar2.vr = i % lVar2.ab.size();
                    st((com.byazt.ti.eb) l.this.wg().ix().l(i));
                    l.this.wg().re();
                    l.this.yq.set(true);
                    l.this.tp.set(ja.ax(l.this.ix) && l.this.vr + 1 < l.this.ab.size());
                    l.this.aa();
                    l.this.ez();
                    l lVar3 = l.this;
                    lVar3.f.st(((com.byazt.ti.ix) lVar3.ab.get(l.this.vr)).st());
                }

                @Override // com.byazt.ti.l.st
                public void st(boolean z, int i) {
                    com.byazt.ti.eb ebVar = (com.byazt.ti.eb) l.this.wg().ix().l(i);
                    if (ebVar != null) {
                        ebVar.ix(false);
                    }
                }

                private void st(com.byazt.ti.eb ebVar) {
                    if (ebVar != null) {
                        l.this.gu = ebVar;
                        l.this.gu.ix(true);
                        l.this.gu.st(new st() { // from class: com.byazt.zrg.l.4.1
                            @Override // com.byazt.zrg.l.st
                            public void ix() {
                                l lVar = l.this;
                                lVar.e = false;
                                lVar.wg().st(true);
                            }

                            @Override // com.byazt.zrg.l.st
                            public void k() {
                                if (l.this.vr + 1 >= l.this.ab.size() || !l.this.uh.get()) {
                                    l.this.st.re(1);
                                } else if (l.this.vz()) {
                                    l.this.lg(false);
                                }
                            }

                            @Override // com.byazt.zrg.l.st
                            public Map<String, Object> l() {
                                return l.this.st.dm();
                            }

                            @Override // com.byazt.zrg.l.st
                            public void st() {
                                l lVar = l.this;
                                lVar.e = true;
                                lVar.wg().st(false);
                            }

                            @Override // com.byazt.zrg.l.st
                            public void st(int i) {
                                l.this.wy += i;
                                l.this.mp += i;
                                l.this.st.sl(i);
                            }

                            @Override // com.byazt.zrg.l.st
                            public void st(long j, long j2) {
                                l.this.e = false;
                            }
                        });
                        l.this.e = ebVar.by();
                        l.this.wg().st(!ebVar.j());
                    } else {
                        l.this.e = false;
                    }
                    l.this.jn();
                }
            });
        }
    }

    public void lg(boolean z) {
        if (!this.g.vr() && this.vr + 1 < this.ab.size()) {
            this.y = this.z.eb();
            if ((z || this.zw.get() || ja.re(this.ix)) && wg() != null) {
                wg().ix().ix(this.ut + 1);
            }
        }
    }

    public static boolean st(zw zwVar) {
        return (zwVar == null || !ja.st(zwVar) || TextUtils.isEmpty(zwVar.mn())) ? false : true;
    }

    @Override // com.byazt.zrg.st
    public com.byazt.xb.ix st(boolean z) {
        com.byazt.xb.k kVar = new com.byazt.xb.k(this.st, this.ix, z);
        float f = this.eb;
        float f2 = this.re;
        float[] fArr = {f, f2};
        if (f < 10.0f || f2 < 10.0f) {
            fArr = q();
        }
        kVar.st(fArr);
        this.lg = kVar;
        return kVar;
    }

    @Override // com.byazt.zrg.st
    public ix.st st(zw zwVar, final com.byazt.ps.m mVar) {
        this.st.uh();
        com.byazt.ps.st lVar = ja.dm(zwVar) ? new com.byazt.ps.l(this.st, zwVar) : new com.byazt.ps.eb(this.st, zwVar);
        lVar.st(yq());
        return lVar.ix(new com.byazt.ps.m() { // from class: com.byazt.zrg.l.5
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
                l.this.st.tp();
                l.this.lg(true);
                l.this.st.ja().st("reward_retain_dialog_next", 0, "");
            }

            @Override // com.byazt.ps.m
            public void st() {
                super.st();
                com.byazt.ps.m mVar2 = mVar;
                if (mVar2 != null) {
                    mVar2.st();
                }
                l.this.st.tp();
            }
        });
    }

    @Override // com.byazt.zrg.st
    public void st(Map<String, Object> map) {
        super.st(map);
        map.put("group_pos", Integer.valueOf(this.ut + 1));
        com.byazt.ti.eb ebVar = this.gu;
        if (ebVar != null) {
            map.put("duration", Long.valueOf(ebVar.wy()));
        }
    }

    @Override // com.byazt.zrg.st
    public void st(JSONObject jSONObject) {
        super.st(jSONObject);
        try {
            jSONObject.put("group_pos", this.vr + 1);
            jSONObject.put("duration", this.gu.wy());
        } catch (JSONException e) {
            ax.st(e);
        }
    }

    @Override // com.byazt.zrg.st
    public void st(View view) {
        super.st(view);
        this.gu.st(view);
    }
}
