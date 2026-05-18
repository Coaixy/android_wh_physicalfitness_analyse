package com.byazt.jw;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.ft.dm;
import com.byazt.ft.re;
import com.byazt.zp.DynamicLottieView;

@com.byazt.od.st(st = {0, 1, 54, 1360})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DynamicLottie extends DynamicBaseWidgetImp {
    public dm ix;
    public String st;

    public DynamicLottie(Context context, DynamicRootView dynamicRootView, dm dmVar, String str) {
        super(context, dynamicRootView, dmVar);
        this.st = str;
        this.ix = dmVar;
        DynamicLottieView lottieView = getLottieView();
        if (lottieView != null) {
            addView(lottieView, getWidgetLayoutParams());
        }
    }

    private DynamicLottieView getLottieView() {
        dm dmVar = this.t;
        if (dmVar == null || dmVar.m() == null || this.v == null || TextUtils.isEmpty(this.st)) {
            return null;
        }
        re eb = this.t.m().eb();
        String aa = eb != null ? eb.aa() : "";
        if (TextUtils.isEmpty(aa)) {
            return null;
        }
        String str = this.st + "static/lotties/" + aa + ".json";
        DynamicLottieView dynamicLottieView = new DynamicLottieView(this.v);
        dynamicLottieView.setImageLottieTosPath(str);
        dynamicLottieView.lg();
        return dynamicLottieView;
    }
}
