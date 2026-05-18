package com.byazt.jw;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.byazt.ft.dm;
import com.byazt.hd.i;

@com.byazt.od.st(st = {0, 1, 54, 315})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DynamicTimeOuterRewardFullSkip extends DynamicBaseWidgetImp implements com.byazt.ez.l {
    public boolean st;

    public DynamicTimeOuterRewardFullSkip(Context context, DynamicRootView dynamicRootView, dm dmVar) {
        super(context, dynamicRootView, dmVar);
        if (dynamicRootView.getRenderRequest() != null) {
            this.st = dynamicRootView.getRenderRequest().e();
        }
        this.mi = this.dm;
        ImageView imageView = new ImageView(context);
        this.ek = imageView;
        imageView.setTag(Integer.valueOf(getClickArea()));
        addView(this.ek, getWidgetLayoutParams());
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() == null || dynamicRootView.getRenderRequest().qj()) {
            return;
        }
        this.ek.setVisibility(8);
        setVisibility(8);
    }

    @Override // com.byazt.jw.DynamicBaseWidgetImp, com.byazt.jw.k
    public boolean dm() {
        Drawable l;
        super.dm();
        ((ImageView) this.ek).setScaleType(ImageView.ScaleType.CENTER_CROP);
        Drawable st = com.byazt.qh.k.st(getContext(), this.sl);
        if (st != null) {
            ((ImageView) this.ek).setBackground(st);
        }
        if (this.st) {
            l = i.l(getContext(), "tt_close_btn");
        } else {
            l = i.l(getContext(), "tt_skip_btn");
            if (l != null) {
                l.setAutoMirrored(true);
            }
        }
        if (l != null) {
            ((ImageView) this.ek).setImageDrawable(l);
        }
        setVisibility(8);
        return true;
    }

    @Override // com.byazt.ez.l
    public void st(CharSequence charSequence, boolean z, int i, boolean z2) {
        int i2 = 0;
        if (!z && !z2) {
            i2 = 8;
        }
        setVisibility(i2);
    }
}
