package com.byazt.fu;

import android.graphics.PointF;
import com.byazt.pva.e;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, 2349, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class sl implements com.byazt.kx.l {
    public final ix dm;
    public final k eb;
    public final t<PointF, PointF> ix;
    public final ix k;
    public final mi l;
    public final ix lg;
    public final ix mi;
    public final ix re;
    public final eb st;

    public sl() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public ix dm() {
        return this.re;
    }

    public k eb() {
        return this.eb;
    }

    public t<PointF, PointF> ix() {
        return this.ix;
    }

    public ix k() {
        return this.k;
    }

    public mi l() {
        return this.l;
    }

    public ix lg() {
        return this.mi;
    }

    public e m() {
        return new e(this);
    }

    public ix mi() {
        return this.lg;
    }

    public ix re() {
        return this.dm;
    }

    @Override // com.byazt.kx.l
    public com.byazt.tj.l st(com.byazt.ya.dm dmVar, com.byazt.ya.re reVar, com.byazt.gj.l lVar) {
        return null;
    }

    public sl(eb ebVar, t<PointF, PointF> tVar, mi miVar, ix ixVar, k kVar, ix ixVar2, ix ixVar3, ix ixVar4, ix ixVar5) {
        this.st = ebVar;
        this.ix = tVar;
        this.l = miVar;
        this.k = ixVar;
        this.eb = kVar;
        this.dm = ixVar2;
        this.lg = ixVar3;
        this.re = ixVar4;
        this.mi = ixVar5;
    }

    public eb st() {
        return this.st;
    }
}
