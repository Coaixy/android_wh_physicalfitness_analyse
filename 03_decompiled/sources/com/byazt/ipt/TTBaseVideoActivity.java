package com.byazt.ipt;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import com.byazt.aji.dw;
import com.byazt.ar.BaseThemeActivity;
import com.byazt.cbt.l;
import com.byazt.fv.l;
import com.byazt.fv.st;
import com.byazt.hb.k;
import com.byazt.hb.l;
import com.byazt.hb.re;
import com.byazt.hb.st;
import com.byazt.hd.ab;
import com.byazt.hd.ax;
import com.byazt.hu.SaasAuthRewardDialog;
import com.byazt.hv.i;
import com.byazt.hv.jf;
import com.byazt.hv.mp;
import com.byazt.iv.j;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.jx.st;
import com.byazt.ka.TTProgressBar;
import com.byazt.kd.ix;
import com.byazt.ld.ix;
import com.byazt.nd.st;
import com.byazt.nf.v;
import com.byazt.od.st;
import com.byazt.ps.ix;
import com.byazt.pv.ix;
import com.byazt.qe.eb;
import com.byazt.tmb.ez;
import com.byazt.tmb.gi;
import com.byazt.tmb.ja;
import com.byazt.tmb.jz;
import com.byazt.tmb.lg;
import com.byazt.tmb.m;
import com.byazt.tmb.q;
import com.byazt.tmb.s;
import com.byazt.tmb.t;
import com.byazt.tmb.uj;
import com.byazt.tmb.x;
import com.byazt.tmb.y;
import com.byazt.tmb.z;
import com.byazt.tmb.zw;
import com.byazt.wy.st;
import com.byazt.xb.RewardAuthToastLayout;
import com.byazt.xb.RewardFullBaseLayout;
import com.byazt.zc.st;
import com.byazt.zrg.dm;
import com.byazt.zrg.mi;
import com.byazt.zv.AbstractEndCardFrameLayout;
import com.google.android.exoplayer2.ExoPlayer;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.constant.bf;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

