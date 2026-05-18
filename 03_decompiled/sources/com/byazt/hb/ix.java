package com.byazt.hb;

import android.graphics.Color;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.byazt.hv.jf;
import com.byazt.hv.mp;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.iv.x;
import com.byazt.tmb.ez;
import com.byazt.tmb.q;
import com.byazt.tmb.s;
import com.byazt.tmb.z;
import com.byazt.tmb.zw;
import com.byazt.vl.ax;
import com.byazt.zrg.dm;
import com.byazt.zv.AbstractEndCardFrameLayout;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1490, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class ix {
    public com.byazt.wmb.st ax;
    public eb dm;
    public int eb;
    public boolean ek;
    public boolean i;
    public zw ix;
    public boolean k;
    public String l;
    public com.byazt.hb.st lg;
    public com.byazt.rv.ix m;
    public AbstractEndCardFrameLayout mi;
    public int re;
    public com.byazt.wmb.l sl;
    public final TTBaseVideoActivity st;
    public final com.byazt.yt.st t;
    public com.byazt.wmb.ix v;
    public int e = -1;
    public boolean iy = false;
    public final AtomicBoolean f = new AtomicBoolean(false);
    public final AtomicBoolean q = new AtomicBoolean(false);
    public int jf = 0;
    public boolean g = false;

    /* renamed from: com.byazt.hb.ix$ix, reason: collision with other inner class name */
    public interface InterfaceC0170ix {
        void ix();

        eb l();

        void st();
    }

    public interface st {
        void st();
    }

    public ix(TTBaseVideoActivity tTBaseVideoActivity) {
        this.st = tTBaseVideoActivity;
        this.t = new com.byazt.yt.st(tTBaseVideoActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tp() {
        if (this.st.isDestroyed()) {
            return;
        }
        Toast toast = new Toast(this.st);
        toast.setDuration(1);
        toast.setGravity(17, 0, 0);
        LinearLayout linearLayout = new LinearLayout(this.st);
        linearLayout.setBackgroundColor(Color.parseColor("#CC161823"));
        linearLayout.setOrientation(1);
        linearLayout.setPadding(tp.l(this.st, 20.0f), tp.l(this.st, 12.0f), tp.l(this.st, 20.0f), tp.l(this.st, 12.0f));
        TextView textView = new TextView(this.st);
        textView.setTextColor(-1);
        textView.setText("请求异常无法发放奖励，请关闭重试");
        textView.setTextSize(2, 14.0f);
        linearLayout.addView(textView);
        toast.setView(linearLayout);
        toast.show();
        this.st.by().postDelayed(new Runnable() { // from class: com.byazt.hb.ix.5
            @Override // java.lang.Runnable
            public void run() {
                ix.this.tp();
            }
        }, 6000L);
    }

    private void zw() {
        try {
            if (!z.st(this.ix) || this.i) {
                return;
            }
            float[] st2 = com.byazt.uy.ix.st(this.st.getApplicationContext(), this.ix.po(), this.ix.br());
            float f = st2[0];
            float f2 = st2[1];
            if (this.ix.po() == 100.0f) {
                this.eb = (int) f;
                this.re = (int) f2;
                return;
            }
            int[] st3 = com.byazt.uy.ix.st(this.st.getApplicationContext(), this.ix.po(), this.ix.qe(), this.ix.br());
            int i = st3[0];
            int i2 = st3[1];
            int i3 = st3[2];
            int i4 = st3[3];
            float f3 = i;
            float f4 = i3;
            this.eb = (int) ((f - f3) - f4);
            float f5 = i2;
            float f6 = i4;
            this.re = (int) ((f2 - f5) - f6);
            this.st.getWindow().getDecorView().setPadding(tp.l(this.st, f3), tp.l(this.st, f5), tp.l(this.st, f4), tp.l(this.st, f6));
        } catch (Throwable unused) {
        }
    }

    public boolean ab() {
        return this.ek;
    }

    public void ax() {
        if (!this.st.an().ja()) {
            x();
        }
        this.dm.l(false);
        this.dm.re(false);
        this.dm.ix(this.ix.ye());
        this.dm.mi(false);
        zw();
        if (this.ax == null && jf.ix().qh() && !TextUtils.isEmpty(ez.lg(this.ix))) {
            com.byazt.wmb.ix ixVar = new com.byazt.wmb.ix(this.st, this.ix, this.l, this.eb, this.re, this.k, this.mi);
            this.v = ixVar;
            ixVar.st(this.k, this.st.zw(), this.dm.k());
            this.v.st(this.lg.mi(), this.m);
            ix();
            this.ax = this.v;
        }
        com.byazt.wmb.st stVar = this.ax;
        if (stVar == null) {
            this.dm.eb(false);
            return;
        }
        stVar.eb();
        this.ax.st(1);
        this.dm.eb(true ^ (this.ax instanceof com.byazt.wmb.ix));
    }

    public String by() {
        com.byazt.wmb.st stVar = this.ax;
        return stVar != null ? stVar.x() : "endcard";
    }

    public void c() {
        l(true);
        com.byazt.wmb.l lVar = this.sl;
        if (lVar == null || !lVar.l()) {
            eb(false);
        } else {
            this.sl.st(this.st.an() instanceof dm ? 2 : 0);
        }
        if (this.v != null) {
            this.ax = this.sl;
        }
    }

    public void dm() {
        com.byazt.wmb.st stVar = this.ax;
        if (stVar != null) {
            stVar.e();
        }
    }

    public boolean dw() {
        com.byazt.wmb.l lVar = this.sl;
        return lVar != null && lVar.l();
    }

    public void e() {
        com.byazt.wmb.st stVar = this.ax;
        if (stVar != null) {
            stVar.dm();
        }
    }

    public boolean ek() {
        com.byazt.wmb.st stVar = this.ax;
        if (stVar != null) {
            return stVar.mi();
        }
        return false;
    }

    public boolean f() {
        com.byazt.wmb.st stVar = this.ax;
        if (stVar != null) {
            return stVar.ix();
        }
        return false;
    }

    public boolean g() {
        com.byazt.wmb.st stVar = this.ax;
        if (stVar != null) {
            return stVar.k();
        }
        return false;
    }

    public mp gi() {
        com.byazt.wmb.l lVar = this.sl;
        if (lVar != null) {
            return lVar.wy();
        }
        return null;
    }

    public void i() {
        com.byazt.wmb.ix ixVar = this.v;
        if (ixVar != null) {
            this.ax = ixVar;
        }
    }

    public boolean iy() {
        boolean f = ez.v(this.ix) ? f() : q();
        if (this.ax == null && !TextUtils.isEmpty(ez.lg(this.ix)) && jf.ix().qh()) {
            return true;
        }
        if (g()) {
            return f || x.ix(this.ix);
        }
        return false;
    }

    public void j() {
        this.jf = s.ix(this.ix, this.st.an().by());
        this.q.set(s.jf(this.ix));
        com.byazt.pv.k.l = true;
    }

    public boolean jf() {
        if (this.iy) {
            return true;
        }
        com.byazt.wmb.st stVar = this.ax;
        return stVar instanceof com.byazt.wmb.l ? this.sl.ab() : stVar instanceof com.byazt.wmb.ix;
    }

    public void lg() {
        com.byazt.wmb.st stVar = this.ax;
        if (stVar != null) {
            stVar.dw();
        }
    }

    public int m() {
        com.byazt.wmb.st stVar = this.ax;
        if (stVar != null) {
            return stVar.m();
        }
        return 0;
    }

    public void mi() {
        com.byazt.wmb.ix ixVar = this.v;
        if (ixVar != null) {
            ixVar.ek();
        }
        com.byazt.wmb.l lVar = this.sl;
        if (lVar != null) {
            lVar.ek();
        }
    }

    public void mp() {
        st(1000L);
    }

    public void p() {
        com.byazt.wmb.ix ixVar = this.v;
        if (ixVar != null) {
            ixVar.lg();
        }
        com.byazt.wmb.l lVar = this.sl;
        if (lVar != null) {
            lVar.lg();
        }
    }

    public boolean q() {
        com.byazt.wmb.st stVar = this.ax;
        if (stVar != null) {
            return stVar.l();
        }
        return false;
    }

    public void qj() {
        l(false);
        com.byazt.wmb.l lVar = this.sl;
        if (lVar != null) {
            lVar.re();
        }
        if (this.iy) {
            ut();
        }
        com.byazt.wmb.ix ixVar = this.v;
        if (ixVar != null) {
            this.ax = ixVar;
        }
    }

    public void sl() {
        com.byazt.wmb.st stVar = this.ax;
        if (stVar != null) {
            stVar.iy();
        }
    }

    public void t() {
        com.byazt.wmb.st stVar = this.ax;
        if (stVar != null) {
            stVar.q();
        }
    }

    public int uh() {
        return this.jf;
    }

    public void ut() {
        this.t.l();
    }

    public String v() {
        com.byazt.wmb.st stVar = this.ax;
        return stVar != null ? stVar.v() : "";
    }

    public boolean vr() {
        return this.f.get();
    }

    public boolean wy() {
        com.byazt.wmb.ix ixVar = this.v;
        if (ixVar == null) {
            return false;
        }
        return ixVar.jf();
    }

    public void x() {
        if (x.l(this.ix) || yq()) {
            return;
        }
        this.e = Math.max(st(this.ix), 0);
        st(0L);
    }

    public boolean y() {
        com.byazt.wmb.l lVar = this.sl;
        if (lVar != null) {
            return lVar.mp();
        }
        return false;
    }

    public boolean yq() {
        return vr() && this.q.get();
    }

    public boolean z() {
        return this.ax instanceof com.byazt.wmb.l;
    }

    public void eb() {
        com.byazt.wmb.st stVar = this.ax;
        if (stVar != null) {
            stVar.t();
        }
    }

    public void ix() {
        com.byazt.wmb.l lVar = this.sl;
        if (lVar != null) {
            lVar.gi();
        }
        com.byazt.wmb.ix ixVar = this.v;
        if (ixVar != null) {
            ixVar.qj();
        }
    }

    public void k() {
        if (yq()) {
            return;
        }
        int i = this.e;
        if (i >= 0) {
            this.st.ix(i);
            st(0L);
        }
        com.byazt.wmb.st stVar = this.ax;
        if (stVar != null) {
            stVar.c();
        }
    }

    public void l() {
        com.byazt.wmb.st stVar = this.ax;
        if (stVar != null) {
            stVar.sl();
        }
    }

    public void re() {
        com.byazt.wmb.st stVar = this.ax;
        if (stVar != null) {
            stVar.f();
        }
        com.byazt.wmb.st stVar2 = this.ax;
        if (stVar2 != null) {
            stVar2.ax();
        }
    }

    public void st(eb ebVar, com.byazt.hb.st stVar, boolean z, String str, int i, int i2) {
        this.k = z;
        this.dm = ebVar;
        this.lg = stVar;
        this.l = str;
        this.eb = i;
        this.re = i2;
    }

    public void eb(boolean z) {
        if (vr() || ab()) {
            this.iy = true;
            com.byazt.wmb.st stVar = this.ax;
            if (stVar != null) {
                stVar.g();
                this.ax.re();
            }
            com.byazt.wmb.l lVar = this.sl;
            if (lVar != null) {
                lVar.p();
            }
            eb ebVar = this.dm;
            if (ebVar != null) {
                ebVar.mi();
            }
            if (this.dm != null && this.ix.e()) {
                tp.st(this.dm.k(), 0);
            }
            ax.st().re(new com.byazt.lvb.st() { // from class: com.byazt.hb.ix.3
                @Override // com.byazt.lvb.st
                public com.byazt.ir.st st() throws Exception {
                    com.byazt.ir.ix re = com.byazt.ir.ix.ix().st(ix.this.k ? 7 : 8).l(String.valueOf(uh.sl(ix.this.ix))).re(uh.e(ix.this.ix));
                    re.ix(ix.this.m()).mi(ix.this.v());
                    re.dm(ix.this.ix.oe()).k(ix.this.ix.yj());
                    return re;
                }
            });
            this.t.st();
            if (q.st(this.ix)) {
                this.st.t(8);
            }
            this.dm.st(true);
            this.dm.mi(false);
            this.st.by().postDelayed(new Runnable() { // from class: com.byazt.hb.ix.4
                @Override // java.lang.Runnable
                public void run() {
                    ix.this.dm.st(true);
                    if (ix.this.dm.eb()) {
                        return;
                    }
                    ix.this.dm.st(false, null, null, true, true);
                    if (ix.this.y() && ix.this.k) {
                        ix.this.tp();
                    }
                }
            }, 500L);
            if (z) {
                if (!s.iy(this.ix)) {
                    this.dm.st(false, null, null, true, true);
                }
                this.dm.eb(false);
                this.dm.ix(this.ix.ye());
            }
        }
    }

    public void l(boolean z) {
        this.ek = z;
        com.byazt.wmb.l lVar = this.sl;
        if (lVar != null) {
            lVar.re(z);
        }
    }

    public void ix(boolean z) {
        if (this.e >= 0) {
            this.st.ek();
        }
        com.byazt.wmb.st stVar = this.ax;
        if (stVar != null) {
            stVar.k(z);
        }
    }

    public void re(boolean z) {
        com.byazt.wmb.l lVar = this.sl;
        if (lVar != null) {
            lVar.eb(z);
        }
    }

    public void k(boolean z) {
        this.f.set(z);
    }

    public void st(zw zwVar, com.byazt.rv.ix ixVar, com.byazt.wy.st stVar, AbstractEndCardFrameLayout abstractEndCardFrameLayout) {
        if (this.g) {
            return;
        }
        this.g = true;
        this.ix = zwVar;
        this.m = ixVar;
        this.t.st(zwVar);
        this.mi = abstractEndCardFrameLayout;
        st();
        st(stVar);
        this.i = com.byazt.lw.k.st(String.valueOf(uh.sl(this.ix)));
    }

    public void ix(int i, int i2) {
        com.byazt.wmb.l lVar = this.sl;
        if (lVar != null) {
            lVar.ix(i, i2);
        }
    }

    public void st() {
        if (this.ix.ab() == 1) {
            return;
        }
        if (x.ix(this.ix)) {
            this.sl = new com.byazt.wmb.l(this.st, this.ix, this.l, this.eb, this.re, this.k, this.mi);
        }
        if (!TextUtils.isEmpty(ez.lg(this.ix)) && !jf.ix().qh()) {
            this.v = new com.byazt.wmb.ix(this.st, this.ix, this.l, this.eb, this.re, this.k, this.mi);
        }
        com.byazt.wmb.st stVar = this.sl;
        if (stVar == null) {
            stVar = this.v;
        }
        this.ax = stVar;
    }

    public void st(long j, long j2, int i) {
        com.byazt.wmb.st stVar = this.ax;
        if (stVar != null) {
            stVar.st(j, j2, i);
        }
    }

    public void st(int i, int i2) {
        com.byazt.wmb.st stVar = this.ax;
        if (stVar != null) {
            stVar.st(i, i2);
        }
    }

    public void st(boolean z) {
        com.byazt.wmb.st stVar = this.ax;
        if (stVar != null) {
            stVar.ix(z);
        }
    }

    public void st(com.byazt.wy.st stVar) {
        Map<String, Object> zw = this.st.zw();
        this.t.st(this.m);
        com.byazt.wmb.l lVar = this.sl;
        if (lVar != null) {
            lVar.st(stVar);
            this.sl.st(this.k, zw, this.dm.k());
            this.sl.st(this.lg.mi(), this.m);
            this.sl.st(new st() { // from class: com.byazt.hb.ix.1
                @Override // com.byazt.hb.ix.st
                public void st() {
                    ix.this.eb(false);
                }
            });
            this.sl.st(new InterfaceC0170ix() { // from class: com.byazt.hb.ix.2
                @Override // com.byazt.hb.ix.InterfaceC0170ix
                public void ix() {
                    ix.this.st.sl();
                }

                @Override // com.byazt.hb.ix.InterfaceC0170ix
                public eb l() {
                    return ix.this.dm;
                }

                @Override // com.byazt.hb.ix.InterfaceC0170ix
                public void st() {
                    ix.this.st.ix(true, true);
                }
            });
        }
        com.byazt.wmb.ix ixVar = this.v;
        if (ixVar != null) {
            ixVar.st(this.k, zw, this.dm.k());
            this.v.st(this.lg.mi(), this.m);
        }
    }

    public void st(Map<String, Object> map) {
        com.byazt.wmb.st stVar = this.ax;
        if (stVar != null) {
            stVar.st(map);
        }
    }

    public void st(boolean z, int i, String str) {
        com.byazt.wmb.st stVar = this.ax;
        if (stVar != null) {
            stVar.st(z, i, str);
        }
    }

    private int st(zw zwVar) {
        return zwVar.ub();
    }

    private void st(long j) {
        int i = this.e / 1000;
        if (!s.iy(this.ix)) {
            if (i > 0) {
                this.dm.st(false, i + "s", null, false, false);
            } else {
                this.dm.st(false, null, null, true, true);
            }
        }
        if (i > 0) {
            this.e = (int) (this.e - j);
            this.st.st(j);
        }
    }

    public void st(zw zwVar, com.byazt.rv.ix ixVar) {
        this.ix = zwVar;
        this.m = ixVar;
        this.t.st(zwVar);
        this.t.st(this.m);
        if (x.ix(zwVar)) {
            if (this.sl == null) {
                this.sl = new com.byazt.wmb.l(this.st, zwVar, this.l, this.eb, this.re, this.k, this.mi);
            }
            com.byazt.wmb.l lVar = this.sl;
            this.ax = lVar;
            lVar.st(new st() { // from class: com.byazt.hb.ix.6
                @Override // com.byazt.hb.ix.st
                public void st() {
                    ix.this.eb(false);
                }
            });
            this.sl.st(new InterfaceC0170ix() { // from class: com.byazt.hb.ix.7
                @Override // com.byazt.hb.ix.InterfaceC0170ix
                public void ix() {
                    ix.this.st.sl();
                }

                @Override // com.byazt.hb.ix.InterfaceC0170ix
                public eb l() {
                    return ix.this.dm;
                }

                @Override // com.byazt.hb.ix.InterfaceC0170ix
                public void st() {
                    ix.this.st.ix(true, true);
                }
            });
        } else {
            this.ax = this.v;
        }
        try {
            com.byazt.wmb.st stVar = this.ax;
            if (stVar != null) {
                stVar.st(this.ix);
                this.ax.st(this.k, this.st.zw(), this.dm.k());
                this.ax.st(this.lg.mi(), this.m);
                ix();
            }
        } catch (Throwable unused) {
        }
    }

    public void st(final String str) {
        this.st.by().post(new Runnable() { // from class: com.byazt.hb.ix.8
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                ix.this.t.st(str);
            }
        });
    }

    public void st(JSONObject jSONObject) {
        com.byazt.wmb.st stVar = this.ax;
        if (stVar != null) {
            stVar.st(jSONObject);
        }
    }

    public void st(com.byazt.ty.ax axVar) {
        com.byazt.wmb.ix ixVar = this.v;
        if (ixVar == null) {
            return;
        }
        ixVar.st(axVar);
    }
}
