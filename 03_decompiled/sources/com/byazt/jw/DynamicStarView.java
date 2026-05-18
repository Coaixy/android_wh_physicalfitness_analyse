package com.byazt.jw;

import android.content.Context;
import android.widget.FrameLayout;
import com.byazt.ft.dm;
import com.byazt.zp.TTRatingBar2;

@com.byazt.od.st(st = {0, 1, 54, 2171})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DynamicStarView extends DynamicBaseWidgetImp {
    public int st;

    public DynamicStarView(Context context, DynamicRootView dynamicRootView, dm dmVar) {
        super(context, dynamicRootView, dmVar);
        this.st = 0;
        TTRatingBar2 tTRatingBar2 = new TTRatingBar2(context, null);
        this.ek = tTRatingBar2;
        tTRatingBar2.setTag(Integer.valueOf(getClickArea()));
        addView(this.ek, getWidgetLayoutParams());
    }

    @Override // com.byazt.jw.DynamicBaseWidgetImp, com.byazt.jw.k
    public boolean dm() {
        DynamicRootView dynamicRootView;
        super.dm();
        double t = this.sl.t();
        if (com.byazt.xf.k.st() && (t < 0.0d || t > 5.0d || ((dynamicRootView = this.ax) != null && dynamicRootView.getRenderRequest() != null && this.ax.getRenderRequest().t() != 4))) {
            this.ek.setVisibility(8);
            return true;
        }
        double d = (t < 0.0d || t > 5.0d) ? 5.0d : t;
        this.ek.setVisibility(0);
        ((TTRatingBar2) this.ek).st(d, this.sl.mi(), (int) this.sl.eb(), ((int) com.byazt.qh.dm.st(this.v, this.sl.ix())) + ((int) com.byazt.qh.dm.st(this.v, this.sl.st())) + ((int) com.byazt.qh.dm.st(this.v, this.sl.eb())));
        return true;
    }

    @Override // com.byazt.jw.DynamicBaseWidget
    public void eb() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.mi, this.dm);
        layoutParams.topMargin = this.m;
        int i = this.lg + this.st;
        layoutParams.leftMargin = i;
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.byazt.jw.DynamicBaseWidgetImp
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        int st = (int) ((com.byazt.qh.dm.st(com.byazt.xf.k.getContext(), this.sl.eb()) * 5.0f) + com.byazt.qh.dm.st(com.byazt.xf.k.getContext(), this.sl.l() + com.byazt.qh.dm.st(com.byazt.xf.k.getContext(), this.sl.k())));
        if (this.mi > st && 4 == this.sl.dm()) {
            this.st = (this.mi - st) / 2;
        }
        this.mi = st;
        return new FrameLayout.LayoutParams(this.mi, this.dm);
    }
}
