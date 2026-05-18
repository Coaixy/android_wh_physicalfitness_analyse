package com.byazt.zrg;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.byazt.hd.i;
import com.byazt.hv.jf;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.iv.wy;
import com.byazt.iv.x;
import com.byazt.ps.ix;
import com.byazt.tmb.a;
import com.byazt.tmb.ez;
import com.byazt.tmb.q;
import com.byazt.tmb.s;
import com.byazt.tmb.zw;
import com.byazt.vl.ax;
import com.byazt.zv.AbstractEndCardFrameLayout;
import com.byazt.zv.CommonEndCardFrameLayout;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INFO_CORE_CHECK_VALIDITY_FALSE, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st extends ix {
    public boolean ax;
    public com.byazt.rv.eb dm;
    public boolean e;
    public int eb;
    public boolean ek;
    public com.byazt.hb.eb f;
    public com.byazt.hb.ix g;
    public com.byazt.aji.re i;
    public zw ix;
    public boolean iy;
    public com.byazt.hb.k jf;
    public float k;
    public int l;
    public com.byazt.xb.ix lg;
    public com.byazt.xb.eb m;
    public com.byazt.aji.eb p;
    public com.byazt.hb.re q;
    public int re;
    public String sl;
    public final TTBaseVideoActivity st;
    public boolean t;
    public AbstractEndCardFrameLayout v;
    public com.byazt.hb.st x;
    public com.byazt.uy.l z;
    public int mi = -1;
    public int c = -5;
    public boolean dw = false;
    public boolean gi = false;
    public int qj = Integer.MIN_VALUE;
    public final com.byazt.aji.v ab = new com.byazt.aji.v() { // from class: com.byazt.zrg.st.1
        @Override // com.byazt.aji.v
        public void dm() {
            st.this.st.px();
        }

        @Override // com.byazt.aji.v
        public void eb(int i) {
            st.this.st.lg(i);
        }

        @Override // com.byazt.aji.v
        public int ix() {
            if (st.this.dm(true)) {
                int i = st.this.st.s() ? 3 : 2;
                if (st.this.st.aa()) {
                    return 5;
                }
                return i;
            }
            if (st.this.m.ix()) {
                return 4;
            }
            if (st.this.m.l()) {
                return 5;
            }
            if (st.this.q.k()) {
                return 1;
            }
            if (st.this.q.ix()) {
                return 2;
            }
            st.this.q.l();
            return 3;
        }

        @Override // com.byazt.aji.v
        public void k() {
            st.this.dw = true;
        }

        @Override // com.byazt.aji.v
        public int l() {
            return st.this.c();
        }

        @Override // com.byazt.aji.v
        public void lg() {
            st.this.f.l();
        }

        @Override // com.byazt.aji.v
        public void m() {
            st.this.st.dm(3);
        }

        @Override // com.byazt.aji.v
        public void mi() {
            ax.st().k(st.this.ix, "stats_reward_full_click_express_close");
            st.this.st.finish();
        }

        @Override // com.byazt.aji.v
        public void re() {
            ax.st().k(st.this.ix, "stats_reward_full_click_express_close");
            st.this.f.st();
        }

        @Override // com.byazt.aji.v
        public void setPauseFromExpressView(boolean z) {
            st.this.st.e(1);
        }

        @Override // com.byazt.aji.v
        public void st(int i, String str) {
        }

        @Override // com.byazt.aji.v
        public void eb() {
            st.this.dw = false;
        }

        @Override // com.byazt.aji.v
        public void k(int i) {
            st.this.st.l(i);
        }

        @Override // com.byazt.aji.v
        public void l(int i) {
            st stVar = st.this;
            stVar.gi = true;
            stVar.st.f(i);
        }

        @Override // com.byazt.aji.v
        public void st(boolean z) {
            st stVar = st.this;
            if (stVar.t != z) {
                stVar.t = z;
                stVar.f.ix();
            }
        }

        @Override // com.byazt.aji.v
        public void st(int i) {
            if (i != 1) {
                if (i == 2) {
                    st.this.q.c();
                    return;
                }
                if (i == 3) {
                    st.this.q.dw();
                    return;
                } else if (i == 4) {
                    st.this.q.mi();
                    return;
                } else if (i != 5) {
                    return;
                }
            }
            if (st.this.q.ix() || st.this.q.l() || st.this.q.by()) {
                return;
            }
            st.this.st.ix(0L, false);
        }

        @Override // com.byazt.aji.v
        public void ix(int i) {
            if (s.eb(st.this.ix)) {
                st.this.st.k(1);
            } else {
                st.this.st.st(i, false);
            }
        }

        @Override // com.byazt.aji.v
        public long st() {
            if (st.this.dm(true)) {
                hashCode();
                return st.this.c() * 1000;
            }
            st stVar = st.this;
            stVar.ix(stVar.re(true));
            return st.this.z.st();
        }

        @Override // com.byazt.aji.v
        public void st(float f, float f2, float f3, float f4, int i) {
            st.this.st.st(f, f2, f3, f4, i);
        }

        @Override // com.byazt.aji.v
        public void st(float f) {
            com.byazt.uy.l lVar = st.this.z;
            if (lVar != null) {
                lVar.l((int) (1000.0f / f));
            }
            st.this.st.a().st(f);
        }

        @Override // com.byazt.aji.v
        public void st(zw zwVar) {
            st stVar = st.this;
            if (stVar.g == null || stVar.st == null) {
                return;
            }
            st stVar2 = st.this;
            com.byazt.rv.st stVar3 = new com.byazt.rv.st(stVar2.st, zwVar, stVar2.sl, 7);
            st.this.g.st(zwVar, stVar3);
            ((com.byazt.cbt.st) stVar3.st(com.byazt.cbt.st.class)).st(st.this.st.st(zwVar));
        }
    };

    public st(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar) {
        this.st = tTBaseVideoActivity;
        this.ix = zwVar;
        this.l = zwVar.br();
        this.k = zwVar.po();
    }

    private void qm() {
        this.f.st(false);
        this.lg.re(8);
        this.lg.eb(8);
        this.lg.l(8);
        n();
    }

    private int vz() {
        long max = Math.max(((long) (this.q.gi() * 1000.0d)) - this.q.z(), 0L);
        return Math.max((((int) (max / 1000)) + (((int) (max % 1000)) > 500 ? 1 : 0)) - oj(), 0);
    }

    public void a() {
    }

    public int ab() {
        return 0;
    }

    public void an() {
        com.byazt.xb.eb ebVar = this.m;
        if (ebVar != null) {
            ebVar.st(this.z);
        }
        if (ds() && this.g.yq()) {
            qj();
        } else {
            aa();
        }
    }

    public void ax() {
    }

    public boolean b() {
        return this.gi;
    }

    public int by() {
        if (ds() && this.g.yq()) {
            return this.c;
        }
        if (o()) {
            return dm(false) ? lg(true) : (int) Math.max((tp() * (this.ix.fk() / 100.0f)) - c(), 0.0f);
        }
        return j();
    }

    public int c() {
        return this.z.eb() + this.z.ix();
    }

    public void dm() {
        boolean z;
        if (this.ax) {
            z = false;
        } else {
            boolean z2 = this instanceof m;
            z = true;
            if (s.p(this.ix)) {
                z2 = true;
            }
            if (this.k == 100.0f) {
                z = z2;
            }
        }
        if (z) {
            zw();
        }
        if ((this instanceof m) || this.k == 100.0f) {
            return;
        }
        try {
            final View decorView = this.st.getWindow().getDecorView();
            decorView.post(new Runnable() { // from class: com.byazt.zrg.st.5
                @Override // java.lang.Runnable
                public void run() {
                    int v = (int) (tp.v((Context) st.this.st) / 2.0f);
                    int paddingLeft = decorView.getPaddingLeft();
                    int paddingRight = decorView.getPaddingRight();
                    int paddingTop = decorView.getPaddingTop();
                    int paddingBottom = decorView.getPaddingBottom();
                    if (st.this.l == 1 && !tp.ix()) {
                        paddingTop += v;
                        paddingBottom += v;
                    }
                    if (st.this.l == 2 && !tp.ix()) {
                        paddingLeft += v;
                        paddingRight += v;
                    }
                    decorView.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
                }
            });
        } catch (Throwable unused) {
        }
    }

    public int dw() {
        return this.z.eb();
    }

    public void e() {
        this.lg.e();
        this.f.ix(this.ix.ye());
        this.f.eb(px());
        this.lg.re(0);
        this.lg.eb(0);
    }

    public void eb() {
        this.st.mi(0);
        this.f.st(au());
        float f = this.eb;
        float f2 = this.re;
        float[] fArr = {f, f2};
        if (f < 10.0f || f2 < 10.0f) {
            fArr = q();
        }
        this.m.st(this.ix, wy.st(this.st.dw() ? 7 : 8, String.valueOf(uh.sl(this.ix)), fArr[0], fArr[1]), this.sl, this.t, this.st.st());
        this.lg.l(false);
        this.m.l(true);
        this.m.st(this.ab);
        this.m.st(new com.byazt.aji.st() { // from class: com.byazt.zrg.st.4
            @Override // com.byazt.aji.st
            public void ix(View view, int i) {
            }

            @Override // com.byazt.aji.st
            public void st(View view, int i) {
            }

            @Override // com.byazt.aji.st
            public void st(View view, String str, int i) {
                if (st.this.g.vr()) {
                    return;
                }
                st.this.g.ix();
                st.this.st.g();
                st.this.st.mi(8);
                st.this.f.st(true);
                com.byazt.hd.lg.ix().post(new Runnable() { // from class: com.byazt.zrg.st.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        st.this.st.f();
                    }
                });
            }

            @Override // com.byazt.aji.st
            public void st(View view, float f3, float f4) {
                if (st.this.g.vr()) {
                    return;
                }
                st.this.g.ix();
                st.this.st.g();
                st.this.st.mi(8);
                st stVar = st.this;
                stVar.mi = stVar.m.lg();
                st stVar2 = st.this;
                if (stVar2.mi == 0) {
                    s.ix(stVar2.ix, true);
                }
                st.this.l();
            }
        });
        ((com.byazt.cbt.st) this.i.st(com.byazt.cbt.st.class)).st(this.st.zw());
        ((com.byazt.cbt.st) this.p.st(com.byazt.cbt.st.class)).st(this.st.zw());
        this.st.st((com.byazt.cbt.l) this.i.st(com.byazt.cbt.l.class));
        this.st.st((com.byazt.cbt.l) this.p.st(com.byazt.cbt.l.class));
        this.m.st(this.i, this.p);
        this.m.dm();
    }

    public void ek() {
        AbstractEndCardFrameLayout abstractEndCardFrameLayout = this.v;
        if (abstractEndCardFrameLayout != null) {
            abstractEndCardFrameLayout.ix();
        }
        com.byazt.xb.eb ebVar = this.m;
        if (ebVar != null) {
            ebVar.k();
        }
        if (sp() || this.g.vr()) {
            return;
        }
        this.g.p();
    }

    public FrameLayout f() {
        com.byazt.xb.eb ebVar;
        return q.k(this.ix) ? this.v.getVideoArea() : (re() && (ebVar = this.m) != null && ebVar.re()) ? this.m.st() : this.lg.sl();
    }

    public void g() {
        com.byazt.xb.eb ebVar = this.m;
        if (ebVar != null) {
            ebVar.st(this.z);
        }
        if (this.ax) {
            this.lg.ix((int) (this.q.z() / 1000));
        }
    }

    public int gi() {
        return this.z.re();
    }

    public boolean gu() {
        return !this.ax && this.l == 1 && s.p(this.ix) && this.ix.po() != 100.0f;
    }

    public void i() {
    }

    public void ix(Map<String, Object> map) {
    }

    public boolean iy() {
        return false;
    }

    public int j() {
        return m(true);
    }

    @Override // com.byazt.zrg.ix
    public boolean ja() {
        return s.iy(this.ix) || this.g.yq();
    }

    public void jf() {
    }

    public int jz() {
        return this.z.l();
    }

    public void k() {
        boolean re = this.m.re();
        if (!this.g.vr() && !re) {
            e();
        }
        this.g.st(this.m.sl());
        if (re) {
            this.m.st().setBackgroundColor(-16777216);
        }
        this.lg.l(!re);
        this.m.l(re);
        this.f.st(au() || !re);
        this.st.re();
    }

    @Override // com.byazt.zrg.ix
    public void l() {
        k();
    }

    public View lg() {
        if (this.k != 100.0f) {
            return nh();
        }
        int n = this.ix.n();
        return n != 1 ? n != 3 ? com.byazt.jm.eb.st(this.st) : com.byazt.jm.eb.k(this.st) : com.byazt.jm.eb.l(this.st);
    }

    public View m() {
        if (this.v == null) {
            this.v = new CommonEndCardFrameLayout(this.st, this.ix);
        }
        return this.v;
    }

    public boolean mi() {
        com.byazt.xb.eb ebVar;
        return re() && (ebVar = this.m) != null && ebVar.re();
    }

    public boolean mp() {
        return true;
    }

    public View nh() {
        int i = (int) (this.k * 1000.0f);
        return this.l == 1 ? i != 666 ? i != 1000 ? i != 1500 ? i != 1777 ? com.byazt.jm.eb.qj(this.st) : com.byazt.jm.eb.gi(this.st) : com.byazt.jm.eb.c(this.st) : com.byazt.jm.eb.dw(this.st) : com.byazt.jm.eb.x(this.st) : i != 562 ? i != 666 ? i != 1000 ? i != 1500 ? com.byazt.jm.eb.mp(this.st) : com.byazt.jm.eb.ab(this.st) : com.byazt.jm.eb.dw(this.st) : com.byazt.jm.eb.z(this.st) : com.byazt.jm.eb.wy(this.st);
    }

    public int oj() {
        return this.z.ix();
    }

    public final int p() {
        return this.mi;
    }

    public float[] q() {
        TTBaseVideoActivity tTBaseVideoActivity = this.st;
        int k = tp.k(tTBaseVideoActivity, tp.v((Context) tTBaseVideoActivity));
        float f = this.re;
        float f2 = this.eb;
        int i = this.l;
        if ((i == 1) != (f > f2)) {
            float f3 = f + f2;
            f2 = f3 - f2;
            f = f3 - f2;
        }
        if (i == 1) {
            f -= k;
        } else {
            f2 -= k;
        }
        return new float[]{f2, f};
    }

    public void qj() {
        if (this.c < 0) {
            this.c = this.g.uh();
        }
        int i = this.c;
        if (i <= 0) {
            if (i == 0) {
                this.st.k(0);
                this.f.st(false, "奖励已领取", null, true, true);
                return;
            }
            return;
        }
        this.c = i - 1;
        this.f.st(false, this.c + "s", null, true, true);
    }

    public boolean re() {
        return a.st(this.ix) == 2;
    }

    public com.byazt.aji.v rt() {
        return this.ab;
    }

    public com.byazt.xb.eb sl() {
        com.byazt.xb.eb ebVar = new com.byazt.xb.eb(this.st);
        this.m = ebVar;
        return ebVar;
    }

    public void st(int i) {
    }

    public AbstractEndCardFrameLayout t() {
        return this.v;
    }

    public int tp() {
        return x.l(this.ix) ? x.eb(this.ix) : s.ek(this.ix);
    }

    public int uh() {
        return (int) (this.q.z() / 1000);
    }

    public int ut() {
        return o() ? c() : uh() + oj();
    }

    public View v() {
        return com.byazt.jm.eb.eb(this.st);
    }

    public com.byazt.jx.ix vr() {
        return null;
    }

    public boolean wy() {
        return false;
    }

    public void x() {
        ja();
    }

    public void y() {
    }

    public int yq() {
        int i = this.qj;
        return i == Integer.MIN_VALUE ? re(true) : i;
    }

    public void z() {
        this.ek = true;
    }

    public void zw() {
        if (this.iy || Build.VERSION.SDK_INT == 26) {
            return;
        }
        TTBaseVideoActivity tTBaseVideoActivity = this.st;
        tTBaseVideoActivity.setTheme(i.mi(tTBaseVideoActivity, "tt_full_screen_interaction"));
        tp.mi((Activity) this.st);
        this.iy = true;
    }

    public void ix() {
        tf();
        if (d()) {
            s.st(this.ix, true);
        }
        qm();
        if (s()) {
            this.g.ix();
        }
        if (re()) {
            eb();
        } else {
            this.st.g();
            l();
        }
    }

    public void l(boolean z) {
        if (this.ix.po() != 100.0f) {
            if (jf.ix().m(uh.sl(this.ix)) || this.ax) {
                if (com.byazt.ewo.re.l && com.byazt.ewo.re.ix && st(this.ix)) {
                    com.byazt.ewo.re.ix = false;
                    com.byazt.ewo.re.l = false;
                    this.st.finish();
                } else if (z && !com.byazt.ewo.re.l) {
                    this.st.finish();
                } else {
                    if (!this.g.wy() || com.byazt.ewo.re.l) {
                        return;
                    }
                    this.st.finish();
                }
            }
        }
    }

    public int mi(boolean z) {
        return z ? m(false) : vz();
    }

    public int re(boolean z) {
        return (ds() && this.g.yq()) ? this.c : o() ? dm(false) ? lg(z) : Math.max(tp() - c(), 0) : mi(z);
    }

    public void st(int i, int i2, Intent intent) {
    }

    public void st(View view) {
    }

    private int m(boolean z) {
        long z2 = this.q.z();
        if (z) {
            return (int) Math.max(((int) (r1 / 1000)) + (((int) (Math.max(Math.min(s.st(), (long) ((this.q.gi() * 1000.0d) * (this.ix.fk() / 100.0f))) - (z2 + (oj() * 1000)), 0L) % 1000)) > 500 ? 1L : 0L), 0L);
        }
        long min = Math.min(s.st(), (long) (this.q.gi() * 1000.0d));
        long oj = oj() * 1000;
        long gi = (long) ((this.q.gi() % 1.0d) * 1000.0d);
        if (gi > 0) {
            z2 -= 1000 - gi;
        }
        return Math.round((min - (z2 + oj)) / 1000.0f);
    }

    public void st(Map<String, Object> map) {
    }

    public void st(JSONObject jSONObject) {
    }

    public void st(com.byazt.hb.eb ebVar, com.byazt.hb.re reVar, com.byazt.hb.ix ixVar, com.byazt.hb.k kVar, com.byazt.hb.st stVar) {
        this.f = ebVar;
        this.q = reVar;
        this.g = ixVar;
        this.jf = kVar;
        this.x = stVar;
    }

    private int lg(boolean z) {
        double max;
        float fk = this.ix.fk() / 100.0f;
        if (z) {
            max = Math.max(Math.min(ez.mi(this.ix) * fk, s.st() / 1000) - c(), 0.0d);
        } else {
            max = Math.max(ez.mi(this.ix) - c(), 0.0d);
        }
        return (int) max;
    }

    public void k(boolean z) {
        float f = this.k;
        if (f != 100.0f) {
            int i = (int) (f * 1000.0f);
            if (this.l == 1) {
                if (i != 666 && i != 1000 && i != 1500 && i != 1777) {
                    this.lg.k(z ? 0 : 8);
                    return;
                } else {
                    this.lg.k(8);
                    return;
                }
            }
        } else {
            if (z) {
                if (this.l == 1) {
                    this.lg.k(0);
                }
                if (com.byazt.sqp.st.st(this.ix)) {
                    this.lg.re(0);
                    return;
                }
                return;
            }
            if (this.l != 1) {
                return;
            }
        }
        this.lg.k(8);
    }

    public void st(String str, boolean z, boolean z2, com.byazt.uy.l lVar) {
        this.sl = str;
        this.t = z;
        this.ax = z2;
        this.z = lVar;
    }

    public void ix(boolean z) {
        com.byazt.xb.eb ebVar = this.m;
        if (ebVar != null) {
            ebVar.eb();
        }
    }

    public void l(int i) {
        this.z.st(i);
    }

    public void ix(int i) {
        this.qj = i;
    }

    public com.byazt.hb.eb st() {
        return this.f;
    }

    public final void st(com.byazt.rv.eb ebVar) {
        this.dm = ebVar;
        TTBaseVideoActivity tTBaseVideoActivity = this.st;
        zw zwVar = this.ix;
        String str = this.sl;
        this.i = new com.byazt.aji.re(tTBaseVideoActivity, zwVar, str, uh.l(str)) { // from class: com.byazt.zrg.st.2
            @Override // com.byazt.aji.re, com.byazt.rv.ix, com.byazt.rv.k
            public void st(View view, com.byazt.tmb.m mVar) {
                if (zw.eb(this.st)) {
                    return;
                }
                super.st(view, mVar);
                st.this.st.st(2);
            }
        };
        TTBaseVideoActivity tTBaseVideoActivity2 = this.st;
        zw zwVar2 = this.ix;
        String str2 = this.sl;
        this.p = new com.byazt.aji.eb(tTBaseVideoActivity2, zwVar2, str2, uh.l(str2)) { // from class: com.byazt.zrg.st.3
            @Override // com.byazt.aji.eb, com.byazt.rv.ix, com.byazt.rv.k
            public void st(View view, com.byazt.tmb.m mVar) {
                if (zw.eb(this.st)) {
                    return;
                }
                super.st(view, mVar);
                com.byazt.hmp.ix ixVar = (com.byazt.hmp.ix) this.dm.st(com.byazt.hmp.ix.class);
                if (ixVar == null || !ixVar.ix(view)) {
                    return;
                }
                st.this.st.st(2);
            }
        };
        this.v.setClickListener(this.dm);
    }

    public com.byazt.xb.ix st(boolean z) {
        if (this.k != 100.0f) {
            this.lg = new com.byazt.xb.mi(this.st, this.ix, z);
        } else {
            this.lg = new com.byazt.xb.l(this.st, this.ix, z);
        }
        return this.lg;
    }

    public void eb(boolean z) {
        this.t = z;
        this.q.l(z);
    }

    public void st(int i, int i2) {
        this.eb = i;
        this.re = i2;
    }

    private boolean st(zw zwVar) {
        return (zwVar.hb() == 4) && !TextUtils.isEmpty(zwVar.dq());
    }

    public ix.st st(zw zwVar, final com.byazt.ps.m mVar) {
        com.byazt.ps.l lVar = new com.byazt.ps.l(this.st, zwVar);
        lVar.st(yq());
        lVar.ix(ut());
        lVar.l(this.st.wy());
        lVar.k(this.st.mp());
        lVar.l(this.dw);
        lVar.k(s.gi(zwVar) && !this.st.re.get());
        this.st.uh();
        return lVar.ix(new com.byazt.ps.m() { // from class: com.byazt.zrg.st.6
            @Override // com.byazt.ps.m
            public void ix() {
                com.byazt.ps.m mVar2 = mVar;
                if (mVar2 != null) {
                    mVar2.ix();
                }
            }

            @Override // com.byazt.ps.m
            public void l() {
                com.byazt.ps.m mVar2 = mVar;
                if (mVar2 != null) {
                    mVar2.l();
                }
            }

            @Override // com.byazt.ps.m
            public void st() {
                com.byazt.ps.m mVar2 = mVar;
                if (mVar2 != null) {
                    mVar2.st();
                }
                st.this.st.tp();
            }

            @Override // com.byazt.ps.m
            public void st(int i) {
                com.byazt.ps.m mVar2 = mVar;
                if (mVar2 != null) {
                    mVar2.st(i);
                }
            }
        });
    }
}
