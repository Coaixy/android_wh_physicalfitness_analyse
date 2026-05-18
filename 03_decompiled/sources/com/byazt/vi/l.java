package com.byazt.vi;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hd.ix;
import com.byazt.hv.i;
import com.byazt.hv.jf;
import com.byazt.id.lg;
import com.byazt.iv.mp;
import com.byazt.iv.uh;
import com.byazt.iv.x;
import com.byazt.lf.eb;
import com.byazt.ln.dm;
import com.byazt.qo.mi;
import com.byazt.sv.st;
import com.byazt.tmb.ez;
import com.byazt.tmb.jz;
import com.byazt.tmb.s;
import com.byazt.tmb.zw;
import com.byazt.uj.ek;
import com.byazt.wg.l;
import com.byazt.yq.re;
import com.byazt.za.k;
import com.byazt.zc.st;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoLandscapeActivity;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.umeng.socialize.common.SocializeConstants;
import com.umeng.socialize.tracker.a;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends ek {
    public int ax;
    public com.byazt.fv.l c;
    public boolean dw;
    public boolean ek;
    public String f;
    public final Context ix;
    public String iy;
    public final com.byazt.cy.ix k;
    public final zw l;
    public com.byazt.ro.st lg;
    public com.byazt.ro.st m;
    public long mi;
    public boolean q;
    public String re;
    public com.byazt.sv.st sl;
    public com.byazt.yl.ix st;
    public String t;
    public com.byazt.ro.ix v;
    public final AtomicBoolean dm = new AtomicBoolean(false);
    public int e = 1;
    public int g = -1;
    public Double jf = null;
    public boolean i = false;
    public boolean p = false;
    public long x = System.currentTimeMillis();
    public boolean eb = false;

    public l(Context context, zw zwVar, com.byazt.cy.ix ixVar) {
        this.ix = context;
        this.l = zwVar;
        this.k = ixVar;
        this.t = zwVar.hashCode() + zwVar.kr() + hashCode();
        st(zwVar, ixVar);
    }

    private void t() {
        st.st(this.t, new com.byazt.ro.st(null) { // from class: com.byazt.vi.l.3
            @Override // com.byazt.ro.st
            public void eb() {
                if (l.this.lg != null) {
                    l.this.lg.eb();
                }
            }

            @Override // com.byazt.ro.st
            public void ix() {
                l.this.k(1);
                if (l.this.lg != null) {
                    l.this.lg.ix();
                }
            }

            @Override // com.byazt.ro.st
            public void k() {
                if (l.this.lg != null) {
                    l.this.lg.k();
                }
            }

            @Override // com.byazt.ro.st
            public void l() {
                if (l.this.lg != null) {
                    l.this.lg.l();
                }
            }

            @Override // com.byazt.ro.st
            public void st(Bundle bundle) {
                l.this.st(false, bundle != null ? bundle.getBoolean("has_show_event") : false);
                if (l.this.lg != null) {
                    l.this.lg.st(bundle);
                }
            }

            @Override // com.byazt.ro.st
            public void st() {
                l.this.m();
                if (l.this.lg != null) {
                    l.this.lg.st();
                }
            }

            @Override // com.byazt.ro.st
            public void st(boolean z, int i, String str, int i2, String str2) {
                if (l.this.lg != null) {
                    l.this.lg.st(z, i, str, i2, str2);
                }
            }

            @Override // com.byazt.ro.st
            public void st(boolean z, int i, Bundle bundle) {
                if (l.this.lg != null) {
                    l.this.lg.st(z, i, bundle);
                }
            }
        });
        if (this.m != null) {
            st.st(jz.st(this.t), this.m);
        }
        if (this.v != null) {
            l(true);
            st.st(jz.ix(this.t), this.v);
        }
    }

    public void dm() {
        com.byazt.yl.ix ixVar = this.st;
        if (ixVar != null) {
            ixVar.st(v(), com.byazt.sh.ix.CREATE);
        }
    }

    @Override // com.byazt.uj.ek
    public re eb() {
        return new k();
    }

    public void finalize() throws Throwable {
        super.finalize();
        k(3);
    }

    public void lg() {
        com.byazt.yl.ix ixVar = this.st;
        if (ixVar != null) {
            ixVar.st(v(), com.byazt.sh.ix.START);
        }
    }

    public void m() {
        com.byazt.yl.ix ixVar = this.st;
        if (ixVar != null) {
            ixVar.st(v(), com.byazt.sh.ix.CLICK);
        }
    }

    public void mi() {
        if (this.l == null || this.k == null || this.ek || this.dw || jf.ix().ye() != 0) {
            return;
        }
        try {
            if (this.eb) {
                mi.st().st(this.k);
            }
        } catch (Throwable unused) {
        }
    }

    public void re() {
        if (this.dm.get()) {
            return;
        }
        this.eb = true;
    }

    public String v() {
        zw zwVar = this.l;
        if (zwVar == null) {
            return null;
        }
        return zwVar.st();
    }

    public void ix(int i) {
        this.e = i;
    }

    @Override // com.byazt.uj.ek
    public long k() {
        return this.mi;
    }

    public void l(int i) {
        this.g = i;
    }

    public void st(final zw zwVar, final com.byazt.cy.ix ixVar) {
        if (zwVar == null || ixVar == null) {
            return;
        }
        com.byazt.yl.ix ixVar2 = (com.byazt.yl.ix) com.byazt.wg.k.st(1);
        this.st = ixVar2;
        ixVar2.l(v());
        this.st.st(v(), new com.byazt.fe.ix());
        this.st.st(v(), new l.st() { // from class: com.byazt.vi.l.1
            @Override // com.byazt.wg.l.st
            public void st(com.byazt.wg.st stVar) {
                if (stVar instanceof com.byazt.lq.ix) {
                    com.byazt.lq.ix ixVar3 = (com.byazt.lq.ix) stVar;
                    ixVar3.re = zwVar;
                    com.byazt.cy.ix ixVar4 = ixVar;
                    if (ixVar4 != null) {
                        ixVar3.ix = 7;
                        ixVar3.l = ixVar4.k();
                    }
                }
            }
        });
        dm();
    }

    public void ix(String str) {
        this.f = str;
    }

    public void k(final int i) {
        com.byazt.yl.ix ixVar = this.st;
        if (ixVar != null) {
            ixVar.st(v(), com.byazt.sh.ix.END, new l.st() { // from class: com.byazt.vi.l.6
                @Override // com.byazt.wg.l.st
                public void st(com.byazt.wg.st stVar) {
                    if (stVar instanceof com.byazt.lq.ix) {
                        ((com.byazt.lq.ix) stVar).k = i;
                    }
                }
            });
        }
    }

    @Override // com.byazt.uj.ek
    public int l() {
        zw zwVar = this.l;
        if (zwVar == null) {
            return -1;
        }
        if (x.l(zwVar)) {
            return 2;
        }
        if (x.k(this.l)) {
            return 1;
        }
        return com.byazt.sqp.st.st(this.l) ? 3 : 0;
    }

    @Override // com.byazt.uj.ek
    public void ix(com.byazt.ro.st stVar) {
        if (this.dm.get()) {
            st.st(jz.st(this.t), stVar);
        } else {
            this.m = stVar;
        }
    }

    @Override // com.byazt.uj.ek
    public Map<String, Object> ix() {
        zw zwVar = this.l;
        if (zwVar == null) {
            return null;
        }
        Map<String, Object> hn = zwVar.hn();
        if (hn == null) {
            hn = new HashMap<>();
        }
        hn.put("expireTimestamp", Long.valueOf(k()));
        hn.put("isRDEnable", Boolean.valueOf(s.k(this.l)));
        hn.put("isPangle", Boolean.TRUE);
        hn.put("adSceneType", Integer.valueOf(com.byazt.zrg.k.st(this.l)));
        return hn;
    }

    public void l(String str) {
        this.t = str;
    }

    public void st(boolean z) {
        this.dw = z;
    }

    public void l(boolean z) {
        this.q = z;
    }

    public void st(com.byazt.fv.l lVar) {
        this.c = lVar;
    }

    public void st(int i) {
        this.ax = i;
    }

    public void st(String str) {
        this.iy = str;
    }

    @Override // com.byazt.uj.ek
    public void st(com.byazt.ro.st stVar) {
        if (this.dm.get()) {
            st.st(this.t, stVar);
        } else {
            this.lg = stVar;
        }
    }

    public void ix(boolean z) {
        this.ek = z;
    }

    @Override // com.byazt.uj.ek
    public void st(com.byazt.ro.ix ixVar) {
        if (this.dm.get()) {
            l(true);
            st.st(jz.ix(this.t), ixVar);
        } else {
            this.v = ixVar;
        }
    }

    @Override // com.byazt.uj.dm
    public void ix(Double d) {
        this.jf = d;
    }

    @Override // com.byazt.uj.ek
    public void st(com.byazt.pll.l lVar) {
        this.sl = st.C0276st.st(lVar);
    }

    @Override // com.byazt.uj.ek
    public int st() {
        zw zwVar = this.l;
        if (zwVar == null) {
            return -1;
        }
        return zwVar.hb();
    }

    public void st(long j) {
        this.mi = j;
    }

    @Override // com.byazt.uj.ek
    public void st(Activity activity) {
        Intent intent;
        lg();
        zw zwVar = this.l;
        String oe = zwVar != null ? zwVar.oe() : "";
        zw zwVar2 = this.l;
        new st.C0327st().eb(zwVar2 != null ? zwVar2.yj() : "0").st("rewarded_video").ix("show_start").k(oe).st((com.byazt.ao.st) null);
        if (activity != null && activity.isFinishing()) {
            ax.k("TTRewardVideoAdImpl", "showRewardVideoAd error1: activity is finishing");
            activity = null;
        }
        if (this.dm.get()) {
            return;
        }
        this.dm.set(true);
        zw zwVar3 = this.l;
        if (zwVar3 == null || ez.ek(zwVar3) == null) {
            return;
        }
        if (st() == 4) {
            com.byazt.nf.mi.st(new lg("reward_register_download") { // from class: com.byazt.vi.l.2
                @Override // java.lang.Runnable
                public void run() {
                    dm.st(l.this.ix, l.this.l, "rewarded_video").st(l.this.sl);
                }
            });
        }
        com.byazt.hv.ix.st().put("reward_video_show_time", System.currentTimeMillis());
        Context context = activity == null ? this.ix : activity;
        if (context == null) {
            context = jf.getContext();
        }
        t();
        if (this.l.br() == 2) {
            intent = new Intent(context, (Class<?>) TTRewardVideoLandscapeActivity.class);
        } else {
            intent = new Intent(context, (Class<?>) TTRewardVideoActivity.class);
        }
        if (activity == null) {
            intent.addFlags(268435456);
        }
        if (this.ek) {
            intent.putExtra("is_play_again", true);
            intent.putExtra("play_again_count", this.e);
        } else {
            this.ax = uh.sl(this.l);
        }
        if (this.dw) {
            intent.putExtra("is_second_page", true);
        }
        intent.putExtra("source_rit_id", this.ax);
        intent.putExtra("custom_play_again", this.q);
        com.byazt.cy.ix ixVar = this.k;
        if (ixVar != null) {
            intent.putExtra("media_extra", ixVar.t());
            intent.putExtra(a.h, this.k.i());
            intent.putExtra(SocializeConstants.TENCENT_UID, this.k.ax());
            intent.putExtra(MediationConstant.REWARD_NAME, this.k.x());
            intent.putExtra(MediationConstant.REWARD_AMOUNT, this.k.c());
            intent.putExtra("is_adm", !TextUtils.isEmpty(this.k.jf()));
        }
        if (this.ek && !TextUtils.isEmpty(this.iy) && !TextUtils.isEmpty(this.f)) {
            intent.putExtra("reward_again_name", this.iy);
            intent.putExtra("reward_again_amount", this.f);
        }
        intent.putExtra("is_preload", this.eb);
        intent.putExtra("object_create_ts", this.x);
        Double d = this.jf;
        intent.putExtra("_client_bidding_aution_price", d != null ? String.valueOf(d) : "");
        if (!TextUtils.isEmpty(this.re)) {
            intent.putExtra("rit_scene", this.re);
        }
        int i = this.g;
        if (i != -1) {
            intent.putExtra("key_video_cache_callback", i);
        }
        uh.st(intent, this.l);
        intent.putExtra("multi_process_key", this.t);
        com.byazt.fv.l lVar = this.c;
        if (lVar != null) {
            intent.putExtra("insert_ad_bundle", lVar.lg().toString());
        }
        st(context, intent);
        com.byazt.uk.k.st().st(this.l).st(7);
    }

    private void st(Context context, Intent intent) {
        com.byazt.hd.ix.st(context, intent, new ix.st() { // from class: com.byazt.vi.l.4
            @Override // com.byazt.hd.ix.st
            public void st() {
            }

            @Override // com.byazt.hd.ix.st
            public void st(Throwable th) {
                ax.l("TTRewardVideoAdImpl", "show reward video error: ", th);
            }
        });
        if (this.k == null) {
            return;
        }
        com.byazt.aq.st st = com.byazt.aq.st.st();
        com.byazt.cy.ix ixVar = this.k;
        st.st(ixVar, ixVar.k());
        if (jz.st(this.l)) {
            com.byazt.aq.st.st().ix(this.k, jz.k(this.l));
        }
        if (!this.dw && !this.ek) {
            com.byazt.qo.l.st(7, this.l);
        }
        mi();
    }

    @Override // com.byazt.uj.ek
    public void st(Activity activity, Object obj, String str) {
        if (obj == null) {
            ax.k("TTRewardVideoAdImpl", "The param ritScenes can not be null!");
            return;
        }
        String st = eb.st(obj);
        if ("customize_scenes".equalsIgnoreCase(st)) {
            this.re = str;
        } else {
            this.re = st;
        }
        st(activity);
    }

    @Override // com.byazt.uj.dm
    public void st(Double d) {
        if (this.i) {
            return;
        }
        mp.st(this.l, d);
        this.i = true;
    }

    @Override // com.byazt.uj.dm
    public void st(Double d, String str, String str2) {
        if (this.p) {
            return;
        }
        mp.st(this.l, d, str, str2);
        this.p = true;
    }

    @Override // com.byazt.uj.dm
    public void st(com.byazt.pll.ix ixVar) {
        zw zwVar = this.l;
        if (zwVar != null) {
            i.st(zwVar.db(), ixVar, com.byazt.pll.ix.class);
        }
    }

    public void st(final boolean z, final boolean z2) {
        com.byazt.yl.ix ixVar = this.st;
        if (ixVar != null) {
            ixVar.st(v(), com.byazt.sh.ix.SHOW, new l.st() { // from class: com.byazt.vi.l.5
                @Override // com.byazt.wg.l.st
                public void st(com.byazt.wg.st stVar) {
                    if (stVar instanceof com.byazt.lq.ix) {
                        com.byazt.lq.ix ixVar2 = (com.byazt.lq.ix) stVar;
                        ixVar2.mi = z;
                        ixVar2.dm = z2 ? 1 : 0;
                    }
                }
            });
        }
    }
}
