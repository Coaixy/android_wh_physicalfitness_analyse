package com.byazt.zrg;

import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.tmb.s;
import com.byazt.tmb.sp;
import com.byazt.tmb.zw;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INFO_CORE_CHECK_VALIDITY_FALSE, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm extends st {
    public final AtomicLong ab;
    public final AtomicBoolean by;
    public com.byazt.xhv.st j;
    public long mp;
    public final AtomicBoolean ut;
    public final AtomicBoolean vr;
    public final int wy;
    public final AtomicBoolean y;
    public final com.byazt.jx.ix yq;

    public dm(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar) {
        super(tTBaseVideoActivity, zwVar);
        this.wy = 4;
        this.mp = 4L;
        this.y = new AtomicBoolean(false);
        this.vr = new AtomicBoolean(false);
        this.ut = new AtomicBoolean(false);
        this.by = new AtomicBoolean(false);
        this.ab = new AtomicLong();
        this.yq = new com.byazt.jx.ix() { // from class: com.byazt.zrg.dm.1
            @Override // com.byazt.jx.ix
            public void dm() {
                dm.this.wg();
            }

            @Override // com.byazt.jx.ix
            public long eb() {
                return dm.this.ab.get();
            }

            @Override // com.byazt.jx.ix
            public void ix() {
                dm.this.ut.set(false);
                dm.this.lg.eb(8);
                if (!dm.this.mi()) {
                    dm.this.st.tp();
                }
                dm.this.st.p();
            }

            @Override // com.byazt.jx.ix
            public boolean k() {
                return dm.this.by.get();
            }

            @Override // com.byazt.jx.ix
            public void l() {
                dm.this.y();
                dm.this.by.set(true);
                dm.this.st.sl();
            }

            @Override // com.byazt.jx.ix
            public void lg() {
                dm.this.st.tp();
            }

            @Override // com.byazt.jx.ix
            public void m() {
                TTBaseVideoActivity tTBaseVideoActivity2 = dm.this.st;
                if (tTBaseVideoActivity2 != null) {
                    tTBaseVideoActivity2.v();
                }
            }

            @Override // com.byazt.jx.ix
            public Map<String, Object> mi() {
                HashMap hashMap = new HashMap();
                hashMap.put("refer", "in_video");
                return hashMap;
            }

            @Override // com.byazt.jx.ix
            public boolean re() {
                return dm.this.jf.re();
            }

            @Override // com.byazt.jx.ix
            public boolean st() {
                if (!dm.this.ut.get() && !sp.ix(dm.this.ix)) {
                    return false;
                }
                dm.this.vz();
                return true;
            }

            @Override // com.byazt.jx.ix
            public int v() {
                return dm.this.ut.get() ? 1 : 2;
            }

            @Override // com.byazt.jx.ix
            public void st(long j, long j2) {
                dm.this.q.ix(j);
                dm.this.g();
                dm.this.ab.set(j);
            }
        };
    }

    private void gh() {
        if (this.vr.get()) {
            long j = this.mp - 1;
            this.mp = j;
            if (j != 0) {
                if (j > 0) {
                    this.j.st(j);
                }
            } else {
                this.j.st(j);
                this.ut.set(true);
                if (mi()) {
                    this.j.st(this.p);
                } else {
                    this.j.st(this.dm);
                }
            }
        }
    }

    public static int ix(zw zwVar) {
        return 10;
    }

    private void uj() {
        if (this.y.get()) {
            qm();
            gh();
        }
    }

    private void vu() {
        this.vr.set(true);
        this.j.st();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vz() {
        this.lg.eb(0);
        this.st.uh();
        this.j.l();
        this.st.i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wg() {
        this.y.set(false);
    }

    @Override // com.byazt.zrg.ix
    public void aa() {
        uj();
        if (s.iy(this.ix)) {
            this.st.l(0);
            if (c() > tp() || this.ek) {
                com.byazt.pv.k.st = 0;
            }
            ix(re(true));
            com.byazt.pv.k.st = yq();
        }
    }

    @Override // com.byazt.zrg.st
    public int ab() {
        return ix(this.ix);
    }

    @Override // com.byazt.zrg.ix
    public boolean au() {
        return true;
    }

    @Override // com.byazt.zrg.ix
    public boolean d() {
        return true;
    }

    @Override // com.byazt.zrg.st
    public void g() {
        super.g();
        this.e = false;
        boolean z = ((int) (this.q.z() / 1000)) >= this.z.l() || this.st.b();
        if (this.q.wy()) {
            this.f.st(false, null, "跳过", false, true);
            return;
        }
        int qj = this.q.qj();
        if (this.q.st()) {
            return;
        }
        this.f.st(false, qj + "s", z ? "跳过" : "", false, z);
    }

    @Override // com.byazt.zrg.ix
    public void n() {
        this.lg.eb(8);
        this.lg.re(0);
        this.f.eb(true);
        this.f.l(true);
        this.f.ix(true);
        this.f.st(true);
        this.st.rt();
    }

    @Override // com.byazt.zrg.ix
    public boolean o() {
        return s.iy(this.ix);
    }

    @Override // com.byazt.zrg.ix
    public boolean px() {
        return true;
    }

    public void qm() {
        if (this.vr.get()) {
            return;
        }
        int z = (int) this.q.z();
        int g = (int) this.q.g();
        int l = sp.l(this.ix);
        if (l == 1) {
            st(sp.k(this.ix), g, 1000 * this.z.eb(), false);
        } else if (l == 2) {
            st((int) (g * 0.001f * 0.01f * sp.k(this.ix)), g, z, false);
        } else {
            if (l != 3) {
                return;
            }
            st(by(), g, z, true);
        }
    }

    @Override // com.byazt.zrg.ix
    public boolean s() {
        return true;
    }

    @Override // com.byazt.zrg.ix
    public boolean sp() {
        return true;
    }

    @Override // com.byazt.zrg.ix
    public void tf() {
        com.byazt.aji.eb ebVar = this.p;
        if (ebVar != null) {
            ((com.byazt.sn.st) ebVar.st(com.byazt.sn.st.class)).st(this.yq);
            ((com.byazt.cbt.st) this.p.st(com.byazt.cbt.st.class)).st(this.yq);
        }
        com.byazt.rv.eb ebVar2 = this.dm;
        if (ebVar2 != null) {
            ((com.byazt.sn.st) ebVar2.st(com.byazt.sn.st.class)).st(this.yq);
            ((com.byazt.cbt.st) this.dm.st(com.byazt.cbt.st.class)).st(this.yq);
        }
        com.byazt.xhv.st stVar = new com.byazt.xhv.st(this.st, this.ix, this.yq);
        this.j = stVar;
        stVar.st(this.st.y().getSceneFrameContainer(), this.st.y().getSceneFrame());
        this.y.set(sp.l(this.ix) != 0);
        if (this.y.get()) {
            this.e = true;
        }
    }

    @Override // com.byazt.zrg.st
    public com.byazt.jx.ix vr() {
        return this.yq;
    }

    @Override // com.byazt.zrg.st
    public void x() {
        super.x();
        this.f.st(false, "奖励已领取", "跳过", false, true);
    }

    @Override // com.byazt.zrg.st
    public void y() {
        super.y();
        this.f.st(false, "奖励已领取", "跳过", false, true);
    }

    public static boolean st(zw zwVar) {
        return sp.st(zwVar);
    }

    private void st(int i, long j, long j2, boolean z) {
        if (z) {
            if (i <= 3) {
                vu();
            }
        } else if (i > 0) {
            long j3 = i * 1000;
            if (j3 > j) {
                return;
            }
            long j4 = j3 - j2;
            if (j4 <= 0 || Math.abs(j4) > 3200) {
                return;
            }
            vu();
        }
    }
}
