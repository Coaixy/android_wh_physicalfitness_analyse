package com.byazt.fd;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.byazt.jw.DynamicImageView;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 258, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class t extends k {
    public t(View view, com.byazt.ft.st stVar) {
        super(view, stVar);
    }

    @Override // com.byazt.fd.k
    public List<ObjectAnimator> st() {
        View view = this.l;
        if ((view instanceof ImageView) && (view.getParent() instanceof DynamicImageView)) {
            View view2 = (View) this.l.getParent();
            this.l = view2;
            ((ViewGroup) view2).setClipChildren(true);
            ((ViewGroup) this.l.getParent()).setClipChildren(true);
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.l, "stretchValue", 0.0f, 1.0f).setDuration((int) (this.ix.m() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(st(duration));
        return arrayList;
    }
}
