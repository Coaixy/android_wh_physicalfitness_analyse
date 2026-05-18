package com.byazt.fq;

import android.content.Context;
import android.widget.FrameLayout;
import com.byazt.hv.jf;
import com.byazt.iv.tp;
import com.byazt.tmb.zw;

@com.byazt.od.st(st = {0, 1, 268, 1226})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class SplashClickBar extends FrameLayout {
    public int dm;
    public int eb;
    public int ix;
    public int k;
    public int l;
    public SplashClickBarBtn lg;
    public boolean mi;
    public String re;
    public int st;

    public SplashClickBar(Context context, zw zwVar) {
        super(context);
        st(context, zwVar);
    }

    public void setBtnLayout(boolean z) {
        int l;
        int i = this.ix + 150;
        if (this.st <= i && this.dm != 4) {
            this.st = i;
        }
        int i2 = z ? this.l : this.k;
        if (i2 < 0) {
            i2 = 0;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.lg.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        int i3 = this.dm;
        if (i3 != 4) {
            if (i3 == 5) {
                layoutParams.height = -50;
                layoutParams.width = -50;
                l = tp.l(getContext(), 10.0f);
            } else if (i3 != 7) {
                layoutParams.height = tp.l(jf.getContext(), this.ix);
                layoutParams.width = tp.l(jf.getContext(), this.st);
            } else {
                layoutParams.height = -50;
                layoutParams.width = -50;
                l = tp.l(getContext(), 20.0f);
            }
            i2 += l;
        } else {
            layoutParams.height = -50;
            layoutParams.width = -50;
        }
        layoutParams.bottomMargin = tp.l(jf.getContext(), i2);
        layoutParams.gravity = 81;
        this.lg.setLayoutParams(layoutParams);
    }

    public void st(Context context, zw zwVar) {
        setClipChildren(false);
        SplashClickBarBtn splashClickBarBtn = new SplashClickBarBtn(getContext(), zwVar);
        this.lg = splashClickBarBtn;
        addView(splashClickBarBtn);
        this.lg.setClipChildren(false);
    }

    public void st(zw zwVar) {
        this.st = zwVar.w();
        this.ix = zwVar.id();
        this.l = zwVar.el();
        this.k = zwVar.ca();
        this.eb = zwVar.gh();
        this.re = zwVar.jn();
        this.dm = zwVar.rh();
        this.mi = zwVar.ez();
        SplashClickBarBtn splashClickBarBtn = this.lg;
        if (splashClickBarBtn != null) {
            splashClickBarBtn.setShakeValue(zwVar.cz());
            this.lg.setDeepShakeValue(zwVar.fc());
            this.lg.setWriggleValue(zwVar.ph());
            this.lg.setTwistConfig(zwVar.vg());
            this.lg.setShakeInteractConf(zwVar.pj());
            this.lg.setTwistInteractConf(zwVar.bh());
            this.lg.setCalculationTwistMethod(zwVar.wd());
            this.lg.setCalculationMethod(zwVar.eu());
        }
        this.lg.st(zwVar.u());
        if (this.eb == 1 && this.mi) {
            setVisibility(8);
        } else {
            setVisibility(0);
        }
    }

    public void st(com.byazt.rv.st stVar) {
        this.lg.st(stVar);
    }
}
