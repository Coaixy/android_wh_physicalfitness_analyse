package com.byazt.xb;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.byazt.hd.i;
import com.byazt.hv.q;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.iv.st;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.rj.RewardLpBottomView;
import com.byazt.sfz.st;
import com.byazt.tmb.zw;
import com.byazt.yt.PlayableEndcardFrameLayout;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

@com.byazt.od.st(st = {0, 1, 223, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends ix {
    public com.byazt.rk.st ax;
    public boolean c;
    public com.byazt.ow.k e;
    public com.byazt.zc.mi ek;
    public com.byazt.ow.ix f;
    public String g;
    public AtomicBoolean i;
    public com.byazt.qr.st iy;
    public RewardLpBottomView jf;
    public AtomicBoolean p;
    public AtomicBoolean q;
    public com.byazt.hb.eb x;

    public st(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar, boolean z, com.byazt.zc.mi miVar, com.byazt.hb.eb ebVar) {
        super(tTBaseVideoActivity, zwVar, z);
        this.ax = zwVar.wy();
        this.ek = miVar;
        this.ix.mi(0);
        this.q = new AtomicBoolean();
        this.i = new AtomicBoolean();
        this.p = new AtomicBoolean();
        this.x = ebVar;
    }

    private void f() {
        FrameLayout frameLayout = new FrameLayout(this.ix);
        this.mi.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        com.byazt.ow.ix ixVar = new com.byazt.ow.ix(this.ix, frameLayout, this.ek, this.l, this.g, uh.l(this.st));
        this.f = ixVar;
        ixVar.ix(true);
        this.f.st(new com.byazt.sfz.ix() { // from class: com.byazt.xb.st.3
            @Override // com.byazt.sfz.ix
            public void ix() {
                st.this.ix.tp();
                st.this.i.set(true);
                st.this.f.q();
            }

            @Override // com.byazt.sfz.ix
            public void st() {
                st.this.ix.uh();
            }
        });
        this.f.st(new com.byazt.emq.st() { // from class: com.byazt.xb.st.4
            @Override // com.byazt.emq.st
            public void st(View view) {
                st.this.ix.mi(8);
                st.this.q.set(true);
            }

            @Override // com.byazt.emq.st
            public void st(int i) {
                q.re().post(new Runnable() { // from class: com.byazt.xb.st.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        st.this.ix.mi(8);
                        st.this.f.e();
                        st.this.f.st(i.st(st.this.ix, "tt_ecomm_page_reward_acquire"));
                        st.this.ix.k(0);
                    }
                });
                st.this.q.set(false);
            }
        });
        this.f.st(new st.InterfaceC0269st() { // from class: com.byazt.xb.st.5
            @Override // com.byazt.sfz.st.InterfaceC0269st
            public void st() {
                q.re().post(new Runnable() { // from class: com.byazt.xb.st.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (st.this.ix.nh()) {
                            st.this.f.st(i.st(st.this.ix, "tt_ecomm_page_reward_acquire"));
                            return;
                        }
                        st.this.f.st(String.format(i.st(st.this.ix, "tt_ecomm_page_reward_tip"), Integer.valueOf(st.this.ix.an().by())));
                    }
                });
            }
        });
        this.f.sl();
        com.byazt.hv.dm.iy().k().l(new st.ix() { // from class: com.byazt.xb.st.6
            @Override // com.byazt.iv.st.ix
            public void ix() {
            }

            @Override // com.byazt.iv.st.ix
            public void st() {
                if (st.this.i.get() || !st.this.f.t()) {
                    st.this.p.set(false);
                } else {
                    st.this.p.set(true);
                }
            }
        });
        if (TextUtils.equals(this.ax.st(), "3")) {
            return;
        }
        ix();
    }

    private ViewGroup g() {
        if (this.mi == null) {
            return null;
        }
        PlayableEndcardFrameLayout playableEndcardFrameLayout = new PlayableEndcardFrameLayout(this.ix);
        this.mi.addView(playableEndcardFrameLayout);
        this.jf = new RewardLpBottomView(this.ix);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        this.mi.addView(this.jf, layoutParams);
        this.jf.st(this.l, this.g);
        playableEndcardFrameLayout.st(new PlayableEndcardFrameLayout.st() { // from class: com.byazt.xb.st.9
            @Override // com.byazt.yt.PlayableEndcardFrameLayout.st
            public void st() {
                if (st.this.jf != null) {
                    st.this.jf.ix();
                }
            }
        });
        return playableEndcardFrameLayout;
    }

    private void iy() {
        com.byazt.ow.k kVar = new com.byazt.ow.k(this.ix, this.mi, this.ek, this.l, this.g, uh.l(this.st));
        this.e = kVar;
        kVar.ix(true);
        this.e.st(new com.byazt.emq.st() { // from class: com.byazt.xb.st.2
            @Override // com.byazt.emq.st
            public void st(View view) {
                st.this.ix.mi(8);
                st.this.q.set(true);
            }

            @Override // com.byazt.emq.st
            public void st(int i) {
                q.re().post(new Runnable() { // from class: com.byazt.xb.st.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        st.this.ix.mi(8);
                        st.this.ix.f();
                    }
                });
                st.this.q.set(false);
            }
        });
        this.e.sl();
    }

    private void q() {
        com.byazt.qr.st stVar = new com.byazt.qr.st(this.ix, g(), this.ax, this.l);
        this.iy = stVar;
        stVar.st(this.ix.zw());
        this.iy.st(new com.byazt.emq.st() { // from class: com.byazt.xb.st.8
            @Override // com.byazt.emq.st
            public void st(View view) {
                com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.xb.st.8.1
                    @Override // java.lang.Runnable
                    public void run() {
                        st.this.ix.mi(8);
                        st.this.q.set(true);
                        if (st.this.jf != null) {
                            st.this.jf.st();
                        }
                    }
                });
            }

            @Override // com.byazt.emq.st
            public void st(int i) {
                q.re().post(new Runnable() { // from class: com.byazt.xb.st.8.2
                    @Override // java.lang.Runnable
                    public void run() {
                        st.this.ix.mi(8);
                        st.this.ix.f();
                    }
                });
                st.this.q.set(false);
            }
        });
        this.iy.st();
    }

    public void dm() {
        com.byazt.ow.ix ixVar = this.f;
        if (ixVar != null) {
            ixVar.iy();
        }
    }

    public void lg() {
        com.byazt.ow.ix ixVar = this.f;
        if (ixVar != null) {
            ixVar.g();
        }
    }

    @Override // com.byazt.xb.ix
    public void m() {
        com.byazt.qr.st stVar = this.iy;
        if (stVar != null) {
            stVar.ix();
        }
        com.byazt.ow.ix ixVar = this.f;
        if (ixVar != null) {
            ixVar.ek();
        }
        RewardLpBottomView rewardLpBottomView = this.jf;
        if (rewardLpBottomView != null) {
            rewardLpBottomView.ix();
        }
    }

    public void mi() {
        com.byazt.ow.ix ixVar = this.f;
        if (ixVar != null) {
            ixVar.f();
        }
    }

    public AtomicInteger eb() {
        return new AtomicInteger(0);
    }

    public void ix() {
        final ImageView imageView = new ImageView(this.ix);
        float l = tp.l(this.ix, 18.0f);
        float l2 = tp.l(this.ix, 20.0f);
        int i = (int) l;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i);
        layoutParams.gravity = 53;
        int i2 = (int) l2;
        layoutParams.setMargins(i2, i2, i2, i2);
        this.mi.addView(imageView, layoutParams);
        i.st((Context) this.ix, "tt_unmute", imageView);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.xb.st.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                st.this.c = !r3.c;
                st stVar = st.this;
                i.st((Context) stVar.ix, stVar.c ? "tt_mute" : "tt_unmute", imageView);
                st.this.f.l(st.this.c);
            }
        });
    }

    public boolean k() {
        com.byazt.ow.ix ixVar = this.f;
        if (ixVar != null) {
            return ixVar.t();
        }
        return false;
    }

    public boolean l() {
        return this.p.get();
    }

    public boolean re() {
        return this.q.get();
    }

    @Override // com.byazt.xb.ix
    public void st() {
        super.st();
        this.g = uh.st(uh.l(this.st));
        com.byazt.rk.st stVar = this.ax;
        if (stVar == null) {
            q.re().post(new Runnable() { // from class: com.byazt.xb.st.1
                @Override // java.lang.Runnable
                public void run() {
                    st.this.ix.mi(8);
                    st.this.ix.f();
                }
            });
            return;
        }
        int k = stVar.k();
        if (k == 2) {
            iy();
            return;
        }
        if (k == 3) {
            f();
        } else if (k != 4) {
            this.ix.mi(8);
            this.ix.f();
        } else {
            q();
        }
    }

    public void ix(boolean z) {
        if (this.f == null || !com.byazt.gx.m.k(this.l)) {
            return;
        }
        this.f.l(z);
    }

    public void st(boolean z) {
        this.p.set(z);
    }

    @Override // com.byazt.xb.ix
    public void st(com.byazt.rv.ix ixVar, com.byazt.rv.ix ixVar2) {
        super.st(ixVar, ixVar2);
        com.byazt.ow.k kVar = this.e;
        if (kVar != null) {
            kVar.st(this.ix.zw());
        }
        com.byazt.ow.ix ixVar3 = this.f;
        if (ixVar3 != null) {
            ixVar3.st(this.ix.zw());
        }
        com.byazt.qr.st stVar = this.iy;
        if (stVar != null) {
            stVar.st(ixVar);
        }
    }

    public void st(int i) {
        if (this.e == null || !com.byazt.gx.m.eb(this.l)) {
            return;
        }
        this.e.re(i);
    }

    @Override // com.byazt.xb.ix
    public void st(DownloadListener downloadListener) {
        com.byazt.qr.st stVar = this.iy;
        if (stVar != null) {
            stVar.st(downloadListener);
        }
    }
}