@st(st = {0, 1, 32, 33})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class TTBaseVideoActivity extends BaseThemeActivity implements ab.st, ix {

    /* renamed from: a, reason: collision with root package name */
    public eb f3792a;
    public long aa;
    public AbstractEndCardFrameLayout ab;
    public st.InterfaceC0200st an;
    public final com.byazt.nd.st au;
    public final AtomicBoolean ax;
    public com.byazt.rv.eb b;
    public k by;
    public boolean c;
    public final st.InterfaceC0307st ca;
    public boolean d;
    public final AtomicBoolean dm;
    public final AtomicBoolean ds;
    public int dw;
    public final AtomicBoolean e;
    public final ConcurrentHashMap<Integer, Boolean> eb;
    public final AtomicBoolean ek;
    public com.byazt.nf.st el;
    public long ez;
    public final AtomicBoolean f;
    public final AtomicBoolean g;
    public Double gh;
    public RewardFullBaseLayout gi;
    public String gu;
    public boolean i;
    public long id;
    public final ab ix;
    public final AtomicBoolean iy;
    public l j;
    public com.byazt.bj.ix ja;
    public boolean jf;
    public ix.st jn;
    public int jz;
    public final ConcurrentHashMap<Integer, Boolean> k;
    public final AtomicBoolean l;
    public final AtomicBoolean lg;
    public final AtomicBoolean m;
    public final AtomicBoolean mi;
    public com.byazt.hb.ix mp;
    public long n;
    public com.byazt.qe.st nh;
    public int o;
    public com.byazt.ld.ix oj;
    public st.ix oy;
    public boolean p;
    public final com.byazt.dnq.ix px;
    public final AtomicBoolean q;
    public com.byazt.xb.ix qj;
    public st.InterfaceC0171st qm;
    public final AtomicBoolean re;
    public AtomicBoolean rh;
    public String rt;
    public final com.byazt.fv.st s;
    public final AtomicBoolean sl;
    public final com.byazt.dnq.st sp;
    public final String st;
    public final AtomicBoolean t;
    public com.byazt.rv.ix tf;
    public com.byazt.uy.l tp;
    public TTBaseVideoActivity uh;
    public int uj;
    public final AtomicBoolean v;
    public re vr;
    public int vu;
    public float vz;
    public com.byazt.uy.k w;
    public int wg;
    public com.byazt.hb.eb wy;
    public long x;
    public com.byazt.hb.st y;
    public com.byazt.zrg.st yq;
    public com.byazt.xb.eb z;
    public int zw;

    public TTBaseVideoActivity() {
        this.st = dw() ? "rewarded_video" : "fullscreen_interstitial_ad";
        this.ix = new ab(Looper.getMainLooper(), this);
        this.l = new AtomicBoolean(false);
        this.k = new ConcurrentHashMap<>();
        this.eb = new ConcurrentHashMap<>();
        this.re = new AtomicBoolean(false);
        this.mi = new AtomicBoolean(false);
        this.dm = new AtomicBoolean(false);
        this.ds = new AtomicBoolean(false);
        this.lg = new AtomicBoolean(false);
        this.m = new AtomicBoolean(false);
        this.v = new AtomicBoolean(false);
        this.sl = new AtomicBoolean(false);
        this.t = new AtomicBoolean(false);
        this.ax = new AtomicBoolean(false);
        this.ek = new AtomicBoolean(false);
        this.e = new AtomicBoolean(false);
        this.iy = new AtomicBoolean(false);
        this.f = new AtomicBoolean(false);
        this.q = new AtomicBoolean(false);
        this.g = new AtomicBoolean(false);
        this.dw = -1;
        this.aa = 0L;
        this.n = 0L;
        this.wg = 1;
        this.gh = null;
        this.ez = 0L;
        this.an = new st.InterfaceC0200st() { // from class: com.byazt.ipt.TTBaseVideoActivity.1
            @Override // com.byazt.jx.st.InterfaceC0200st
            public void ix() {
                TTBaseVideoActivity.this.ix.removeMessages(300);
                TTBaseVideoActivity.this.e();
                TTBaseVideoActivity.this.st(false, false);
                TTBaseVideoActivity.this.vr.st(6);
                TTBaseVideoActivity.this.vr.lg();
            }

            @Override // com.byazt.jx.st.InterfaceC0200st
            public void l() {
                eb ebVar = TTBaseVideoActivity.this.f3792a;
                if (ebVar == null || ebVar.st() == null) {
                    return;
                }
                TTBaseVideoActivity.this.f3792a.st().st();
            }

            @Override // com.byazt.jx.st.InterfaceC0200st
            public void st() {
                TTBaseVideoActivity.this.ix.removeMessages(300);
                TTBaseVideoActivity.this.e();
                if (!TTBaseVideoActivity.this.vr.sl()) {
                    re reVar = TTBaseVideoActivity.this.vr;
                    reVar.ix(reVar.z() + 1000);
                }
                if (TTBaseVideoActivity.this.yq.re() && !TTBaseVideoActivity.this.vr.sl()) {
                    TTBaseVideoActivity.this.z.ix(true);
                }
                TTBaseVideoActivity.this.au();
            }

            @Override // com.byazt.jx.st.InterfaceC0200st
            public void st(int i, String str) {
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                if (tTBaseVideoActivity.i) {
                    tTBaseVideoActivity.ix.removeMessages(300);
                    TTBaseVideoActivity.this.t();
                    TTBaseVideoActivity.this.vr.st(5);
                    TTBaseVideoActivity tTBaseVideoActivity2 = TTBaseVideoActivity.this;
                    tTBaseVideoActivity2.ix(tTBaseVideoActivity2.vr.ix());
                }
            }

            @Override // com.byazt.jx.st.InterfaceC0200st
            public void st(long j, long j2) {
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                if (!tTBaseVideoActivity.i && tTBaseVideoActivity.vr.ix()) {
                    TTBaseVideoActivity.this.vr.st((Map<String, Object>) null);
                }
                boolean z = true;
                if (TTBaseVideoActivity.this.mp.vr()) {
                    TTBaseVideoActivity.this.vr.l(true);
                    return;
                }
                TTBaseVideoActivity.this.ix.removeMessages(300);
                if (j != TTBaseVideoActivity.this.vr.z()) {
                    TTBaseVideoActivity.this.e();
                }
                if (TTBaseVideoActivity.this.vr.ix() || j2 == j) {
                    TTBaseVideoActivity.this.vr.ix(j);
                    if (TTBaseVideoActivity.this.el()) {
                        TTBaseVideoActivity tTBaseVideoActivity2 = TTBaseVideoActivity.this;
                        com.byazt.xb.eb ebVar = tTBaseVideoActivity2.z;
                        String valueOf = String.valueOf(tTBaseVideoActivity2.vr.qj());
                        int z2 = (int) (TTBaseVideoActivity.this.vr.z() / 1000);
                        if (j != j2 && !TTBaseVideoActivity.this.vr.wy()) {
                            z = false;
                        }
                        ebVar.st(valueOf, z2, 0, z);
                    }
                    TTBaseVideoActivity.this.l(0);
                    TTBaseVideoActivity.this.rt();
                    TTBaseVideoActivity.this.yq.g();
                }
            }
        };
        this.nh = new com.byazt.qe.st() { // from class: com.byazt.ipt.TTBaseVideoActivity.12
            @Override // com.byazt.aji.v
            public void eb() {
                TTBaseVideoActivity.this.yq.rt().eb();
            }

            @Override // com.byazt.aji.v
            public int ix() {
                return TTBaseVideoActivity.this.yq.rt().ix();
            }

            @Override // com.byazt.aji.v
            public void k() {
                TTBaseVideoActivity.this.yq.rt().k();
            }

            @Override // com.byazt.aji.v
            public int l() {
                return TTBaseVideoActivity.this.yq.rt().l();
            }

            @Override // com.byazt.aji.v
            public void setPauseFromExpressView(boolean z) {
                TTBaseVideoActivity.this.yq.rt().setPauseFromExpressView(z);
            }

            @Override // com.byazt.qe.st
            public void st(ViewGroup viewGroup) {
            }

            @Override // com.byazt.aji.v
            public void ix(int i) {
                TTBaseVideoActivity.this.yq.rt().ix(i);
            }

            @Override // com.byazt.aji.v
            public void k(int i) {
                TTBaseVideoActivity.this.l(i);
            }

            @Override // com.byazt.aji.v
            public void l(int i) {
                TTBaseVideoActivity.this.yq.rt().l(i);
            }

            @Override // com.byazt.aji.v
            public void st(int i) {
                TTBaseVideoActivity.this.yq.rt().st(i);
            }

            @Override // com.byazt.aji.v
            public long st() {
                return TTBaseVideoActivity.this.yq.rt().st();
            }

            @Override // com.byazt.aji.v
            public void st(int i, String str) {
                TTBaseVideoActivity.this.yq.rt().st(i, str);
            }

            @Override // com.byazt.aji.v
            public void st(float f) {
                TTBaseVideoActivity.this.yq.rt().st(f);
            }

            @Override // com.byazt.qe.st
            public void st(View view) {
                TTBaseVideoActivity.this.st(2);
                com.byazt.qe.l.ix(TTBaseVideoActivity.this.ut, (t) gi.mi(TTBaseVideoActivity.this.ut), true, (JSONObject) null);
            }

            @Override // com.byazt.aji.v
            public void st(zw zwVar) {
                TTBaseVideoActivity.this.yq.rt().st(zwVar);
            }

            @Override // com.byazt.qe.st
            public void st(View view, int i, com.byazt.xf.l lVar, uj ujVar) {
                boolean z;
                m mVar;
                if (TTBaseVideoActivity.this.b != null) {
                    if (lVar instanceof x) {
                        x xVar = (x) lVar;
                        mVar = new m();
                        mVar.st(xVar.st);
                        mVar.ix(xVar.ix);
                        mVar.l(xVar.l);
                        mVar.k(xVar.k);
                        mVar.st(xVar.eb);
                        mVar.ix(xVar.re);
                        mVar.ix(xVar.ek);
                        z = xVar.st().optBoolean("isLottieInternalClick", false);
                    } else {
                        mVar = null;
                        z = false;
                    }
                    TTBaseVideoActivity.this.b.st(view, mVar);
                } else {
                    z = false;
                }
                com.byazt.qe.l.st(TTBaseVideoActivity.this.ut, (t) ujVar, false, (JSONObject) null, z);
            }

            @Override // com.byazt.qe.st
            public void st(View view, int i, com.byazt.xf.l lVar, int i2) {
                m mVar;
                if ((i == 1 || i == 2) && (lVar instanceof x)) {
                    x xVar = (x) lVar;
                    mVar = new m();
                    mVar.st(xVar.st);
                    mVar.ix(xVar.ix);
                    mVar.l(xVar.l);
                    mVar.k(xVar.k);
                    mVar.st(xVar.eb);
                    mVar.ix(xVar.re);
                    mVar.ix(xVar.ek);
                } else {
                    mVar = null;
                }
                if (i == 2) {
                    TTBaseVideoActivity.this.b.st(view, mVar);
                }
                if (i == 1) {
                    TTBaseVideoActivity.this.b.st(view, mVar);
                }
            }
        };
        this.ca = new st.InterfaceC0307st() { // from class: com.byazt.ipt.TTBaseVideoActivity.17
            @Override // com.byazt.wy.st.InterfaceC0307st
            public boolean ab() {
                return false;
            }

            @Override // com.byazt.wy.st.InterfaceC0307st
            public com.byazt.wy.st mp() {
                com.byazt.wy.st stVar = new com.byazt.wy.st();
                re reVar = TTBaseVideoActivity.this.vr;
                if (reVar != null) {
                    stVar.mi = reVar.e();
                    stVar.st = TTBaseVideoActivity.this.vr.st();
                    stVar.dm = TTBaseVideoActivity.this.jf;
                }
                return stVar;
            }
        };
        this.s = new com.byazt.fv.ix(new st.InterfaceC0157st() { // from class: com.byazt.ipt.TTBaseVideoActivity.18
            @Override // com.byazt.fv.st.InterfaceC0157st
            public boolean dm() {
                return TTBaseVideoActivity.this.nh();
            }

            @Override // com.byazt.fv.st.InterfaceC0157st
            public int eb() {
                return TTBaseVideoActivity.this.yq.gi();
            }

            @Override // com.byazt.fv.st.InterfaceC0157st
            public TTBaseVideoActivity getActivity() {
                return TTBaseVideoActivity.this.uh;
            }

            @Override // com.byazt.fv.st.InterfaceC0157st
            public boolean ix() {
                return TTBaseVideoActivity.this.dw();
            }

            @Override // com.byazt.fv.st.InterfaceC0157st
            public boolean k() {
                return TTBaseVideoActivity.this.d;
            }

            @Override // com.byazt.fv.st.InterfaceC0157st
            public zw l() {
                return TTBaseVideoActivity.this.ut;
            }

            @Override // com.byazt.fv.st.InterfaceC0157st
            public boolean lg() {
                return TTBaseVideoActivity.this.yq.b();
            }

            @Override // com.byazt.fv.st.InterfaceC0157st
            public void m() {
                com.byazt.zrg.st stVar = TTBaseVideoActivity.this.yq;
                if (stVar instanceof com.byazt.zrg.m) {
                    ((com.byazt.zrg.m) stVar).qm();
                }
            }

            @Override // com.byazt.fv.st.InterfaceC0157st
            public boolean mi() {
                return TTBaseVideoActivity.this.q.get();
            }

            @Override // com.byazt.fv.st.InterfaceC0157st
            public int re() {
                return TTBaseVideoActivity.this.yq.re(true);
            }

            @Override // com.byazt.fv.st.InterfaceC0157st
            public RewardFullBaseLayout st() {
                return TTBaseVideoActivity.this.gi;
            }

            @Override // com.byazt.fv.st.InterfaceC0157st
            public void v() {
                com.byazt.zrg.st stVar = TTBaseVideoActivity.this.yq;
                if (stVar instanceof com.byazt.zrg.m) {
                    ((com.byazt.zrg.m) stVar).vz();
                }
            }

            @Override // com.byazt.fv.st.InterfaceC0157st
            public void st(int i, int i2) {
                if (i == 3) {
                    TTBaseVideoActivity.this.ax(2);
                }
                TTBaseVideoActivity.this.st(i, i2);
            }

            @Override // com.byazt.fv.st.InterfaceC0157st
            public void st(int i) {
                if (i == 3) {
                    TTBaseVideoActivity.this.ek(2);
                }
            }
        });
        com.byazt.dnq.st stVar = new com.byazt.dnq.st() { // from class: com.byazt.ipt.TTBaseVideoActivity.19
            @Override // com.byazt.dnq.st
            public Context getContext() {
                return TTBaseVideoActivity.this.uh;
            }

            @Override // com.byazt.dnq.st
            public void ix() {
                com.byazt.rv.eb ebVar = TTBaseVideoActivity.this.b;
                if (ebVar != null) {
                    ebVar.st(null, new m());
                }
            }

            @Override // com.byazt.dnq.st
            public zw st() {
                return TTBaseVideoActivity.this.ut;
            }
        };
        this.sp = stVar;
        this.px = new com.byazt.dnq.ix(stVar);
        this.au = new com.byazt.nd.ix(new st.InterfaceC0234st() { // from class: com.byazt.ipt.TTBaseVideoActivity.20
            @Override // com.byazt.nd.st.InterfaceC0234st
            public void eb() {
                re reVar = TTBaseVideoActivity.this.vr;
                if (reVar != null) {
                    reVar.mi();
                }
            }

            @Override // com.byazt.nd.st.InterfaceC0234st
            public Activity getActivity() {
                return TTBaseVideoActivity.this.uh;
            }

            @Override // com.byazt.nd.st.InterfaceC0234st
            public String ix() {
                return TTBaseVideoActivity.this.gu;
            }

            @Override // com.byazt.nd.st.InterfaceC0234st
            public void k() {
                TTBaseVideoActivity.this.uh();
            }

            @Override // com.byazt.nd.st.InterfaceC0234st
            public void l() {
                TTBaseVideoActivity.this.finish();
            }

            @Override // com.byazt.nd.st.InterfaceC0234st
            public zw st() {
                return TTBaseVideoActivity.this.ut;
            }

            @Override // com.byazt.nd.st.InterfaceC0234st
            public void st(int i, TTProgressBar tTProgressBar) {
                try {
                    TTBaseVideoActivity.this.gi.st(i, tTProgressBar);
                } catch (Exception unused) {
                }
            }

            @Override // com.byazt.nd.st.InterfaceC0234st
            public void st(boolean z, String str, String str2) {
                if (com.byazt.iv.x.l(TTBaseVideoActivity.this.ut)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("visible", z);
                    jSONObject.put("entrance_text", jz.st(TTBaseVideoActivity.this.ut, str, str2));
                } catch (JSONException e) {
                    ax.st(e);
                }
                TTBaseVideoActivity.this.z.st("showPlayAgainEntrance", jSONObject);
                TTBaseVideoActivity.this.mp.st(jSONObject);
                if (TTBaseVideoActivity.this.mp.vr()) {
                    return;
                }
                TTBaseVideoActivity.this.wy.mi(z);
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                tTBaseVideoActivity.wy.st(jz.st(tTBaseVideoActivity.ut, str, str2));
            }
        });
        this.rh = new AtomicBoolean(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean el() {
        return (this.ut.lx() == 180 && s.iy(this.ut) && v.st(this.ut) && this.z.lg() == 7) ? false : true;
    }

    private boolean ez() {
        ix.st stVar = this.jn;
        return stVar != null && stVar.k();
    }

    private void gh() {
        if (this.mp.vr() || !this.i || s() || !this.yq.px() || this.vr.by()) {
            return;
        }
        com.byazt.zrg.st stVar = this.yq;
        if ((stVar instanceof com.byazt.zrg.l) || (stVar instanceof com.byazt.zrg.m)) {
            return;
        }
        this.ix.removeMessages(300);
        this.ix.sendEmptyMessageDelayed(300, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void id() {
        if (c()) {
            gh();
            this.vr.st(false, this);
        }
    }

    private void jn() {
        final View view;
        try {
            view = getWindow().getDecorView();
        } catch (Throwable unused) {
            view = null;
        }
        if (view == null) {
            return;
        }
        view.post(new Runnable() { // from class: com.byazt.ipt.TTBaseVideoActivity.13
            @Override // java.lang.Runnable
            public void run() {
                try {
                    view.findViewById(R.id.statusBarBackground).setVisibility(8);
                } catch (Exception unused2) {
                }
            }
        });
        view.postDelayed(new Runnable() { // from class: com.byazt.ipt.TTBaseVideoActivity.14
            @Override // java.lang.Runnable
            public void run() {
                try {
                    view.findViewById(R.id.statusBarBackground).setVisibility(8);
                } catch (Exception unused2) {
                }
            }
        }, 300L);
    }

    private boolean n() {
        if (this.ut != null && com.byazt.qd.ix.st().ix(this.ut)) {
            String kj = this.ut.kj();
            if (TextUtils.isEmpty(kj)) {
                return false;
            }
            try {
                return new JSONObject(kj).optInt("saas_play_time_type") == 1;
            } catch (JSONException e) {
                ax.ix("TTBaseVideoActivity", e);
            }
        }
        return false;
    }

    private void oy() {
        com.byazt.zrg.st st = com.byazt.zrg.k.st(this.uh, this.ut);
        this.yq = st;
        if (st == null) {
            ax.k("TTBaseVideoActivity", "initAdType failed , finish activity");
            finish();
            return;
        }
        st.getClass();
        if (!y.ix(dw(), this.ut, true)) {
            this.jf = this.ut.er() == 1;
        }
        this.yq.st(this.wy, this.vr, this.mp, this.by, this.y);
        com.byazt.uy.l lVar = new com.byazt.uy.l(dw(), this.ut, this.vr, this.yq);
        this.tp = lVar;
        lVar.ix(this.o);
        this.yq.st(this.st, this.jf, dw(), this.tp);
        this.yq.dm();
    }

    private void qm() {
        zw zwVar = this.ut;
        if (zwVar == null || this.gi == null) {
            return;
        }
        String kj = zwVar.kj();
        if (TextUtils.isEmpty(kj)) {
            return;
        }
        try {
            int optInt = new JSONObject(kj).optInt("auth_reward_gold");
            if (optInt > 0) {
                this.gi.addView(new RewardAuthToastLayout(this.uh, optInt));
            }
        } catch (JSONException e) {
            ax.ix("TTBaseVideoActivity", e);
        }
    }

    private void tf() {
        this.gi = new RewardFullBaseLayout(this.uh);
        this.wy = new com.byazt.hb.eb(this.uh);
        this.mp = new com.byazt.hb.ix(this.uh);
        this.y = new com.byazt.hb.st(this.uh);
        this.vr = new re(this.uh);
        this.by = new k(this.uh);
        this.j = new l(this.uh);
    }

    private void uj() {
        final View view;
        zw zwVar = this.ut;
        if (zwVar == null || !zwVar.mi()) {
            final int i = jf.ix().to();
            try {
                requestWindowFeature(1);
                getWindow().addFlags(16777216);
                getWindow().addFlags(128);
                jf.st(this.uh);
                if (!this.yq.gu()) {
                    getWindow().addFlags(1024);
                    if (i == 1) {
                        if (Build.VERSION.SDK_INT >= 30) {
                            getWindow().setDecorFitsSystemWindows(true);
                        }
                        getWindow().getDecorView().setFitsSystemWindows(true);
                    }
                }
            } catch (Throwable unused) {
            }
            if (i == 1) {
                return;
            }
            try {
                view = getWindow().getDecorView();
            } catch (Throwable unused2) {
                view = null;
            }
            if (view == null) {
                return;
            }
            view.post(new Runnable() { // from class: com.byazt.ipt.TTBaseVideoActivity.10
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (tp.ix() && TTBaseVideoActivity.this.wg == 1 && TTBaseVideoActivity.this.uh.getResources().getConfiguration().orientation == 1) {
                            int height = TTBaseVideoActivity.this.getWindow().getDecorView().getHeight();
                            if (i == 1) {
                                Rect rect = new Rect();
                                TTBaseVideoActivity.this.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
                                height = rect.bottom - rect.top;
                            }
                            if (Math.abs(tp.lg((Context) TTBaseVideoActivity.this.uh) - height) == 0 && view.isAttachedToWindow()) {
                                View view2 = view;
                                view2.setPadding(view2.getPaddingLeft(), (int) (view.getPaddingTop() + tp.v((Context) TTBaseVideoActivity.this.uh)), view.getPaddingRight(), view.getPaddingBottom());
                            }
                        }
                    } catch (Throwable unused3) {
                    }
                }
            });
        }
    }

    private void vu() {
        JSONObject jSONObject = new JSONObject();
        try {
            com.byazt.zrg.st stVar = this.yq;
            if (stVar != null) {
                jSONObject.put("reward_full_scene_type", stVar.ab());
            }
        } catch (Exception unused) {
        }
        com.byazt.vl.ax.st().st(this.ut, "stats_reward_full_destroy", jSONObject);
        com.byazt.pv.k.l = false;
        com.byazt.pv.k.ix = 0;
        com.byazt.pv.k.st = 0;
        com.byazt.pv.k.k = false;
        this.ix.removeCallbacksAndMessages(null);
        this.vr.x();
        this.y.re();
        this.mp.mi();
        eb ebVar = this.f3792a;
        if (ebVar != null) {
            ebVar.ix();
        }
        l(true);
        gi();
        st("recycleRes", (Bundle) null);
        zw zwVar = this.ut;
        if (zwVar != null) {
            i.st(zwVar.db());
            j.ix(this.ut.dm());
        }
    }

    private void vz() {
        com.byazt.zc.k.st(this.ut, getClass().getName());
        this.zw = uh.sl(this.ut);
        this.vz = this.ut.po();
        this.wg = this.ut.br();
        s.st(this.ut, false);
        s.ix(this.ut, false);
        com.byazt.pv.k.l = false;
        com.byazt.pv.k.ix = 0;
        com.byazt.pv.k.st = 0;
        com.byazt.pv.k.k = false;
    }

    private void w() {
        if (q.k(this.ut)) {
            this.vr.j();
            return;
        }
        sl();
        if (s.iy(this.ut) || this.yq.dm(false)) {
            oj();
        } else {
            l(0);
            this.wy.st(false, null, null, true, true);
        }
        if (s.mi(this.ut) && this.vr.g() >= s.m(this.ut)) {
            l(2);
        }
        this.yq.y();
    }

    private boolean wg() {
        com.byazt.zrg.st stVar = this.yq;
        if (stVar instanceof com.byazt.zrg.m) {
            return true;
        }
        return stVar instanceof com.byazt.zrg.l;
    }

    public re a() {
        return this.vr;
    }

    public boolean aa() {
        return this.m.get();
    }

    public String ab() {
        return "";
    }

    public com.byazt.zrg.st an() {
        return this.yq;
    }

    public void au() {
        if (!this.vr.wy() && !this.vr.sl()) {
            w();
        }
        re(1);
    }

    public boolean b() {
        return this.by.k() || this.mp.vr() || !s.l(this.ut, this.yq.mi());
    }

    public ab by() {
        return this.ix;
    }

    public void d() {
        this.yq.a();
    }

    public void dm(int i) {
    }

    public void ds() {
        this.s.ix(false);
    }

    public abstract boolean dw();

    @Override // android.app.Activity
    public void finish() {
        Map<String, Object> zw = zw();
        com.byazt.hb.ix ixVar = this.mp;
        if (ixVar != null) {
            ixVar.st(zw);
            this.mp.eb();
        }
        com.byazt.zrg.st stVar = this.yq;
        if (stVar != null) {
            stVar.ix(zw);
        }
        com.byazt.zc.k.re(this.ut, this.st, "click_close", zw);
        gi();
        super.finish();
    }

    public abstract void gi();

    public Double gu() {
        return this.gh;
    }

    public int j() {
        return Math.max(this.yq.jz() - (((int) (this.vr.z() / 1000)) + this.yq.oj()), 0);
    }

    public l ja() {
        return this.j;
    }

    public void jz() {
        if (this.sl.getAndSet(true)) {
            return;
        }
        re(3);
    }

    public void k(int i) {
    }

    public void l(int i) {
    }

    public abstract void l(boolean z);

    public String mp() {
        return "";
    }

    public boolean nh() {
        return this.k.containsKey(0);
    }

    public void o() {
        this.s.st(this.gi);
    }

    public void oj() {
        if (this.v.getAndSet(true)) {
            return;
        }
        re(1);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        tp.ix((Activity) this.uh);
        try {
            getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.byazt.ipt.TTBaseVideoActivity.9
                @Override // android.view.View.OnSystemUiVisibilityChangeListener
                public void onSystemUiVisibilityChange(int i) {
                    if (i == 0) {
                        com.byazt.bj.ix ixVar = TTBaseVideoActivity.this.ja;
                        if (ixVar != null) {
                            ixVar.st();
                        }
                        try {
                            if (TTBaseVideoActivity.this.isFinishing()) {
                                return;
                            }
                            if (TTBaseVideoActivity.this.wg == 2) {
                                TTBaseVideoActivity.this.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.byazt.ipt.TTBaseVideoActivity.9.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        tp.st((Activity) TTBaseVideoActivity.this.uh);
                                    }
                                }, 2500L);
                            } else {
                                TTBaseVideoActivity.this.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.byazt.ipt.TTBaseVideoActivity.9.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        tp.ix((Activity) TTBaseVideoActivity.this.uh);
                                    }
                                }, 500L);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        zw zwVar = this.ut;
        if (zwVar == null) {
            return;
        }
        if (zw.l(zwVar) || this.ut.lu() == 1 || (this.yq instanceof dm)) {
            this.mp.e();
        }
        com.byazt.bj.ix ixVar = this.ja;
        if ((ixVar == null || !ixVar.ix(this.uh, this.ut)) && q.t(this.ut)) {
            m();
        }
    }

    @Override // com.byazt.ar.BaseThemeActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.uh = this;
        tf();
        st(getIntent());
        ix(bundle);
        ix(getIntent());
        if (st(bundle)) {
            vz();
            oy();
            uj();
            lg();
            this.yq.st(this.vu, this.uj);
            setContentView(this.gi);
            k();
            this.yq.ix();
            com.byazt.xb.eb ebVar = this.z;
            if (ebVar != null) {
                ebVar.st(this.ca);
            }
            if (n()) {
                this.w = new com.byazt.uy.k();
            }
            SaasAuthRewardDialog saasAuthRewardDialog = (SaasAuthRewardDialog) findViewById(2114387968);
            if (saasAuthRewardDialog != null) {
                saasAuthRewardDialog.st(this.ut, this.st, dw() ? 7 : 5);
            }
            if (y.ix(dw(), this.ut, true)) {
                y().getSceneFrameContainer().post(new Runnable() { // from class: com.byazt.ipt.TTBaseVideoActivity.21
                    @Override // java.lang.Runnable
                    public void run() {
                        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, TTBaseVideoActivity.this.y().getSceneFrameContainer().getHeight(), 0.0f);
                        translateAnimation.setDuration(300L);
                        translateAnimation.setFillAfter(true);
                        TTBaseVideoActivity.this.y().getSceneFrameContainer().startAnimation(translateAnimation);
                    }
                });
            }
        }
    }

    @Override // com.byazt.ar.BaseThemeActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.byazt.zrg.st stVar = this.yq;
        if (stVar != null) {
            stVar.ek();
        }
        if (!wg()) {
            this.j.eb().st(16);
        }
        com.byazt.ld.ix ixVar = this.oj;
        if (ixVar != null) {
            ixVar.ix();
        }
        vu();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        com.byazt.bj.ix ixVar = this.ja;
        if (ixVar != null) {
            ixVar.st(i);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.aa > 0) {
            this.n += System.currentTimeMillis() - this.aa;
            this.aa = 0L;
        }
        if (this.px.l()) {
            Bundle bundle = new Bundle();
            bundle.putLong("foreground_time", this.n);
            com.byazt.dnq.l.st().st(this.zw, bundle);
        }
        uh();
        this.i = false;
        com.byazt.zrg.st stVar = this.yq;
        if (stVar != null) {
            stVar.ax();
        }
        this.y.eb();
        this.mp.eb();
        com.byazt.uy.k kVar = this.w;
        if (kVar != null) {
            kVar.l();
        }
        this.ix.removeMessages(1300);
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        if (dw() && this.au.ix()) {
            ix();
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        Bundle st;
        super.onResume();
        this.aa = System.currentTimeMillis();
        if (this.s.eb()) {
            ix();
            return;
        }
        if (this.px.k() && (st = com.byazt.dnq.l.st().st(this.zw)) != null) {
            st(Math.round((st.getLong("foreground_time", 0L) / 1000) * s.dw(this.ut)), true);
            com.byazt.dnq.l.st().ix(this.zw);
            this.px.ix(false);
        }
        com.byazt.uy.k kVar = this.w;
        if (kVar != null) {
            kVar.k();
            int st2 = (int) this.w.st(TimeUnit.SECONDS);
            st(st2, false);
            this.w.eb();
            if (this.z != null && !s.iy(this.ut)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(CrashHianalyticsData.TIME, st2);
                } catch (JSONException e) {
                    ax.st(e);
                }
                this.z.st("reduceTime", jSONObject);
            }
        }
        this.i = true;
        this.mp.l();
        this.y.k();
        com.byazt.zrg.st stVar = this.yq;
        if (stVar != null) {
            stVar.ix(this.k.containsKey(0));
            tp();
            this.by.st();
            jn();
        }
        com.byazt.fv.k kVar2 = new com.byazt.fv.k();
        kVar2.st = y.st(dw()) > 0;
        kVar2.ix = y.st(dw());
        st(1, kVar2);
        this.ix.sendEmptyMessageDelayed(1300, this.tp.lg());
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            bundle.putString("multi_process_key", this.gu);
            bundle.putBoolean("is_preload", this.p);
            bundle.putLong("object_create_ts", this.x);
            bundle.putBoolean("is_adm", this.c);
            bundle.putInt("key_video_cache_callback", this.dw);
            bundle.putLong("video_current", this.vr.e());
            bundle.putBoolean(bf.j, this.jf);
            bundle.putString("rit_scene", this.rt);
            Double d = this.gh;
            bundle.putString("_client_bidding_aution_price", d == null ? "" : String.valueOf(d));
        } catch (Throwable unused) {
        }
        super.onSaveInstanceState(bundle);
    }

    public void onSkipBorderClick(View view) {
        this.yq.st(view);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        this.mp.t();
        com.byazt.nf.st stVar = this.el;
        if (stVar != null) {
            stVar.st();
        }
        com.byazt.yg.l.st().st(this, this.ut, this.jf);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        com.byazt.zrg.st stVar = this.yq;
        if (stVar != null) {
            stVar.l(this.re.get());
        }
        this.mp.re();
        com.byazt.nf.st stVar2 = this.el;
        if (stVar2 != null) {
            stVar2.ix();
        }
        com.byazt.yg.l.st().ix((Context) this, this.ut, false);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (wg()) {
            return;
        }
        this.j.eb().st(1.0f, z ? 12 : 13);
    }

    public void px() {
        this.q.set(true);
    }

    public boolean qj() {
        return false;
    }

    public void rt() {
    }

    public boolean s() {
        com.byazt.zrg.st stVar = this.yq;
        return (stVar != null && stVar.oy()) || !this.eb.isEmpty();
    }

    public void sp() {
        this.wy.re();
    }

    public String st() {
        return null;
    }

    public abstract void st(String str, Bundle bundle);

    public void tp() {
        ek(0);
    }

    public void uh() {
        ax(0);
    }

    public void ut() {
        this.by.ix();
    }

    public void vr() {
        boolean z = !this.jf;
        this.jf = z;
        this.yq.eb(z);
    }

    public String wy() {
        return "";
    }

    public RewardFullBaseLayout y() {
        return this.gi;
    }

    public void yq() {
        this.ix.removeMessages(600);
    }

    public int z() {
        return 0;
    }

    public Map<String, Object> zw() {
        return st(this.ut);
    }

    public void ax() {
        if (this.m.get() || this.dm.getAndSet(true)) {
            return;
        }
        st("onSkippedVideo", (Bundle) null);
    }

    public boolean c() {
        if (x() || this.vr.by()) {
            return false;
        }
        com.byazt.zrg.st stVar = this.yq;
        if ((stVar != null && !stVar.px()) || this.by.k() || this.mp.vr()) {
            return false;
        }
        if (this.vr.i()) {
            if ((!this.vr.l() && !this.vr.ix()) || this.vr.ix()) {
                return false;
            }
            this.vr.l();
        }
        return true;
    }

    public void e() {
        this.ix.removeMessages(400);
    }

    public void eb() {
        com.byazt.hb.ix ixVar;
        JSONObject jSONObject = new JSONObject();
        try {
            com.byazt.zrg.st stVar = this.yq;
            if (stVar != null) {
                jSONObject.put("reward_full_scene_type", stVar.ab());
            }
        } catch (Exception unused) {
        }
        com.byazt.vl.ax.st().st(this.ut, "stats_reward_full_show_endcard", jSONObject);
        if (isDestroyed() || isFinishing() || (ixVar = this.mp) == null || ixVar.vr()) {
            return;
        }
        if (!q.k(this.ut)) {
            this.mp.k(true);
        }
        this.yq.x();
        if (this.yq instanceof com.byazt.zrg.m) {
            this.s.ix(true);
            this.s.re();
        }
        if (!(this.yq instanceof mi) || !this.mp.g() || (this.yq instanceof dm)) {
            this.mp.i();
        }
        this.wy.st(true);
        this.by.st(this.jf);
        this.mp.sl();
        if ((this.yq instanceof mi) && this.mp.z()) {
            this.mp.lg();
            return;
        }
        this.wy.st(2);
        com.byazt.ld.ix ixVar2 = this.oj;
        if (ixVar2 != null) {
            ixVar2.ix();
        }
        ix.st stVar2 = this.jn;
        if (stVar2 != null) {
            stVar2.eb();
        }
        com.byazt.xb.ix ixVar3 = this.qj;
        if (ixVar3 != null) {
            ixVar3.eb(8);
        }
        this.mp.l(false);
        if (!this.mp.iy()) {
            if (!ez.v(this.ut)) {
                this.mp.st(false, 408, "end_card_timeout");
            }
            this.mp.eb(true);
            this.vr.dm();
            return;
        }
        if (!ez.v(this.ut) && !com.byazt.iv.x.ix(this.ut)) {
            this.mp.st(true, 0, (String) null);
        }
        this.mp.ax();
        this.ix.sendEmptyMessageDelayed(500, 100L);
    }

    public void ek() {
        this.ix.removeMessages(700);
        this.ix.removeMessages(600);
    }

    public void f() {
        eb();
    }

    public void g() {
        com.byazt.xb.eb ebVar;
        if (this.f3792a == null || (ebVar = this.z) == null || ebVar.t() == null) {
            return;
        }
        this.z.t().setEasyPlayableSender(this.f3792a.st());
        this.f3792a.st(y().getEasyPlayableContainer(), null);
    }

    public void i() {
        this.wy.st(1);
        if (!s.iy(this.ut)) {
            this.wy.st(false, null, null, true, true);
        }
        this.wy.st(true);
        this.wy.eb(true);
        this.wy.re(false);
        this.wy.ix(this.ut.ye());
        this.by.st(this.jf, this.k.containsKey(0));
        this.ix.sendEmptyMessage(1200);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(CommonConstant.ReqAccessTokenParam.STATE_LABEL, 1);
            this.z.st("playableStateChange", jSONObject);
        } catch (Exception e) {
            ax.st(e);
        }
    }

    public void ix() {
        finish();
    }

    public void iy() {
        this.vr.m();
    }

    public boolean jf() {
        com.byazt.ld.ix ixVar = this.oj;
        if (ixVar != null) {
            return ixVar.l();
        }
        return false;
    }

    public void lg() {
        float[] st = com.byazt.uy.ix.st(this.uh.getApplicationContext(), this.vz, this.wg);
        float f = st[0];
        float f2 = st[1];
        if (this.vz == 100.0f) {
            this.vu = (int) f;
            this.uj = (int) f2;
            return;
        }
        int[] st2 = com.byazt.uy.ix.st(this.uh.getApplicationContext(), this.vz, this.ut.qe(), this.wg);
        int i = st2[0];
        int i2 = st2[1];
        int i3 = st2[2];
        int i4 = st2[3];
        float f3 = i;
        float f4 = i3;
        this.vu = (int) ((f - f3) - f4);
        float f5 = i2;
        float f6 = i4;
        this.uj = (int) ((f2 - f5) - f6);
        if (!z.st(this.ut) || com.byazt.lw.k.st(String.valueOf(this.zw))) {
            try {
                this.gi.st(tp.l(this.uh, f3), tp.l(this.uh, f5), tp.l(this.uh, f4), tp.l(this.uh, f6));
            } catch (Throwable unused) {
            }
        }
    }

    public void m() {
        if (this.mp.ek()) {
            this.mp.e();
            return;
        }
        if (!this.mp.dw() && !com.byazt.gx.m.eb(this.ut) && !com.byazt.gx.m.k(this.ut)) {
            ix();
            return;
        }
        com.byazt.ps.m mVar = new com.byazt.ps.m() { // from class: com.byazt.ipt.TTBaseVideoActivity.5
            @Override // com.byazt.ps.m
            public void ix() {
                if (q.t(TTBaseVideoActivity.this.ut)) {
                    new st.C0327st().eb(TTBaseVideoActivity.this.ut.yj()).st("rewarded_video").ix("popup_cancel").k(TTBaseVideoActivity.this.ut.oe()).st((com.byazt.ao.st) null);
                    TTBaseVideoActivity.this.ax();
                    TTBaseVideoActivity.this.ix();
                }
            }

            @Override // com.byazt.ps.m
            public void st() {
                if (q.t(TTBaseVideoActivity.this.ut)) {
                    new st.C0327st().eb(TTBaseVideoActivity.this.ut.yj()).st("rewarded_video").ix("popup_play").k(TTBaseVideoActivity.this.ut.oe()).st((com.byazt.ao.st) null);
                    if (com.byazt.gx.m.eb(TTBaseVideoActivity.this.ut) || com.byazt.gx.m.k(TTBaseVideoActivity.this.ut)) {
                        return;
                    }
                    TTBaseVideoActivity.this.ix("onClickModalCallback");
                }
            }
        };
        if (com.byazt.gx.m.eb(this.ut) || com.byazt.gx.m.k(this.ut)) {
            st(mVar);
        } else {
            ix(mVar);
        }
    }

    public void mi() {
        com.byazt.rv.eb ebVar = new com.byazt.rv.eb(this.uh, this.ut, this.st, dw() ? 7 : 5) { // from class: com.byazt.ipt.TTBaseVideoActivity.22
            @Override // com.byazt.rv.eb, com.byazt.rv.ix, com.byazt.rv.k
            public void st(View view, m mVar) {
                if (TTBaseVideoActivity.this.ut != null && TTBaseVideoActivity.this.ut.br() == 1 && TTBaseVideoActivity.this.z != null) {
                    if (mVar == null) {
                        mVar = new m();
                    }
                    mVar.ix(TTBaseVideoActivity.this.z.re() ? TTBaseVideoActivity.this.z.m() : (byte) 0);
                }
                super.st(view, mVar);
                com.byazt.hmp.ix ixVar = (com.byazt.hmp.ix) this.dm.st(com.byazt.hmp.ix.class);
                if (ixVar == null || !ixVar.ix(view)) {
                    return;
                }
                TTBaseVideoActivity.this.st(2);
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                tTBaseVideoActivity.y.st(view, tTBaseVideoActivity.qm, mVar);
            }
        };
        this.b = ebVar;
        if (this.vz != 100.0f) {
            ((com.byazt.sn.st) ebVar.st(com.byazt.sn.st.class)).st(this.ca);
        }
        st((com.byazt.cbt.l) this.b.st(com.byazt.cbt.l.class));
        this.b.st(this.qj.t());
        ((com.byazt.cbt.st) this.b.st(com.byazt.cbt.st.class)).st(zw());
        com.byazt.rv.ix ixVar = new com.byazt.rv.ix(this.uh, this.ut, this.st, dw() ? 7 : 5) { // from class: com.byazt.ipt.TTBaseVideoActivity.23
            @Override // com.byazt.rv.ix, com.byazt.rv.k
            public void st(View view, m mVar) {
                TTBaseVideoActivity.this.j.st(view, mVar);
            }
        };
        this.tf = ixVar;
        st((com.byazt.cbt.l) ixVar.st(com.byazt.cbt.l.class));
        this.qm = new st.InterfaceC0171st() { // from class: com.byazt.ipt.TTBaseVideoActivity.2
            @Override // com.byazt.hb.st.InterfaceC0171st
            public void st(String str, JSONObject jSONObject) {
                TTBaseVideoActivity.this.j.st(str, jSONObject);
            }

            @Override // com.byazt.hb.st.InterfaceC0171st
            public void st(View view, m mVar) {
                TTBaseVideoActivity.this.j.st(view, mVar);
            }
        };
        this.oy = new st.ix() { // from class: com.byazt.ipt.TTBaseVideoActivity.3
            @Override // com.byazt.hb.st.ix
            public void ix(boolean z, long j, long j2, String str, String str2) {
                if (z) {
                    TTBaseVideoActivity.this.mp.st(j2, j, 2);
                }
                TTBaseVideoActivity.this.st("下载暂停");
            }

            @Override // com.byazt.hb.st.ix
            public void l(boolean z, long j, long j2, String str, String str2) {
                if (z) {
                    TTBaseVideoActivity.this.mp.st(j2, j, 4);
                }
                TTBaseVideoActivity.this.st("下载失败");
            }

            @Override // com.byazt.hb.st.ix
            public void st(boolean z) {
                if (z) {
                    TTBaseVideoActivity.this.mp.st(1, 0);
                }
                TTBaseVideoActivity.this.st("点击开始下载");
            }

            @Override // com.byazt.hb.st.ix
            public void st(boolean z, long j, long j2, String str, String str2) {
                if (z) {
                    TTBaseVideoActivity.this.mp.st(j2, j, 3);
                }
                if (j > 0) {
                    int i = (int) ((j2 * 100) / j);
                    TTBaseVideoActivity.this.st("已下载" + i + "%");
                }
            }

            @Override // com.byazt.hb.st.ix
            public void st(boolean z, long j, String str, String str2) {
                if (z) {
                    TTBaseVideoActivity.this.mp.st(5, 100);
                }
                TTBaseVideoActivity.this.st("点击安装");
            }

            @Override // com.byazt.hb.st.ix
            public void st(boolean z, String str, String str2) {
                if (z) {
                    TTBaseVideoActivity.this.mp.st(6, 100);
                }
                TTBaseVideoActivity.this.st("点击打开");
            }
        };
        this.yq.st(this.b);
    }

    public void p() {
        this.by.l();
        this.mp.ut();
        this.wy.st(1);
        this.ix.removeMessages(1200);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(CommonConstant.ReqAccessTokenParam.STATE_LABEL, 0);
            if (dw()) {
                jSONObject.put("reduce_duration", this.yq.oj());
            }
            this.z.st("playableStateChange", jSONObject);
        } catch (Exception e) {
            ax.st(e);
        }
        if (!this.s.st(1)) {
            this.ek.set(true);
        }
        st(1, (com.byazt.fv.k) null);
    }

    public byte q() {
        com.byazt.xb.eb ebVar = this.z;
        if (ebVar != null) {
            return ebVar.m();
        }
        return (byte) 0;
    }

    public void re() {
        if (this.yq.px()) {
            if (ix(this.vr.re(), false)) {
                return;
            }
            st(true, true);
        } else {
            if (com.byazt.iv.x.mi(this.ut)) {
                return;
            }
            ix(true, true);
        }
    }

    public void sl() {
        com.byazt.vl.ax.st().st(this.ut, "stats_reward_full_completed", this.j.st(new JSONObject()));
        if (this.m.getAndSet(true)) {
            return;
        }
        st("onVideoComplete", (Bundle) null);
    }

    public void t() {
        if (this.lg.getAndSet(true)) {
            return;
        }
        st("onVideoError", (Bundle) null);
    }

    public void v() {
        if (this.yq.px()) {
            this.vr.st(3);
            this.vr.q();
            this.vr.l(true);
            st(false, false);
        }
    }

    public boolean x() {
        return ez() || jf() || this.yq.wy();
    }

    private void ix(final com.byazt.ps.m mVar) {
        final boolean[] zArr = {false};
        com.byazt.kd.ix.st(new ix.st() { // from class: com.byazt.ipt.TTBaseVideoActivity.6
            @Override // com.byazt.kd.ix.st
            public void st() {
                zArr[0] = true;
                mVar.ix();
            }

            @Override // com.byazt.kd.ix.st
            public void st(int i) {
                zArr[0] = true;
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this.uh;
                if (tTBaseVideoActivity != null && tTBaseVideoActivity.getIntent() != null) {
                    TTBaseVideoActivity.this.uh.getIntent().putExtra("remainTime", i);
                }
                if (i > 0) {
                    TTBaseVideoActivity tTBaseVideoActivity2 = TTBaseVideoActivity.this;
                    if (tTBaseVideoActivity2.st(tTBaseVideoActivity2.ut, mVar)) {
                        return;
                    }
                }
                mVar.ix();
            }
        });
        ix("onClickBrowseClose");
        new CountDownTimer(1000L, 1000L) { // from class: com.byazt.ipt.TTBaseVideoActivity.7
            @Override // android.os.CountDownTimer
            public void onFinish() {
                if (zArr[0]) {
                    return;
                }
                TTBaseVideoActivity.this.ix();
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j) {
            }
        }.start();
    }

    public Map<String, Object> dm() {
        com.byazt.xb.eb ebVar;
        Map<String, Object> zw = zw();
        if (this.x > 0) {
            zw.put("object_media_holder_time", Long.valueOf((System.currentTimeMillis() - this.x) / 1000));
        }
        com.byazt.zrg.st stVar = this.yq;
        if (stVar != null && stVar.re() && (ebVar = this.z) != null) {
            dw.st(zw, this.ut, ebVar.t());
        }
        return zw;
    }

    public void e(int i) {
        if (i == 0) {
            return;
        }
        this.eb.put(Integer.valueOf(i), Boolean.TRUE);
    }

    public void f(final int i) {
        com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.ipt.TTBaseVideoActivity.16
            @Override // java.lang.Runnable
            public void run() {
                int i2 = i;
                if (i2 == 0) {
                    TTBaseVideoActivity.this.s.l();
                } else if (i2 == 1) {
                    TTBaseVideoActivity.this.sl();
                } else {
                    if (i2 != 2) {
                        return;
                    }
                    TTBaseVideoActivity.this.re(1);
                }
            }
        });
    }

    public void iy(int i) {
        if (i == 0) {
            return;
        }
        this.eb.remove(Integer.valueOf(i));
    }

    public void k() {
        this.gi.st(this.yq);
        qm();
        this.qj = this.yq.st(dw());
        this.z = this.yq.sl();
        this.ab = this.yq.t();
        this.qj.st();
        mi();
        this.qj.st(this.b, this.tf);
        this.qj.st(this.y.mi());
        this.wy.st(this.ut, this.mp, dw(), this.b);
        this.wy.k(this.jf);
        if (this.y.l()) {
            ((com.byazt.sn.st) this.b.st(com.byazt.sn.st.class)).st(this.y.ix());
            this.y.st(this.qm);
        }
        this.y.st(this.oy);
        this.y.st(this.ca);
        this.mp.st(this.wy, this.y, dw(), this.st, this.vu, this.uj);
        this.mp.st(this.ut, this.b, this.ca.mp(), this.ab);
        this.by.st(this.mp, this.ut, this.st, this.wy);
        this.j.st(this.ut, this.st, this.qj.t());
        this.vr.st(this.ut);
        this.el = new com.byazt.nf.st();
        this.f3792a = new eb(this.ut, this.nh);
        this.ja = new com.byazt.bj.ix(this.st);
    }

    public void l() {
        this.vr.ut();
        this.vr.st(2);
        this.vr.lg();
        ax();
        re(2);
    }

    public boolean st(Bundle bundle) {
        this.y.st(this.ut, this.st, this.gu);
        if (bundle != null) {
            this.y.st();
        }
        com.byazt.hv.k.st().ix(this.ut);
        if (this.ut != null) {
            return true;
        }
        ax.k("TTBaseVideoActivity", "mMaterialMeta is null , no data to display ,the TTBaseVideoActivity finished !!");
        ix();
        return false;
    }

    public void ek(int i) {
        iy(i);
        if (this.yq instanceof dm) {
            this.ix.postDelayed(new Runnable() { // from class: com.byazt.ipt.TTBaseVideoActivity.15
                @Override // java.lang.Runnable
                public void run() {
                    TTBaseVideoActivity.this.id();
                }
            }, 500L);
        } else {
            id();
        }
        if (x()) {
            return;
        }
        if (this.mp.ab()) {
            this.ix.sendEmptyMessageDelayed(1200, 1000L);
        }
        if (!s() || this.mp.vr() || this.mp.ab()) {
            this.yq.i();
        }
        this.mp.k();
    }

    public void t(int i) {
        this.qj.eb(i);
    }

    public void ax(int i) {
        com.byazt.zrg.st stVar;
        if (this.vr.ix()) {
            HashMap hashMap = new HashMap();
            hashMap.put("pause_from", Integer.valueOf(i));
            this.vr.st(hashMap);
        }
        this.ix.removeMessages(300);
        this.ix.removeMessages(1200);
        e(i);
        if ((s() && s.iy(this.ut) && this.by.k()) || (stVar = this.yq) == null) {
            return;
        }
        stVar.jf();
        this.mp.ix(s());
    }

    public void sl(int i) {
        this.yq.l(i);
        l(0);
    }

    public void re(int i) {
        int eb = eb(i);
        if (i != 2) {
            if (this.by.k()) {
                return;
            }
            if (this.vr.sl()) {
                this.vr.m();
                return;
            }
            if (s.iy(this.ut)) {
                if (this.v.get() && !this.sl.get()) {
                    if (eb == 1 && !this.k.containsKey(0) && dw()) {
                        this.wy.ix((this.ut.hb() == 3 && s.f(this.ut)) ? "奖励就快来了\n去详情页看看也累计时长哦～" : "奖励还在路上狂奔\n再等一下下哦～");
                    }
                    this.vr.j();
                }
                if (!this.v.get() && this.sl.get()) {
                    return;
                }
                if (eb == 1 && (!this.v.get() || !this.sl.get())) {
                    return;
                }
            }
        }
        if (eb == 1) {
            ix();
            return;
        }
        if (eb == 2) {
            if (this.mi.get()) {
                this.mp.i();
            }
            eb();
        } else if (eb == 3) {
            this.vr.j();
        } else if (eb == 4 && i != 3) {
            iy();
        }
    }

    public void v(int i) {
        if (this.z != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(CrashHianalyticsData.TIME, i);
            } catch (JSONException e) {
                ax.st(e);
            }
            this.z.st("reduceTime", jSONObject);
        }
    }

    public void ix(String str) {
        mp gi = this.mp.gi();
        if (gi != null && !isFinishing()) {
            try {
                gi.l(str, null);
                return;
            } catch (Exception e) {
                ix();
                ax.st(e);
                return;
            }
        }
        ix();
    }

    public void l(String str) {
        if (isFinishing()) {
            return;
        }
        if (this.oj == null) {
            com.byazt.ld.ix ixVar = new com.byazt.ld.ix(this.uh, this.ut.vc(), this.st, true, com.byazt.va.ix.st());
            this.oj = ixVar;
            com.byazt.on.l.st(this.uh, this.ut, ixVar);
            this.oj.st(new ix.st() { // from class: com.byazt.ipt.TTBaseVideoActivity.11
                @Override // com.byazt.ld.ix.st
                public void ix() {
                    TTBaseVideoActivity.this.tp();
                }

                @Override // com.byazt.ld.ix.st
                public void st() {
                    TTBaseVideoActivity.this.uh();
                }

                @Override // com.byazt.ld.ix.st
                public void st(int i, String str2, boolean z) {
                    TTBaseVideoActivity.this.ix.post(new Runnable() { // from class: com.byazt.ipt.TTBaseVideoActivity.11.1
                        @Override // java.lang.Runnable
                        public void run() {
                            TTBaseVideoActivity.this.tp();
                        }
                    });
                }
            });
        }
        this.oj.st(str);
        this.oj.st();
    }

    public boolean st(long j, boolean z) {
        if (!this.vr.i()) {
            return false;
        }
        if (!z || !this.vr.p()) {
            gh();
        }
        boolean st = this.vr.st(j, this.jf, this.yq.p());
        if (st && !z) {
            if (com.byazt.iv.x.mi(this.ut)) {
                return true;
            }
            ix(true, true);
        }
        return st;
    }

    public void m(int i) {
        com.byazt.jx.ix vr;
        com.byazt.xb.eb ebVar;
        com.byazt.zrg.st stVar = this.yq;
        if ((stVar instanceof dm) && (vr = stVar.vr()) != null && vr.v() == 1 && i == 1) {
            if (this.rh.getAndSet(false)) {
                int dm = tp.dm(jf.getContext());
                float re = tp.re(jf.getContext());
                float mi = tp.mi(jf.getContext());
                Map<String, Object> zw = zw();
                zw.putAll(vr.mi());
                lg.st ix = new lg.st().re(-1.0f).eb(-1.0f).k(-1.0f).l(-1.0f).ix(-1L).st(-1L).l(-1).k(-1).eb(-1024).ix(com.byazt.hv.dm.iy().l() ? 1 : 2).st(dm).st(re).ix(mi);
                zw zwVar = this.ut;
                if (zwVar != null && zwVar.br() == 1 && (ebVar = this.z) != null) {
                    ix.st(ebVar.re() ? this.z.m() : (byte) 0);
                }
                com.byazt.zc.k.st("click", this.ut, ix.st(), this.st, true, zw, -1, false, false);
            }
        }
    }

    public void ix(int i) {
        if (i <= 0) {
            this.wy.st(false, null, null, true, true);
        } else {
            this.ix.sendEmptyMessageDelayed(600, i);
        }
    }

    public void mi(int i) {
        this.gi.st(i);
    }

    public void st(final com.byazt.cbt.l lVar) {
        lVar.st(new l.st() { // from class: com.byazt.ipt.TTBaseVideoActivity.4
            @Override // com.byazt.cbt.l.st
            public boolean st() {
                lVar.st(TTBaseVideoActivity.this.dm());
                lVar.st(TTBaseVideoActivity.this.st);
                lVar.st(TTBaseVideoActivity.this.gh);
                return TTBaseVideoActivity.this.ds.get();
            }
        });
    }

    public void ix(boolean z) {
        Message message = new Message();
        message.what = 400;
        this.ix.sendMessageDelayed(message, z ? ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS : 0L);
    }

    public void st(String str) {
        this.mp.st(str);
    }

    private void st(com.byazt.ps.m mVar) {
        int by = this.yq.by();
        TTBaseVideoActivity tTBaseVideoActivity = this.uh;
        if (tTBaseVideoActivity != null && tTBaseVideoActivity.getIntent() != null) {
            this.uh.getIntent().putExtra("remainTime", by);
        }
        if (by > 0) {
            if (st(this.ut, mVar)) {
                return;
            }
            mVar.ix();
            return;
        }
        ix();
    }

    public void ix(boolean z, boolean z2) {
        if (z) {
            Map<String, Object> dm = dm();
            this.ds.set(true);
            dm.put("is_adm", Boolean.valueOf(this.c));
            dm.put("is_play_again", Boolean.valueOf(qj()));
            dm.put("if_cache_callback", Integer.valueOf(this.dw == 1 ? 1 : 0));
            dm.put("src_req_id", this.ut.su());
            dm.put("is_map", Boolean.valueOf(this.ut.lo()));
            dm.put("is_repeat", Boolean.valueOf(this.f.getAndSet(true)));
            com.byazt.zc.k.st(this.ut, this.st, dm, this.gh);
            this.j.eb().st(1.0f, 11);
            com.byazt.bq.st.st().k();
            j.st(this.ut.dm());
        }
        if (z2) {
            if (!y.ix(dw(), this.ut, true)) {
                boolean af = jf.ix().af();
                if (this.iy.getAndSet(true) && !af) {
                    com.byazt.vl.ax.st().k(this.ut, "stats_callback_repeat");
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("has_show_event", this.ds.get());
                    st("onAdShow", bundle);
                }
            }
            if (this.yq.re()) {
                this.z.mi();
            }
            eb ebVar = this.f3792a;
            if (ebVar != null && ebVar.st() != null) {
                this.f3792a.st().k();
            }
            if (this.ut.l() && this.ut.ps() != null) {
                com.byazt.bv.st.st().st(getApplicationContext(), this.ut.ps().ix());
            }
        }
        l(false);
    }

    public void lg(int i) {
        com.byazt.cy.ix st = com.byazt.aq.st.st().st(uh.st(this.ut, ""));
        this.px.ix(true);
        this.px.st(i, st);
    }

    public boolean st(zw zwVar, final com.byazt.ps.m mVar) {
        if (!dw() || !this.ut.ow() || this.k.containsKey(0) || isFinishing()) {
            return false;
        }
        if (System.currentTimeMillis() - this.ez < 1000) {
            return true;
        }
        this.ez = System.currentTimeMillis();
        ix.st st = this.yq.st(zwVar, new com.byazt.ps.m() { // from class: com.byazt.ipt.TTBaseVideoActivity.8
            @Override // com.byazt.ps.m
            public void ix() {
                TTBaseVideoActivity.this.t.set(true);
                com.byazt.ps.m mVar2 = mVar;
                if (mVar2 != null) {
                    mVar2.ix();
                }
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                tTBaseVideoActivity.j.st("reward_retain_dialog_skip", tTBaseVideoActivity.jn.st(), TTBaseVideoActivity.this.jn.ix());
            }

            @Override // com.byazt.ps.m
            public void l() {
            }

            @Override // com.byazt.ps.m
            public void st() {
                com.byazt.ps.m mVar2 = mVar;
                if (mVar2 != null) {
                    mVar2.st();
                }
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                tTBaseVideoActivity.j.st("reward_retain_dialog_cancel", tTBaseVideoActivity.jn.st(), TTBaseVideoActivity.this.jn.ix());
            }

            @Override // com.byazt.ps.m
            public void st(int i) {
                TTBaseVideoActivity.this.st(i, true);
                TTBaseVideoActivity.this.wy.ix("恭喜您，可提前" + i + "s获得奖励～");
            }
        });
        this.jn = st;
        this.j.st("reward_retain_dialog_show", st.st(), this.jn.ix());
        return this.jn.l();
    }

    @Override // com.byazt.hd.ab.st
    public void st(Message message) {
        int i = message.what;
        if (i == 300) {
            v();
            return;
        }
        if (i == 400) {
            this.vr.lg();
            if (this.yq.re()) {
                this.z.st(true);
            }
            st(false, true);
            return;
        }
        if (i == 500) {
            this.mp.dm();
            this.vr.dm();
            this.qj.l(false);
            this.z.l(false);
            this.z.k();
            return;
        }
        if (i == 600) {
            this.wy.st(false, null, null, true, true);
            return;
        }
        if (i == 700) {
            this.mp.mp();
            return;
        }
        if (i == 1200) {
            if (s.iy(this.ut)) {
                return;
            }
            if (this.mp.ab()) {
                st(1, false);
                this.by.st(j(), this.yq.by());
                l(0);
            }
            this.ix.sendEmptyMessageDelayed(1200, 1000L);
            return;
        }
        if (i != 1300) {
            return;
        }
        this.ix.sendEmptyMessageDelayed(1300, this.tp.lg());
        if (x()) {
            return;
        }
        this.tp.dm();
        if (!s()) {
            this.tp.mi();
        }
        com.byazt.fv.k kVar = new com.byazt.fv.k();
        if (y.ix(dw()) > 0) {
            int eb = y.eb(this.ut) / 1000;
            int ix = y.ix(dw());
            if (eb < ix) {
                ix = eb;
            }
            if (eb - ix <= this.yq.gi()) {
                kVar.st = true;
                kVar.ix = ix;
            }
        }
        st(2, kVar);
        com.byazt.fv.k kVar2 = new com.byazt.fv.k();
        kVar2.st = true;
        st(3, kVar2);
        this.s.mi();
        this.yq.an();
    }

    public int eb(int i) {
        boolean z = i == 2;
        int dp = this.ut.dp();
        if (dp == 1) {
            return 1;
        }
        if (dp != 3) {
            if (dp == 4 || dp == 5) {
                return z ? 1 : 3;
            }
            if (dp == 6) {
                return z ? 1 : 4;
            }
            if (dp == 7 && z && this.t.get()) {
                return 1;
            }
        } else if (z) {
            return 1;
        }
        return 2;
    }

    public boolean ix(long j, boolean z) {
        this.vr.st(this.b);
        this.vr.st(this.yq.f(), this.st, dw());
        this.vr.ix(dm());
        if (this.yq.re()) {
            this.z.st(this.vr.vr());
        }
        this.vr.st(this.an);
        boolean st = st(j, z);
        if (st && !z) {
            this.jz = (int) (System.currentTimeMillis() / 1000);
        }
        return st;
    }

    public void ix(Bundle bundle) {
        if (bundle != null) {
            this.gu = bundle.getString("multi_process_key");
            this.p = bundle.getBoolean("is_preload");
            this.x = bundle.getLong("object_create_ts");
            this.c = bundle.getBoolean("is_adm");
            this.dw = bundle.getInt("key_video_cache_callback", -1);
            this.rt = bundle.getString("rit_scene");
            String string = bundle.getString("_client_bidding_aution_price");
            this.gh = TextUtils.isEmpty(string) ? null : Double.valueOf(Double.parseDouble(string));
            this.jf = bundle.getBoolean(bf.j);
            long j = bundle.getLong("video_current");
            if (j > 0) {
                this.vr.st(j);
            }
        }
    }

    public void ix(Intent intent) {
        if (intent == null || TextUtils.isEmpty(intent.getStringExtra("insert_ad_bundle"))) {
            return;
        }
        com.byazt.fv.l lVar = new com.byazt.fv.l(intent.getStringExtra("insert_ad_bundle"));
        this.gu = lVar.st();
        if (y.st(this.ut) == 1) {
            this.o = lVar.m();
        }
        this.d = lVar.v();
        this.m.set(lVar.k());
        this.k.putAll(lVar.dm());
        this.s.st(lVar);
        this.jf = lVar.eb();
        this.au.l(lVar.re());
    }

    public void st(long j) {
        Message obtain = Message.obtain();
        obtain.what = 700;
        this.ix.sendMessageDelayed(obtain, j);
    }

    @Override // com.byazt.pv.ix
    public void st(boolean z) {
        if (z) {
            if (this.z.re()) {
                return;
            }
            this.yq.k(true);
            return;
        }
        if (this.z.re() && this.vr.mp() != null) {
            this.vr.mp().st(8);
        }
        this.yq.k(false);
        if (this.z.re() || this.wg == 2 || !com.byazt.sqp.st.st(this.ut)) {
            return;
        }
        this.qj.re(8);
    }

    public void st(boolean z, boolean z2) {
        this.vr.ix(z2);
        t();
        if (z) {
            this.ax.set(true);
            if (s.iy(this.ut)) {
                this.yq.z();
            }
            this.wy.st(false, null, null, true, true);
            eb();
            return;
        }
        if (s.jf(this.ut)) {
            this.mp.j();
        } else {
            this.wy.st(false, null, null, true, true);
            k(0);
        }
        if (this.vr.by()) {
            return;
        }
        if (s.iy(this.ut)) {
            this.yq.z();
        }
        eb();
    }

    public void st(int i, com.byazt.fv.k kVar) {
        if (com.byazt.iv.x.l(this.ut) || this.t.get() || this.lg.get()) {
            return;
        }
        int i2 = 0;
        if (i == 1) {
            if (!this.ek.get()) {
                return;
            }
            if (kVar == null || !kVar.st) {
                this.ek.set(false);
            }
        }
        int st = this.s.st(i, kVar != null && kVar.k);
        if (st == 0) {
            return;
        }
        if (st == 3 && kVar != null && kVar.l) {
            i2 = y.m();
        }
        this.s.st(new l.st().st(this.gu).st(this.yq.by()).ix(i2).st(this.m.get()).st(this.k.keySet()).ix(this.jf).st(this.au).l(st).k(this.yq.gi()).l(this.s.k() ? this.d : zw.ix(this.ut)).st(), st, kVar);
    }

    @Override // com.byazt.pv.ix
    public void st(int i) {
        this.q.set(true);
        if (System.currentTimeMillis() - this.id > 50) {
            this.id = System.currentTimeMillis();
            st("onAdVideoBarClick", (Bundle) null);
        }
        if (!isFinishing()) {
            com.byazt.aji.dm.st(this.z.t());
        }
        if (!this.re.get()) {
            this.re.set(true);
        }
        if (!this.s.st(1)) {
            this.ek.set(true);
        }
        l(0);
        m(i);
    }

    public void st(Intent intent) {
        if (intent != null) {
            this.rt = intent.getStringExtra("rit_scene");
            this.p = intent.getBooleanExtra("is_preload", false);
            this.x = intent.getLongExtra("object_create_ts", 0L);
            this.c = intent.getBooleanExtra("is_adm", false);
            this.gu = intent.getStringExtra("multi_process_key");
            this.dw = intent.getIntExtra("key_video_cache_callback", -1);
            String stringExtra = intent.getStringExtra("_client_bidding_aution_price");
            this.gh = TextUtils.isEmpty(stringExtra) ? null : Double.valueOf(Double.parseDouble(stringExtra));
            this.px.st(intent.getBooleanExtra("is_second_page", false));
        }
    }

    public void st(int i, boolean z) {
        sl(i);
        if (z) {
            v(i);
        }
    }

    public void st(float f, float f2, float f3, float f4, int i) {
        com.byazt.xb.eb ebVar = this.z;
        if (ebVar == null || ebVar.st() == null) {
            return;
        }
        int measuredWidth = this.z.st().getMeasuredWidth();
        int measuredHeight = this.z.st().getMeasuredHeight();
        if (this.vr.vr() instanceof com.byazt.jx.st ? ((com.byazt.jx.st) this.vr.vr()).oj() : false) {
            this.z.st().animate().translationY(-(measuredHeight * (1.0f - f2))).setDuration(i).start();
            return;
        }
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, f, 1.0f, f2, measuredWidth * f3, measuredHeight * f4);
        scaleAnimation.setFillAfter(true);
        scaleAnimation.setDuration(i);
        this.z.st().startAnimation(scaleAnimation);
    }

    public Map<String, Object> st(zw zwVar) {
        HashMap hashMap = new HashMap();
        String str = this.rt;
        if (str != null) {
            hashMap.put("rit_scene", str);
        }
        hashMap.put("insert_ad_control", Integer.valueOf(y.st(zwVar)));
        hashMap.put("carousel_pos", Integer.valueOf(y.k(zwVar)));
        hashMap.put("refresh_ad_control", Integer.valueOf(y.ix(zwVar)));
        if (this.s.ix() != 0) {
            hashMap.put("carousel_type", Integer.valueOf(this.s.ix()));
        } else if (ja.dm(zwVar)) {
            hashMap.put("carousel_type", 4);
        }
        com.byazt.hb.l lVar = this.j;
        if (lVar != null) {
            lVar.st(hashMap);
        }
        return hashMap;
    }

    public void st(zw zwVar, com.byazt.rv.ix ixVar) {
        this.mp.st(zwVar, ixVar);
        this.by.st(zwVar);
    }

    public void st(int i, int i2) {
        this.s.st(i, i2, 0);
    }

    public void st(int i, int i2, int i3) {
        this.s.st(i, i2, i3);
    }
}
