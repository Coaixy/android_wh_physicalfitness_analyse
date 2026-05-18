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
import com.byazt.nf.mi;
import com.byazt.sv.st;
import com.byazt.tmb.ez;
import com.byazt.tmb.zw;
import com.byazt.uj.v;
import com.byazt.yq.k;
import com.byazt.zc.st;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTFullScreenVideoActivity;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTFullScreenVideoLandscapeActivity;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends v {
    public com.byazt.vj.st ax;
    public com.byazt.fv.l e;
    public long eb;
    public com.byazt.sv.st ek;
    public final zw ix;
    public boolean iy;
    public String k;
    public final String mi;
    public final Context st;
    public com.byazt.cy.ix t;
    public final AtomicBoolean re = new AtomicBoolean(false);
    public int dm = -1;
    public Double lg = null;
    public boolean m = false;
    public boolean v = false;
    public long sl = System.currentTimeMillis();
    public boolean l = false;

    public ix(Context context, zw zwVar, com.byazt.cy.ix ixVar) {
        this.st = context;
        this.ix = zwVar;
        this.t = ixVar;
        this.mi = zwVar.hashCode() + zwVar.kr() + hashCode();
        com.byazt.zu.st.st(zwVar, ixVar, 8, dm());
    }

    private void m() {
        if (this.ax != null) {
            st.st(this.mi, new com.byazt.vj.st(null) { // from class: com.byazt.vi.ix.2
                @Override // com.byazt.vj.st
                public void ix() {
                    com.byazt.zu.st.l(ix.this.dm(), 1);
                    if (ix.this.ax != null) {
                        ix.this.ax.ix();
                    }
                }

                @Override // com.byazt.vj.st
                public void k() {
                    if (ix.this.ax != null) {
                        ix.this.ax.k();
                    }
                }

                @Override // com.byazt.vj.st
                public void l() {
                    if (ix.this.ax != null) {
                        ix.this.ax.l();
                    }
                }

                @Override // com.byazt.vj.st
                public void st(Bundle bundle) {
                    com.byazt.zu.st.st(ix.this.dm(), false, bundle != null ? bundle.getBoolean("has_show_event") : false);
                    if (ix.this.ax != null) {
                        ix.this.ax.st(bundle);
                    }
                }

                @Override // com.byazt.vj.st
                public void st() {
                    com.byazt.zu.st.l(ix.this.dm());
                    if (ix.this.ax != null) {
                        ix.this.ax.st();
                    }
                }
            });
        }
    }

    public String dm() {
        zw zwVar = this.ix;
        if (zwVar == null) {
            return null;
        }
        return zwVar.st();
    }

    @Override // com.byazt.uj.v
    public k eb() {
        return new com.byazt.za.ix();
    }

    public void finalize() throws Throwable {
        super.finalize();
        com.byazt.zu.st.l(dm(), 3);
    }

    public void mi() {
        if (this.ix == null || this.t == null || this.iy || jf.ix().ye() != 0) {
            return;
        }
        try {
            boolean z = this.l;
            if (this.t == null || !z) {
                return;
            }
            com.byazt.qo.ix.st().st(this.t);
        } catch (Throwable unused) {
        }
    }

    public void re() {
        if (this.re.get()) {
            return;
        }
        this.l = true;
    }

    @Override // com.byazt.uj.v
    public Map<String, Object> ix() {
        zw zwVar = this.ix;
        if (zwVar == null) {
            return null;
        }
        Map<String, Object> hn = zwVar.hn();
        hn.put("expireTimestamp", Long.valueOf(k()));
        hn.put("adSceneType", Integer.valueOf(com.byazt.zrg.k.st(this.ix)));
        return hn;
    }

    @Override // com.byazt.uj.v
    public long k() {
        return this.eb;
    }

    @Override // com.byazt.uj.v
    public int l() {
        zw zwVar = this.ix;
        if (zwVar == null) {
            return -1;
        }
        if (x.l(zwVar)) {
            return 2;
        }
        if (x.k(this.ix)) {
            return 1;
        }
        return com.byazt.sqp.st.st(this.ix) ? 3 : 0;
    }

    public void st(boolean z) {
        this.iy = z;
    }

    public void st(com.byazt.fv.l lVar) {
        this.e = lVar;
    }

    public void st(int i) {
        this.dm = i;
    }

    @Override // com.byazt.uj.v
    public void st(com.byazt.vj.st stVar) {
        if (this.re.get()) {
            st.st(this.mi, stVar);
        }
        this.ax = stVar;
    }

    @Override // com.byazt.uj.dm
    public void ix(Double d) {
        this.lg = d;
    }

    @Override // com.byazt.uj.v
    public void st(com.byazt.pll.l lVar) {
        this.ek = st.C0276st.st(lVar);
    }

    @Override // com.byazt.uj.v
    public int st() {
        zw zwVar = this.ix;
        if (zwVar == null) {
            return -1;
        }
        return zwVar.hb();
    }

    @Override // com.byazt.uj.v
    public void st(Activity activity) {
        Intent intent;
        com.byazt.zu.st.ix(dm());
        zw zwVar = this.ix;
        String oe = zwVar != null ? zwVar.oe() : "";
        zw zwVar2 = this.ix;
        new st.C0327st().eb(zwVar2 != null ? zwVar2.yj() : "0").st("fullscreen_interstitial_ad").ix("show_start").k(oe).st((com.byazt.ao.st) null);
        if (activity != null && activity.isFinishing()) {
            ax.k("TTFullScreenVideoAdImpl", "showFullScreenVideoAd error1: activity is finishing");
            activity = null;
        }
        if (this.re.get()) {
            return;
        }
        this.re.set(true);
        zw zwVar3 = this.ix;
        if (zwVar3 != null) {
            if (ez.ek(zwVar3) == null && this.ix.r() == null) {
                return;
            }
            if (st() == 4) {
                mi.st(new lg("full_register_download") { // from class: com.byazt.vi.ix.1
                    @Override // java.lang.Runnable
                    public void run() {
                        dm.st(ix.this.st, ix.this.ix, "fullscreen_interstitial_ad").st(ix.this.ek);
                    }
                });
            }
            com.byazt.hv.ix.st().get("full_video_show_time", System.currentTimeMillis());
            Context context = activity == null ? this.st : activity;
            if (context == null) {
                context = jf.getContext();
            }
            m();
            if (this.ix.br() == 2) {
                intent = new Intent(context, (Class<?>) TTFullScreenVideoLandscapeActivity.class);
            } else {
                intent = new Intent(context, (Class<?>) TTFullScreenVideoActivity.class);
            }
            if (activity == null) {
                intent.addFlags(268435456);
            }
            if (this.t != null) {
                intent.putExtra("is_adm", !TextUtils.isEmpty(r7.jf()));
            }
            intent.putExtra("is_preload", this.l);
            intent.putExtra("object_create_ts", this.sl);
            Double d = this.lg;
            intent.putExtra("_client_bidding_aution_price", d != null ? String.valueOf(d) : "");
            if (!TextUtils.isEmpty(this.k)) {
                intent.putExtra("rit_scene", this.k);
            }
            int i = this.dm;
            if (i != -1) {
                intent.putExtra("key_video_cache_callback", i);
            }
            if (this.iy) {
                intent.putExtra("is_second_page", true);
            }
            uh.st(intent, this.ix);
            intent.putExtra("multi_process_key", this.mi);
            com.byazt.fv.l lVar = this.e;
            if (lVar != null) {
                intent.putExtra("insert_ad_bundle", lVar.lg().toString());
            }
            st(context, intent);
            com.byazt.uk.k.st().st(this.ix).st(8);
        }
    }

    private void st(Context context, Intent intent) {
        com.byazt.hd.ix.st(context, intent, new ix.st() { // from class: com.byazt.vi.ix.3
            @Override // com.byazt.hd.ix.st
            public void st() {
            }

            @Override // com.byazt.hd.ix.st
            public void st(Throwable th) {
                ax.l("TTFullScreenVideoAdImpl", "show full screen video error: ", th);
            }
        });
        if (this.t == null) {
            return;
        }
        com.byazt.aq.st st = com.byazt.aq.st.st();
        com.byazt.cy.ix ixVar = this.t;
        st.st(ixVar, ixVar.k());
        if (!this.iy) {
            com.byazt.qo.l.st(8, this.ix);
        }
        mi();
    }

    @Override // com.byazt.uj.v
    public void st(Activity activity, Object obj, String str) {
        if (obj == null) {
            ax.k("TTFullScreenVideoAdImpl", "The param ritScenes can not be null!");
            return;
        }
        String st = eb.st(obj);
        if ("customize_scenes".equalsIgnoreCase(st)) {
            this.k = str;
        } else {
            this.k = st;
        }
        st(activity);
    }

    public void st(long j) {
        this.eb = j;
    }

    @Override // com.byazt.uj.dm
    public void st(Double d) {
        if (this.m) {
            return;
        }
        mp.st(this.ix, d);
        this.m = true;
    }

    @Override // com.byazt.uj.dm
    public void st(Double d, String str, String str2) {
        if (this.v) {
            return;
        }
        mp.st(this.ix, d, str, str2);
        this.v = true;
    }

    @Override // com.byazt.uj.dm
    public void st(com.byazt.pll.ix ixVar) {
        zw zwVar = this.ix;
        if (zwVar != null) {
            i.st(zwVar.db(), ixVar, com.byazt.pll.ix.class);
        }
    }
}
