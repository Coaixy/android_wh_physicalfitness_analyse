package com.byazt.jw;

import android.content.Context;
import android.widget.FrameLayout;
import com.byazt.ft.dm;

@com.byazt.od.st(st = {0, 1, 54, 513})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DynamicLeisureWidget extends DynamicBaseWidgetImp {
    public DynamicLeisureWidget(Context context, DynamicRootView dynamicRootView, dm dmVar) {
        super(context, dynamicRootView, dmVar);
    }

    @Override // com.byazt.jw.DynamicBaseWidgetImp
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        this.mi = 0;
        this.dm = 0;
        return super.getWidgetLayoutParams();
    }
}
