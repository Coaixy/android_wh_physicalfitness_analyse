package com.byazt.ti;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.aji.v;
import com.byazt.hd.ab;
import com.byazt.hd.i;
import com.byazt.iv.tp;
import com.byazt.jx.st;
import com.byazt.ka.TTProgressBar;
import com.byazt.ka.TTRatingBar;
import com.byazt.ka.TTRoundRectImageView;
import com.byazt.li.RecyclerView;
import com.byazt.tmb.ja;
import com.byazt.tmb.mp;
import com.byazt.tmb.zw;
import com.byazt.yt.FullRewardExpressView;
import com.byazt.zrg.l;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.tencent.smtt.sdk.TbsListener;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FRC_LEVEL, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends RecyclerView.p implements ab.st {
    public boolean ab;
    public LinearLayout by;
    public k c;
    public final AtomicBoolean dw;
    public ViewGroup f;
    public FrameLayout g;
    public final AtomicBoolean gi;
    public FrameLayout i;
    public FullRewardExpressView iy;
    public final AnimatorSet j;
    public FrameLayout jf;
    public boolean mp;
    public FrameLayout p;
    public FrameLayout q;
    public boolean qj;
    public final ab ut;
    public l.st vr;
    public com.byazt.ti.ix wy;
    public TTProgressBar x;
    public int y;
    public int yq;
    public boolean z;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FRC_LEVEL, 163})
    public static class st implements Interpolator {
        private st() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return f <= 0.38f ? f * 2.631579f : (f * (-1.6129032f)) + 1.6129032f;
        }
    }

    public eb(View view) {
        super(view);
        this.ut = new ab(Looper.getMainLooper(), this);
        this.j = new AnimatorSet();
        this.dw = new AtomicBoolean(false);
        this.gi = new AtomicBoolean(false);
        this.yq = Integer.MAX_VALUE;
        this.f = (ViewGroup) view.findViewById(2114387892);
        this.q = (FrameLayout) view.findViewById(2114387778);
        this.g = (FrameLayout) view.findViewById(2114387812);
        this.jf = (FrameLayout) view.findViewById(2114387670);
        this.i = (FrameLayout) view.findViewById(2114387821);
        this.p = (FrameLayout) view.findViewById(2114387679);
        this.x = (TTProgressBar) view.findViewById(2114387767);
        st(view.getContext());
    }

    private void yq() {
        FullRewardExpressView fullRewardExpressView = this.iy;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.sl();
        }
        this.yq = Integer.MAX_VALUE;
        this.ab = false;
        this.z = false;
        this.mp = false;
        this.g.removeAllViews();
        this.jf.removeAllViews();
        this.i.removeAllViews();
        this.p.removeAllViews();
        this.dw.set(false);
        this.gi.set(false);
        this.q.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        k kVar = this.c;
        if (kVar != null) {
            kVar.m();
        }
    }

    public void ab() {
        if (this.c != null && this.z && this.ab) {
            this.wy.lg();
            this.iy.ek();
            if (this.mp && this.c.x()) {
                l(this.wy.re());
                y();
            } else {
                this.mp = true;
                this.ut.sendEmptyMessageDelayed(101, 5000L);
                this.wy.st(this.iy);
                this.c.st(this.wy.m());
            }
        }
    }

    public boolean by() {
        k kVar = this.c;
        if (kVar == null) {
            return false;
        }
        return kVar.c();
    }

    public void gi() {
        if (this.j.isStarted() && this.j.isRunning()) {
            this.j.pause();
        }
    }

    public boolean j() {
        return this.gi.get();
    }

    public void mp() {
        k kVar = this.c;
        if (kVar != null) {
            kVar.re();
        }
    }

    public void qj() {
        if (this.j.isStarted() && this.j.isPaused()) {
            this.j.resume();
        }
    }

    public com.byazt.r.l ut() {
        return this.c;
    }

    public void vr() {
        FullRewardExpressView fullRewardExpressView = this.iy;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.sl();
        }
        k kVar = this.c;
        if (kVar != null) {
            kVar.lg();
        }
    }

    public long wy() {
        com.byazt.ti.ix ixVar = this.wy;
        if (ixVar == null) {
            return -1L;
        }
        return ixVar.v();
    }

    public void y() {
        k kVar = this.c;
        if (kVar != null) {
            kVar.dm();
        }
    }

    public void z() {
        if (this.j.isStarted() && this.j.isRunning()) {
            this.j.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(boolean z) {
        if (this.z) {
            if (this.yq > tp.eb(this.st.getContext()) * 0.7f) {
                tp.st((View) this.by, 0);
                this.j.start();
            }
            if (!z || this.dw.get()) {
                return;
            }
            this.dw.set(true);
        }
    }

    public void l(boolean z) {
        k kVar = this.c;
        if (kVar != null) {
            kVar.ix(z);
        }
    }

    public void ix(boolean z) {
        if (this.z == z) {
            return;
        }
        this.z = z;
        if (z) {
            ab();
            return;
        }
        mp();
        tp.st((View) this.by, 8);
        this.j.cancel();
    }

    public void st(final com.byazt.ti.ix ixVar, float f, float f2) {
        this.wy = ixVar;
        this.x.setVisibility(0);
        yq();
        FullRewardExpressView ix2 = ixVar.ix(f, f2);
        this.iy = ix2;
        if (ixVar.eb) {
            if (ix2.g()) {
                this.i.setVisibility(8);
                this.p.addView(st(this.st.getContext(), ixVar));
                this.p.setVisibility(0);
            } else {
                this.iy.st((ViewGroup) this.q, false);
            }
            this.y = this.iy.getDynamicShowType();
            this.ab = true;
            ab();
            this.x.setVisibility(8);
        } else {
            ix2.setExpressInteractionListener(new com.byazt.aji.st() { // from class: com.byazt.ti.eb.1
                @Override // com.byazt.aji.st
                public void st(View view, float f3, float f4) {
                    if (eb.this.iy.g()) {
                        eb.this.i.setVisibility(8);
                        eb ebVar = eb.this;
                        ebVar.p.addView(ebVar.st(view.getContext(), ixVar));
                        eb.this.p.setVisibility(0);
                    } else {
                        eb ebVar2 = eb.this;
                        ebVar2.iy.st((ViewGroup) ebVar2.q, false);
                    }
                    eb ebVar3 = eb.this;
                    ebVar3.y = ebVar3.iy.getDynamicShowType();
                    eb.this.ab = true;
                    eb.this.ab();
                    eb.this.x.setVisibility(8);
                }
            });
        }
        this.iy.setExpressVideoListenerProxy(new v() { // from class: com.byazt.ti.eb.2
            @Override // com.byazt.aji.v
            public void dm() {
            }

            @Override // com.byazt.aji.v
            public void eb() {
            }

            @Override // com.byazt.aji.v
            public int ix() {
                if (eb.this.dw.get()) {
                    return 4;
                }
                eb ebVar = eb.this;
                if (ebVar.c == null || !ebVar.mp) {
                    return 2;
                }
                if (eb.this.c.jz()) {
                    return 5;
                }
                if (eb.this.c.i()) {
                    return 1;
                }
                if (eb.this.c.b()) {
                    return 2;
                }
                eb.this.c.x();
                return 3;
            }

            @Override // com.byazt.aji.v
            public void k(int i) {
            }

            @Override // com.byazt.aji.v
            public void l(int i) {
            }

            @Override // com.byazt.aji.v
            public void lg() {
            }

            @Override // com.byazt.aji.v
            public void m() {
            }

            @Override // com.byazt.aji.v
            public void mi() {
            }

            @Override // com.byazt.aji.v
            public void re() {
            }

            @Override // com.byazt.aji.v
            public void setPauseFromExpressView(boolean z) {
            }

            @Override // com.byazt.aji.v
            public void st(float f3) {
            }

            @Override // com.byazt.aji.v
            public void eb(int i) {
            }

            @Override // com.byazt.aji.v
            public void k() {
                eb.this.gi.set(true);
                if (eb.this.z) {
                    eb.this.vr.st();
                    eb.this.wy.ix(false);
                }
            }

            @Override // com.byazt.aji.v
            public int l() {
                k kVar = eb.this.c;
                if (kVar == null) {
                    return 0;
                }
                return (int) (kVar.v() / 1000);
            }

            @Override // com.byazt.aji.v
            public void st(int i, String str) {
            }

            @Override // com.byazt.aji.v
            public void st(zw zwVar) {
            }

            @Override // com.byazt.aji.v
            public void st(boolean z) {
            }

            @Override // com.byazt.aji.v
            public void st(int i) {
                eb ebVar = eb.this;
                k kVar = ebVar.c;
                if (kVar == null) {
                    return;
                }
                if (i == 2) {
                    kVar.mi(true);
                    if (eb.this.z) {
                        eb.this.vr.st();
                        eb.this.mp();
                        return;
                    }
                    return;
                }
                if (i != 3) {
                    return;
                }
                ebVar.gi.set(false);
                eb.this.c.mi(false);
                if (eb.this.z) {
                    eb.this.vr.ix();
                    eb.this.y();
                }
            }

            @Override // com.byazt.aji.v
            public void ix(int i) {
                eb.this.vr.st(i);
            }

            @Override // com.byazt.aji.v
            public long st() {
                return eb.this.c.v();
            }

            @Override // com.byazt.aji.v
            public void st(float f3, float f4, float f5, float f6, int i) {
                eb.this.st(f3, f4, f5, f6, i);
            }
        });
        this.iy.setOnVideoSizeChangeListener(new FullRewardExpressView.st() { // from class: com.byazt.ti.eb.3
            @Override // com.byazt.yt.FullRewardExpressView.st
            public void st(int i) {
                eb.this.yq = i;
            }
        });
        this.i.addView(this.iy);
        k kVar = new k(this.f.getContext(), this.g, ixVar.st());
        this.c = kVar;
        this.iy.setVideoController(kVar);
        ixVar.st(this.g, this.jf, this.iy);
        this.c.st(new ix(ixVar.eb(), ja.l(this.wy.st()), new ix.st() { // from class: com.byazt.ti.eb.4
            @Override // com.byazt.ti.eb.ix.st
            public void st(boolean z) {
                eb.this.k(z);
            }

            @Override // com.byazt.ti.eb.ix.st
            public void st() {
                eb.this.vr.k();
            }

            @Override // com.byazt.ti.eb.ix.st
            public void st(long j, long j2) {
                eb.this.vr.st(j, j2);
            }
        }, this.ut));
        this.c.ix(this.wy.v());
        this.iy.iy();
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FRC_LEVEL, 789})
    public static class ix implements st.InterfaceC0200st {
        public final ab eb;
        public final st ix;
        public final int k;
        public boolean l = false;
        public final st.InterfaceC0200st st;

        public interface st {
            void st();

            void st(long j, long j2);

            void st(boolean z);
        }

        public ix(st.InterfaceC0200st interfaceC0200st, int i, st stVar, ab abVar) {
            this.st = interfaceC0200st;
            this.ix = stVar;
            this.k = i;
            this.eb = abVar;
        }

        @Override // com.byazt.jx.st.InterfaceC0200st
        public void ix() {
            st(true);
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
            st(true);
            this.l = false;
            st.InterfaceC0200st interfaceC0200st = this.st;
            if (interfaceC0200st != null) {
                interfaceC0200st.st(i, str);
            }
        }

        @Override // com.byazt.jx.st.InterfaceC0200st
        public void st(long j, long j2) {
            this.eb.removeMessages(101);
            if (j2 > SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US && j > Math.min(this.k * 1000, j2) * 0.75f) {
                st(false);
                this.l = true;
            }
            st.InterfaceC0200st interfaceC0200st = this.st;
            if (interfaceC0200st != null) {
                interfaceC0200st.st(j, j2);
            }
            st stVar = this.ix;
            if (stVar != null) {
                stVar.st(j, j2);
            }
        }

        private void st(boolean z) {
            st stVar;
            if (this.l || (stVar = this.ix) == null) {
                return;
            }
            stVar.st(z);
        }
    }

    public View st(Context context, com.byazt.ti.ix ixVar) {
        String vf;
        String valueOf;
        View ax = com.byazt.jm.eb.ax(context);
        RelativeLayout relativeLayout = (RelativeLayout) ax.findViewById(2114387649);
        TTRoundRectImageView tTRoundRectImageView = (TTRoundRectImageView) ax.findViewById(2114387793);
        TextView textView = (TextView) ax.findViewById(2114387875);
        TextView textView2 = (TextView) ax.findViewById(2114387630);
        TextView textView3 = (TextView) ax.findViewById(2114387830);
        TTRatingBar tTRatingBar = (TTRatingBar) ax.findViewById(2114387609);
        if (tTRatingBar != null) {
            tTRatingBar.setStarEmptyNum(1);
            tTRatingBar.setStarFillNum(4);
            tTRatingBar.setStarImageWidth(tp.l(context, 15.0f));
            tTRatingBar.setStarImageHeight(tp.l(context, 14.0f));
            tTRatingBar.setStarImagePadding(tp.l(context, 4.0f));
            tTRatingBar.st();
        }
        if (tTRoundRectImageView != null) {
            mp nx = ixVar.st().nx();
            if (nx != null && !TextUtils.isEmpty(nx.st())) {
                com.byazt.va.ix.st(nx).to(tTRoundRectImageView);
            } else {
                i.st(context, "tt_ad_logo_small", (ImageView) tTRoundRectImageView);
            }
        }
        if (textView != null) {
            if (ixVar.st().iv() != null && !TextUtils.isEmpty(ixVar.st().iv().l())) {
                textView.setText(ixVar.st().iv().l());
            } else {
                textView.setText(ixVar.st().af());
            }
        }
        if (textView2 != null) {
            int re = ixVar.st().iv() != null ? ixVar.st().iv().re() : 6870;
            String st2 = i.st(context, "tt_comment_num");
            if (re > 10000) {
                valueOf = (re / 10000) + "万";
            } else {
                valueOf = String.valueOf(re);
            }
            textView2.setText(String.format(st2, valueOf));
        }
        if (textView3 != null) {
            if (TextUtils.isEmpty(ixVar.st().vf())) {
                if (ixVar.st().hb() != 4) {
                    vf = "查看详情";
                } else {
                    vf = "立即下载";
                }
            } else {
                vf = ixVar.st().vf();
            }
            textView3.setText(vf);
        }
        tp.st((View) relativeLayout, (View.OnClickListener) ixVar.l(), "reward_draw_listener");
        return ax;
    }

    private void st(Context context) {
        if (this.qj) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.by = linearLayout;
            linearLayout.setClipChildren(false);
            this.by.setGravity(1);
            this.by.setOrientation(1);
            ImageView imageView = new ImageView(context);
            i.st(context, "tt_ic_back_light", imageView);
            this.by.addView(imageView, -1, -2);
            ImageView imageView2 = new ImageView(context);
            i.st(context, "tt_ic_back_light", imageView2);
            imageView2.setAlpha(0.7f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = tp.l(context, -8.0f);
            this.by.addView(imageView2, layoutParams);
            TextView textView = new TextView(context);
            textView.setGravity(1);
            textView.setTextColor(-1);
            textView.setText("上滑浏览更多内容");
            this.by.addView(textView);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams2.gravity = 81;
            layoutParams2.bottomMargin = tp.l(context, 156.0f);
            this.f.addView(this.by, layoutParams2);
            this.f.setClipChildren(false);
            this.by.setVisibility(8);
            st(imageView, imageView2);
        }
    }

    private void st(View view, View view2) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        ofFloat.setInterpolator(new st());
        ofFloat.setDuration(1300L);
        ofFloat.setStartDelay(700L);
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "translationY", 0.0f, tp.l(this.f.getContext(), -5.0f));
        ofFloat2.setInterpolator(new PathInterpolator(0.2f, 0.0f, -0.3f, 1.0f));
        ofFloat2.setDuration(1300L);
        ofFloat2.setStartDelay(700L);
        ofFloat2.setRepeatCount(-1);
        ofFloat2.setRepeatMode(1);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 1.0f);
        ofFloat3.setInterpolator(new st());
        ofFloat3.setDuration(1300L);
        ofFloat3.setStartDelay(500L);
        ofFloat3.setRepeatCount(-1);
        ofFloat3.setRepeatMode(1);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view2, "translationY", tp.l(this.f.getContext(), -6.0f));
        ofFloat4.setInterpolator(new PathInterpolator(0.2f, 0.0f, -0.3f, 1.0f));
        ofFloat4.setDuration(1300L);
        ofFloat4.setStartDelay(500L);
        ofFloat4.setRepeatCount(-1);
        ofFloat4.setRepeatMode(1);
        this.j.playTogether(ofFloat, ofFloat3, ofFloat2, ofFloat4);
    }

    public void st(View view) {
        com.byazt.ti.ix ixVar = this.wy;
        if (ixVar == null || ixVar.l() == null) {
            return;
        }
        this.wy.l().onClick(view);
    }

    public void st(float f, float f2, float f3, float f4, int i) {
        FullRewardExpressView fullRewardExpressView = this.iy;
        if (fullRewardExpressView == null || fullRewardExpressView.getVideoFrameLayout() == null) {
            return;
        }
        int measuredWidth = this.iy.getVideoFrameLayout().getMeasuredWidth();
        int measuredHeight = this.iy.getVideoFrameLayout().getMeasuredHeight();
        if (this.c.oj()) {
            this.iy.getVideoFrameLayout().animate().translationY(-(measuredHeight * (1.0f - f2))).setDuration(i).start();
        } else {
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, f, 1.0f, f2, measuredWidth * f3, measuredHeight * f4);
            scaleAnimation.setFillAfter(true);
            scaleAnimation.setDuration(i);
            this.iy.getVideoFrameLayout().startAnimation(scaleAnimation);
        }
    }

    @Override // com.byazt.hd.ab.st
    public void st(Message message) {
        if (message.what != 101) {
            return;
        }
        k(true);
        com.byazt.ti.ix ixVar = this.wy;
        if (ixVar != null) {
            ixVar.mi();
        }
    }

    public void st(l.st stVar) {
        k kVar;
        this.vr = stVar;
        if (stVar == null || (kVar = this.c) == null) {
            return;
        }
        kVar.ix(stVar.l());
    }
}
