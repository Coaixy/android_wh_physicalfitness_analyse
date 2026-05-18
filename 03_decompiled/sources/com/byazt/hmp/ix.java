package com.byazt.hmp;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.hv.jf;
import com.byazt.tmb.zw;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 157, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix extends st {
    public ix() {
    }

    public boolean ix(View view) {
        if (view != null && this.st != null) {
            String valueOf = String.valueOf(view.getTag(2097610717));
            if (view.getTag(2097610717) != null && !TextUtils.isEmpty(valueOf)) {
                if ("click".equals(valueOf)) {
                    return this.l.dm();
                }
                return true;
            }
            Context context = this.ix;
            if (context == null) {
                context = jf.getContext();
            }
            if (st(view, context)) {
                return this.st.gu() != 1 || this.l.dm();
            }
            if (this.st.zw() == 1 && !this.l.dm()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.byazt.hmp.st
    public int st(Map<String, Object> map, l lVar) {
        return !ix(this.k) ? 1 : 0;
    }

    public ix(zw zwVar, Context context) {
        this.st = zwVar;
        this.ix = context;
    }

    public boolean st(View view, Context context) {
        int id = view.getId();
        List<Integer> ax = this.l.ax();
        if (ax != null && ax.size() == 0) {
            ax.add(2114387830);
            ax.add(2114387864);
            ax.add(2114387633);
            ax.add(2114387466);
            ax.add(2114387468);
            ax.add(2114387962);
            ax.add(2114387625);
        }
        return ax != null && ax.contains(Integer.valueOf(id));
    }

    public boolean st(View view, Point point) {
        int i;
        int i2;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                View childAt = viewGroup.getChildAt(i3);
                Context context = this.ix;
                if (context == null) {
                    context = jf.getContext();
                }
                if (st(childAt, context)) {
                    int[] iArr = new int[2];
                    childAt.getLocationOnScreen(iArr);
                    int i4 = point.x;
                    int i5 = iArr[0];
                    return i4 >= i5 && i4 <= i5 + childAt.getWidth() && (i = point.y) >= (i2 = iArr[1]) && i <= i2 + childAt.getHeight();
                }
                if (st(childAt, point)) {
                    return true;
                }
            }
        }
        return false;
    }
}
