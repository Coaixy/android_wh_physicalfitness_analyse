package com.byazt.xb;

import android.view.View;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.iv.tp;
import com.byazt.li.RecyclerView;
import com.byazt.ti.RewardDrawRecyclerView;
import com.byazt.ti.RewardGuideSlideUp;
import com.byazt.tmb.zw;

@com.byazt.od.st(st = {0, 1, 223, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends ix {
    public boolean ax;
    public RewardDrawRecyclerView e;
    public RewardGuideSlideUp ek;
    public com.byazt.ti.l f;
    public float g;
    public boolean i;
    public com.byazt.ti.st iy;
    public boolean jf;
    public float q;

    public k(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar, boolean z) {
        super(tTBaseVideoActivity, zwVar, z);
        this.jf = true;
    }

    public void eb() {
        if (this.ax && this.jf) {
            this.mi.postDelayed(new Runnable() { // from class: com.byazt.xb.k.1
                @Override // java.lang.Runnable
                public void run() {
                    if (k.this.ax && k.this.jf) {
                        k.this.jf = false;
                        tp.st((View) k.this.ek, 0);
                        k.this.ek.getSlideUpAnimatorSet().start();
                        k.this.i = true;
                        k.this.mi.postDelayed(new Runnable() { // from class: com.byazt.xb.k.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                k.this.re();
                            }
                        }, 3000L);
                    }
                }
            }, 0L);
        }
    }

    public com.byazt.ti.l k() {
        return this.f;
    }

    @Override // com.byazt.xb.ix
    public void m() {
        super.m();
        re();
    }

    public void re() {
        if (this.ax) {
            this.jf = false;
            if (this.i) {
                tp.st((View) this.ek, 8);
                RewardGuideSlideUp rewardGuideSlideUp = this.ek;
                if (rewardGuideSlideUp != null) {
                    rewardGuideSlideUp.ix();
                }
                this.i = false;
            }
        }
    }

    public com.byazt.ti.st l() {
        return this.iy;
    }

    public RecyclerView ix() {
        return this.e;
    }

    public void st(float[] fArr) {
        this.q = fArr[0];
        this.g = fArr[1];
    }

    @Override // com.byazt.xb.ix
    public void st() {
        super.st();
        this.e = (RewardDrawRecyclerView) this.mi.findViewById(2114387885);
        com.byazt.ti.l lVar = new com.byazt.ti.l(this.ix, 0, false);
        this.f = lVar;
        this.e.setLayoutManager(lVar);
        com.byazt.ti.st stVar = new com.byazt.ti.st(this.ix, this.q, this.g);
        this.iy = stVar;
        this.e.setAdapter(stVar);
        if (this.ax) {
            RewardGuideSlideUp rewardGuideSlideUp = (RewardGuideSlideUp) this.mi.findViewById(2114387966);
            this.ek = rewardGuideSlideUp;
            rewardGuideSlideUp.st();
        }
    }

    public void st(boolean z) {
        com.byazt.ti.l lVar = this.f;
        if (lVar == null) {
            return;
        }
        lVar.ix(false);
    }
}
