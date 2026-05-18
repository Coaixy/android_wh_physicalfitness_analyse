package com.byazt.fd;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.jw.DynamicBaseWidget;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 258, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class v extends k {
    public v(View view, com.byazt.ft.st stVar) {
        super(view, stVar);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.getParent();
            if (viewGroup2 == null || !(viewGroup2 instanceof DynamicBaseWidget)) {
                return;
            }
            viewGroup2.setClipChildren(false);
            viewGroup2.setClipToPadding(false);
            ViewGroup viewGroup3 = (ViewGroup) viewGroup2.getParent();
            if (viewGroup3 == null || !(viewGroup3 instanceof DynamicBaseWidget)) {
                return;
            }
            viewGroup3.setClipChildren(false);
            viewGroup3.setClipToPadding(false);
        }
    }

    @Override // com.byazt.fd.k
    public List<ObjectAnimator> st() {
        float f;
        float v = (float) this.ix.v();
        float sl = (float) this.ix.sl();
        String e = this.ix.e();
        float f2 = 1.0f;
        if ("reverse".equals(e) || "alternate-reverse".equals(e)) {
            f = 1.0f;
        } else {
            f = sl;
            sl = 1.0f;
            f2 = v;
            v = 1.0f;
        }
        this.l.setTag(2097610710, this.ix.ix());
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.l, "scaleX", v, f2).setDuration((int) (this.ix.m() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.l, "scaleY", sl, f).setDuration((int) (this.ix.m() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(st(duration));
        arrayList.add(st(duration2));
        return arrayList;
    }
}
