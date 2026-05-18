package com.byazt.fd;

import android.animation.ObjectAnimator;
import android.view.View;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 258, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ax extends k {
    public ax(View view, com.byazt.ft.st stVar) {
        super(view, stVar);
    }

    @Override // com.byazt.fd.k
    public List<ObjectAnimator> st() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.l, "rotation", 0.0f, this.ix.eb(), 0.0f, this.ix.eb(), 0.0f).setDuration((int) (this.ix.m() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(st(duration));
        return arrayList;
    }
}
