package com.byazt.ahw;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 959, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class sl extends eb {
    public static final int st = eb.st("IHDR");
    public byte[] dm = new byte[5];
    public int ix;
    public int l;

    @Override // com.byazt.ahw.eb
    public void st(com.byazt.hrl.st stVar) throws IOException {
        this.ix = stVar.ix();
        this.l = stVar.ix();
        byte[] bArr = this.dm;
        stVar.st(bArr, 0, bArr.length);
    }
}
