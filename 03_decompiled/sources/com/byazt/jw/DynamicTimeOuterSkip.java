package com.byazt.jw;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byazt.ft.dm;
import com.byazt.hd.i;

@com.byazt.od.st(st = {0, 1, 54, 2352})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DynamicTimeOuterSkip extends DynamicButton implements com.byazt.ez.l {
    public boolean st;

    public DynamicTimeOuterSkip(Context context, DynamicRootView dynamicRootView, dm dmVar) {
        super(context, dynamicRootView, dmVar);
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() != null) {
            this.st = dynamicRootView.getRenderRequest().e();
        }
    }

    private String st(boolean z) {
        String st = i.st(com.byazt.xf.k.getContext(), "tt_reward_screen_skip_tx");
        if (!"skip-with-time-skip-btn".equals(this.t.m().getType())) {
            return st;
        }
        if (com.byazt.xf.k.st() && this.st) {
            st = "X";
        }
        return z ? st : "| ".concat(String.valueOf(st));
    }

    @Override // com.byazt.jw.DynamicButton, com.byazt.jw.DynamicBaseWidgetImp, com.byazt.jw.k
    public boolean dm() {
        super.dm();
        if (!TextUtils.equals(this.t.m().getType(), "skip-with-time-skip-btn")) {
            return true;
        }
        ((TextView) this.ek).setText("");
        return true;
    }

    @Override // com.byazt.jw.DynamicBaseWidget
    public void eb() {
        if (TextUtils.equals("skip-with-time-skip-btn", this.t.m().getType())) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.mi, this.dm);
            layoutParams.gravity = 8388629;
            setLayoutParams(layoutParams);
            this.ek.setTextAlignment(1);
            ((TextView) this.ek).setGravity(17);
        } else {
            super.eb();
        }
        if (!"skip-with-time-skip-btn".equals(this.t.m().getType())) {
            this.ek.setTextAlignment(1);
            ((TextView) this.ek).setGravity(17);
        }
        setVisibility(8);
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
        int i2 = 0;
        if (z) {
            ((TextView) this.ek).setText(st(z2));
        } else {
            if (z2) {
                ((TextView) this.ek).setText(st(z2));
            }
            if (!z2) {
                i2 = 8;
            }
        }
        setVisibility(i2);
    }
}
