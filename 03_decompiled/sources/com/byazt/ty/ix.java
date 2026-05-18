package com.byazt.ty;

import android.content.Context;
import android.view.View;
import com.byazt.sr.ThemeStatusBroadcastReceiver;
import com.byazt.ty.m;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_FIX_STREAM_FIN_AND_RST, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements m {
    public t eb;
    public com.byazt.lz.st ix;
    public dm k;
    public ThemeStatusBroadcastReceiver l;
    public int re;
    public Context st;

    public ix(Context context, t tVar, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, com.byazt.pl.dm dmVar, dm dmVar2, com.byazt.qf.st stVar) {
        this(context, tVar, themeStatusBroadcastReceiver, z, dmVar, dmVar2, stVar, null);
    }

    public ix(Context context, t tVar, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, com.byazt.pl.dm dmVar, dm dmVar2, com.byazt.qf.st stVar, com.byazt.lz.st stVar2) {
        this.st = context;
        this.eb = tVar;
        this.l = themeStatusBroadcastReceiver;
        this.k = dmVar2;
        if (stVar2 != null) {
            this.ix = stVar2;
        } else {
            this.ix = new com.byazt.lz.st(context, themeStatusBroadcastReceiver, z, dmVar, tVar, stVar);
        }
        this.ix.st(this.k);
        if (dmVar instanceof com.byazt.pl.mi) {
            this.re = 3;
        } else {
            this.re = 2;
        }
    }

    public com.byazt.ez.k ix() {
        com.byazt.lz.st stVar = this.ix;
        if (stVar != null) {
            return stVar.re();
        }
        return null;
    }

    public void st(boolean z) {
        this.ix.ix(z);
    }

    @Override // com.byazt.ty.m
    public boolean st(final m.st stVar) {
        this.eb.mi().st(this.re);
        this.ix.st(new mi() { // from class: com.byazt.ty.ix.1
            @Override // com.byazt.ty.mi
            public void st(View view, ax axVar) {
                if (stVar.l()) {
                    return;
                }
                ix.this.eb.mi().eb(ix.this.re);
                ix.this.eb.mi().re(ix.this.re);
                ix.this.eb.mi().t();
                ek ix = stVar.ix();
                if (ix == null) {
                    return;
                }
                ix.st(ix.this.ix, axVar);
                stVar.st(true);
            }

            @Override // com.byazt.ty.mi
            public void st(int i, String str) {
                ix.this.eb.mi().st(ix.this.re, i, str, stVar.ix(ix.this));
                if (stVar.ix(ix.this)) {
                    stVar.st(ix.this);
                    return;
                }
                ek ix = stVar.ix();
                if (ix == null) {
                    return;
                }
                ix.a_(i);
            }
        });
        return true;
    }

    @Override // com.byazt.ty.m
    public void st() {
        com.byazt.lz.st stVar = this.ix;
        if (stVar != null) {
            stVar.ix();
        }
    }
}
