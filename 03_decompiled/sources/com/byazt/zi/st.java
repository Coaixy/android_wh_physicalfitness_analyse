package com.byazt.zi;

import android.content.Context;
import android.view.ViewGroup;
import com.byazt.tmb.zw;

@com.byazt.od.st(st = {0, 1, 1845, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends com.byazt.jx.st {
    public st(Context context, ViewGroup viewGroup, zw zwVar, com.byazt.rv.st stVar) {
        super(context, viewGroup, zwVar, stVar);
        st(false);
    }

    @Override // com.byazt.jx.st
    public int p() {
        return 2;
    }

    public boolean x() {
        return iy() != null && iy().isPaused();
    }
}
