package com.byazt.jw;

import android.content.Context;
import android.view.View;
import com.byazt.ft.dm;

@com.byazt.od.st(st = {0, 1, 54, 151})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DynamicSplitLineView extends DynamicBaseWidgetImp {
    public DynamicSplitLineView(Context context, DynamicRootView dynamicRootView, dm dmVar) {
        super(context, dynamicRootView, dmVar);
        View view = new View(context);
        this.ek = view;
        addView(view, getWidgetLayoutParams());
    }

    @Override // com.byazt.jw.DynamicBaseWidgetImp, com.byazt.jw.k
    public boolean dm() {
        super.dm();
        this.ek.setBackgroundColor(this.sl.qj());
        return true;
    }
}
