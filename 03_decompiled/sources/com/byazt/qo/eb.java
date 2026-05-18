package com.byazt.qo;

import android.os.Bundle;
import android.text.TextUtils;
import com.byazt.gx.m;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.byazt.hv.x;
import com.byazt.iv.uh;
import com.byazt.iv.x;
import com.byazt.nf.v;
import com.byazt.pw.BaseConstants;
import com.byazt.tmb.a;
import com.byazt.tmb.dm;
import com.byazt.tmb.ez;
import com.byazt.tmb.gh;
import com.byazt.tmb.ja;
import com.byazt.tmb.jz;
import com.byazt.tmb.mp;
import com.byazt.tmb.q;
import com.byazt.tmb.rt;
import com.byazt.tmb.s;
import com.byazt.tmb.zw;
import com.byazt.us.ek;
import com.byazt.ve.ix;
import com.byazt.zc.st;
import com.tencent.smtt.sdk.TbsListener;
import com.umeng.analytics.pro.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 76, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class eb<T> extends com.byazt.ve.ix<T> {
    public eb(com.byazt.sz.ix ixVar) {
        super(ixVar);
    }

    public abstract void ix(com.byazt.cy.ix ixVar, List<zw> list, T t);

    @Override // com.byazt.ve.ix, com.byazt.uv.st
    public void st(int i, com.byazt.cy.ix ixVar, zw zwVar) {
    }

    public abstract void st(T t);

    public abstract boolean st();

    public abstract boolean st(com.byazt.tmb.st stVar);

    private void ix(com.byazt.cy.ix ixVar, final zw zwVar, final com.byazt.sz.l lVar) {
        if (ez.ek(zwVar) == null) {
            return;
        }
        com.byazt.o.re st = ez.st(1, zwVar);
        st.putExtra("material_meta", zwVar);
        st.putExtra("ad_slot", ixVar);
        com.byazt.hi.l.st(st, new com.byazt.rz.st() { // from class: com.byazt.qo.eb.3
            @Override // com.byazt.us.sl.st
            public void onVideoPreloadFail(ek ekVar, int i, String str) {
                ax.st("RewardSceneCacheStrategy", "RewardFullLog: Cached ad onVideoPreloadFail");
                if (!ez.t(zwVar)) {
                    ax.st("RewardSceneCacheStrategy", "RewardFullLog: Cached ad onVideoPreloadFail and block onCached");
                    return;
                }
                com.byazt.sz.l lVar2 = lVar;
                if (lVar2 != null) {
                    lVar2.ix();
                }
            }

            @Override // com.byazt.us.sl.st
            public void onVideoPreloadSuccess(ek ekVar, int i) {
                ax.st("RewardSceneCacheStrategy", "RewardFullLog: Cached ad onVideoPreloadSuccess");
                com.byazt.sz.l lVar2 = lVar;
                if (lVar2 != null) {
                    lVar2.ix();
                }
            }
        });
    }

    @Override // com.byazt.ve.ix, com.byazt.uv.st
    public boolean st(final com.byazt.cy.ix ixVar, List<zw> list) {
        zw zwVar = list.get(0);
        if (!com.byazt.ve.eb.st(ixVar, zwVar, st())) {
            return false;
        }
        new st.C0327st().eb(zwVar.yj()).st(st() ? "rewarded_video" : "fullscreen_interstitial_ad").k(zwVar.oe()).ix("get_preload_ad").st(new com.byazt.ao.st() { // from class: com.byazt.qo.eb.1
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                if (ixVar.p() != null) {
                    int st = com.byazt.lf.re.st(ixVar.p());
                    if (st == 1) {
                        jSONObject2.put("req_type", 1);
                    } else if (st != 3) {
                        jSONObject2.put("req_type", -1);
                    } else {
                        jSONObject2.put("req_type", 3);
                    }
                }
                jSONObject2.put("preload_ad_type", 2);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
            }
        });
        return true;
    }

    @Override // com.byazt.ve.ix, com.byazt.uv.st
    public void st(int i, final List<zw> list, final com.byazt.cy.ix ixVar, final com.byazt.sz.eb<T> ebVar, Bundle bundle, final com.byazt.sz.mi miVar) {
        final boolean z = bundle.getBoolean("is_cache", false);
        final boolean z2 = bundle.getBoolean("is_playAgain", false);
        final long j = bundle.getLong(f.p);
        final boolean z3 = bundle.getBoolean("is_second_page_ad", false);
        final zw zwVar = list.get(0);
        st(ixVar, list, (ix.st) new ix.st<T>() { // from class: com.byazt.qo.eb.2
            @Override // com.byazt.ve.ix.st
            public void st(final T t) {
                for (zw zwVar2 : list) {
                    zwVar2.bg().ix();
                    zwVar2.dm(z);
                    zwVar2.zw(z ? 101 : 102);
                }
                eb.this.ix(ixVar, list, (List<zw>) t);
                com.byazt.sz.l lVar = new com.byazt.sz.l() { // from class: com.byazt.qo.eb.2.1
                    public final AtomicBoolean l = new AtomicBoolean(false);

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.byazt.sz.l
                    public void ix() {
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        if (j != 0) {
                            com.byazt.zc.k.ix(zwVar, uh.ix(eb.this.st() ? 7 : 8), j);
                        }
                        eb.this.st((eb) t);
                        com.byazt.sz.eb ebVar2 = ebVar;
                        if (ebVar2 != 0) {
                            ebVar2.st(t);
                        }
                    }

                    @Override // com.byazt.sz.l
                    public void l() {
                        if (this.l.compareAndSet(false, true)) {
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            eb.this.st(z, ixVar, (List<zw>) list);
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.byazt.sz.l
                    public void st() {
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        if (!z2 && !z3) {
                            eb.this.st(ixVar, (List<zw>) list, (List) t);
                        }
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("is_play_again", z2);
                            jSONObject.put("is_second_page_ad", z3);
                            jSONObject.put("is_from_cache", z);
                            jSONObject.put("is_adm", !TextUtils.isEmpty(ixVar.jf()));
                            jSONObject.put("src_req_id", zwVar.su());
                            jSONObject.put("is_map", zwVar.lo());
                            jSONObject.put("load_duration", System.currentTimeMillis() - j);
                            jSONObject.put("reward_full_scene_type", com.byazt.zrg.k.st(zwVar));
                        } catch (JSONException unused) {
                        }
                        com.byazt.vl.ax.st().st(zwVar, "stats_reward_full_ad_loaded", jSONObject);
                        AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                        com.byazt.sz.eb ebVar2 = ebVar;
                        if (ebVar2 != 0) {
                            ebVar2.st(t, z, zwVar);
                        }
                        AnonymousClass2 anonymousClass23 = AnonymousClass2.this;
                        eb.this.st(ixVar, zwVar, this);
                    }
                };
                com.byazt.sz.mi miVar2 = miVar;
                if (miVar2 != null) {
                    miVar2.st(lVar);
                }
            }
        });
    }

    @Override // com.byazt.ve.ix, com.byazt.uv.st
    public void st(com.byazt.cy.ix ixVar, int i, String str, com.byazt.tmb.ix ixVar2) {
        if (ixVar != null) {
            st(ixVar.k(), i, str, ixVar2);
        }
    }

    @Override // com.byazt.ve.ix, com.byazt.uv.st
    public void st(int i, com.byazt.tmb.st stVar, com.byazt.tmb.ix ixVar, rt rtVar, com.byazt.cy.ix ixVar2, com.byazt.sz.eb ebVar, com.byazt.sz.mi miVar) {
        if (stVar.ix() == null || stVar.ix().isEmpty()) {
            if (miVar != null) {
                miVar.st(-3);
                return;
            }
            return;
        }
        Bundle bundle = rtVar == null ? null : rtVar.ek;
        boolean z = bundle != null && bundle.getBoolean("is_preload", false);
        boolean z2 = bundle != null && bundle.getBoolean("is_playAgain", false);
        long j = bundle != null ? bundle.getLong(f.p, 0L) : 0L;
        boolean z3 = bundle != null && bundle.getBoolean("is_second_page_ad", false);
        stVar.ix().size();
        zw zwVar = stVar.ix().get(0);
        if (st(ixVar2.k(), zwVar)) {
            return;
        }
        if (!zwVar.zc()) {
            if (miVar != null) {
                miVar.st(-4);
                return;
            }
            return;
        }
        if (st(stVar)) {
            if (miVar != null) {
                miVar.st(-3);
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (stVar.ix().size() > 1) {
            if (dm.st(i).st("mix_ad", new dm.ix.st().st(ixVar2).st(zwVar).st())) {
                com.byazt.hv.st.st(stVar.ix());
                arrayList.add(zwVar);
            } else {
                arrayList.addAll(stVar.ix());
            }
        } else {
            arrayList.addAll(stVar.ix());
        }
        if (z) {
            com.byazt.sz.ix ixVar3 = this.st;
            if (ixVar3 != null) {
                ixVar3.ix().st(ixVar2, zwVar);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("src_req_id", zwVar.su());
                jSONObject.put("is_map", zwVar.lo());
                jSONObject.put("reward_full_scene_type", com.byazt.zrg.k.st(zwVar));
            } catch (Exception unused) {
            }
            com.byazt.vl.ax.st().st(zwVar, "stats_reward_full_preload", jSONObject);
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong(f.p, j);
        bundle2.putBoolean("is_playAgain", z2);
        bundle2.putBoolean("is_cache", false);
        bundle2.putBoolean("is_second_page_ad", z3);
        st(i, arrayList, ixVar2, ebVar, bundle2, miVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(String str, int i, String str2, com.byazt.tmb.ix ixVar) {
        ixVar.st(i);
        ixVar.ix(str2);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_id", com.byazt.hv.dm.iy().i());
            jSONObject.put("rit", str);
        } catch (Exception unused) {
        }
        ixVar.st(jSONObject);
        com.byazt.tmb.ix.st(ixVar);
    }

    public void st(zw zwVar, com.byazt.cy.ix ixVar) {
        ixVar.k();
        try {
            mp nx = zwVar.nx();
            if (nx != null && !TextUtils.isEmpty(nx.st())) {
                com.byazt.xn.l lVar = new com.byazt.xn.l(true);
                lVar.st(ixVar.k());
                lVar.st(8);
                lVar.l(zwVar.yj());
                lVar.k(zwVar.oe());
                lVar.ix(uh.e(zwVar));
                com.byazt.va.ix.st(nx).to(lVar);
            }
        } catch (Throwable unused) {
        }
        if (a.m(zwVar) && a.re(zwVar) != null) {
            m.st(a.re(zwVar).lg(), a.re(zwVar).m(), (com.byazt.gx.l) null);
        }
        if (st()) {
            Iterator<gh> it = s.g(zwVar).iterator();
            while (it.hasNext()) {
                gh next = it.next();
                m.st(next.k(), next.eb(), (com.byazt.gx.l) null);
            }
            Iterator<gh> it2 = jz.eb(zwVar).iterator();
            while (it2.hasNext()) {
                gh next2 = it2.next();
                m.st(next2.k(), next2.eb(), (com.byazt.gx.l) null);
            }
        }
        if (TextUtils.isEmpty(ja.v(zwVar))) {
            return;
        }
        m.st(ja.v(zwVar), ja.sl(zwVar), (com.byazt.gx.l) null);
    }

    @Override // com.byazt.ve.ix
    public void st(com.byazt.cy.ix ixVar, List<zw> list, T t) {
        zw zwVar = list.get(0);
        com.byazt.sz.ix ixVar2 = this.st;
        if (ixVar2 != null) {
            ixVar2.ix().st(ixVar, zwVar, t, zwVar.pg());
        }
    }

    @Override // com.byazt.uv.st
    public void st(com.byazt.cy.ix ixVar, zw zwVar, com.byazt.sz.l lVar) {
        st(zwVar, ixVar);
        if (com.byazt.sqp.st.st(zwVar)) {
            com.byazt.sqp.st.ix(zwVar);
            lVar.ix();
            return;
        }
        if (!s.l(zwVar, true)) {
            lVar.ix();
            return;
        }
        if (x.l(zwVar)) {
            if (q.st(zwVar) && v.st(zwVar)) {
                ix(ixVar, zwVar, lVar);
                return;
            } else {
                lVar.ix();
                return;
            }
        }
        if (!zw.ix(zwVar) && !v.st(zwVar)) {
            lVar.ix();
        } else {
            ix(ixVar, zwVar, lVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean st(String str, zw zwVar) {
        if (!jf.ix().ix(str) || zwVar == null) {
            return false;
        }
        int i = st() ? 7 : 8;
        zw ix = com.byazt.aq.st.st().ix(st(), str);
        if (ix == null) {
            return false;
        }
        if (ix.uh() + ix.gi() < System.currentTimeMillis()) {
            com.byazt.be.eb.st(i).st(str);
            return true;
        }
        if (!TextUtils.equals(ix.by(), zwVar.by())) {
            if (com.byazt.hv.st.st(zwVar, st() ? 7 : 8) != 200) {
                return true;
            }
        }
        try {
            JSONObject jSONObject = new JSONObject(zwVar.ut());
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                jSONObject.get(next);
                ix.iz().put(next, jSONObject.get(next));
            }
            ix.p(ix.iz().toString());
        } catch (Exception e) {
            ax.st(e);
        }
        return false;
    }

    @Override // com.byazt.uv.st
    public void st(final com.byazt.cy.ix ixVar) {
        if (jf.ix().ix(ixVar.k())) {
            rt rtVar = new rt();
            rtVar.st = 2;
            if (jf.ix().lg(ixVar.k()) || ixVar.dm() > 0.0f) {
                rtVar.re = 2;
            }
            jf.st().ix(ixVar, rtVar, st() ? 7 : 8, new x.ix() { // from class: com.byazt.qo.eb.4
                @Override // com.byazt.hv.x.ix
                public void st(int i, String str, com.byazt.tmb.ix ixVar2) {
                    ixVar2.st(i);
                    ixVar2.ix(str);
                    com.byazt.tmb.ix.st(ixVar2);
                }

                @Override // com.byazt.hv.x.ix
                public void st(com.byazt.tmb.st stVar, com.byazt.tmb.ix ixVar2) {
                    if (stVar.ix() == null || stVar.ix().isEmpty()) {
                        eb.this.st(ixVar.k(), -3, com.byazt.hv.mi.st(-3), ixVar2);
                        return;
                    }
                    zw zwVar = stVar.ix().get(0);
                    if (eb.this.st(ixVar.k(), zwVar)) {
                        return;
                    }
                    if (!zwVar.zc() || eb.this.st(stVar)) {
                        eb.this.st(ixVar.k(), -4, com.byazt.hv.mi.st(-4), ixVar2);
                        return;
                    }
                    if (stVar.ix().size() > 1) {
                        if (dm.st(eb.this.st() ? 7 : 8).st("mix_ad", new dm.ix.st().st(ixVar).st(zwVar).st())) {
                            com.byazt.hv.st.st(stVar.ix());
                        }
                    }
                    if (eb.this.st != null) {
                        eb.this.st.ix().st(ixVar, zwVar);
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("src_req_id", zwVar.su());
                        jSONObject.put("is_map", zwVar.lo());
                    } catch (Exception unused) {
                    }
                    com.byazt.vl.ax.st().st(zwVar, "stats_reward_full_preload", jSONObject);
                }
            });
        }
    }
}
