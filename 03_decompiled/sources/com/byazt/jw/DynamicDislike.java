package com.byazt.jw;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.byazt.ft.dm;
import com.byazt.hd.i;
import com.byazt.zp.DislikeView;

@com.byazt.od.st(st = {0, 1, 54, 1944})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DynamicDislike extends DynamicBaseWidgetImp {
    public DynamicDislike(Context context, DynamicRootView dynamicRootView, dm dmVar) {
        super(context, dynamicRootView, dmVar);
        if (com.byazt.xf.k.st()) {
            this.ek = new ImageView(context);
        } else {
            this.ek = new DislikeView(context);
        }
        this.ek.setTag(3);
        addView(this.ek, getWidgetLayoutParams());
        dynamicRootView.setDislikeView(this.ek);
    }

    @Override // com.byazt.jw.DynamicBaseWidgetImp, com.byazt.jw.k
    public boolean dm() {
        super.dm();
        if (com.byazt.xf.k.st()) {
            Drawable st = com.byazt.qh.k.st(getContext(), this.sl);
            if (st != null) {
                this.ek.setBackground(st);
            }
            int eb = i.eb(getContext(), "tt_close_btn");
            if (eb > 0) {
                ((ImageView) this.ek).setImageResource(eb);
            }
            ((ImageView) this.ek).setScaleType(ImageView.ScaleType.FIT_XY);
            return true;
        }
        int st2 = (int) com.byazt.qh.dm.st(this.v, this.sl.iy());
        View view = this.ek;
        if (view instanceof DislikeView) {
            ((DislikeView) view).setRadius((int) com.byazt.qh.dm.st(this.v, this.sl.ek()));
            ((DislikeView) this.ek).setStrokeWidth(st2);
            ((DislikeView) this.ek).setStrokeColor(this.sl.e());
            ((DislikeView) this.ek).setBgColor(this.sl.qj());
            ((DislikeView) this.ek).setDislikeColor(this.sl.mi());
            ((DislikeView) this.ek).setDislikeWidth((int) com.byazt.qh.dm.st(this.v, 1.0f));
        }
        return true;
    }
}
