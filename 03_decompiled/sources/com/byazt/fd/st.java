package com.byazt.fd;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 258, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st extends k {
    public st(View view, com.byazt.ft.st stVar) {
        super(view, stVar);
    }

    @Override // com.byazt.fd.k
    public List<ObjectAnimator> st() {
        float f = this.ix.f() / 100.0f;
        float q = this.ix.q() / 100.0f;
        if ("reverse".equals(this.ix.e()) && this.ix.ax() <= 0.0d) {
            q = f;
            f = q;
        }
        this.l.setAlpha(f);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.l, "alpha", f, q).setDuration((int) (this.ix.m() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(st(duration));
        return arrayList;
    }
}
