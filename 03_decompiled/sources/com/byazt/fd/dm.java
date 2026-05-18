package com.byazt.fd;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 258, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class dm extends k {
    public dm(View view, com.byazt.ft.st stVar) {
        super(view, stVar);
    }

    @Override // com.byazt.fd.k
    @SuppressLint({"ObjectAnimatorBinding"})
    public List<ObjectAnimator> st() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.l, "rippleValue", 0.0f, 1.0f).setDuration((int) (this.ix.m() * 1000.0d));
        ((ViewGroup) this.l.getParent()).setClipChildren(false);
        ((ViewGroup) this.l.getParent().getParent()).setClipChildren(false);
        ((ViewGroup) this.l.getParent().getParent().getParent()).setClipChildren(false);
        this.l.setTag(2097610712, this.ix.dm());
        ArrayList arrayList = new ArrayList();
        arrayList.add(st(duration));
        return arrayList;
    }
}
