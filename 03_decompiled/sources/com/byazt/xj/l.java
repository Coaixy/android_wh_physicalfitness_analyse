package com.byazt.xj;

import android.content.Context;
import android.view.ViewGroup;
import com.byazt.nf.v;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_OUTFPS_LIST, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends com.byazt.jx.st {
    public boolean ut;

    public l(Context context, ViewGroup viewGroup, zw zwVar, com.byazt.rv.st stVar) {
        super(context, viewGroup, zwVar, stVar);
        this.ut = true;
        st(false);
    }

    public void mi(boolean z) {
        this.ut = z;
    }

    @Override // com.byazt.jx.st
    public int p() {
        return 5;
    }

    @Override // com.byazt.jx.st
    public void re(boolean z) {
        super.re(z);
        if (this.ut) {
            if (!v.st(this.re) || eb()) {
                ix();
            }
        }
    }

    @Override // com.byazt.jx.st
    public boolean v_() {
        return false;
    }

    public void x() {
        gu();
    }
}
