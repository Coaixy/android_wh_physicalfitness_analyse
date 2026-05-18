package com.byazt.ty;

import com.byazt.ty.m;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_FIX_STREAM_FIN_AND_RST, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class sl implements m.st {
    public List<m> ix;
    public AtomicBoolean k = new AtomicBoolean(false);
    public lg l;
    public ek st;

    public sl(List<m> list, lg lgVar) {
        this.ix = list;
        this.l = lgVar;
    }

    @Override // com.byazt.ty.m.st
    public boolean ix(m mVar) {
        int indexOf = this.ix.indexOf(mVar);
        return indexOf < this.ix.size() - 1 && indexOf >= 0;
    }

    @Override // com.byazt.ty.m.st
    public boolean l() {
        return this.k.get();
    }

    @Override // com.byazt.ty.m.st
    public void st() {
        this.l.re();
        Iterator<m> it = this.ix.iterator();
        while (it.hasNext() && !it.next().st(this)) {
        }
    }

    @Override // com.byazt.ty.m.st
    public ek ix() {
        return this.st;
    }

    @Override // com.byazt.ty.m.st
    public void st(m mVar) {
        int indexOf = this.ix.indexOf(mVar);
        if (indexOf < 0) {
            return;
        }
        do {
            indexOf++;
            if (indexOf >= this.ix.size()) {
                return;
            }
        } while (!this.ix.get(indexOf).st(this));
    }

    @Override // com.byazt.ty.m.st
    public void st(ek ekVar) {
        this.st = ekVar;
    }

    @Override // com.byazt.ty.m.st
    public void st(boolean z) {
        this.k.getAndSet(z);
    }
}
