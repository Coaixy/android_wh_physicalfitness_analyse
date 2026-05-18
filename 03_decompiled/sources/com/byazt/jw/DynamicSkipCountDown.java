package com.byazt.jw;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byazt.ft.dm;
import com.byazt.hd.i;

@com.byazt.od.st(st = {0, 1, 54, 1992})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DynamicSkipCountDown extends DynamicButton implements com.byazt.ez.l {
    public DynamicSkipCountDown(Context context, DynamicRootView dynamicRootView, dm dmVar) {
        super(context, dynamicRootView, dmVar);
        dynamicRootView.setTimeOutListener(this);
    }

    @Override // com.byazt.jw.DynamicBaseWidget
    public void eb() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.mi, this.dm);
        int i = this.lg;
        layoutParams.leftMargin = i;
        layoutParams.gravity = 16;
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.byazt.jw.DynamicButton, com.byazt.jw.DynamicBaseWidgetImp
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (TextUtils.isEmpty(((TextView) this.ek).getText())) {
            setMeasuredDimension(0, this.dm);
        }
    }

    @Override // com.byazt.ez.l
    public void st(CharSequence charSequence, boolean z, int i, boolean z2) {
        if (i != 0) {
            ((TextView) this.ek).setText(" | " + String.format(i.st(com.byazt.xf.k.getContext(), "tt_reward_full_skip_count_down"), Integer.valueOf(i)));
        } else if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        requestLayout();
    }
}
