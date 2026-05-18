package com.byazt.xj;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import com.byazt.hd.ab;
import com.byazt.iv.tp;
import com.byazt.jx.st;
import com.byazt.nf.v;
import com.byazt.o.re;
import com.byazt.tmb.b;
import com.byazt.tmb.ez;
import com.byazt.tmb.q;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.ExoPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_OUTFPS_LIST, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements ab.st {
    public final com.byazt.jx.ix ax;
    public l dm;
    public final int eb;
    public final Context ix;
    public final zw l;
    public PlayableVideoContainer mi;
    public FrameLayout re;
    public final String st;
    public boolean v;
    public final ab k = new ab(Looper.getMainLooper(), this);
    public boolean lg = false;
    public boolean m = true;
    public boolean sl = false;
    public boolean t = false;

    public st(String str, Activity activity, zw zwVar, int i, com.byazt.jx.ix ixVar, FrameLayout frameLayout) {
        this.st = str;
        this.ix = activity;
        this.l = zwVar;
        this.eb = i;
        if (!q.k(zwVar)) {
            this.re = frameLayout;
        }
        eb();
        this.ax = ixVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dm() {
        this.sl = true;
        if (this.v) {
            this.v = false;
            ix();
        }
        st(this.m);
    }

    private void lg() {
        PlayableVideoContainer playableVideoContainer = this.mi;
        if (playableVideoContainer == null) {
            return;
        }
        playableVideoContainer.ix(true);
        this.k.sendEmptyMessageDelayed(1, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        if (this.mi == null || this.re == null) {
            return;
        }
        mi();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.mi, "translationX", -tp.l(this.ix, 150.0f), 0.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.mi, "translationY", -tp.l(this.ix, 100.0f), 0.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.mi, "alpha", 0.1f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.setDuration(500L);
        animatorSet.start();
    }

    private void eb() {
        if (this.re == null) {
            return;
        }
        if (b.ix(this.l) == 1) {
            PlayableVideoContainer playableVideoContainer = new PlayableVideoContainer(this.ix);
            playableVideoContainer.setBackgroundColor(0);
            playableVideoContainer.setVisibility(8);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(tp.l(this.ix, 156.0f), tp.l(this.ix, 87.0f));
            layoutParams.gravity = 8388661;
            layoutParams.topMargin = tp.l(this.ix, 55.0f);
            layoutParams.rightMargin = tp.l(this.ix, 20.0f);
            this.re.addView(playableVideoContainer, layoutParams);
            this.mi = playableVideoContainer;
            return;
        }
        PlayableVideoContainer playableVideoContainer2 = new PlayableVideoContainer(this.ix);
        playableVideoContainer2.setBackgroundColor(0);
        playableVideoContainer2.setVisibility(8);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(tp.l(this.ix, 73.0f), tp.l(this.ix, 130.0f));
        layoutParams2.gravity = 8388661;
        layoutParams2.topMargin = tp.l(this.ix, 55.0f);
        layoutParams2.rightMargin = tp.l(this.ix, 30.0f);
        this.re.addView(playableVideoContainer2, layoutParams2);
        this.mi = playableVideoContainer2;
    }

    private void mi() {
        tp.st((View) this.re, 0);
        tp.st((View) this.mi, 0);
    }

    private void re() {
        tp.st((View) this.re, 8);
        tp.st((View) this.mi, 8);
    }

    public void ix() {
        if (this.t && this.lg && this.dm != null) {
            this.k.removeMessages(1);
            if (this.sl) {
                this.dm.re();
            } else {
                this.v = true;
            }
        }
    }

    public void k() {
        l lVar = this.dm;
        if (lVar == null) {
            return;
        }
        lVar.m();
        this.dm = null;
        this.lg = false;
        this.v = false;
        this.sl = false;
    }

    public void l() {
        if (this.t && this.lg && this.dm != null) {
            this.v = false;
            this.k.sendEmptyMessageDelayed(1, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
            if (this.dm.b()) {
                return;
            }
            this.dm.dm();
        }
    }

    public void st(long j, boolean z) {
        PlayableVideoContainer playableVideoContainer;
        this.t = true;
        this.m = z;
        st(j);
        if (this.lg) {
            if (this.ax != null && (playableVideoContainer = this.mi) != null) {
                playableVideoContainer.postDelayed(new Runnable() { // from class: com.byazt.xj.st.1
                    @Override // java.lang.Runnable
                    public void run() {
                        st.this.m();
                    }
                }, 500L);
                this.mi.setCustomClickListener(new View.OnClickListener() { // from class: com.byazt.xj.st.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (st.this.re != null) {
                            st.this.st();
                            st.this.ax.ix();
                        }
                    }
                });
            } else if (v.st(this.l)) {
                re();
            } else {
                mi();
            }
        }
    }

    public void st() {
        this.t = false;
        k();
        re();
    }

    private void st(long j) {
        if (this.mi == null) {
            return;
        }
        if (this.ax != null || v.st(this.l)) {
            if (this.lg) {
                l lVar = this.dm;
                if (lVar != null) {
                    lVar.ix(j);
                    this.dm.st(j);
                    return;
                }
                return;
            }
            this.lg = true;
            re st = ez.st(1, this.l);
            st.setCid(this.l.yj());
            st.setWidth(this.mi.getWidth());
            st.setHeight(this.mi.getHeight());
            st.setLogExtra(this.l.oe());
            st.setCurrent(j);
            st.setQuiet(this.m);
            if (v.st(this.l)) {
                st.setAudio(true);
            }
            l lVar2 = new l(this.ix, this.mi.getVideoContainer(), this.l, null);
            this.dm = lVar2;
            lVar2.st(new st.InterfaceC0200st() { // from class: com.byazt.xj.st.3
                @Override // com.byazt.jx.st.InterfaceC0200st
                public void ix() {
                    st.this.mi.st(true);
                    if (st.this.ax != null) {
                        st.this.ax.m();
                    }
                }

                @Override // com.byazt.jx.st.InterfaceC0200st
                public void l() {
                    st.this.dm();
                }

                @Override // com.byazt.jx.st.InterfaceC0200st
                public void st() {
                    if (st.this.ax != null) {
                        st.this.st();
                        st.this.ax.l();
                    } else {
                        if (!v.st(st.this.l) || st.this.dm == null || st.this.dm.eb()) {
                            return;
                        }
                        st.this.st();
                    }
                }

                @Override // com.byazt.jx.st.InterfaceC0200st
                public void st(int i, String str) {
                    if (i == 308) {
                        return;
                    }
                    st.this.mi.st(true);
                }

                @Override // com.byazt.jx.st.InterfaceC0200st
                public void st(long j2, long j3) {
                    st.this.mi.st(false);
                    if (st.this.ax != null) {
                        st.this.ax.st(j2, j3);
                    }
                }
            });
            this.dm.ix(j);
            this.dm.st(st);
            if (this.ax != null) {
                this.dm.x();
                this.dm.mi(false);
                this.mi.st();
            } else {
                if (v.st(this.l)) {
                    this.dm.mi(true);
                }
                lg();
            }
        }
    }

    public void st(boolean z) {
        l lVar = this.dm;
        if (lVar == null) {
            return;
        }
        this.m = z;
        lVar.ix(z);
    }

    @Override // com.byazt.hd.ab.st
    public void st(Message message) {
        PlayableVideoContainer playableVideoContainer = this.mi;
        if (playableVideoContainer == null) {
            return;
        }
        playableVideoContainer.ix(false);
    }
}
