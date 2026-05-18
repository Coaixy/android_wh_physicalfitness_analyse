package com.byazt.li;

import android.view.View;
import com.byazt.li.RecyclerView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class v extends RecyclerView.re {
    public boolean dm = true;

    public final void dm(RecyclerView.p pVar) {
        re(pVar);
    }

    public abstract boolean ix(RecyclerView.p pVar);

    @Override // com.byazt.li.RecyclerView.re
    public boolean ix(RecyclerView.p pVar, RecyclerView.re.ix ixVar, RecyclerView.re.ix ixVar2) {
        int i;
        int i2;
        return (ixVar == null || ((i = ixVar.st) == (i2 = ixVar2.st) && ixVar.ix == ixVar2.ix)) ? ix(pVar) : st(pVar, i, ixVar.ix, i2, ixVar2.ix);
    }

    @Override // com.byazt.li.RecyclerView.re
    public boolean l(RecyclerView.p pVar, RecyclerView.re.ix ixVar, RecyclerView.re.ix ixVar2) {
        int i = ixVar.st;
        int i2 = ixVar2.st;
        if (i != i2 || ixVar.ix != ixVar2.ix) {
            return st(pVar, i, ixVar.ix, i2, ixVar2.ix);
        }
        lg(pVar);
        return false;
    }

    public final void lg(RecyclerView.p pVar) {
        re(pVar);
    }

    public final void m(RecyclerView.p pVar) {
        re(pVar);
    }

    @Override // com.byazt.li.RecyclerView.re
    public boolean mi(RecyclerView.p pVar) {
        return !this.dm || pVar.ax();
    }

    public abstract boolean st(RecyclerView.p pVar);

    public abstract boolean st(RecyclerView.p pVar, int i, int i2, int i3, int i4);

    public abstract boolean st(RecyclerView.p pVar, RecyclerView.p pVar2, int i, int i2, int i3, int i4);

    @Override // com.byazt.li.RecyclerView.re
    public boolean st(RecyclerView.p pVar, RecyclerView.re.ix ixVar, RecyclerView.re.ix ixVar2) {
        int i = ixVar.st;
        int i2 = ixVar.ix;
        View view = pVar.st;
        int left = ixVar2 == null ? view.getLeft() : ixVar2.st;
        int top2 = ixVar2 == null ? view.getTop() : ixVar2.ix;
        if (pVar.iy() || (i == left && i2 == top2)) {
            return st(pVar);
        }
        view.layout(left, top2, view.getWidth() + left, view.getHeight() + top2);
        return st(pVar, i, i2, left, top2);
    }

    @Override // com.byazt.li.RecyclerView.re
    public boolean st(RecyclerView.p pVar, RecyclerView.p pVar2, RecyclerView.re.ix ixVar, RecyclerView.re.ix ixVar2) {
        int i;
        int i2;
        int i3 = ixVar.st;
        int i4 = ixVar.ix;
        if (pVar2.L_()) {
            int i5 = ixVar.st;
            i2 = ixVar.ix;
            i = i5;
        } else {
            i = ixVar2.st;
            i2 = ixVar2.ix;
        }
        return st(pVar, pVar2, i3, i4, i, i2);
    }

    public final void st(RecyclerView.p pVar, boolean z) {
        re(pVar);
    }
}
