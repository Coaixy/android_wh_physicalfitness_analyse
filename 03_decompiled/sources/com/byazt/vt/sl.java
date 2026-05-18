package com.byazt.vt;

import com.byazt.mr.qj;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, 901, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class sl extends st {
    @Override // com.byazt.vt.lg
    public void st(com.byazt.gg.l lVar) {
        byte[] st = lVar.sl().ix(lVar.t()).st((qj) lVar.getRawCacheKey());
        if (st == null) {
            lVar.st(new re());
        } else {
            lVar.st(new ix(st, null));
        }
    }

    @Override // com.byazt.vt.lg
    public String st() {
        return "raw_cache";
    }
}
