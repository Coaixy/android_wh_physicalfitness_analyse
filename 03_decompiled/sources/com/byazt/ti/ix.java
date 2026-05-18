package com.byazt.ti;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.byazt.aji.NativeExpressView;
import com.byazt.aji.dw;
import com.byazt.aji.re;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.iv.j;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.iv.wy;
import com.byazt.jx.st;
import com.byazt.ln.dm;
import com.byazt.tmb.ez;
import com.byazt.tmb.ja;
import com.byazt.tmb.m;
import com.byazt.tmb.zw;
import com.byazt.us.ek;
import com.byazt.us.sl;
import com.byazt.yt.FullRewardExpressView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FRC_LEVEL, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public com.byazt.aji.eb dm;
    public boolean e;
    public final boolean ek;
    public final zw ix;
    public FullRewardExpressView iy;
    public boolean k;
    public final String l;
    public com.byazt.rv.st lg;
    public com.byazt.sv.l m;
    public re mi;
    public int re;
    public boolean sl;
    public final TTBaseVideoActivity st;
    public long t;
    public ViewGroup v;
    public final AtomicBoolean ax = new AtomicBoolean(false);
    public boolean eb = false;

    public ix(final TTBaseVideoActivity tTBaseVideoActivity, zw zwVar, String str, boolean z, boolean z2) {
        this.m = null;
        this.st = tTBaseVideoActivity;
        this.ix = zwVar;
        this.l = str;
        this.ek = z;
        this.e = z2;
        re reVar = new re(tTBaseVideoActivity, zwVar, str, uh.l(str)) { // from class: com.byazt.ti.ix.1
            @Override // com.byazt.aji.re, com.byazt.rv.ix, com.byazt.rv.k
            public void st(View view, m mVar) {
                super.st(view, mVar);
                tTBaseVideoActivity.st(2);
            }
        };
        this.mi = reVar;
        ((com.byazt.cbt.st) reVar.st(com.byazt.cbt.st.class)).st(tTBaseVideoActivity.st(zwVar));
        com.byazt.aji.eb ebVar = new com.byazt.aji.eb(tTBaseVideoActivity, zwVar, str, uh.l(str)) { // from class: com.byazt.ti.ix.2
            @Override // com.byazt.aji.eb, com.byazt.rv.ix, com.byazt.rv.k
            public void st(View view, m mVar) {
                super.st(view, mVar);
                com.byazt.hmp.ix ixVar = (com.byazt.hmp.ix) this.dm.st(com.byazt.hmp.ix.class);
                if (ixVar == null || !ixVar.ix(view)) {
                    return;
                }
                tTBaseVideoActivity.st(2);
            }
        };
        this.dm = ebVar;
        ((com.byazt.cbt.st) ebVar.st(com.byazt.cbt.st.class)).st(tTBaseVideoActivity.st(zwVar));
        com.byazt.rv.st stVar = new com.byazt.rv.st(tTBaseVideoActivity, zwVar, str, 7);
        this.lg = stVar;
        tTBaseVideoActivity.st((com.byazt.cbt.l) stVar.st(com.byazt.cbt.l.class));
        ((com.byazt.cbt.st) this.lg.st(com.byazt.cbt.st.class)).st(tTBaseVideoActivity.st(zwVar));
        if (zwVar.hb() == 4) {
            this.m = dm.st(tTBaseVideoActivity, zwVar, str);
            final String yj = st().yj();
            this.m.st(new com.byazt.sv.st() { // from class: com.byazt.ti.ix.3
                @Override // com.byazt.sv.st
                public void ix(long j, long j2, String str2, String str3) {
                    com.byazt.ii.st.ix(yj, j, j2);
                }

                @Override // com.byazt.sv.st
                public void l(long j, long j2, String str2, String str3) {
                    com.byazt.ii.st.l(yj, j, j2);
                }

                @Override // com.byazt.sv.st
                public void st() {
                    com.byazt.ii.st.st(yj);
                }

                @Override // com.byazt.sv.st
                public void st(long j, long j2, String str2, String str3) {
                    com.byazt.ii.st.st(yj, j, j2);
                }

                @Override // com.byazt.sv.st
                public void st(long j, String str2, String str3) {
                    com.byazt.ii.st.ix(yj);
                }

                @Override // com.byazt.sv.st
                public void st(String str2, String str3) {
                    com.byazt.ii.st.l(yj);
                }
            });
        }
    }

    public void dm() {
        com.byazt.sv.l lVar = this.m;
        if (lVar != null) {
            lVar.l();
        }
        FullRewardExpressView fullRewardExpressView = this.iy;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.sl();
        }
        zw zwVar = this.ix;
        j.ix(zwVar != null ? zwVar.dm() : 0);
    }

    public st.InterfaceC0200st eb() {
        return new st.InterfaceC0200st() { // from class: com.byazt.ti.ix.4
            @Override // com.byazt.jx.st.InterfaceC0200st
            public void ix() {
                ix.this.mi();
            }

            @Override // com.byazt.jx.st.InterfaceC0200st
            public void l() {
            }

            @Override // com.byazt.jx.st.InterfaceC0200st
            public void st() {
                ix.this.sl = true;
            }

            @Override // com.byazt.jx.st.InterfaceC0200st
            public void st(int i, String str) {
                ix.this.mi();
            }

            @Override // com.byazt.jx.st.InterfaceC0200st
            public void st(long j, long j2) {
                tp.st((View) ix.this.v, 8);
                ix.this.t = j;
            }
        };
    }

    public String ix() {
        return this.l;
    }

    public int k() {
        if (!ja.m(this.ix)) {
            return 1;
        }
        if (this.sl) {
            int ix = ja.ix(this.ix) - this.re;
            this.re = ja.ix(this.ix);
            return ix;
        }
        if (this.re >= ja.ix(this.ix)) {
            return 0;
        }
        this.re++;
        return 1;
    }

    public com.byazt.rv.st l() {
        return this.lg;
    }

    public void lg() {
        if (this.ek) {
            this.st.st(this.ix, this.lg);
        }
    }

    public com.byazt.o.re m() {
        com.byazt.o.re st = ez.st(1, this.ix);
        st.setCid(this.ix.yj());
        st.setWidth(100);
        st.setHeight(100);
        st.setLogExtra(this.ix.oe());
        st.setQuiet(this.k);
        return st;
    }

    public void mi() {
        tp.st((View) this.v, 0);
        this.st.t();
    }

    public boolean re() {
        return this.k;
    }

    public void sl() {
        if (this.e) {
            return;
        }
        this.e = true;
        com.byazt.cy.ix st = wy.st(7);
        if (ez.ek(this.ix) != null) {
            com.byazt.o.re st2 = ez.st(1, this.ix);
            st2.putExtra("material_meta", this.ix);
            st2.putExtra("ad_slot", Integer.valueOf(st != null ? st.g() : 0));
            com.byazt.hi.l.st(st2, new sl.st() { // from class: com.byazt.ti.ix.5
                @Override // com.byazt.us.sl.st
                public void cancel(ek ekVar, int i) {
                }

                @Override // com.byazt.us.sl.st
                public void onVideoPreloadFail(ek ekVar, int i, String str) {
                    ekVar.getUrl();
                    ekVar.getPreloadSize();
                }

                @Override // com.byazt.us.sl.st
                public void onVideoPreloadSuccess(ek ekVar, int i) {
                    ekVar.getUrl();
                    ekVar.getPreloadSize();
                }
            });
        }
    }

    public long v() {
        return this.t;
    }

    public void ix(boolean z) {
        this.ix.sl(z);
    }

    public FullRewardExpressView ix(float f, float f2) {
        if (this.iy == null) {
            st(f, f2);
        }
        return this.iy;
    }

    public zw st() {
        return this.ix;
    }

    public void st(ViewGroup viewGroup, ViewGroup viewGroup2, FullRewardExpressView fullRewardExpressView) {
        this.v = viewGroup2;
        if (viewGroup == null || fullRewardExpressView == null || st() == null) {
            return;
        }
        com.byazt.sv.l lVar = this.m;
        if (lVar != null) {
            lVar.ix();
            if (fullRewardExpressView.getContext() != null && (fullRewardExpressView.getContext() instanceof Activity)) {
                this.m.st((Activity) fullRewardExpressView.getContext());
            }
        }
        this.mi.st(fullRewardExpressView);
        ((com.byazt.sn.st) this.mi.st(com.byazt.sn.st.class)).st(this.m);
        fullRewardExpressView.setClickListener(this.mi);
        this.dm.st(fullRewardExpressView);
        ((com.byazt.sn.st) this.dm.st(com.byazt.sn.st.class)).st(this.m);
        fullRewardExpressView.setClickCreativeListener(this.dm);
        this.lg.st(viewGroup);
        ((com.byazt.sn.st) this.lg.st(com.byazt.sn.st.class)).st(this.m);
        ImageView imageView = new ImageView(this.st);
        com.byazt.va.ix.st(this.ix.r().get(0)).to(imageView);
        this.v.addView(imageView);
    }

    public void st(boolean z) {
        this.k = z;
    }

    public void st(NativeExpressView nativeExpressView) {
        if (this.ax.getAndSet(true)) {
            return;
        }
        Map<String, Object> st = this.st.st(this.ix);
        dw.st(st, this.ix, nativeExpressView);
        com.byazt.zc.k.st(this.ix, this.l, st, this.st.gu());
        com.byazt.bq.st.st().k();
        zw zwVar = this.ix;
        j.st(zwVar != null ? zwVar.dm() : 0);
    }

    public void st(float f, float f2) {
        FullRewardExpressView fullRewardExpressView = new FullRewardExpressView(this.st, st(), wy.st(7, String.valueOf(uh.sl(st())), f, f2), ix(), false, null);
        this.iy = fullRewardExpressView;
        fullRewardExpressView.getAdShowTime().st(true);
        this.iy.setExpressInteractionListener(new com.byazt.aji.st() { // from class: com.byazt.ti.ix.6
            @Override // com.byazt.aji.st
            public void st(View view, float f3, float f4) {
                ix.this.eb = true;
            }
        });
        this.iy.e();
    }
}
