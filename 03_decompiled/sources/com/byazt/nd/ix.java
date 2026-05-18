package com.byazt.nd;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.byazt.hd.i;
import com.byazt.hd.z;
import com.byazt.hv.ax;
import com.byazt.hv.jf;
import com.byazt.id.lg;
import com.byazt.id.mi;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.ka.TTProgressBar;
import com.byazt.nd.st;
import com.byazt.ps.m;
import com.byazt.qo.k;
import com.byazt.tmb.jz;
import com.byazt.uj.ek;
import com.igexin.push.core.b;
import com.zjwh.android_wh_physicalfitness.mvi.appeal.AppealActivity;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 36, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements st {
    public boolean dm;
    public com.byazt.ua.st ix;
    public int re;
    public final st.InterfaceC0234st st;
    public final AtomicBoolean l = new AtomicBoolean(false);
    public final AtomicBoolean k = new AtomicBoolean(false);
    public final AtomicBoolean eb = new AtomicBoolean(false);
    public int mi = 0;
    public boolean lg = true;
    public String m = "";
    public String v = "";
    public String sl = "";
    public String t = "";
    public String ax = "";

    public ix(st.InterfaceC0234st interfaceC0234st) {
        this.st = interfaceC0234st;
    }

    private void v() {
        mi.ix(new lg("executeMultiProcessCallback") { // from class: com.byazt.nd.ix.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ax.st.st(com.byazt.ch.st.st(jf.getContext()).st(5)).l(jz.ix(ix.this.st.ix()), "recycleRes", null);
                } catch (Throwable unused) {
                }
            }
        }, 5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lg() {
        try {
            this.l.set(true);
            String k = jz.k(this.st.st());
            if (TextUtils.isEmpty(k)) {
                k = String.valueOf(this.re);
            }
            if (TextUtils.isEmpty(k)) {
                k = String.valueOf(uh.sl(this.st.st()));
            }
            com.byazt.qo.mi.st().st(com.byazt.aq.st.st().st(k), jz.l(this.st.st()), this.mi, new k(new com.byazt.ym.mi(null) { // from class: com.byazt.nd.ix.3
                @Override // com.byazt.ym.mi
                public void ix(ek ekVar) {
                }

                @Override // com.byazt.ym.mi
                public void st() {
                }

                @Override // com.byazt.ym.mi
                public void st(int i, String str) {
                    com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.nd.ix.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ix.this.k("当前无新视频，请点击重试");
                            ix.this.l.set(false);
                            if (ix.this.ix != null) {
                                ix.this.ix.eb();
                            }
                            ix.this.st.st(8, null);
                        }
                    });
                }

                @Override // com.byazt.ym.mi
                public void st(final ek ekVar) {
                    com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.nd.ix.3.2
                        @Override // java.lang.Runnable
                        public void run() {
                            ek ekVar2 = ekVar;
                            if (ekVar2 instanceof com.byazt.vi.l) {
                                com.byazt.vi.l lVar = (com.byazt.vi.l) ekVar2;
                                lVar.ix(true);
                                lVar.st(ix.this.re);
                                lVar.ix(ix.this.mi + 1);
                                lVar.l(ix.this.st.ix());
                                if (!TextUtils.isEmpty(ix.this.m) && !TextUtils.isEmpty(ix.this.v)) {
                                    lVar.ix(ix.this.v);
                                    lVar.st(ix.this.m);
                                }
                                lVar.l(ix.this.dm);
                                lVar.st(ix.this.st.getActivity());
                                ix.this.st.eb();
                                ix.this.k.set(true);
                            } else {
                                ix.this.k("当前无新视频，请点击重试");
                                ix.this.l.set(false);
                            }
                            ix.this.st.st(8, null);
                        }
                    });
                }
            }));
        } catch (Throwable unused) {
            this.l.set(false);
            k("当前无新视频，请退出后重试");
        }
    }

    private boolean m() {
        if (!jz.ix(this.st.st())) {
            return false;
        }
        if (this.l.get()) {
            return true;
        }
        m mVar = new m() { // from class: com.byazt.nd.ix.4
            @Override // com.byazt.ps.m
            public void ix() {
                if (ix.this.l.get()) {
                    return;
                }
                com.byazt.zc.k.st(ix.this.st.st(), "reward_endcard", "popup_cancel", (String) null);
                ix.this.st.l();
            }

            @Override // com.byazt.ps.m
            public void st() {
                if (ix.this.l.get()) {
                    return;
                }
                if (ix.this.ix != null) {
                    ix.this.ix.k();
                }
                ix.this.lg();
                com.byazt.zc.k.st(ix.this.st.st(), "reward_endcard", "reward_again", b.r);
            }
        };
        com.byazt.ua.ix ixVar = new com.byazt.ua.ix(this.st.getActivity(), this.st.st());
        this.ix = ixVar;
        ixVar.k(this.m);
        this.ix.l(this.v);
        this.ix.st(this.ax);
        this.st.k();
        return this.ix.st(mVar).l();
    }

    @Override // com.byazt.nd.st
    public String dm() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isPlayAgain", this.eb.get());
            jSONObject.put("mSourceRitId", this.re);
            jSONObject.put("mNowPlayAgainCount", this.mi);
            jSONObject.put("isCustomPlayAgain", this.dm);
            jSONObject.put("isCanPlayAgain", this.lg);
            jSONObject.put("mPlayAgainRewardName", this.m);
            jSONObject.put("mPlayAgainRewardAmount", this.v);
            jSONObject.put("mLastRewardName", this.sl);
            jSONObject.put("mLastRewardAmount", this.t);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    @Override // com.byazt.nd.st
    public boolean eb() {
        com.byazt.ua.st stVar = this.ix;
        if (stVar == null) {
            return false;
        }
        return stVar.ix();
    }

    @Override // com.byazt.nd.st
    public void ix(boolean z) {
        this.dm = z;
    }

    @Override // com.byazt.nd.st
    public void k() {
        st.InterfaceC0234st interfaceC0234st = this.st;
        if (interfaceC0234st == null || interfaceC0234st.getActivity() == null || this.st.st() == null || !jz.st(this.st.st())) {
            return;
        }
        if (!this.dm) {
            boolean z = this.mi == 0;
            this.st.st(z, null, null);
            this.lg = z;
        } else {
            this.lg = false;
            this.st.st(false, this.m, this.v);
            final int i = this.mi + 1;
            mi.ix(new lg("executeMultiProcessCallback") { // from class: com.byazt.nd.ix.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ax st = ax.st.st(com.byazt.ch.st.st(jf.getContext()).st(5));
                        Bundle bundle = new Bundle();
                        bundle.putInt("callback_extra_key_next_play_again_count", i);
                        ix.this.st(st.l(jz.ix(ix.this.st.ix()), "getPlayAgainCondition", bundle));
                    } catch (Throwable unused) {
                    }
                }
            }, 5);
        }
    }

    @Override // com.byazt.nd.st
    public boolean l(int i) {
        st.InterfaceC0234st interfaceC0234st = this.st;
        if (interfaceC0234st == null || interfaceC0234st.getActivity() == null || this.st.st() == null || this.l.get() || !this.lg) {
            return false;
        }
        if (i == 1) {
            st.InterfaceC0234st interfaceC0234st2 = this.st;
            interfaceC0234st2.st(0, st(interfaceC0234st2.getActivity()));
            lg();
            com.byazt.zc.k.st(this.st.st(), "reward_endcard", "reward_again", "endcard");
        } else {
            if (i == 2) {
                return m();
            }
            if (i == 3) {
                st.InterfaceC0234st interfaceC0234st3 = this.st;
                interfaceC0234st3.st(0, st(interfaceC0234st3.getActivity()));
                lg();
                com.byazt.zc.k.st(this.st.st(), "reward_endcard", "reward_again", "videoplaying");
            }
        }
        return true;
    }

    @Override // com.byazt.nd.st
    public String mi() {
        return this.t;
    }

    @Override // com.byazt.nd.st
    public String re() {
        return this.sl;
    }

    @Override // com.byazt.nd.st
    public void ix(int i) {
        this.re = i;
    }

    @Override // com.byazt.nd.st
    public boolean ix() {
        return this.k.get();
    }

    @Override // com.byazt.nd.st
    public void st(boolean z) {
        this.eb.set(z);
    }

    @Override // com.byazt.nd.st
    public void ix(String str) {
        this.t = str;
    }

    @Override // com.byazt.nd.st
    public void st(int i) {
        this.mi = i;
    }

    @Override // com.byazt.nd.st
    public boolean st() {
        return this.eb.get();
    }

    @Override // com.byazt.nd.st
    public void st(String str) {
        this.sl = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(Bundle bundle) {
        boolean z = bundle.getBoolean("play_again_allow");
        this.m = bundle.getString("play_again_reward_name");
        this.v = bundle.getString("play_again_reward_amount");
        this.ax = bundle.getString(AppealActivity.RESULT_INFO);
        this.lg = z;
        if (z) {
            com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.nd.ix.2
                @Override // java.lang.Runnable
                public void run() {
                    ix.this.st.st(true, ix.this.m, ix.this.v);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(final String str) {
        st.InterfaceC0234st interfaceC0234st = this.st;
        if (interfaceC0234st == null || interfaceC0234st.getActivity() == null) {
            return;
        }
        com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.nd.ix.5
            @Override // java.lang.Runnable
            public void run() {
                z.st(ix.this.st.getActivity(), str, 0);
            }
        });
    }

    @Override // com.byazt.nd.st
    public void l() {
        com.byazt.ua.st stVar = this.ix;
        if (stVar != null) {
            stVar.l();
        }
        v();
    }

    private TTProgressBar st(Context context) {
        TTProgressBar tTProgressBar = new TTProgressBar(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(240, 240);
        layoutParams.gravity = 17;
        tTProgressBar.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#77000000"));
        gradientDrawable.setCornerRadius(tp.l(context, 2.0f));
        tTProgressBar.setBackground(gradientDrawable);
        int l = tp.l(context, 10.0f);
        tTProgressBar.setPadding(l, l, l, l);
        tTProgressBar.setIndeterminateDrawable(i.l(context, "tt_video_loading_progress_bar"));
        return tTProgressBar;
    }

    @Override // com.byazt.nd.st
    public void l(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.eb.set(jSONObject.getBoolean("isPlayAgain"));
            this.re = jSONObject.optInt("mSourceRitId");
            this.mi = jSONObject.optInt("mNowPlayAgainCount");
            this.dm = jSONObject.optBoolean("isCustomPlayAgain");
            this.lg = jSONObject.optBoolean("isCanPlayAgain");
            this.m = jSONObject.optString("mPlayAgainRewardName");
            this.v = jSONObject.optString("mPlayAgainRewardAmount");
            this.sl = jSONObject.optString("mLastRewardName");
            this.v = jSONObject.optString("mPlayAgainRewardAmount");
        } catch (Exception unused) {
        }
    }
}
