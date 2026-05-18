package com.byazt.jw;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.byazt.ft.dm;
import com.byazt.qh.mi;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 54, 1372})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DynamicTimeOuterContainerWidgetImp extends DynamicBaseWidgetImp implements com.byazt.ez.l {
    public int g;
    public boolean i;
    public boolean ix;
    public int jf;
    public int st;

    public DynamicTimeOuterContainerWidgetImp(Context context, DynamicRootView dynamicRootView, dm dmVar) {
        super(context, dynamicRootView, dmVar);
        this.jf = 0;
        setTag(Integer.valueOf(getClickArea()));
        lg();
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() == null || dynamicRootView.getRenderRequest().qj()) {
            return;
        }
        View view = this.ek;
        if (view != null) {
            view.setVisibility(8);
        }
        setVisibility(8);
    }

    private void lg() {
        List<dm> v = this.t.v();
        if (v == null || v.size() <= 0) {
            return;
        }
        Iterator<dm> it = v.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            dm next = it.next();
            if (TextUtils.equals("skip-with-time-skip-btn", next.m().getType())) {
                int st = (int) com.byazt.qh.dm.st(this.v, next.dm() + (com.byazt.xf.k.st() ? next.t() : 0));
                this.g = st;
                this.st = this.mi - st;
            }
        }
        this.jf = this.mi - this.st;
    }

    @Override // com.byazt.jw.DynamicBaseWidgetImp, com.byazt.jw.k
    public boolean dm() {
        if (mi.ix(this.ax.getRenderRequest().re())) {
            return true;
        }
        super.dm();
        setPadding((int) com.byazt.qh.dm.st(com.byazt.xf.k.getContext(), this.sl.l()), (int) com.byazt.qh.dm.st(com.byazt.xf.k.getContext(), this.sl.ix()), (int) com.byazt.qh.dm.st(com.byazt.xf.k.getContext(), this.sl.k()), (int) com.byazt.qh.dm.st(com.byazt.xf.k.getContext(), this.sl.st()));
        return true;
    }

    @Override // com.byazt.jw.DynamicBaseWidget
    public void eb() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (this.ix) {
            layoutParams.leftMargin = this.lg;
        } else {
            layoutParams.leftMargin = this.lg + this.jf;
        }
        if (this.i && this.sl != null) {
            layoutParams.leftMargin = ((this.lg + this.jf) - ((int) com.byazt.qh.dm.st(com.byazt.xf.k.getContext(), this.sl.l()))) - ((int) com.byazt.qh.dm.st(com.byazt.xf.k.getContext(), this.sl.k()));
        }
        if (com.byazt.xf.k.st()) {
            layoutParams.topMargin = this.m - ((int) com.byazt.qh.dm.st(com.byazt.xf.k.getContext(), this.sl.ix()));
        } else {
            layoutParams.topMargin = this.m;
        }
        layoutParams.setMarginStart(layoutParams.leftMargin);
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
        if (this.i && this.sl != null) {
            setMeasuredDimension(this.g + ((int) com.byazt.qh.dm.st(com.byazt.xf.k.getContext(), this.sl.l())) + ((int) com.byazt.qh.dm.st(com.byazt.xf.k.getContext(), this.sl.k())), this.dm);
        } else if (this.ix) {
            setMeasuredDimension(this.mi, this.dm);
        } else {
            setMeasuredDimension(this.st, this.dm);
        }
    }

    @Override // com.byazt.ez.l
    public void st(CharSequence charSequence, boolean z, int i, boolean z2) {
        if (z2 && this.i != z2) {
            this.i = z2;
            eb();
            return;
        }
        if (z && this.ix != z) {
            this.ix = z;
            eb();
        }
        this.ix = z;
    }
}
