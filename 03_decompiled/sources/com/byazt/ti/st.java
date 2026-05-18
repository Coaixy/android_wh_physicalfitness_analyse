package com.byazt.ti;

import android.content.Context;
import android.view.ViewGroup;
import com.byazt.li.RecyclerView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FRC_LEVEL, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends RecyclerView.st<eb> {
    public final float k;
    public final float l;
    public final Context st;
    public final List<ix> ix = new ArrayList();
    public final List<eb> eb = new ArrayList();

    public st(Context context, float f, float f2) {
        this.st = context;
        this.l = f;
        this.k = f2;
    }

    @Override // com.byazt.li.RecyclerView.st
    public long ix(int i) {
        return i;
    }

    public void k() {
        Iterator<eb> it = this.eb.iterator();
        while (it.hasNext()) {
            it.next().vr();
        }
        this.eb.clear();
    }

    @Override // com.byazt.li.RecyclerView.st
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public eb st(ViewGroup viewGroup, int i) {
        eb ebVar = new eb(com.byazt.jm.eb.sl(this.st));
        this.eb.add(ebVar);
        return ebVar;
    }

    public void st(List<ix> list) {
        this.ix.clear();
        this.ix.addAll(list);
        l();
    }

    @Override // com.byazt.li.RecyclerView.st
    public void st(eb ebVar) {
        super.st((st) ebVar);
        ebVar.vr();
    }

    @Override // com.byazt.li.RecyclerView.st
    public void st(eb ebVar, int i) {
        List<ix> list = this.ix;
        ebVar.st(list.get(i % list.size()), (int) this.l, (int) this.k);
    }

    @Override // com.byazt.li.RecyclerView.st
    public int st() {
        return this.ix.size();
    }
}
