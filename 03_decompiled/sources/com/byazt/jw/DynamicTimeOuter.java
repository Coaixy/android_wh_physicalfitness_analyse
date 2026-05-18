package com.byazt.jw;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byazt.ft.dm;
import com.byazt.hd.i;
import com.byazt.pl.v;
import com.byazt.qh.mi;

@com.byazt.od.st(st = {0, 1, 54, 2370})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DynamicTimeOuter extends DynamicButton implements com.byazt.ez.l {
    public boolean g;
    public boolean ix;
    public boolean st;

    public DynamicTimeOuter(Context context, DynamicRootView dynamicRootView, dm dmVar) {
        super(context, dynamicRootView, dmVar);
        dynamicRootView.setTimeOutListener(this);
        if ("timedown".equals(dmVar.m().getType())) {
            dynamicRootView.setTimedown(this.dm);
        }
    }

    @Override // com.byazt.jw.DynamicButton, com.byazt.jw.DynamicBaseWidgetImp, com.byazt.jw.k
    public boolean dm() {
        super.dm();
        if (mi.ix(this.ax.getRenderRequest().re())) {
            setVisibility(8);
        }
        if ("timedown".equals(this.t.m().getType())) {
            ((TextView) this.ek).setText(String.valueOf((int) Double.parseDouble(this.sl.m())));
            return true;
        }
        ((TextView) this.ek).setText(((int) Double.parseDouble(this.sl.m())) + "s");
        return true;
    }

    @Override // com.byazt.jw.DynamicBaseWidget
    public void eb() {
        if (!TextUtils.equals("skip-with-countdowns-video-countdown", this.t.m().getType()) && !TextUtils.equals("skip-with-time-countdown", this.t.m().getType())) {
            super.eb();
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.mi, this.dm);
        layoutParams.gravity = 8388627;
        if (com.byazt.xf.k.st()) {
            layoutParams.leftMargin = this.lg;
        }
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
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
        if (z2 || this.g) {
            ((TextView) this.ek).setText("");
            setVisibility(8);
            return;
        }
        try {
            if (Integer.parseInt((String) charSequence) <= 0) {
                setVisibility(8);
                return;
            }
        } catch (Exception unused) {
        }
        setVisibility(0);
        if (!z && this.ax.getRenderRequest().l() && mi.ix(this.ax.getRenderRequest().re())) {
            if (com.byazt.xf.k.st()) {
                ((TextView) this.ek).setText(i + "s");
            } else {
                ((TextView) this.ek).setText(String.format(i.st(com.byazt.xf.k.getContext(), "tt_reward_full_skip"), Integer.valueOf(i)));
            }
            this.st = true;
            return;
        }
        if (com.byazt.xf.k.st() && !"open_ad".equals(this.ax.getRenderRequest().re()) && this.ax.getRenderRequest().l()) {
            this.g = true;
            setVisibility(8);
            return;
        }
        if ("timedown".equals(this.t.m().getType())) {
            ((TextView) this.ek).setText(charSequence);
            return;
        }
        ((TextView) this.ek).setText(((Object) charSequence) + "s");
        this.ix = true;
        if (this.st) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (v.ix(((TextView) this.ek).getText() != null ? r5.toString() : "", this.sl.eb(), true)[0] + com.byazt.qh.dm.st(com.byazt.xf.k.getContext(), this.sl.l() + this.sl.k())), this.dm);
            layoutParams.gravity = 8388629;
            this.ek.setLayoutParams(layoutParams);
            this.st = false;
            requestLayout();
        }
    }
}
