package com.byazt.mj;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.aji.v;
import com.byazt.hb.re;
import com.byazt.hd.ab;
import com.byazt.hd.ax;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.iv.uh;
import com.byazt.iv.wy;
import com.byazt.jm.eb;
import com.byazt.jx.st;
import com.byazt.ka.TTProgressBar;
import com.byazt.tmb.ja;
import com.byazt.tmb.zw;
import com.byazt.yt.FullRewardExpressView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_200, 2163})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class FullSwiperItemView extends FrameLayout implements ab.st, v {
    public int ax;
    public float dm;
    public boolean e;
    public FrameLayout eb;
    public boolean ek;
    public st f;
    public int g;
    public FrameLayout ix;
    public final ab iy;
    public ix jf;
    public FrameLayout k;
    public FrameLayout l;
    public float lg;
    public com.byazt.mj.st m;
    public TTProgressBar mi;
    public boolean q;
    public FrameLayout re;
    public Context sl;
    public ViewGroup st;
    public com.byazt.zi.st t;
    public FullRewardExpressView v;

    public interface ix {
        void st(View view, float f, float f2);
    }

    public interface st {
        void st();
    }

    public FullSwiperItemView(Context context, com.byazt.mj.st stVar, float f, float f2) {
        super(context);
        this.iy = new ab(Looper.getMainLooper(), this);
        this.m = stVar;
        this.dm = f;
        this.lg = f2;
        this.sl = context;
        setBackgroundColor(0);
        v();
        this.g = uh.sl(stVar.st());
        this.q = stVar.st().er() == 1;
        sl();
        FullRewardExpressView fullRewardExpressView = new FullRewardExpressView(this.st.getContext(), this.m.st(), wy.st(8, String.valueOf(this.g), this.dm, this.lg), this.m.ix(), this.q, null);
        this.v = fullRewardExpressView;
        fullRewardExpressView.getAdShowTime().st(true);
    }

    public void ax() {
        if (this.t != null && this.ek) {
            this.m.lg();
            this.v.ek();
            this.e = true;
            if (zw.ix(this.m.st())) {
                this.iy.sendEmptyMessageDelayed(102, 5000L);
            }
            this.m.st(this.v);
            if (this.v.g()) {
                return;
            }
            this.t.st(this.m.m());
        }
    }

    @Override // com.byazt.aji.v
    public void dm() {
    }

    public void e() {
        com.byazt.zi.st stVar = this.t;
        if (stVar != null) {
            stVar.dm();
        }
    }

    @Override // com.byazt.aji.v
    public void eb() {
    }

    public void ek() {
        com.byazt.zi.st stVar = this.t;
        if (stVar == null) {
            return;
        }
        stVar.re();
    }

    public void f() {
        FullRewardExpressView fullRewardExpressView = this.v;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.sl();
        }
        com.byazt.zi.st stVar = this.t;
        if (stVar != null) {
            stVar.lg();
        }
    }

    @Override // com.byazt.aji.v
    public void ix(int i) {
    }

    public void iy() {
        ab abVar = this.iy;
        if (abVar != null) {
            abVar.removeMessages(102);
        }
    }

    @Override // com.byazt.aji.v
    public void k() {
    }

    @Override // com.byazt.aji.v
    public void l(int i) {
    }

    @Override // com.byazt.aji.v
    public void lg() {
        com.byazt.zrg.st an;
        st stVar = this.f;
        if (stVar != null) {
            stVar.st();
        }
        Context context = this.sl;
        if (!(context instanceof TTBaseVideoActivity) || (an = ((TTBaseVideoActivity) context).an()) == null || an.st() == null) {
            return;
        }
        an.st().l();
    }

    @Override // com.byazt.aji.v
    public void m() {
    }

    @Override // com.byazt.aji.v
    public void mi() {
        st stVar = this.f;
        if (stVar != null) {
            stVar.st();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            zw st2 = this.m.st();
            if (st2 != null && st2.ef() != null) {
                jSONObject.put("refresh_num", this.m.st().ef().l());
            }
        } catch (JSONException e) {
            ax.st(e);
        }
        com.byazt.vl.ax.st().st(this.m.st(), "stats_reward_full_click_express_close", jSONObject);
        Context context = this.sl;
        if (context instanceof Activity) {
            ((Activity) context).finish();
        }
    }

    @Override // com.byazt.aji.v
    public void re() {
        com.byazt.vl.ax.st().k(this.m.st(), "stats_reward_full_click_express_close");
        Context context = this.sl;
        if (context instanceof TTBaseVideoActivity) {
            ((TTBaseVideoActivity) context).an().st().st();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            zw st2 = this.m.st();
            if (st2 != null && st2.ef() != null) {
                jSONObject.put("refresh_num", this.m.st().ef().l());
            }
        } catch (JSONException e) {
            ax.st(e);
        }
        com.byazt.vl.ax.st().st(this.m.st(), "stats_reward_full_click_native_close", jSONObject);
        st stVar = this.f;
        if (stVar != null) {
            stVar.st();
        }
    }

    public void setOnSwiperItemInteractListener(st stVar) {
        this.f = stVar;
    }

    public void setOnSwiperItemRenderResultListener(ix ixVar) {
        this.jf = ixVar;
    }

    @Override // com.byazt.aji.v
    public void setPauseFromExpressView(boolean z) {
    }

    public void sl() {
        zw st2 = this.m.st();
        if (st2 == null) {
            return;
        }
        float po = st2.po();
        int br = st2.br();
        float qe = st2.qe();
        float[] st3 = com.byazt.uy.ix.st(this.sl.getApplicationContext(), st2.po(), st2.br());
        float f = st3[0];
        float f2 = st3[1];
        if (po == 100.0f) {
            this.dm = f;
            this.lg = f2;
            return;
        }
        int[] st4 = com.byazt.uy.ix.st(this.sl.getApplicationContext(), po, qe, br);
        int i = st4[0];
        int i2 = st4[1];
        int i3 = st4[2];
        int i4 = st4[3];
        this.dm = (int) ((f - i) - i3);
        this.lg = (int) ((f2 - i2) - i4);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
    }

    @Override // com.byazt.aji.v
    public void st(float f) {
    }

    public void t() {
        if (this.m == null) {
            return;
        }
        this.mi.setVisibility(0);
        this.v.setExpressInteractionListener(new com.byazt.aji.st() { // from class: com.byazt.mj.FullSwiperItemView.1
            @Override // com.byazt.aji.st
            public void st(View view, float f, float f2) {
                if (FullSwiperItemView.this.jf != null) {
                    FullSwiperItemView.this.jf.st(view, f, f2);
                }
            }

            @Override // com.byazt.aji.st
            public void st(View view, int i) {
                super.st(view, i);
            }
        });
        this.v.setExpressVideoListenerProxy(this);
        this.v.setInteractListener(this.f);
        this.v.setOnVideoSizeChangeListener(new FullRewardExpressView.st() { // from class: com.byazt.mj.FullSwiperItemView.2
            @Override // com.byazt.yt.FullRewardExpressView.st
            public void st(int i) {
                FullSwiperItemView.this.ax = i;
            }
        });
        if (this.v.getParent() != null) {
            ((ViewGroup) this.v.getParent()).removeView(this.v);
        }
        this.eb.addView(this.v);
        this.t = new com.byazt.zi.st(this.st.getContext(), this.l, this.m.st(), null);
        this.t.st(new l(this.m.eb(), ja.l(this.m.st()), new l.st() { // from class: com.byazt.mj.FullSwiperItemView.3
            @Override // com.byazt.mj.FullSwiperItemView.l.st
            public void st() {
                if (FullSwiperItemView.this.sl instanceof TTBaseVideoActivity) {
                    ((TTBaseVideoActivity) FullSwiperItemView.this.sl).au();
                }
            }

            @Override // com.byazt.mj.FullSwiperItemView.l.st
            public void st(long j, long j2) {
                re a2;
                if (FullSwiperItemView.this.v == null || !(FullSwiperItemView.this.sl instanceof TTBaseVideoActivity) || (a2 = ((TTBaseVideoActivity) FullSwiperItemView.this.sl).a()) == null) {
                    return;
                }
                a2.ix(j);
                FullSwiperItemView.this.v.st(String.valueOf(a2.qj()), (int) (a2.z() / 1000), 0, j == j2 || a2.wy());
            }
        }, this.iy));
        this.t.ix(this.q);
        this.v.setVideoController(this.t);
        this.m.st(this.l, this.k, this.v);
        this.v.e();
        this.v.iy();
    }

    public void v() {
        View sl = eb.sl(this.sl);
        addView(sl);
        this.st = (ViewGroup) sl.findViewById(2114387892);
        this.ix = (FrameLayout) sl.findViewById(2114387778);
        this.l = (FrameLayout) sl.findViewById(2114387812);
        this.k = (FrameLayout) sl.findViewById(2114387670);
        this.eb = (FrameLayout) sl.findViewById(2114387821);
        this.re = (FrameLayout) sl.findViewById(2114387679);
        this.mi = (TTProgressBar) sl.findViewById(2114387767);
    }

    @Override // com.byazt.aji.v
    public void eb(int i) {
    }

    @Override // com.byazt.aji.v
    public void k(int i) {
    }

    @Override // com.byazt.aji.v
    public void st(float f, float f2, float f3, float f4, int i) {
    }

    public void ix(boolean z) {
        FullRewardExpressView fullRewardExpressView = this.v;
        if (fullRewardExpressView == null) {
            return;
        }
        if (fullRewardExpressView.g()) {
            Context context = this.sl;
            if (context instanceof TTBaseVideoActivity) {
                ((TTBaseVideoActivity) context).f();
            }
        } else {
            this.v.st((ViewGroup) this.ix, false);
        }
        this.ek = true;
        this.m.l(z);
        ax();
        this.mi.setVisibility(8);
    }

    @Override // com.byazt.aji.v
    public int l() {
        com.byazt.zi.st stVar = this.t;
        if (stVar == null) {
            return 0;
        }
        return (int) (stVar.v() / 1000);
    }

    @Override // com.byazt.aji.v
    public void st(int i) {
    }

    @Override // com.byazt.aji.v
    public void st(int i, String str) {
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_200, 2164})
    public static class l implements st.InterfaceC0200st {
        public final ab eb;
        public final st ix;
        public final int k;
        public boolean l = false;
        public final st.InterfaceC0200st st;

        public interface st {
            void st();

            void st(long j, long j2);
        }

        public l(st.InterfaceC0200st interfaceC0200st, int i, st stVar, ab abVar) {
            this.st = interfaceC0200st;
            this.ix = stVar;
            this.k = i;
            this.eb = abVar;
        }

        @Override // com.byazt.jx.st.InterfaceC0200st
        public void ix() {
            st.InterfaceC0200st interfaceC0200st = this.st;
            if (interfaceC0200st != null) {
                interfaceC0200st.ix();
            }
        }

        @Override // com.byazt.jx.st.InterfaceC0200st
        public void l() {
            st.InterfaceC0200st interfaceC0200st = this.st;
            if (interfaceC0200st != null) {
                interfaceC0200st.l();
            }
        }

        @Override // com.byazt.jx.st.InterfaceC0200st
        public void st() {
            this.l = false;
            st.InterfaceC0200st interfaceC0200st = this.st;
            if (interfaceC0200st != null) {
                interfaceC0200st.st();
            }
            st stVar = this.ix;
            if (stVar != null) {
                stVar.st();
            }
        }

        @Override // com.byazt.jx.st.InterfaceC0200st
        public void st(int i, String str) {
            this.l = false;
            st.InterfaceC0200st interfaceC0200st = this.st;
            if (interfaceC0200st != null) {
                interfaceC0200st.st(i, str);
            }
        }

        @Override // com.byazt.jx.st.InterfaceC0200st
        public void st(long j, long j2) {
            this.eb.removeMessages(102);
            st.InterfaceC0200st interfaceC0200st = this.st;
            if (interfaceC0200st != null) {
                interfaceC0200st.st(j, j2);
            }
            st stVar = this.ix;
            if (stVar != null) {
                stVar.st(j, j2);
            }
        }
    }

    @Override // com.byazt.aji.v
    public void st(zw zwVar) {
    }

    @Override // com.byazt.aji.v
    public void st(boolean z) {
        if (this.q != z) {
            this.q = z;
            com.byazt.zi.st stVar = this.t;
            if (stVar != null) {
                stVar.ix(z);
            }
            Context context = this.sl;
            if (context instanceof TTBaseVideoActivity) {
                ((TTBaseVideoActivity) context).an().st().ix();
            }
            st stVar2 = this.f;
            if (stVar2 != null) {
                stVar2.st();
            }
        }
    }

    @Override // com.byazt.aji.v
    public int ix() {
        com.byazt.zi.st stVar = this.t;
        if (stVar == null || !this.e) {
            return 2;
        }
        if (stVar.jz()) {
            return 5;
        }
        if (this.t.i()) {
            return 1;
        }
        if (this.t.b()) {
            return 2;
        }
        this.t.x();
        return 3;
    }

    @Override // com.byazt.aji.v
    public long st() {
        return this.t.v();
    }

    @Override // com.byazt.hd.ab.st
    public void st(Message message) {
        if (message.what != 102) {
            return;
        }
        com.byazt.mj.st stVar = this.m;
        if (stVar != null) {
            stVar.mi();
        }
        Context context = this.sl;
        if (context instanceof TTBaseVideoActivity) {
            ((TTBaseVideoActivity) context).v();
        }
        st stVar2 = this.f;
        if (stVar2 != null) {
            stVar2.st();
        }
    }
}
