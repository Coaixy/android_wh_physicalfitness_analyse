package com.byazt.xb;

import android.widget.FrameLayout;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.iv.uh;
import com.byazt.mj.FullSwiperView;
import com.byazt.tmb.zw;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 223, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m extends ix {
    public float ax;
    public FullSwiperView e;
    public float ek;

    public m(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar, boolean z) {
        super(tTBaseVideoActivity, zwVar, z);
    }

    public int eb() {
        FullSwiperView fullSwiperView = this.e;
        if (fullSwiperView != null) {
            return fullSwiperView.getCurrentPosition();
        }
        return 0;
    }

    public void ix() {
        FullSwiperView fullSwiperView = this.e;
        if (fullSwiperView != null) {
            fullSwiperView.ix();
        }
    }

    public void k() {
        FullSwiperView fullSwiperView = this.e;
        if (fullSwiperView != null) {
            fullSwiperView.k();
        }
    }

    public void l() {
        FullSwiperView fullSwiperView = this.e;
        if (fullSwiperView != null) {
            fullSwiperView.l();
        }
    }

    @Override // com.byazt.xb.ix
    public void m() {
        super.m();
        FullSwiperView fullSwiperView = this.e;
        if (fullSwiperView != null) {
            fullSwiperView.eb();
        }
    }

    public void re() {
        FullSwiperView fullSwiperView = this.e;
        if (fullSwiperView != null) {
            fullSwiperView.mi();
        }
    }

    public void st(float[] fArr) {
        this.ax = fArr[0];
        this.ek = fArr[1];
    }

    @Override // com.byazt.xb.ix
    public void st() {
        super.st();
        this.mi.setBackgroundColor(0);
        this.e = new FullSwiperView(this.ix);
    }

    public void st(List<com.byazt.mj.st> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.e.st(list).st(this.ax).ix(this.ek).st(String.valueOf(uh.sl(this.l))).st();
        this.mi.addView(this.e, new FrameLayout.LayoutParams(-1, -1));
    }
}
