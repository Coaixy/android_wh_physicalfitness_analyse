package com.byazt.jw;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import com.byazt.ft.dm;
import com.byazt.hd.i;

@com.byazt.od.st(st = {0, 1, 54, 2345})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DynamicLogoUnion extends DynamicBaseWidgetImp {
    public DynamicLogoUnion(Context context, DynamicRootView dynamicRootView, dm dmVar) {
        super(context, dynamicRootView, dmVar);
        ImageView imageView = new ImageView(context);
        this.ek = imageView;
        imageView.setTag(Integer.valueOf(getClickArea()));
        if (com.byazt.xf.k.st()) {
            this.dm = Math.max(dynamicRootView.getLogoUnionHeight(), this.dm);
        }
        addView(this.ek, getWidgetLayoutParams());
    }

    @Override // com.byazt.jw.DynamicBaseWidgetImp, com.byazt.jw.k
    public boolean dm() {
        super.dm();
        if (com.byazt.xf.k.st()) {
            ((ImageView) this.ek).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        }
        ((ImageView) this.ek).setImageResource(i.eb(getContext(), "tt_ad_logo"));
        ((ImageView) this.ek).setColorFilter(this.sl.mi(), PorterDuff.Mode.SRC_IN);
        return true;
    }
}
