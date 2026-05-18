package com.byazt.aji;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Color;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.byazt.hv.vr;
import com.byazt.hv.z;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.pvb.lg;
import com.byazt.qc.SSWebView;
import com.byazt.qw.ix;
import com.byazt.r.l;
import com.byazt.rv.k;
import com.byazt.sr.ThemeStatusBroadcastReceiver;
import com.byazt.tmb.a;
import com.byazt.tmb.au;
import com.byazt.tmb.mp;
import com.byazt.tmb.zw;
import com.byazt.ty.m;
import com.byazt.ty.t;
import com.byazt.zg.UpieImageView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, 2162})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class NativeExpressView extends FrameLayout implements com.byazt.ez.k, com.byazt.ty.dm, com.byazt.ty.ek, com.byazt.sr.st, e, v {
    public static int q = 500;

    /* renamed from: a, reason: collision with root package name */
    public List<com.byazt.ty.m> f3785a;
    public i aa;
    public boolean ab;
    public com.byazt.ty.ix an;
    public com.byazt.ty.k<? extends View> au;
    public FrameLayout ax;
    public m.st b;
    public final AtomicBoolean by;
    public final AtomicBoolean c;
    public iy d;
    public com.byazt.cy.ix dm;
    public com.byazt.ty.t ds;
    public String dw;
    public boolean e;
    public st eb;
    public boolean ek;
    public boolean f;
    public boolean g;
    public View gh;
    public float gi;
    public final Runnable gu;
    public boolean i;
    public int ix;
    public com.byazt.ty.l iy;
    public final AtomicBoolean j;
    public com.byazt.ty.e ja;
    public FrameLayout jf;
    public com.byazt.qw.mi jz;
    public Dialog k;
    public com.byazt.ld.ix l;
    public zw lg;
    public String m;
    public String mi;
    public com.byazt.ut.st mp;
    public com.byazt.bs.l n;
    public com.byazt.ty.re nh;
    public boolean o;
    public dw oj;
    public SparseArray<k.st> oy;
    public com.byazt.rv.st p;
    public com.byazt.ty.lg px;
    public float qj;
    public float qm;
    public final Context re;
    public ThemeStatusBroadcastReceiver rt;
    public com.byazt.qw.re s;
    public l.k sl;
    public volatile com.byazt.ty.ax sp;
    public boolean st;
    public l.InterfaceC0262l t;
    public boolean tf;
    public final Runnable tp;
    public final ViewTreeObserver.OnScrollChangedListener uh;
    public long uj;
    public final com.byazt.zc.eb ut;
    public ExpressVideoView v;
    public FrameLayout vr;
    public float vu;
    public float vz;
    public float wg;
    public au wy;
    public com.byazt.rv.ix x;
    public FrameLayout y;
    public FrameLayout yq;
    public com.byazt.mh.st z;
    public final Runnable zw;

    public NativeExpressView(Context context, zw zwVar, com.byazt.cy.ix ixVar, String str) {
        super(context);
        this.st = true;
        this.ix = 0;
        this.mi = "embeded_ad";
        this.c = new AtomicBoolean(false);
        this.dw = null;
        this.e = false;
        this.f = false;
        this.g = false;
        this.ab = false;
        this.by = new AtomicBoolean(false);
        this.i = false;
        this.j = new AtomicBoolean(false);
        this.uh = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.byazt.aji.NativeExpressView.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                NativeExpressView.this.re(57);
                NativeExpressView nativeExpressView = NativeExpressView.this;
                nativeExpressView.removeCallbacks(nativeExpressView.tp);
                NativeExpressView nativeExpressView2 = NativeExpressView.this;
                nativeExpressView2.postDelayed(nativeExpressView2.tp, 500L);
            }
        };
        this.tp = new Runnable() { // from class: com.byazt.aji.NativeExpressView.3
            @Override // java.lang.Runnable
            public void run() {
                if (!vr.ix(NativeExpressView.this, 0, 5)) {
                    NativeExpressView.this.mi(8);
                } else {
                    NativeExpressView nativeExpressView = NativeExpressView.this;
                    nativeExpressView.mi(nativeExpressView.getVisibility());
                }
            }
        };
        this.zw = new Runnable() { // from class: com.byazt.aji.NativeExpressView.4
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressView.this.mi(0);
            }
        };
        this.gu = new Runnable() { // from class: com.byazt.aji.NativeExpressView.5
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressView.this.mi(8);
            }
        };
        this.oy = new SparseArray<>();
        this.qm = -1.0f;
        this.vz = -1.0f;
        this.wg = -1.0f;
        this.vu = -1.0f;
        this.uj = 0L;
        this.mi = str;
        this.re = context;
        this.lg = zwVar;
        this.ut = new com.byazt.zc.eb(zwVar, str);
        this.dm = ixVar;
        v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ab() {
        com.byazt.mh.st stVar = this.z;
        if (stVar instanceof com.byazt.zc.m) {
            ((com.byazt.zc.m) stVar).ix(this.ds.dm());
        }
        this.z.st();
        this.b.st(this);
        this.b.st();
    }

    private boolean ax() {
        return gi() && a.st(this.lg) == 1;
    }

    private boolean c() {
        com.byazt.cy.ix ixVar = this.dm;
        return ixVar != null && z.k >= 5900 && ixVar.dw();
    }

    private boolean dw() {
        if (TextUtils.equals(this.mi, "rewarded_video") || TextUtils.equals(this.mi, "fullscreen_interstitial_ad")) {
            return this.lg.ye();
        }
        return true;
    }

    private int getRenderThread() {
        if ((gi() && com.byazt.hv.jf.ix().dm(uh.sl(this.lg)) == 4) || (com.byazt.eb.eb.st().sl() & 2) == 2) {
            return 1;
        }
        return a.k(this.lg);
    }

    private boolean gi() {
        return TextUtils.equals(this.mi, "splash_ad") || TextUtils.equals(this.mi, "cache_splash_ad");
    }

    private void i() {
        com.byazt.cy.ix ixVar;
        if (TextUtils.equals(this.mi, "splash_ad") && (ixVar = this.dm) != null && this.qj == ixVar.mi() && this.gi == this.dm.re()) {
            this.qj = tp.k(this.re, this.qj);
            int k = tp.k(this.re);
            if (this.gi < k) {
                this.gi = tp.k(this.re, r0);
            } else {
                this.gi = tp.k(this.re, r1);
            }
        }
    }

    private boolean mp() {
        zw zwVar = this.lg;
        return zwVar != null && zwVar.ds() == 1 && zw.ix(this.lg);
    }

    private void p() {
        try {
            if (this.rt == null) {
                return;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.bytedance.openadsdk.themeTypeChangeReceiver");
            this.re.registerReceiver(this.rt, intentFilter, uh.qj(), null);
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    private void qj() {
        this.ix = a.ix(this.lg);
        if (gi() && a.st(this.lg) == 1) {
            this.ix = 1000;
        }
        com.byazt.ed.st stVar = new com.byazt.ed.st(this.lg, new WeakReference(this));
        int i = this.ix;
        if (i == 3) {
            com.byazt.ty.ix ixVar = new com.byazt.ty.ix(this.re, this.ds, this.rt, this.g, new com.byazt.pl.mi(), this, stVar);
            this.an = ixVar;
            this.f3785a.add(ixVar);
            this.an.st(com.byazt.hv.jf.ix().hn());
        } else if (i == 7) {
            com.byazt.qw.eb ebVar = new com.byazt.qw.eb(this.re, this.lg, (com.byazt.qw.ix) this.ds, this);
            this.ab = ebVar.lg();
            com.byazt.qw.re reVar = new com.byazt.qw.re(this.re, ebVar, this, this.ds);
            this.s = reVar;
            this.f3785a.add(reVar);
        } else if (i == 10) {
            com.byazt.qw.mi miVar = new com.byazt.qw.mi(this.re, this.lg, (com.byazt.qw.ix) this.ds, this);
            this.jz = miVar;
            this.ab = miVar.lg();
            this.s = new com.byazt.qw.re(this.re, this.jz, this, this.ds);
            if (a.st(uh.v(this.lg))) {
                this.jz.st(new com.byazt.pvb.dm() { // from class: com.byazt.aji.NativeExpressView.6
                    @Override // com.byazt.pvb.dm
                    public void ix(lg.st stVar2) {
                    }

                    @Override // com.byazt.pvb.dm
                    public void st(lg.st stVar2) {
                        try {
                            k.st(stVar2.k(), NativeExpressView.this.ds.eb());
                        } catch (Exception unused) {
                        }
                    }
                });
            }
            this.f3785a.add(this.s);
        } else if (i != 1000) {
            dw dwVar = new dw(this.re, this.ds, this.rt, this.z, this.lg, this.px, this);
            this.oj = dwVar;
            com.byazt.ty.e eVar = new com.byazt.ty.e(this.re, this.ds, dwVar, this);
            this.ja = eVar;
            this.f3785a.add(eVar);
        }
        int l = a.l(this.lg);
        if (l > 0 && c() && TextUtils.equals(this.mi, "embeded_ad")) {
            this.f3785a.add(new com.byazt.qw.re(this.re, new com.byazt.wn.l(this.re, this.lg, (com.byazt.qw.ix) this.ds, this), this, this.ds));
        } else {
            boolean z = l == 1;
            this.st = z;
            if (z || this.ix == 1000) {
                com.byazt.ty.re reVar2 = new com.byazt.ty.re(this.re, this.ds, new q(this, this.rt, this.ds));
                this.nh = reVar2;
                this.f3785a.add(reVar2);
            } else if (com.byazt.wn.st.ix(this.lg)) {
                this.f3785a.add(new com.byazt.qw.re(this.re, new com.byazt.wn.l(this.re, this.lg, (com.byazt.qw.ix) this.ds, this), this, this.ds));
            }
        }
        this.b = new com.byazt.ty.sl(this.f3785a, this.px);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void re(int i) {
        if (this.by.get() && this.ut.st()) {
            this.ut.st(vr.ix(this), i);
        }
    }

    private void setDLFactorsCardVisible(boolean z) {
        FrameLayout frameLayout = this.yq;
        if (frameLayout != null) {
            frameLayout.setVisibility(z ? 0 : 8);
        }
    }

    private void t() {
        ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver = new ThemeStatusBroadcastReceiver();
        this.rt = themeStatusBroadcastReceiver;
        themeStatusBroadcastReceiver.st(this);
    }

    private void wy() {
        Dialog dialog = this.k;
        if (dialog != null) {
            dialog.show();
            return;
        }
        com.byazt.ld.ix ixVar = this.l;
        if (ixVar != null) {
            ixVar.st();
        } else {
            TTDelegateActivity.st(getContext(), this.lg);
        }
    }

    private void x() {
        t.st stVar;
        List<mp> r;
        mp mpVar;
        boolean dm = a.dm(this.lg);
        JSONObject jSONObject = null;
        if (!ax()) {
            boolean z = a.ix(this.lg) == 9 || a.ix(this.lg) == 0;
            if (dm) {
                jSONObject = com.byazt.yj.ix.st(this.lg, com.byazt.yj.ix.st(this.gi, this.qj, this.e), com.byazt.yj.ix.st(this.lg), false, this.m, z);
            } else if (!a.m(this.lg)) {
                jSONObject = com.byazt.yj.ix.st(this.gi, this.qj, this.e, this.lg, z);
            } else if (a.re(this.lg) != null && !TextUtils.isEmpty(a.re(this.lg).lg())) {
                jSONObject = com.byazt.gx.m.st(a.re(this.lg).lg(), a.re(this.lg).m(), (com.byazt.gx.l) null);
            }
            if (a.re(this.lg) != null) {
                com.byazt.hv.k.st().st(a.re(this.lg).ix());
            }
            if (a.mi(this.lg) != null) {
                com.byazt.hv.k.st().st(a.mi(this.lg).st());
            }
        }
        this.z = ix(jSONObject);
        if (ax()) {
            this.px = new g();
        } else {
            this.px = new m(this.z, this.mi, this.lg, this.dw);
        }
        boolean dw = dw();
        if (a.m(this.lg) || a.sl(this.lg) || com.byazt.wn.st.ix(this.lg) || c()) {
            ix.st stVar2 = new ix.st();
            stVar2.eb(com.byazt.gx.m.st(this.lg, (View) this, false));
            stVar2.st((com.byazt.pvb.i) this.px);
            stVar2.st(this.gi);
            stVar2.ix(this.qj);
            stVar2.eb(c());
            stVar2.v(1);
            stVar = stVar2;
        } else {
            stVar = new t.st();
        }
        stVar.l(dm);
        if (TextUtils.equals(this.mi, "splash_ad")) {
            stVar.re(com.byazt.nf.m.eb());
        }
        if (a.ix(this.lg) == 3 && com.byazt.agh.st.k(this.lg) && (r = this.lg.r()) != null && !r.isEmpty() && (mpVar = r.get(0)) != null) {
            stVar.lg(mpVar.st());
            stVar.st(new UpieImageView(this.re, com.byazt.agh.st.lg(this.lg), com.byazt.swv.st.st(this.lg), com.byazt.agh.st.m(this.lg)));
        }
        this.ds = stVar.st(this.mi).ix(this.lg.yj()).l(uh.q(this.lg)).k(this.lg.oe()).st(jSONObject).st(this.px).st(com.byazt.hv.jf.ix().st(this.mi, a.ix(this.lg))).ix(dw).ix(this.lg.o()).l(this.lg.hb()).eb(com.byazt.yj.ix.k(this.lg)).st(com.byazt.yj.ix.eb(this.lg)).k(getRenderThread()).eb(this.lg.cz()).re(this.lg.fc()).mi(this.lg.ph()).ix(this.lg.vg()).l(this.lg.pj()).k(this.lg.bh()).lg(this.lg.wd()).dm(this.lg.eu()).mi(this.lg.ht()).dm("https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/csj_assets/").st(com.byazt.hv.dm.iy().eb()).m(this.lg.dm()).k(com.byazt.hv.jf.ix().cb()).st();
    }

    private void z() {
        if (ax()) {
            return;
        }
        p();
    }

    @Override // com.byazt.ty.ek
    public void a_(final int i) {
        this.tf = true;
        if (!this.st) {
            this.px.v();
        }
        this.px.sl();
        com.byazt.ty.lg lgVar = this.px;
        if (lgVar instanceof m) {
            ((m) lgVar).ax();
        }
        if (this.eb != null) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                this.eb.st(this, com.byazt.hv.mi.st(i), i);
            } else {
                com.byazt.hv.q.re().post(new Runnable() { // from class: com.byazt.aji.NativeExpressView.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (NativeExpressView.this.eb != null) {
                            NativeExpressView.this.eb.st(NativeExpressView.this, com.byazt.hv.mi.st(i), i);
                        }
                    }
                });
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        super.addView(view);
    }

    @Override // com.byazt.sr.st
    public void b_(int i) {
        com.byazt.ty.k<? extends View> kVar = this.au;
        if (kVar == null || !(kVar instanceof ax)) {
            return;
        }
        ((ax) kVar).b_(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b1  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r13) {
        /*
            r12 = this;
            com.byazt.rv.st r0 = r12.p
            r1 = 0
            if (r0 == 0) goto L1e
            int r2 = r13.getDeviceId()
            r0.l(r2)
            com.byazt.rv.st r0 = r12.p
            int r2 = r13.getSource()
            r0.ix(r2)
            com.byazt.rv.st r0 = r12.p
            int r2 = r13.getToolType(r1)
            r0.k(r2)
        L1e:
            com.byazt.rv.ix r0 = r12.x
            if (r0 == 0) goto L3b
            int r2 = r13.getDeviceId()
            r0.l(r2)
            com.byazt.rv.ix r0 = r12.x
            int r2 = r13.getSource()
            r0.ix(r2)
            com.byazt.rv.ix r0 = r12.x
            int r2 = r13.getToolType(r1)
            r0.k(r2)
        L3b:
            int r0 = r13.getActionMasked()
            if (r0 == 0) goto L9a
            r1 = 3
            r2 = 1
            if (r0 == r2) goto L4b
            r3 = 2
            if (r0 == r3) goto L4f
            if (r0 == r1) goto L4d
            r1 = -1
        L4b:
            r5 = r1
            goto Lad
        L4d:
            r1 = 4
            goto L4b
        L4f:
            float r0 = r12.wg
            float r1 = r13.getX()
            float r4 = r12.qm
            float r1 = r1 - r4
            float r1 = java.lang.Math.abs(r1)
            float r0 = r0 + r1
            r12.wg = r0
            float r0 = r12.vu
            float r1 = r13.getY()
            float r4 = r12.vz
            float r1 = r1 - r4
            float r1 = java.lang.Math.abs(r1)
            float r0 = r0 + r1
            r12.vu = r0
            float r0 = r13.getX()
            r12.qm = r0
            float r0 = r13.getY()
            r12.vz = r0
            long r0 = java.lang.System.currentTimeMillis()
            long r4 = r12.uj
            long r0 = r0 - r4
            r4 = 200(0xc8, double:9.9E-322)
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 <= 0) goto L98
            float r0 = r12.wg
            r1 = 1090519040(0x41000000, float:8.0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L96
            float r0 = r12.vu
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L98
        L96:
            r5 = r2
            goto Lad
        L98:
            r5 = r3
            goto Lad
        L9a:
            float r0 = r13.getRawX()
            r12.qm = r0
            float r0 = r13.getRawY()
            r12.vz = r0
            long r2 = java.lang.System.currentTimeMillis()
            r12.uj = r2
            goto L4b
        Lad:
            android.util.SparseArray<com.byazt.rv.k$st> r0 = r12.oy
            if (r0 == 0) goto Lcc
            int r1 = r13.getActionMasked()
            com.byazt.rv.k$st r2 = new com.byazt.rv.k$st
            float r3 = r13.getSize()
            double r6 = (double) r3
            float r3 = r13.getPressure()
            double r8 = (double) r3
            long r10 = java.lang.System.currentTimeMillis()
            r4 = r2
            r4.<init>(r5, r6, r8, r10)
            r0.put(r1, r2)
        Lcc:
            boolean r13 = super.dispatchTouchEvent(r13)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.aji.NativeExpressView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public void dm() {
    }

    public void e() {
        if (!com.byazt.hv.jf.ix().kg() || !this.tf) {
            if (com.byazt.hv.jf.ix().hn() && com.byazt.nf.mi.st()) {
                com.byazt.hd.lg.l().post(new Runnable() { // from class: com.byazt.aji.NativeExpressView.8
                    @Override // java.lang.Runnable
                    public void run() {
                        NativeExpressView.this.ab();
                    }
                });
                return;
            } else {
                ab();
                return;
            }
        }
        if (this.eb != null) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                this.eb.st(this, com.byazt.hv.mi.st(-16), -16);
            } else {
                com.byazt.hv.q.re().post(new Runnable() { // from class: com.byazt.aji.NativeExpressView.7
                    @Override // java.lang.Runnable
                    public void run() {
                        if (NativeExpressView.this.eb != null) {
                            NativeExpressView.this.eb.st(NativeExpressView.this, com.byazt.hv.mi.st(-16), -16);
                        }
                    }
                });
            }
        }
    }

    @Override // com.byazt.aji.v
    public void eb() {
    }

    public void ek() {
        com.byazt.ty.k<? extends View> kVar = this.au;
        if (kVar instanceof ax) {
            ((ax) kVar).dm();
        }
        z();
    }

    public void f() {
        try {
            FrameLayout frameLayout = this.ax;
            if (frameLayout == null || frameLayout.getParent() == null) {
                return;
            }
            removeView(this.ax);
        } catch (Throwable unused) {
        }
    }

    public boolean g() {
        com.byazt.ty.k<? extends View> kVar = this.au;
        return kVar != null && kVar.l() == 1;
    }

    public com.byazt.zc.eb getAdShowTime() {
        return this.ut;
    }

    public com.byazt.rv.st getClickCreativeListener() {
        return this.p;
    }

    public com.byazt.rv.ix getClickListener() {
        return this.x;
    }

    public int getDynamicShowType() {
        com.byazt.ty.k<? extends View> kVar = this.au;
        if (kVar != null) {
            return kVar.l();
        }
        return 0;
    }

    public FrameLayout getEasyPlayableLayout() {
        return this.vr;
    }

    public int getExpectExpressHeight() {
        return Float.valueOf(this.qj).intValue();
    }

    public int getExpectExpressWidth() {
        return Float.valueOf(this.gi).intValue();
    }

    public st getExpressInteractionListener() {
        return this.eb;
    }

    public com.byazt.hv.mp getJsObject() {
        dw dwVar = this.oj;
        if (dwVar != null) {
            return dwVar.D_();
        }
        return null;
    }

    public int getRenderEngineCacheType() {
        mi ek;
        com.byazt.ty.k<? extends View> kVar = this.au;
        if (!(kVar instanceof dw) || (ek = ((dw) kVar).ek()) == null) {
            return 0;
        }
        return ek.st();
    }

    public byte getShowDLFactorsEventParams() {
        if (!com.byazt.pq.dm.eb(this.lg)) {
            return (byte) -1;
        }
        boolean k = com.byazt.ln.st.k(this.lg);
        boolean z = this.j.get();
        if (k) {
            if (z) {
                return (byte) 3;
            }
            if (!g()) {
                return (byte) 1;
            }
        } else if (z) {
            return (byte) 2;
        }
        return (byte) 0;
    }

    public com.byazt.qw.mi getUGenV3Render() {
        return this.jz;
    }

    public ViewGroup getVideoContainer() {
        return this.ax;
    }

    public com.byazt.r.l getVideoController() {
        return null;
    }

    public SSWebView getWebView() {
        dw dwVar = this.oj;
        if (dwVar == null) {
            return null;
        }
        return dwVar.st();
    }

    public int ix() {
        return 0;
    }

    public void iy() {
        dw dwVar = this.oj;
        if (dwVar == null || dwVar.mi() == null) {
            return;
        }
        this.oj.eb();
    }

    public void jf() {
        i iVar = this.aa;
        if (iVar != null) {
            iVar.k();
        }
    }

    @Override // com.byazt.aji.v
    public void k() {
    }

    @Override // com.byazt.aji.v
    public int l() {
        return 0;
    }

    public void lg() {
    }

    public void m() {
    }

    public void mi(int i) {
        com.byazt.ty.k<? extends View> kVar = this.au;
        if (kVar == null || !(kVar instanceof ax)) {
            return;
        }
        ((ax) kVar).ix(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.byazt.hd.ax.k("webviewpool", "onAttachedToWindow+++");
        re(51);
        getViewTreeObserver().addOnScrollChangedListener(this.uh);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            com.byazt.mh.st stVar = this.z;
            if (stVar != null) {
                stVar.ix(true);
            }
            getViewTreeObserver().removeOnScrollChangedListener(this.uh);
        } catch (Exception unused) {
        }
        com.byazt.hd.ax.k("webviewpool", "onDetachedFromWindow===");
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        com.byazt.hd.ax.k("webviewpool", "onFinishTemporaryDetach+++");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        iy iyVar;
        return (!c() || (iyVar = this.d) == null) ? super.onInterceptTouchEvent(motionEvent) : iyVar.st(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        re(55);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        com.byazt.hd.ax.k("webviewpool", "onStartTemporaryDetach===");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        iy iyVar;
        return (!c() || (iyVar = this.d) == null) ? super.onTouchEvent(motionEvent) : iyVar.ix(motionEvent);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        re(z ? 53 : 54);
        if (Build.VERSION.SDK_INT < 28) {
            onWindowVisibilityChanged(z ? getVisibility() : 8);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        removeCallbacks(this.gu);
        removeCallbacks(this.zw);
        if (i == 0) {
            postDelayed(this.zw, 50L);
        } else {
            postDelayed(this.gu, 50L);
        }
    }

    public void q() {
        com.byazt.ty.k<? extends View> kVar = this.au;
        if (!(kVar instanceof com.byazt.qw.eb) || (kVar instanceof com.byazt.qw.mi)) {
            return;
        }
        ((com.byazt.qw.eb) kVar).ix();
    }

    public void setBackupListener(com.byazt.ty.l lVar) {
        this.iy = lVar;
        com.byazt.ty.re reVar = this.nh;
        if (reVar != null) {
            reVar.st(lVar);
        }
    }

    public void setClickCreativeListener(com.byazt.rv.st stVar) {
        this.p = stVar;
    }

    public void setClickListener(com.byazt.rv.ix ixVar) {
        this.x = ixVar;
    }

    public void setDislike(com.byazt.ld.ix ixVar) {
        BackupView backupView;
        com.byazt.ty.k<? extends View> kVar = this.au;
        if (kVar != null && (kVar instanceof q) && (backupView = (BackupView) kVar.mi()) != null) {
            backupView.setDislikeInner(ixVar);
        }
        this.l = ixVar;
    }

    public void setDynamicSkipListener(com.byazt.bs.l lVar) {
        this.n = lVar;
    }

    public void setEasyPlayableSender(com.byazt.qe.dm dmVar) {
        ExpressVideoView expressVideoView = this.v;
        if (expressVideoView == null) {
            return;
        }
        expressVideoView.setEasyPlayableEventSender(dmVar);
    }

    public void setExpressInteractionListener(st stVar) {
        this.eb = stVar;
    }

    public void setOuterDislike(Dialog dialog) {
        BackupView backupView;
        com.byazt.ty.k<? extends View> kVar = this.au;
        if (kVar != null && (kVar instanceof q) && (backupView = (BackupView) kVar.mi()) != null) {
            backupView.setDislikeOuter(dialog);
        }
        this.k = dialog;
    }

    public void setPauseFromExpressView(boolean z) {
    }

    @Override // com.byazt.ez.k
    public void setSoundMute(boolean z) {
        this.g = z;
        com.byazt.ty.ix ixVar = this.an;
        if (ixVar != null && ixVar.ix() != null) {
            this.an.ix().setSoundMute(z);
        }
        if (this.au.l() == 7) {
            com.byazt.ty.k<? extends View> kVar = this.au;
            if (kVar instanceof com.byazt.qw.eb) {
                ((com.byazt.ez.k) kVar).setSoundMute(z);
            }
        }
    }

    public void setTimeUpdate(int i) {
    }

    public void setVideoAdInteractionListener(l.InterfaceC0262l interfaceC0262l) {
        this.t = interfaceC0262l;
    }

    public void setVideoAdListener(l.k kVar) {
        this.sl = kVar;
    }

    public void sl() {
        ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver;
        try {
            removeAllViews();
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
            Iterator<com.byazt.ty.m> it = this.f3785a.iterator();
            while (it.hasNext()) {
                it.next().st();
            }
            this.l = null;
            this.k = null;
            this.dm = null;
            this.lg = null;
            this.p = null;
            this.iy = null;
            this.x = null;
            this.sl = null;
            this.t = null;
            this.eb = null;
            Context context = this.re;
            if (context != null && (themeStatusBroadcastReceiver = this.rt) != null) {
                context.unregisterReceiver(themeStatusBroadcastReceiver);
            }
            ExpressVideoView expressVideoView = this.v;
            if (expressVideoView != null) {
                expressVideoView.g();
            }
            this.ut.st(56);
        } catch (Throwable th) {
            com.byazt.hd.ax.l("NativeExpressView", "detach error", th);
        }
    }

    public long st() {
        return 0L;
    }

    public void v() {
        this.jf = new FrameLayout(this.re);
        this.y = new FrameLayout(this.re);
        this.vr = new FrameLayout(this.re);
        addView(this.jf);
        addView(this.y);
        addView(this.vr);
        this.f3785a = new ArrayList();
        com.byazt.cy.ix ixVar = this.dm;
        if (ixVar != null) {
            this.gi = ixVar.dm();
            this.qj = this.dm.lg();
            i();
            this.dw = this.dm.k();
        }
        if (!ax()) {
            setBackgroundColor(0);
            setBackgroundResource(R.color.transparent);
            t();
        }
        x();
        qj();
        com.byazt.ty.e eVar = this.ja;
        if (eVar != null) {
            this.oj = (dw) eVar.ix();
        }
        if (c()) {
            this.d = new iy(this);
        }
    }

    public void dm(int i) {
        this.ds.st(i);
    }

    public void eb(int i) {
    }

    @Override // com.byazt.aji.v
    public void ix(int i) {
    }

    public void k(int i) {
    }

    public void l(int i) {
    }

    public void st(float f) {
    }

    public void mi() {
        if (c() && TextUtils.equals(this.mi, "embeded_ad")) {
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
            com.byazt.su.ix ixVar = new com.byazt.su.ix(this.lg.cb(), com.byazt.on.k.st());
            ixVar.ix("dislike");
            com.byazt.pep.st.st().st(this.re, ixVar, "close_success");
        }
    }

    public void re() {
        com.byazt.bs.l lVar = this.n;
        if (lVar != null) {
            lVar.st();
        }
    }

    public void st(float f, float f2, float f3, float f4, int i) {
    }

    private com.byazt.mh.st ix(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        com.byazt.zc.m mVar = new com.byazt.zc.m(this.mi, this.lg, jSONObject2, jSONObject);
        mVar.st(jSONObject2, "webview_source", (Object) 1);
        return mVar;
    }

    private void k(final zw zwVar) {
        try {
            if (!com.byazt.pq.dm.eb(zwVar)) {
                ix(false);
                return;
            }
            if (!com.byazt.ln.st.k(zwVar)) {
                ix(false);
                return;
            }
            st(this, zwVar);
            if (com.byazt.ln.st.l(zwVar)) {
                com.byazt.tmb.k st = com.byazt.ln.st.st(zwVar);
                if (st == null) {
                    final com.byazt.tmb.eb iv = zwVar.iv();
                    if (iv != null) {
                        com.byazt.nf.mi.st(new com.byazt.id.lg("pl_dlf") { // from class: com.byazt.aji.NativeExpressView.10
                            @Override // java.lang.Runnable
                            public void run() {
                                final com.byazt.tmb.k st2 = com.byazt.hv.jf.st().st(NativeExpressView.this.lg, iv.ix());
                                com.byazt.nf.mi.st((Runnable) new com.byazt.id.lg("pl_udlf") { // from class: com.byazt.aji.NativeExpressView.10.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        com.byazt.tmb.k kVar = st2;
                                        if (kVar == null || !kVar.mi()) {
                                            NativeExpressView.this.ix(false);
                                        } else {
                                            AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                                            NativeExpressView.this.st(zwVar, st2);
                                        }
                                    }
                                });
                            }
                        });
                        return;
                    } else {
                        ix(false);
                        return;
                    }
                }
                if (st.mi()) {
                    st(zwVar, st);
                    return;
                } else {
                    ix(false);
                    return;
                }
            }
            st(zwVar, (com.byazt.tmb.k) null);
        } catch (Exception e) {
            com.byazt.vl.ax.st().st("express_dl", e);
        }
    }

    private float l(zw zwVar) {
        return (com.byazt.pq.dm.k(zwVar) && com.byazt.ln.st.k(zwVar)) ? 56.0f : 0.0f;
    }

    public void st(int i) {
    }

    private void l(zw zwVar, Context context, String str) {
        if (zwVar == null || context == null || TextUtils.isEmpty(str)) {
            return;
        }
        com.byazt.iv.mi.st(context, zwVar, str);
    }

    public void st(int i, String str) {
    }

    @Override // com.byazt.aji.v
    public void st(zw zwVar) {
    }

    private void ix(View view, com.byazt.tmb.x xVar, com.byazt.tmb.m mVar, int i, String str, int i2, int i3) {
        if (zw.eb(this.lg)) {
            return;
        }
        com.byazt.rv.ix ixVar = this.x;
        if (ixVar != null) {
            ixVar.st(xVar);
            ix(((com.byazt.sn.st) this.x.st(com.byazt.sn.st.class)).st(), i3);
            com.byazt.cbt.st stVar = (com.byazt.cbt.st) this.x.st(com.byazt.cbt.st.class);
            st(stVar);
            stVar.ix(str);
            this.x.st(mVar);
            Map<String, Object> st = com.byazt.prg.st.st().st(this.lg.hashCode() + this.lg.kr());
            st.put("convert_tag", xVar.f);
            st(xVar, st);
            this.x.st(view, mVar);
        }
        st stVar2 = this.eb;
        if (stVar2 != null) {
            stVar2.st(this, i2);
        }
    }

    public void st(View view, int i, com.byazt.xf.l lVar, au auVar) {
        this.wy = auVar;
        st(view, i, lVar, -1);
        this.wy = null;
    }

    public void st(View view, int i, com.byazt.xf.l lVar, int i2) {
        com.byazt.tmb.m mVar;
        com.byazt.cbt.st stVar;
        com.byazt.rv.st stVar2;
        com.byazt.rv.ix ixVar;
        if (i == -1 || lVar == null) {
            return;
        }
        com.byazt.tmb.x xVar = (com.byazt.tmb.x) lVar;
        com.byazt.rv.st stVar3 = this.p;
        if (stVar3 != null) {
            stVar3.eb(getDynamicShowType());
        }
        com.byazt.rv.ix ixVar2 = this.x;
        if (ixVar2 != null) {
            ixVar2.eb(getDynamicShowType());
        }
        if (i != 1 || (ixVar = this.x) == null) {
            mVar = null;
            stVar = null;
        } else {
            mVar = ixVar.ix();
            stVar = (com.byazt.cbt.st) this.x.st(com.byazt.cbt.st.class);
            stVar.st(stVar.eb());
        }
        if (i == 2 && (stVar2 = this.p) != null) {
            mVar = stVar2.ix();
            stVar = (com.byazt.cbt.st) this.p.st(com.byazt.cbt.st.class);
            stVar.st(stVar.eb());
        }
        try {
            Object obj = xVar.st().get("click_extra_map");
            if (stVar != null && (obj instanceof Map)) {
                stVar.st((Map<String, Object>) obj);
            }
        } catch (JSONException unused) {
        }
        if (mVar == null) {
            mVar = new com.byazt.tmb.m();
        }
        if (this.wy != null) {
            mVar.ix(this);
        }
        mVar.st(xVar.st);
        mVar.ix(xVar.ix);
        mVar.l(xVar.l);
        mVar.k(xVar.k);
        mVar.ix(xVar.ek);
        mVar.mi(xVar.q);
        mVar.st(com.byazt.tmb.i.k(this.lg, xVar.f));
        mVar.ix(xVar.f);
        mVar.st(xVar.e);
        mVar.ix(getShowDLFactorsEventParams());
        SparseArray<k.st> sparseArray = xVar.iy;
        if (sparseArray == null || sparseArray.size() == 0) {
            sparseArray = this.oy;
        }
        mVar.st(sparseArray);
        JSONObject st = xVar.st();
        mVar.k(st.optBoolean("is_compliant_download"));
        String optString = st.optString("uchain_event_name");
        mVar.l(optString);
        mVar.st(this.i);
        int optInt = st.optInt("convertActionType", Integer.MIN_VALUE);
        if (optInt == 1) {
            if (i == 2) {
                com.byazt.rv.st stVar4 = this.p;
                if (stVar4 != null) {
                    stVar4.l();
                }
            } else {
                com.byazt.rv.ix ixVar3 = this.x;
                if (ixVar3 != null) {
                    ixVar3.l();
                }
            }
        } else if (optInt == 2) {
            if (i == 2) {
                com.byazt.rv.st stVar5 = this.p;
                if (stVar5 != null) {
                    stVar5.k();
                }
            } else {
                com.byazt.rv.ix ixVar4 = this.x;
                if (ixVar4 != null) {
                    ixVar4.k();
                }
            }
        }
        View view2 = view == null ? this : view;
        String str = xVar.v;
        zw zwVar = this.lg;
        int hb = zwVar != null ? zwVar.hb() : 0;
        switch (i) {
            case 1:
                FrameLayout frameLayout = this.ax;
                if (frameLayout != null) {
                    frameLayout.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                }
                ix(view2, xVar, mVar, 0, str, hb, i2);
                break;
            case 2:
                st(view2, xVar, mVar, 0, str, hb, i2);
                break;
            case 3:
                wy();
                break;
            case 4:
                FrameLayout frameLayout2 = this.ax;
                if (frameLayout2 != null) {
                    frameLayout2.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                }
                uh.x(this.lg);
                if ("embeded_ad".equals(this.mi) && mp() && !this.ek && uh.x(this.lg)) {
                    st(view2, xVar, mVar, 0, str, hb, i2);
                    break;
                } else {
                    ix(view2, xVar, mVar, 0, str, hb, i2);
                    break;
                }
                break;
            case 5:
                st(!this.g);
                break;
            case 6:
                re();
                break;
            case 7:
                if (!uh.st(optString, this.lg, this.re)) {
                    com.byazt.iv.mi.st(this.re, this.lg);
                    break;
                }
                break;
            case 8:
                mi();
                break;
            case 9:
                ix(this.lg, this.re, this.mi);
                break;
            case 10:
                st(this.lg, this.re, this.mi);
                break;
            case 12:
                l(this.lg, this.re, this.mi);
                break;
            case 13:
                String optString2 = st.optString("openCommonWebUrl", "");
                String optString3 = st.optString("openCommonWebTitle", "");
                if (!TextUtils.isEmpty(optString2)) {
                    TTDelegateActivity.k(this.re, optString2, optString3);
                    break;
                }
                break;
        }
    }

    public void ix(View view, int i, com.byazt.xf.l lVar, int i2) {
        if (i == -1 || lVar == null) {
            return;
        }
        com.byazt.tmb.x xVar = (com.byazt.tmb.x) lVar;
        com.byazt.tmb.m mVar = new com.byazt.tmb.m();
        mVar.st(xVar.iy);
        mVar.st(xVar.st);
        mVar.ix(xVar.ix);
        mVar.l(xVar.l);
        mVar.k(xVar.k);
        mVar.ix(xVar.ek);
        JSONObject st = xVar.st();
        int optInt = st.optInt("convertActionType", Integer.MIN_VALUE);
        mVar.k(st.optBoolean("is_compliant_download"));
        if (optInt == 1) {
            if (i == 2) {
                this.p.l();
            } else {
                this.x.l();
            }
        } else if (optInt == 2) {
            if (i == 2) {
                this.p.k();
            } else {
                this.x.k();
            }
        }
        View view2 = view == null ? this : view;
        com.byazt.rv.st stVar = this.p;
        if (stVar != null) {
            stVar.eb(getDynamicShowType());
        }
        com.byazt.rv.ix ixVar = this.x;
        if (ixVar != null) {
            ixVar.eb(getDynamicShowType());
        }
        zw zwVar = this.lg;
        int hb = zwVar != null ? zwVar.hb() : 0;
        switch (i) {
            case 1:
                FrameLayout frameLayout = this.ax;
                if (frameLayout != null) {
                    frameLayout.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                }
                st(view2, i2, xVar, mVar, hb);
                break;
            case 2:
                ix(view2, i2, xVar, mVar, hb);
                break;
            case 3:
                wy();
                break;
            case 4:
                FrameLayout frameLayout2 = this.ax;
                if (frameLayout2 != null) {
                    frameLayout2.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                }
                uh.x(this.lg);
                if ("embeded_ad".equals(this.mi) && mp() && !this.ek && uh.x(this.lg)) {
                    ix(view2, i2, xVar, mVar, hb);
                    break;
                } else {
                    st(view2, i2, xVar, mVar, hb);
                    break;
                }
                break;
            case 5:
                st(!this.g);
                break;
            case 6:
                re();
                break;
            case 8:
                mi();
                break;
        }
    }

    public NativeExpressView(boolean z, Context context, zw zwVar, com.byazt.cy.ix ixVar, String str, boolean z2) {
        super(context);
        this.st = true;
        this.ix = 0;
        this.mi = "embeded_ad";
        this.c = new AtomicBoolean(false);
        this.dw = null;
        this.e = false;
        this.f = false;
        this.g = false;
        this.ab = false;
        this.by = new AtomicBoolean(false);
        this.i = false;
        this.j = new AtomicBoolean(false);
        this.uh = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.byazt.aji.NativeExpressView.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                NativeExpressView.this.re(57);
                NativeExpressView nativeExpressView = NativeExpressView.this;
                nativeExpressView.removeCallbacks(nativeExpressView.tp);
                NativeExpressView nativeExpressView2 = NativeExpressView.this;
                nativeExpressView2.postDelayed(nativeExpressView2.tp, 500L);
            }
        };
        this.tp = new Runnable() { // from class: com.byazt.aji.NativeExpressView.3
            @Override // java.lang.Runnable
            public void run() {
                if (!vr.ix(NativeExpressView.this, 0, 5)) {
                    NativeExpressView.this.mi(8);
                } else {
                    NativeExpressView nativeExpressView = NativeExpressView.this;
                    nativeExpressView.mi(nativeExpressView.getVisibility());
                }
            }
        };
        this.zw = new Runnable() { // from class: com.byazt.aji.NativeExpressView.4
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressView.this.mi(0);
            }
        };
        this.gu = new Runnable() { // from class: com.byazt.aji.NativeExpressView.5
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressView.this.mi(8);
            }
        };
        this.oy = new SparseArray<>();
        this.qm = -1.0f;
        this.vz = -1.0f;
        this.wg = -1.0f;
        this.vu = -1.0f;
        this.uj = 0L;
        this.mi = str;
        this.re = context;
        this.lg = zwVar;
        this.ut = new com.byazt.zc.eb(zwVar, str);
        this.dm = ixVar;
        this.e = z;
        this.g = z2;
        v();
    }

    private void ix(View view, int i, com.byazt.tmb.x xVar, com.byazt.tmb.m mVar, int i2) {
        if (zw.eb(this.lg)) {
            return;
        }
        com.byazt.rv.st stVar = this.p;
        if (stVar != null) {
            st(((com.byazt.sn.st) stVar.st(com.byazt.sn.st.class)).st(), i);
            this.p.st(xVar);
            this.p.st(mVar);
            this.p.st(view, mVar);
        }
        st stVar2 = this.eb;
        if (stVar2 != null) {
            stVar2.st(this, i2);
        }
    }

    public NativeExpressView(Context context, zw zwVar, com.byazt.cy.ix ixVar, String str, boolean z) {
        super(context);
        this.st = true;
        this.ix = 0;
        this.mi = "embeded_ad";
        this.c = new AtomicBoolean(false);
        this.dw = null;
        this.e = false;
        this.f = false;
        this.g = false;
        this.ab = false;
        this.by = new AtomicBoolean(false);
        this.i = false;
        this.j = new AtomicBoolean(false);
        this.uh = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.byazt.aji.NativeExpressView.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                NativeExpressView.this.re(57);
                NativeExpressView nativeExpressView = NativeExpressView.this;
                nativeExpressView.removeCallbacks(nativeExpressView.tp);
                NativeExpressView nativeExpressView2 = NativeExpressView.this;
                nativeExpressView2.postDelayed(nativeExpressView2.tp, 500L);
            }
        };
        this.tp = new Runnable() { // from class: com.byazt.aji.NativeExpressView.3
            @Override // java.lang.Runnable
            public void run() {
                if (!vr.ix(NativeExpressView.this, 0, 5)) {
                    NativeExpressView.this.mi(8);
                } else {
                    NativeExpressView nativeExpressView = NativeExpressView.this;
                    nativeExpressView.mi(nativeExpressView.getVisibility());
                }
            }
        };
        this.zw = new Runnable() { // from class: com.byazt.aji.NativeExpressView.4
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressView.this.mi(0);
            }
        };
        this.gu = new Runnable() { // from class: com.byazt.aji.NativeExpressView.5
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressView.this.mi(8);
            }
        };
        this.oy = new SparseArray<>();
        this.qm = -1.0f;
        this.vz = -1.0f;
        this.wg = -1.0f;
        this.vu = -1.0f;
        this.uj = 0L;
        this.mi = str;
        this.re = context;
        this.lg = zwVar;
        this.ut = new com.byazt.zc.eb(zwVar, str);
        this.dm = ixVar;
        this.g = z;
        if (ixVar.g() == 9) {
            this.e = ixVar.ek() == 2;
        }
        v();
    }

    private void ix(com.byazt.sv.l lVar, int i) {
        if (lVar == null) {
            return;
        }
        if (lVar instanceof com.byazt.pq.st) {
            ((com.byazt.pq.st) lVar).dm().ix(i);
        }
        lVar.k(this.j.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(boolean z) {
        com.byazt.hv.mp D_;
        this.j.set(z);
        setDLFactorsCardVisible(z);
        com.byazt.ty.k<? extends View> kVar = this.au;
        if (kVar == null || !(kVar instanceof dw) || (D_ = ((dw) kVar).D_()) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", z);
            D_.ix("isShow7Factors", jSONObject);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    public void ix(com.byazt.ty.k<? extends View> kVar, com.byazt.ty.ax axVar) {
        try {
            this.au = kVar;
            this.sp = axVar;
            if (kVar.l() != 1) {
                View mi = kVar.mi();
                this.gh = mi;
                if (mi.getParent() != null) {
                    ((ViewGroup) this.gh.getParent()).removeView(this.gh);
                }
                this.y.addView(this.gh);
                ViewGroup.LayoutParams layoutParams = this.gh.getLayoutParams();
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    ((FrameLayout.LayoutParams) layoutParams).gravity = 1;
                }
                k(this.lg);
                if (this.aa != null && (kVar instanceof com.byazt.qw.eb) && !(kVar instanceof com.byazt.qw.mi)) {
                    this.aa.st(((com.byazt.qw.eb) kVar).dm());
                    this.aa.st(this);
                }
            }
            com.byazt.ty.lg lgVar = this.px;
            if (lgVar instanceof m) {
                ((m) lgVar).ax();
            }
            if (this.z != null && kVar.l() != 0) {
                this.z.st(kVar.l(), axVar.v(), axVar.m());
            }
            com.byazt.ty.k<? extends View> kVar2 = this.au;
            if ((kVar2 instanceof ek) && ((ek) kVar2).D_() != null) {
                ((ek) this.au).D_().st((v) this);
            }
            if (axVar.ix() == 10 && (axVar instanceof com.byazt.qw.l)) {
                this.mp = ((com.byazt.qw.l) axVar).f();
            }
            st stVar = this.eb;
            if (stVar != null) {
                stVar.st(this, (float) axVar.k(), (float) axVar.eb());
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private void st(View view, com.byazt.tmb.x xVar, com.byazt.tmb.m mVar, int i, String str, int i2, int i3) {
        if (zw.eb(this.lg)) {
            return;
        }
        com.byazt.rv.st stVar = this.p;
        if (stVar != null) {
            stVar.st(xVar);
            ix(((com.byazt.sn.st) this.x.st(com.byazt.sn.st.class)).st(), i3);
            com.byazt.cbt.st stVar2 = (com.byazt.cbt.st) this.p.st(com.byazt.cbt.st.class);
            st(stVar2);
            stVar2.ix(str);
            this.p.st(mVar);
            Map<String, Object> st = com.byazt.prg.st.st().st(this.lg.hashCode() + this.lg.kr());
            st.put("convert_tag", xVar.f);
            st(xVar, st);
            this.p.st(view, mVar);
        }
        st stVar3 = this.eb;
        if (stVar3 != null) {
            stVar3.st(this, i2);
        }
    }

    public NativeExpressView(Context context, zw zwVar, com.byazt.cy.ix ixVar, String str, boolean z, String str2) {
        super(context);
        this.st = true;
        this.ix = 0;
        this.mi = "embeded_ad";
        this.c = new AtomicBoolean(false);
        this.dw = null;
        this.e = false;
        this.f = false;
        this.g = false;
        this.ab = false;
        this.by = new AtomicBoolean(false);
        this.i = false;
        this.j = new AtomicBoolean(false);
        this.uh = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.byazt.aji.NativeExpressView.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                NativeExpressView.this.re(57);
                NativeExpressView nativeExpressView = NativeExpressView.this;
                nativeExpressView.removeCallbacks(nativeExpressView.tp);
                NativeExpressView nativeExpressView2 = NativeExpressView.this;
                nativeExpressView2.postDelayed(nativeExpressView2.tp, 500L);
            }
        };
        this.tp = new Runnable() { // from class: com.byazt.aji.NativeExpressView.3
            @Override // java.lang.Runnable
            public void run() {
                if (!vr.ix(NativeExpressView.this, 0, 5)) {
                    NativeExpressView.this.mi(8);
                } else {
                    NativeExpressView nativeExpressView = NativeExpressView.this;
                    nativeExpressView.mi(nativeExpressView.getVisibility());
                }
            }
        };
        this.zw = new Runnable() { // from class: com.byazt.aji.NativeExpressView.4
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressView.this.mi(0);
            }
        };
        this.gu = new Runnable() { // from class: com.byazt.aji.NativeExpressView.5
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressView.this.mi(8);
            }
        };
        this.oy = new SparseArray<>();
        this.qm = -1.0f;
        this.vz = -1.0f;
        this.wg = -1.0f;
        this.vu = -1.0f;
        this.uj = 0L;
        this.mi = str;
        this.re = context;
        this.lg = zwVar;
        this.ut = new com.byazt.zc.eb(zwVar, str);
        this.m = str2;
        this.dm = ixVar;
        this.g = z;
        if (ixVar.g() == 9) {
            this.e = ixVar.ek() == 2;
        }
        v();
    }

    public void st(com.byazt.tmb.x xVar, Map<String, Object> map) {
        try {
            map.put("live_saas_interaction_type", Integer.valueOf(xVar.st().optInt("live_saas_param_interaction_type", -1)));
        } catch (Exception unused) {
        }
    }

    private void st(com.byazt.cbt.st stVar) {
        au auVar = this.wy;
        if (auVar != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("custom_express_gesture", 1);
            hashMap.put("express_gesture_type", Integer.valueOf(auVar.ix()));
            hashMap.put("express_slide_direction", Integer.valueOf(auVar.k()));
            hashMap.put("express_slide_threshold", Double.valueOf(auVar.l()));
            stVar.st(hashMap);
        }
    }

    private void ix(zw zwVar, Context context, String str) {
        if (zwVar == null || context == null || TextUtils.isEmpty(str)) {
            return;
        }
        com.byazt.iv.mi.ix(zwVar, context, str);
    }

    public void ix(int i, String str) {
        com.byazt.hv.mp D_;
        com.byazt.ty.k<? extends View> kVar = this.au;
        if (kVar == null || !(kVar instanceof dw) || (D_ = ((dw) kVar).D_()) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CrashHianalyticsData.TIME, i);
            jSONObject.put("flag", str);
            D_.ix("onVideoPaused", jSONObject);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    private void st(View view, int i, com.byazt.tmb.x xVar, com.byazt.tmb.m mVar, int i2) {
        if (zw.eb(this.lg)) {
            return;
        }
        com.byazt.rv.ix ixVar = this.x;
        if (ixVar != null) {
            st(((com.byazt.sn.st) ixVar.st(com.byazt.sn.st.class)).st(), i);
            this.x.st(xVar);
            this.x.st(mVar);
            this.x.st(view, mVar);
        }
        st stVar = this.eb;
        if (stVar != null) {
            stVar.st(this, i2);
        }
    }

    public void ix(int i, int i2) {
        com.byazt.ut.st stVar = this.mp;
        if (stVar != null) {
            stVar.st(i, i2);
        }
    }

    private void st(com.byazt.sv.l lVar, int i) {
        if (lVar == null) {
            return;
        }
        if (lVar instanceof com.byazt.pq.st) {
            com.byazt.ewo.l dm = ((com.byazt.pq.st) lVar).dm();
            dm.ix(true);
            dm.st(i);
        }
        lVar.k(this.j.get());
    }

    @Override // com.byazt.aji.e
    public void ix(zw zwVar) {
        if (zwVar != null) {
            k(zwVar);
        }
    }

    @Override // com.byazt.ty.ek
    public void st(final com.byazt.ty.k<? extends View> kVar, final com.byazt.ty.ax axVar) {
        this.tf = true;
        this.by.set(true);
        com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.aji.NativeExpressView.9
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressView.this.ix(kVar, axVar);
            }
        });
    }

    private void st(ViewParent viewParent, zw zwVar) {
        FrameLayout frameLayout = this.yq;
        if (frameLayout != null) {
            removeView(frameLayout);
        }
        FrameLayout frameLayout2 = (FrameLayout) viewParent;
        this.yq = new FrameLayout(frameLayout2.getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.height = tp.l(frameLayout2.getContext(), l(zwVar));
        layoutParams.gravity = 80;
        this.yq.setBackgroundColor(Color.parseColor("#161823"));
        this.yq.setLayoutParams(layoutParams);
        this.y.setPivotX(0.0f);
        this.y.setPivotY(0.0f);
        this.y.setScaleY((this.qj - l(zwVar)) / this.qj);
        addView(this.yq);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(zw zwVar, com.byazt.tmb.k kVar) {
        FrameLayout frameLayout;
        FrameLayout st = com.byazt.pq.dm.st(getContext(), zwVar, kVar);
        if (st != null && (frameLayout = this.yq) != null) {
            frameLayout.removeAllViews();
            this.yq.addView(st);
            ix(true);
            return;
        }
        ix(false);
    }

    public void st(MotionEvent motionEvent) {
        View view = this.gh;
        if (view != null) {
            view.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // com.byazt.ez.k
    public void st(CharSequence charSequence, int i, int i2, boolean z) {
        st(Integer.parseInt(String.valueOf(charSequence)), i, z);
    }

    public void st(int i, int i2, boolean z) {
        int k;
        if (TextUtils.equals(this.mi, "fullscreen_interstitial_ad")) {
            k = (!com.byazt.tmb.z.st(this.lg) || com.byazt.tmb.z.ix(this.lg) <= 0) ? com.byazt.hv.jf.ix().eb(Integer.parseInt(this.dw)) : 0;
        } else if (!TextUtils.equals(this.mi, "rewarded_video")) {
            return;
        } else {
            k = com.byazt.hv.jf.ix().k(Integer.parseInt(this.dw));
        }
        int i3 = (i2 >= k || z) ? 1 : 0;
        int i4 = i2 <= k ? k - i2 : 0;
        com.byazt.ty.ix ixVar = this.an;
        if (ixVar != null && ixVar.ix() != null) {
            this.an.ix().st(String.valueOf(i), i3, i4, z);
        }
        if (this.au.l() == 7 || this.au.l() == 10) {
            com.byazt.ty.k<? extends View> kVar = this.au;
            if (kVar instanceof com.byazt.qw.eb) {
                ((com.byazt.ez.k) kVar).st(String.valueOf(i), i3, i4, z);
            }
        }
    }

    private void st(zw zwVar, Context context, String str) {
        if (zwVar == null || context == null || TextUtils.isEmpty(str)) {
            return;
        }
        com.byazt.iv.mi.l(zwVar, context, str);
    }

    public void st(boolean z) {
        if (this.au.l() == 7) {
            com.byazt.ty.k<? extends View> kVar = this.au;
            if (kVar instanceof com.byazt.qw.eb) {
                ((com.byazt.ez.k) kVar).setSoundMute(z);
            }
        }
    }

    public void st(JSONObject jSONObject) {
        boolean g = com.byazt.hv.jf.ix().g();
        this.o = g;
        if (g && uh.k(this.lg)) {
            this.aa = new i(this.lg, jSONObject, this);
        }
    }
}
