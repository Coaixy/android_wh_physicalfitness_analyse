package com.byazt.hmp;

import android.content.Context;
import android.view.View;
import com.byazt.tmb.m;
import com.byazt.tmb.zw;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 157, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class st {
    public Context ix;
    public View k;
    public m l;
    public zw st;

    public abstract int st(Map<String, Object> map, l lVar);

    public void st(m mVar) {
        this.l = mVar;
    }

    public void st(View view) {
        this.k = view;
    }
}
