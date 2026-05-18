package com.byazt.fd;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 258, 185})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ek extends k {
    public ek(View view, com.byazt.ft.st stVar) {
        super(view, stVar);
    }

    @Override // com.byazt.fd.k
    public List<ObjectAnimator> st() {
        float f;
        float st = com.byazt.qh.dm.st(com.byazt.xf.k.getContext(), this.ix.re());
        float st2 = com.byazt.qh.dm.st(com.byazt.xf.k.getContext(), this.ix.mi());
        float f2 = 0.0f;
        if ("reverse".equals(this.ix.e())) {
            f = st2;
            st2 = 0.0f;
            f2 = st;
            st = 0.0f;
        } else {
            f = 0.0f;
        }
        if (com.byazt.qh.l.st(this.l.getContext())) {
            st = -st;
            f2 = -f2;
        }
        this.l.setTranslationX(st);
        this.l.setTranslationY(st2);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.l, "translationX", st, f2).setDuration((int) (this.ix.m() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.l, "translationY", st2, f).setDuration((int) (this.ix.m() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(st(duration));
        arrayList.add(st(duration2));
        return arrayList;
    }
}
