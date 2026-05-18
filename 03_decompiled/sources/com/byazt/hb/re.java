package com.byazt.hb;

import android.widget.FrameLayout;
import com.byazt.hd.ax;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.jx.st;
import com.byazt.nf.m;
import com.byazt.nf.v;
import com.byazt.qkd.iy;
import com.byazt.tmb.ez;
import com.byazt.tmb.zw;
import com.byazt.us.lg;
import java.io.File;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1490, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class re {
    public long ax;
    public long dm;
    public com.byazt.o.re e;
    public int eb;
    public com.byazt.rv.st ek;
    public long k;
    public TTBaseVideoActivity m;
    public com.byazt.r.l mi;
    public boolean re;
    public FrameLayout sl;
    public String t;
    public zw v;
    public final int lg = 210;
    public boolean st = false;
    public boolean ix = false;
    public boolean l = false;
    public boolean iy = false;

    public re(TTBaseVideoActivity tTBaseVideoActivity) {
        this.m = tTBaseVideoActivity;
    }

    private void uh() {
        com.byazt.r.l lVar = this.mi;
        if (lVar == null || lVar.iy() == null) {
            return;
        }
        this.dm = this.mi.v();
        if (this.mi.iy().isStarted() || !this.mi.iy().isCompleted()) {
            this.mi.re();
            this.mi.lg();
            this.ix = true;
        }
    }

    public com.byazt.jx.st ab() {
        return (com.byazt.jx.st) vr();
    }

    public long ax() {
        com.byazt.r.l lVar = this.mi;
        if (lVar != null) {
            return lVar.ax();
        }
        return 0L;
    }

    public boolean by() {
        return this.l;
    }

    public void c() {
        try {
            this.m.ax(1);
        } catch (Throwable th) {
            ax.k("TTBaseVideoActivity", "onPause throw Exception :" + th.getMessage());
        }
    }

    public void dm() {
        if (this.mi != null && ix()) {
            this.mi.ix(true);
        }
    }

    public void dw() {
        try {
            this.m.ek(1);
        } catch (Throwable th) {
            ax.k("TTBaseVideoActivity", "onContinue throw Exception :" + th.getMessage());
        }
    }

    public long e() {
        com.byazt.r.l lVar = this.mi;
        return lVar != null ? lVar.v() : this.dm;
    }

    public boolean eb() {
        return this.ix;
    }

    public int ek() {
        com.byazt.r.l lVar = this.mi;
        if (lVar != null) {
            return lVar.ek();
        }
        return 0;
    }

    public int f() {
        com.byazt.r.l lVar = this.mi;
        if (lVar != null) {
            return lVar.t();
        }
        return 0;
    }

    public long g() {
        com.byazt.r.l lVar = this.mi;
        if (lVar != null) {
            return lVar.ax();
        }
        return 0L;
    }

    public double gi() {
        double mi = ez.mi(this.v);
        return (ez.ek(this.v) == null || this.v.rr() <= 0 || mi <= ((double) this.v.rr())) ? mi : this.v.rr();
    }

    public boolean i() {
        return this.mi != null;
    }

    public boolean ix() {
        com.byazt.r.l lVar = this.mi;
        return (lVar == null || lVar.iy() == null || !this.mi.iy().isPlaying()) ? false : true;
    }

    public long iy() {
        com.byazt.r.l lVar = this.mi;
        if (lVar != null) {
            return lVar.sl();
        }
        return 0L;
    }

    public void j() {
        this.l = true;
    }

    public boolean jf() {
        com.byazt.r.l lVar = this.mi;
        if (lVar != null) {
            if (lVar.iy() != null) {
                lg iy = this.mi.iy();
                if (iy.isPaused() || iy.isReleased()) {
                    ((com.byazt.jx.st) this.mi).rt();
                    return true;
                }
            } else if (eb()) {
                st(false);
                ((com.byazt.jx.st) this.mi).rt();
                return true;
            }
        }
        return false;
    }

    public boolean k() {
        com.byazt.r.l lVar = this.mi;
        return lVar != null && lVar.i();
    }

    public boolean l() {
        com.byazt.r.l lVar = this.mi;
        return (lVar == null || lVar.iy() == null || !this.mi.iy().isPaused()) ? false : true;
    }

    public void lg() {
        com.byazt.r.l lVar = this.mi;
        if (lVar != null) {
            lVar.m();
        }
    }

    public void m() {
        com.byazt.r.l lVar = this.mi;
        if (lVar != null) {
            lVar.ix();
        }
    }

    public void mi() {
        com.byazt.r.l lVar = this.mi;
        if (lVar == null) {
            return;
        }
        lVar.lg();
        this.mi = null;
    }

    public com.byazt.r.ix mp() {
        com.byazt.r.l lVar = this.mi;
        if (lVar != null) {
            return lVar.f();
        }
        return null;
    }

    public boolean p() {
        com.byazt.r.l lVar = this.mi;
        return lVar != null && lVar.iy() == null;
    }

    public void q() {
        com.byazt.r.l lVar = this.mi;
        if (lVar == null || lVar.iy() == null) {
            return;
        }
        this.mi.iy().stop();
    }

    public int qj() {
        return this.eb;
    }

    public long re() {
        return this.dm;
    }

    public boolean sl() {
        com.byazt.r.l lVar = this.mi;
        if (lVar != null) {
            return lVar.eb();
        }
        return false;
    }

    public void st(zw zwVar) {
        this.v = zwVar;
    }

    public boolean t() {
        com.byazt.r.l lVar = this.mi;
        if (lVar != null) {
            return lVar.q();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void ut() {
        int i;
        iy.st stVar = new iy.st();
        stVar.ix(iy());
        stVar.eb(3);
        stVar.re(f());
        com.byazt.r.l lVar = this.mi;
        if (lVar instanceof com.byazt.jx.st) {
            ((com.byazt.jx.st) lVar).jf.l(32);
            i = ((com.byazt.jx.st) this.mi).jf.st(2);
        } else {
            i = 0;
        }
        com.byazt.qv.k.st(mp(), stVar, this.m.dm(), i ^ 1);
    }

    public boolean v() {
        com.byazt.r.l lVar = this.mi;
        if (lVar != null) {
            return lVar.k();
        }
        return false;
    }

    public com.byazt.r.l vr() {
        return this.mi;
    }

    public boolean wy() {
        com.byazt.r.l lVar = this.mi;
        if (lVar == null) {
            return false;
        }
        return lVar.l();
    }

    public void x() {
        mi();
    }

    public boolean y() {
        com.byazt.r.l lVar = this.mi;
        if (lVar == null || lVar.iy() == null) {
            return false;
        }
        return this.mi.iy().isFirstFrameSuccess();
    }

    public void yq() {
        try {
            com.byazt.r.l lVar = this.mi;
            if (lVar instanceof com.byazt.jx.st) {
                ((com.byazt.jx.st) lVar).ja();
            }
        } catch (Throwable unused) {
        }
    }

    public long z() {
        if (v()) {
            double re = ez.iy(this.v).re() * 1000.0d * ab().zw();
            long j = this.k;
            if (re - j > 210.0d) {
                long j2 = (long) (j + re);
                this.ax = j2;
                return j2;
            }
        }
        return Math.max(this.k, this.ax);
    }

    public void ix(boolean z) {
        if (this.mi == null) {
            return;
        }
        int i = z ? y() ? 2 : 4 : y() ? 0 : 1;
        iy.st stVar = new iy.st();
        stVar.ix(iy());
        stVar.l(1 ^ (y() ? 1 : 0));
        stVar.k(i);
        com.byazt.r.l lVar = this.mi;
        if (!(lVar instanceof com.byazt.jx.st) || ((com.byazt.jx.st) lVar).jf.st(128)) {
            return;
        }
        ((com.byazt.jx.st) this.mi).jf.l(128);
        com.byazt.qv.k.l(this.mi.f(), stVar);
    }

    public void l(boolean z) {
        com.byazt.r.l lVar = this.mi;
        if (lVar != null) {
            lVar.ix(z);
        }
    }

    public void st(FrameLayout frameLayout, String str, boolean z) {
        if (this.iy) {
            return;
        }
        this.iy = true;
        this.sl = frameLayout;
        this.t = str;
        this.re = z;
        if (z) {
            this.mi = new com.byazt.zi.ix(this.m, frameLayout, this.v, this.ek);
        } else {
            this.mi = new com.byazt.zi.st(this.m, frameLayout, this.v, this.ek);
        }
        this.eb = (int) gi();
    }

    public boolean st() {
        com.byazt.r.l lVar = this.mi;
        return (lVar == null || lVar.iy() == null || !this.mi.iy().isCompleted()) ? false : true;
    }

    public void st(boolean z) {
        this.ix = z;
    }

    public void st(long j) {
        this.dm = j;
    }

    public void ix(Map<String, Object> map) {
        com.byazt.r.l lVar = this.mi;
        if (lVar != null) {
            lVar.ix(map);
        }
    }

    public void st(long j, boolean z) {
        com.byazt.r.l lVar = this.mi;
        if (lVar == null || this.l) {
            return;
        }
        if (j != 0) {
            lVar.st(j);
            this.mi.ix(z);
        } else {
            lVar.dm();
        }
    }

    public void ix(long j) {
        this.k = j;
        if (!sl() && v()) {
            this.eb = (int) Math.max(0L, Math.round(gi() - ((this.k + (ez.iy(this.v).re() * 1000.0d)) / 1000.0d)));
        } else {
            this.eb = Math.max(0, (int) (gi() - (this.k / 1000)));
        }
    }

    public void st(Map<String, Object> map) {
        com.byazt.r.l lVar = this.mi;
        if (lVar == null || this.l) {
            return;
        }
        lVar.st(map);
    }

    public void st(st.InterfaceC0200st interfaceC0200st) {
        com.byazt.r.l lVar = this.mi;
        if (lVar instanceof com.byazt.jx.st) {
            ((com.byazt.jx.st) lVar).st(interfaceC0200st);
        }
    }

    public boolean st(long j, boolean z, int i) {
        if (this.mi == null || ez.ek(this.v) == null) {
            return false;
        }
        com.byazt.o.re reVar = this.e;
        if (reVar == null) {
            File file = new File(m.st(this.v.xe()).getRewardFullCacheDir(), ez.dm(this.v));
            if (file.exists() && file.length() > 0) {
                this.st = true;
            }
            reVar = ez.st(1, this.v);
            reVar.setCid(this.v.yj());
            FrameLayout frameLayout = this.sl;
            reVar.setWidth(frameLayout == null ? 100 : frameLayout.getWidth());
            FrameLayout frameLayout2 = this.sl;
            reVar.setHeight(frameLayout2 != null ? frameLayout2.getHeight() : 100);
            reVar.setLogExtra(this.v.oe());
            reVar.setCurrent(j);
            reVar.setQuiet(z);
            if (v.st(this.v)) {
                reVar.setAudio(true);
            }
        }
        return this.mi.st(reVar);
    }

    public void st(boolean z, TTBaseVideoActivity tTBaseVideoActivity) {
        boolean z2;
        long j;
        boolean z3;
        if (z || this.m.s()) {
            return;
        }
        if (l()) {
            com.byazt.jx.ix vr = this.m.an().vr();
            if (vr != null) {
                z2 = vr.k();
                j = vr.eb();
                z3 = vr.re();
            } else {
                z2 = false;
                j = 0;
                z3 = false;
            }
            if (z2) {
                uh();
                st(tTBaseVideoActivity);
            } else {
                st(j, z3);
            }
            ax.st("TTBaseVideoActivity", "resumeOrRestartVideo: continue play");
            return;
        }
        uh();
        st(tTBaseVideoActivity);
        ax.st("TTBaseVideoActivity", "resumeOrRestartVideo: recreate video player & exec play");
    }

    public void st(TTBaseVideoActivity tTBaseVideoActivity) {
        if (!jf() || tTBaseVideoActivity == null) {
            return;
        }
        tTBaseVideoActivity.ix(re(), true);
    }

    public void st(int i) {
        com.byazt.r.l lVar = this.mi;
        if (lVar != null) {
            lVar.st(i);
        }
    }

    public void st(zw zwVar, com.byazt.r.l lVar, com.byazt.o.re reVar) {
        this.v = zwVar;
        this.mi = lVar;
        this.e = reVar;
    }

    public void st(com.byazt.rv.st stVar) {
        this.ek = stVar;
    }

    public void st(float f) {
        if (this.mi.iy() != null) {
            this.mi.iy().setPlaySpeedRatio(f);
        }
    }
}
