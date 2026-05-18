package com.byazt.xj;

import com.byazt.hd.mi;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.File;
import java.util.List;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_OUTFPS_LIST, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends com.byazt.fry.ix {
    public k(int i, int i2) {
        super(i, i2);
    }

    @Override // com.byazt.fry.ix, com.byazt.fry.st
    public void st(List<File> list) {
        int size = list.size();
        if (st(0L, size)) {
            return;
        }
        for (File file : list) {
            mi.l(file);
            size--;
            if (st(file, 0L, size)) {
                return;
            }
        }
    }
}
