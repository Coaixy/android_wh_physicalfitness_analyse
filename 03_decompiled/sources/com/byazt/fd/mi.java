package com.byazt.fd;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 258, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class mi extends k {
    public mi(View view, com.byazt.ft.st stVar) {
        super(view, stVar);
    }

    @Override // com.byazt.fd.k
    @SuppressLint({"ObjectAnimatorBinding"})
    public List<ObjectAnimator> st() {
        this.l.setTag(2097610709, Integer.valueOf(this.ix.l()));
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.l, "marqueeValue", 0.0f, 1.0f).setDuration((int) (this.ix.m() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(st(duration));
        return arrayList;
    }
}
