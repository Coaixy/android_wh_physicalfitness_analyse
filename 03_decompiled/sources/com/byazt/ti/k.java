package com.byazt.ti;

import android.content.Context;
import android.view.ViewGroup;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FRC_LEVEL, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends com.byazt.zi.ix {
    public boolean ut;

    public k(Context context, ViewGroup viewGroup, zw zwVar) {
        super(context, viewGroup, zwVar, null);
        st(false);
    }

    public boolean c() {
        return this.ut;
    }

    @Override // com.byazt.zi.ix, com.byazt.jx.st, com.byazt.r.l
    public void dm() {
        if (this.ut) {
            return;
        }
        super.dm();
    }

    @Override // com.byazt.jx.st, com.byazt.r.l
    public void m() {
        this.ut = false;
        super.m();
    }

    public void mi(boolean z) {
        this.ut = z;
    }

    @Override // com.byazt.zi.ix, com.byazt.jx.st
    public int p() {
        return 4;
    }

    @Override // com.byazt.jx.st
    public void re(boolean z) {
        super.re(z);
    }

    public boolean x() {
        return iy() != null && iy().isPaused();
    }
}
