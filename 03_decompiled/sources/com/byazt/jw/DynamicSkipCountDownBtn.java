package com.byazt.jw;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byazt.ft.dm;
import com.byazt.hd.i;

@com.byazt.od.st(st = {0, 1, 54, 2432})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DynamicSkipCountDownBtn extends DynamicButton implements com.byazt.ez.l {
    public int g;
    public int ix;
    public int[] st;

    public DynamicSkipCountDownBtn(Context context, DynamicRootView dynamicRootView, dm dmVar) {
        super(context, dynamicRootView, dmVar);
        dynamicRootView.setTimeOutListener(this);
    }

    private void lg() {
        int st = (int) com.byazt.qh.dm.st(this.v, this.sl.eb());
        this.ix = ((this.dm - st) / 2) - this.sl.st();
        this.g = 0;
    }

    @Override // com.byazt.jw.DynamicButton, com.byazt.jw.DynamicBaseWidgetImp, com.byazt.jw.k
    public boolean dm() {
        super.dm();
        ((TextView) this.ek).setText("");
        return true;
    }

    @Override // com.byazt.jw.DynamicBaseWidget
    public void eb() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.mi, this.dm);
        layoutParams.gravity = 8388629;
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (TextUtils.isEmpty(((TextView) this.ek).getText())) {
            setMeasuredDimension(0, this.dm);
        } else {
            setMeasuredDimension(this.mi, this.dm);
        }
    }

    @Override // com.byazt.ez.l
    @SuppressLint({"SetTextI18n"})
    public void st(CharSequence charSequence, boolean z, int i, boolean z2) {
        String st = i.st(com.byazt.xf.k.getContext(), "tt_reward_screen_skip_tx");
        if (i == 0) {
            this.ek.setVisibility(0);
            ((TextView) this.ek).setText("| ".concat(String.valueOf(st)));
            this.ek.measure(-2, -2);
            this.st = new int[]{this.ek.getMeasuredWidth() + 1, this.ek.getMeasuredHeight()};
            View view = this.ek;
            int[] iArr = this.st;
            view.setLayoutParams(new FrameLayout.LayoutParams(iArr[0], iArr[1]));
            ((TextView) this.ek).setGravity(17);
            ((TextView) this.ek).setIncludeFontPadding(false);
            lg();
            this.ek.setPadding(this.sl.l(), this.ix, this.sl.k(), this.g);
        }
        requestLayout();
    }
}
