package com.byazt.mb;

import android.graphics.Rect;
import android.view.View;
import com.byazt.li.RecyclerView;

@com.byazt.od.st(st = {0, 1, 1252, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class ix extends RecyclerView.ax {
    public st ix;
    public int l;
    public boolean st = false;

    public ix(st stVar) {
        this.ix = stVar;
    }

    public abstract void ix(RecyclerView recyclerView, int i);

    public abstract void st();

    public abstract void st(int i, int i2);

    public abstract void st(int i, View view);

    @Override // com.byazt.li.RecyclerView.ax
    public void st(RecyclerView recyclerView, int i) {
        super.st(recyclerView, i);
        com.byazt.li.eb ebVar = (com.byazt.li.eb) recyclerView.getLayoutManager();
        if (i == 0) {
            int v = ebVar.v();
            if (!st(ebVar.ix(v), 50)) {
                v--;
            }
            int max = Math.max(0, Math.max(v, this.l));
            for (int min = Math.min(this.l, v); min <= max; min++) {
                st(min, ebVar.ix(min));
            }
            this.l = v;
            int z = ebVar.z();
            this.ix.st(recyclerView);
            if ((v == z - 1 && this.st) || z == 1) {
                st();
            }
        }
        ix(recyclerView, i);
    }

    private int st(View view) {
        Rect rect = new Rect();
        if (!view.getLocalVisibleRect(rect) || view.getMeasuredHeight() <= 0) {
            return -1;
        }
        return (rect.height() * 100) / view.getMeasuredHeight();
    }

    private boolean st(View view, int i) {
        return view != null && view.getLocalVisibleRect(new Rect()) && view.getVisibility() == 0 && st(view) >= i;
    }

    @Override // com.byazt.li.RecyclerView.ax
    public void st(RecyclerView recyclerView, int i, int i2) {
        super.st(recyclerView, i, i2);
        if (i2 == 0) {
            com.byazt.li.eb ebVar = (com.byazt.li.eb) recyclerView.getLayoutManager();
            this.l = ebVar.m();
            int v = ebVar.v();
            if (!st(ebVar.ix(v), 50)) {
                v--;
            }
            int max = Math.max(0, Math.max(v, this.l));
            for (int i3 = this.l; i3 <= max; i3++) {
                st(i3, ebVar.ix(i3));
            }
        }
        this.st = i2 > 0;
        this.ix.st();
        st(i, i2);
    }
}
