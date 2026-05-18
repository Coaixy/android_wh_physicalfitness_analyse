package com.byazt.qo;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.byazt.hv.q;
import com.byazt.hv.wy;
import com.byazt.id.lg;
import com.byazt.tmb.rt;
import com.byazt.tmb.zw;
import com.byazt.wg.l;
import com.umeng.analytics.pro.f;
import java.util.Map;
import java.util.UUID;

@com.byazt.od.st(st = {0, 1, 76, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class l {
    public final com.byazt.sz.k ix;
    public Context st;

    public l(Context context) {
        this.st = context == null ? jf.getContext() : context.getApplicationContext();
        this.ix = new com.byazt.sz.k(ix());
    }

    private void k(String str) {
        com.byazt.yl.st stVar = (com.byazt.yl.st) com.byazt.wg.k.st(0);
        stVar.l(str);
        stVar.st(str, new com.byazt.fe.st());
    }

    public abstract int ix();

    public void ix(String str) {
        st().st(str, com.byazt.sh.st.START);
    }

    public void l(String str) {
        st().st(str, com.byazt.sh.st.REQ);
    }

    public String ix(Object obj) {
        Map<String, Object> ix;
        if (!(obj instanceof com.byazt.vi.l) || (ix = ((com.byazt.vi.l) obj).ix()) == null || ix.get("request_id") == null) {
            return null;
        }
        return (String) ix.get("request_id");
    }

    public void st(com.byazt.cy.ix ixVar, com.byazt.dnq.eb ebVar, k kVar) {
        st(ixVar, kVar, (com.byazt.nd.l) null, ebVar, (String) null);
        com.byazt.dnq.k.st(ebVar.st(), true, ebVar.l(), 0);
    }

    public void st(final String str) {
        com.byazt.nf.mi.st(new lg("rewardFull preloadOnDestroy") { // from class: com.byazt.qo.l.1
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.cy.ix st = com.byazt.aq.st.st().st(str);
                if (st == null || TextUtils.isEmpty(st.k())) {
                    return;
                }
                zw st2 = com.byazt.be.eb.st(l.this.ix()).st(st.k(), false, 0L);
                if (jf.ix().ix(st.k()) && st2 != null) {
                    if (st2.uh() + st2.gi() < System.currentTimeMillis()) {
                        com.byazt.be.eb.st(l.this.ix()).st(st.k());
                    }
                }
                if (st2 == null) {
                    l.this.st(st);
                }
            }
        });
    }

    public void st(com.byazt.cy.ix ixVar) {
        if (this.ix != null) {
            this.ix.st(ixVar, st(true, System.currentTimeMillis(), ixVar, (com.byazt.nd.l) null, (com.byazt.dnq.eb) null));
        }
    }

    public void st(final com.byazt.cy.ix ixVar, final k kVar) {
        String str;
        if (ixVar != null) {
            ixVar.k();
        }
        if (ixVar == null || !TextUtils.isEmpty(ixVar.jf())) {
            str = null;
        } else {
            str = UUID.randomUUID().toString();
            k(str);
        }
        ix(str);
        if (!com.byazt.kl.lg.st()) {
            st(str, null, false, new com.byazt.th.l(1000, "广告请求开关已关闭,请联系穿山甲管理员"));
            kVar.st(1000, "广告请求开关已关闭,请联系穿山甲管理员");
            return;
        }
        final String str2 = str;
        lg lgVar = new lg("loadRewardVideoAd") { // from class: com.byazt.qo.l.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    l.this.st(ixVar, kVar, (com.byazt.nd.l) null, (com.byazt.dnq.eb) null, str2);
                } catch (Throwable th) {
                    String str3 = " msg = " + th.getMessage();
                    l.this.st(str2, null, false, new com.byazt.th.l(4000, str3));
                    kVar.st(4000, str3);
                    ax.l("RewardFullLoadManager", "reward  component maybe not exist, pls check1", th);
                }
            }
        };
        if (!q.st) {
            ax.k("RewardFullLoadManager", "please exec TTAdSdk.init and TTAdSdk.start before load ad");
            st(str, null, false, new com.byazt.th.l(10000, "please exec TTAdSdk.init and TTAdSdk.start before load ad"));
            kVar.st(10000, "please exec TTAdSdk.init and TTAdSdk.start before load ad");
        } else {
            wy.st(lgVar, ix());
            com.byazt.uz.st.l().st(ix(), ixVar);
        }
    }

    public void st(final com.byazt.cy.ix ixVar, final k kVar, com.byazt.nd.l lVar, final com.byazt.dnq.eb ebVar, final String str) {
        final rt st = st(false, kVar != null ? kVar.st() : System.currentTimeMillis(), ixVar, lVar, ebVar);
        if (this.ix != null) {
            l(str);
            this.ix.st(ixVar, st, new com.byazt.sz.eb() { // from class: com.byazt.qo.l.3
                @Override // com.byazt.sz.eb
                public void st(Object obj, boolean z, zw zwVar) {
                    com.byazt.cy.ix ixVar2;
                    String str2 = str;
                    if (TextUtils.isEmpty(str2) && (ixVar2 = ixVar) != null && !TextUtils.isEmpty(ixVar2.jf()) && (obj instanceof com.byazt.vi.l)) {
                        str2 = l.this.st().ix(l.this.ix(obj));
                    }
                    l.this.st(str2, true);
                    st.st(obj, z ? 3 : 2);
                    l lVar2 = l.this;
                    lVar2.st(str2, lVar2.st(obj), true, null);
                    com.byazt.dnq.eb ebVar2 = ebVar;
                    if (ebVar2 != null && ebVar2.eb()) {
                        ebVar.ix(zwVar);
                    }
                    k kVar2 = kVar;
                    if (kVar2 != null) {
                        kVar2.st(obj);
                    }
                }

                @Override // com.byazt.sz.eb
                public void st(Object obj) {
                    k kVar2 = kVar;
                    if (kVar2 != null) {
                        kVar2.ix(obj);
                    }
                }

                @Override // com.byazt.sz.eb
                public void st(int i, String str2) {
                    l.this.st(str, false);
                    st.st((Object) null, 1);
                    l.this.st(str, null, false, new com.byazt.th.l(i, str2));
                    k kVar2 = kVar;
                    if (kVar2 != null) {
                        kVar2.st(i, str2);
                    }
                }
            });
        }
    }

    private rt st(boolean z, long j, com.byazt.cy.ix ixVar, com.byazt.nd.l lVar, com.byazt.dnq.eb ebVar) {
        boolean z2;
        rt rtVar = new rt();
        rtVar.dm = j;
        if (z) {
            rtVar.st = 2;
        }
        rtVar.re = 2;
        boolean z3 = false;
        if (lVar == null || !lVar.l()) {
            z2 = false;
        } else {
            rtVar.ix = lVar.st();
            rtVar.l = lVar.ix();
            rtVar.f = true;
            z2 = true;
        }
        if (ebVar != null && ebVar.eb()) {
            rtVar.e = ebVar.l();
            rtVar.iy = ebVar.k();
            rtVar.f = true;
            z3 = true;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_playAgain", z2);
        bundle.putBoolean("is_second_page_ad", z3);
        bundle.putBoolean("is_preload", z);
        bundle.putLong(f.p, rtVar.dm);
        rtVar.ek = bundle;
        if (ixVar != null) {
            rtVar.st(ix(), ixVar.k(), 1);
        } else {
            rtVar.st(ix(), "", 1);
        }
        return rtVar;
    }

    public void st(String str, final boolean z) {
        st().st(str, new l.st() { // from class: com.byazt.qo.l.4
            @Override // com.byazt.wg.l.st
            public void st(com.byazt.wg.st stVar) {
                if (stVar instanceof com.byazt.lq.st) {
                    ((com.byazt.lq.st) stVar).ix = z;
                }
            }
        });
        st().st(str, com.byazt.sh.st.RECEIVE);
    }

    public void st(final String str, final String str2, final boolean z, final com.byazt.th.l lVar) {
        st().st(str, new l.st() { // from class: com.byazt.qo.l.5
            @Override // com.byazt.wg.l.st
            public void st(com.byazt.wg.st stVar) {
                if (stVar instanceof com.byazt.lq.st) {
                    com.byazt.lq.st stVar2 = (com.byazt.lq.st) stVar;
                    stVar2.l = z;
                    stVar2.k = lVar;
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    }
                    stVar2.eb.add(str2);
                }
            }
        });
        if (!TextUtils.isEmpty(str2)) {
            ((com.byazt.yl.ix) com.byazt.wg.k.st(1)).st(str2, new l.st() { // from class: com.byazt.qo.l.6
                @Override // com.byazt.wg.l.st
                public void st(com.byazt.wg.st stVar) {
                    if (stVar instanceof com.byazt.lq.ix) {
                        ((com.byazt.lq.ix) stVar).st = str;
                    }
                }
            });
        }
        st().st(str, com.byazt.sh.st.LOADED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.byazt.yl.st st() {
        return (com.byazt.yl.st) com.byazt.wg.k.st(0);
    }

    public String st(Object obj) {
        if (obj instanceof com.byazt.vi.l) {
            return ((com.byazt.vi.l) obj).v();
        }
        if (obj instanceof com.byazt.vi.ix) {
            return ((com.byazt.vi.ix) obj).dm();
        }
        return null;
    }

    public void st(zw zwVar) {
        com.byazt.sz.k kVar = this.ix;
        if (kVar != null) {
            kVar.ix().st(zwVar);
        }
    }

    public static void st(int i, zw zwVar) {
        if (i == 7) {
            mi.st().st(zwVar);
        } else {
            if (i != 8) {
                return;
            }
            ix.st().st(zwVar);
        }
    }

    public zw st(String str, int i) {
        com.byazt.sz.k kVar = this.ix;
        if (kVar != null) {
            return kVar.ix().st(str, i);
        }
        return null;
    }
}
