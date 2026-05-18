package com.byazt.mb;

import android.graphics.Rect;
import android.view.View;
import com.byazt.brl.dm;
import com.byazt.li.RecyclerView;
import com.byazt.mb.eb;
import java.util.LinkedHashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1252, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static int ix = 1;
    public static int st;
    public eb.st l;
    public int k = 60;
    public int eb = ix;

    private int ix(View view) {
        int st2 = (int) (dm.st(view.getContext()) / 2.3d);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return Math.abs((iArr[1] + (view.getHeight() / 2)) - st2);
    }

    public int st(RecyclerView recyclerView) {
        eb.st stVar;
        View l;
        eb.st stVar2 = null;
        com.byazt.li.eb ebVar = recyclerView.getLayoutManager() instanceof com.byazt.li.eb ? (com.byazt.li.eb) recyclerView.getLayoutManager() : null;
        if (ebVar != null) {
            int v = ebVar.v();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (int m = ebVar.m(); m <= v; m++) {
                Object l2 = recyclerView.l(m);
                if ((l2 instanceof eb.st) && (l = (stVar = (eb.st) l2).l()) != null && st(l, this.k)) {
                    if (this.eb == st) {
                        stVar.K_();
                        this.l = stVar;
                        return m;
                    }
                    linkedHashMap.put(Integer.valueOf(m), stVar);
                }
            }
            int i = Integer.MAX_VALUE;
            int i2 = -1;
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                int ix2 = ix(((eb.st) entry.getValue()).l());
                if (ix2 < i) {
                    eb.st stVar3 = (eb.st) entry.getValue();
                    i2 = ((Integer) entry.getKey()).intValue();
                    stVar2 = stVar3;
                    i = ix2;
                }
            }
            eb.st stVar4 = this.l;
            if (stVar4 != stVar2) {
                if (stVar4 != null) {
                    stVar4.J_();
                }
                this.l = stVar2;
            }
            eb.st stVar5 = this.l;
            if (stVar5 != null) {
                stVar5.K_();
                return i2;
            }
        }
        return -1;
    }

    public void st() {
        eb.st stVar = this.l;
        if (stVar == null || stVar.l() == null || st(this.l.l(), this.k)) {
            return;
        }
        this.l.J_();
    }

    private int st(View view) {
        Rect rect = new Rect();
        if (!view.getLocalVisibleRect(rect) || view.getMeasuredHeight() <= 0) {
            return -1;
        }
        return (rect.height() * 100) / view.getMeasuredHeight();
    }

    private boolean st(View view, int i) {
        return view.getLocalVisibleRect(new Rect()) && view.getVisibility() == 0 && st(view) >= i;
    }
}
