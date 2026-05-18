package com.byazt.hu;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.byazt.hd.lg;
import com.byazt.hv.mp;
import com.byazt.iv.tp;
import com.byazt.mr.e;
import com.byazt.mr.x;
import com.byazt.pv.l;
import com.byazt.tmb.uh;
import com.byazt.tmb.zw;
import com.byazt.va.ix;
import com.google.android.exoplayer2.ExoPlayer;

@com.byazt.od.st(st = {0, 1, 414, 2310})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class SaasAuthRewardDialog extends RelativeLayout implements Runnable {
    public static boolean m = false;
    public String dm;
    public ScaleAnimation eb;
    public BaseSaasEnvelope ix;
    public RotateAnimation k;
    public ImageView l;
    public int lg;
    public zw mi;
    public boolean re;
    public SaasAuthEnvelope st;

    @com.byazt.od.st(st = {0, 1, 414, 2220})
    public static class st implements x {
        private st() {
        }

        @Override // com.byazt.mr.x
        public void onFailed(int i, String str, Throwable th) {
        }

        @Override // com.byazt.mr.x
        public void onSuccess(e eVar) {
        }
    }

    public SaasAuthRewardDialog(@NonNull Context context) {
        super(context);
        this.re = false;
        st(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        mp.ix(false);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (getVisibility() == 0) {
            if (this.re) {
                setVisibility(8);
                return;
            } else {
                lg.ix().postDelayed(this, 5000L);
                ix();
                return;
            }
        }
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
        this.eb = scaleAnimation;
        scaleAnimation.setDuration(600L);
        this.eb.setFillAfter(true);
        this.eb.setAnimationListener(new Animation.AnimationListener() { // from class: com.byazt.hu.SaasAuthRewardDialog.3
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                SaasAuthRewardDialog.this.k = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
                SaasAuthRewardDialog.this.k.setDuration(5000L);
                SaasAuthRewardDialog.this.k.setRepeatCount(-1);
                SaasAuthRewardDialog.this.k.setFillAfter(true);
                SaasAuthRewardDialog.this.k.setInterpolator(new LinearInterpolator());
                SaasAuthRewardDialog.this.l.startAnimation(SaasAuthRewardDialog.this.k);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        });
        this.l.startAnimation(this.eb);
        mp.ix(true);
        setVisibility(0);
        this.st.st();
        lg.ix().postDelayed(this, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix() {
        this.re = true;
        uh vn = this.mi.vn();
        if (vn.m() != null) {
            this.ix = new SaasAuthCouponEnvelope(getContext(), vn.m());
        } else if (vn.v() != null) {
            this.ix = new SaasAuthProductEnvelope(getContext(), vn.v());
        }
        BaseSaasEnvelope baseSaasEnvelope = this.ix;
        if (baseSaasEnvelope != null) {
            addView(baseSaasEnvelope, new RelativeLayout.LayoutParams(-1, -1));
            this.ix.st();
            com.byazt.rv.st stVar = new com.byazt.rv.st(getContext(), this.mi, this.dm, this.lg);
            setTag(67108864, 2917);
            com.byazt.prg.st.st().st(this.mi.hashCode() + this.mi.kr()).put("live_saas_interaction_type", 101);
            setOnClickListener(stVar);
            this.ix.setOnCloseClickListener(new View.OnClickListener() { // from class: com.byazt.hu.SaasAuthRewardDialog.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    SaasAuthRewardDialog.this.st();
                }
            });
            this.ix.setOnButtonClickListener(stVar);
        }
        SaasAuthEnvelope saasAuthEnvelope = this.st;
        if (saasAuthEnvelope != null) {
            saasAuthEnvelope.ix();
        }
        removeView(this.st);
    }

    private void l() {
        try {
            if (m) {
                return;
            }
            st stVar = new st();
            ix.st(l.st("saas_light_shine.webp")).to(stVar);
            ix.st(l.st("saas_red_envelope.webp")).to(stVar);
            ix.st(l.st("saas_reward_goods_bg.webp")).to(stVar);
            ix.st(l.st("saas_reward_coupon_bg.webp")).to(stVar);
            ix.st(l.st("saas_reward_title.webp")).to(stVar);
            m = true;
        } catch (Throwable unused) {
        }
    }

    public void st(zw zwVar, String str, int i) {
        if (zwVar != null && com.byazt.qd.ix.st().l() == 2) {
            uh vn = zwVar.vn();
            if (vn != null && ((vn.v() != null || vn.m() != null) && vn.lg())) {
                this.mi = zwVar;
                this.dm = str;
                this.lg = i;
                setBackgroundColor(Color.parseColor("#aa000000"));
                lg.ix().postDelayed(this, 5000L);
                st(getContext());
                l();
                return;
            }
            setVisibility(8);
            return;
        }
        setVisibility(8);
    }

    private void st(Context context) {
        this.l = new ImageView(context);
        try {
            ix.st(l.st("saas_light_shine.webp")).to(this.l);
            this.l.setScaleType(ImageView.ScaleType.CENTER_CROP);
        } catch (Error unused) {
        }
        int k = tp.k(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(k, k);
        layoutParams.addRule(13);
        addView(this.l, layoutParams);
        SaasAuthEnvelope saasAuthEnvelope = new SaasAuthEnvelope(context);
        this.st = saasAuthEnvelope;
        saasAuthEnvelope.setId(2114387464);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        addView(this.st, layoutParams2);
        this.st.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.hu.SaasAuthRewardDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SaasAuthRewardDialog.this.ix();
                lg.ix().removeCallbacks(SaasAuthRewardDialog.this);
            }
        });
        this.st.setOnCloseClickListener(new View.OnClickListener() { // from class: com.byazt.hu.SaasAuthRewardDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SaasAuthRewardDialog.this.st();
            }
        });
    }

    public void st() {
        SaasAuthEnvelope saasAuthEnvelope = this.st;
        if (saasAuthEnvelope != null) {
            saasAuthEnvelope.ix();
        }
        BaseSaasEnvelope baseSaasEnvelope = this.ix;
        if (baseSaasEnvelope != null) {
            baseSaasEnvelope.ix();
        }
        RotateAnimation rotateAnimation = this.k;
        if (rotateAnimation != null) {
            rotateAnimation.cancel();
            this.k = null;
        }
        ScaleAnimation scaleAnimation = this.eb;
        if (scaleAnimation != null) {
            scaleAnimation.cancel();
            this.eb = null;
        }
        lg.ix().removeCallbacks(this);
        setVisibility(8);
        mp.ix(false);
    }
}
