package com.byazt.jw;

import android.content.Context;
import android.widget.FrameLayout;
import com.byazt.ft.dm;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 54, 2443})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DynamicSkipCountDownContainer extends DynamicBaseWidgetImp implements com.byazt.ez.l {
    public int g;
    public int ix;
    public int st;

    public DynamicSkipCountDownContainer(Context context, DynamicRootView dynamicRootView, dm dmVar) {
        super(context, dynamicRootView, dmVar);
        setTag(Integer.valueOf(getClickArea()));
        dynamicRootView.setTimeOutListener(this);
        lg();
    }

    private void lg() {
        List<dm> v = this.t.v();
        if (v == null || v.size() <= 0) {
            return;
        }
        for (dm dmVar : v) {
            if (dmVar.m().st() == 21) {
                this.st = (int) (this.mi - com.byazt.qh.dm.st(this.v, dmVar.dm()));
            }
            if (dmVar.m().st() == 20) {
                this.ix = (int) (this.mi - com.byazt.qh.dm.st(this.v, dmVar.dm()));
            }
        }
    }

    @Override // com.byazt.jw.DynamicBaseWidgetImp, com.byazt.jw.k
    public boolean dm() {
        setBackground(getBackgroundDrawable());
        setPadding((int) com.byazt.qh.dm.st(com.byazt.xf.k.getContext(), this.sl.l()), (int) com.byazt.qh.dm.st(com.byazt.xf.k.getContext(), this.sl.ix()), (int) com.byazt.qh.dm.st(com.byazt.xf.k.getContext(), this.sl.k()), (int) com.byazt.qh.dm.st(com.byazt.xf.k.getContext(), this.sl.st()));
        return true;
    }

    @Override // com.byazt.jw.DynamicBaseWidget
    public void eb() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int i = this.lg;
        layoutParams.leftMargin = i;
        layoutParams.topMargin = this.m;
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.byazt.jw.DynamicBaseWidgetImp
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.g == 0) {
            setMeasuredDimension(this.ix, this.dm);
        } else {
            setMeasuredDimension(this.st, this.dm);
        }
    }

    @Override // com.byazt.ez.l
    public void st(CharSequence charSequence, boolean z, int i, boolean z2) {
        this.g = i;
    }
}
