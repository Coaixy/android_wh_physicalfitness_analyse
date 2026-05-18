package com.byazt.ty;

import android.content.Context;
import android.view.View;
import com.byazt.ty.m;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_FIX_STREAM_FIN_AND_RST, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re implements m {
    public st ix;
    public t l;
    public Context st;

    public re(Context context, t tVar, st stVar) {
        this.st = context;
        this.ix = stVar;
        this.l = tVar;
    }

    @Override // com.byazt.ty.m
    public void st() {
    }

    @Override // com.byazt.ty.m
    public boolean st(final m.st stVar) {
        this.l.mi().lg();
        this.ix.st(new mi() { // from class: com.byazt.ty.re.1
            @Override // com.byazt.ty.mi
            public void st(View view, ax axVar) {
                if (stVar.l()) {
                    return;
                }
                ek ix = stVar.ix();
                if (ix != null) {
                    ix.st(re.this.ix, axVar);
                }
                stVar.st(true);
            }

            @Override // com.byazt.ty.mi
            public void st(int i, String str) {
                ek ix = stVar.ix();
                if (ix != null) {
                    ix.a_(i);
                }
            }
        });
        return true;
    }

    public void st(l lVar) {
        this.ix.st(lVar);
    }
}
