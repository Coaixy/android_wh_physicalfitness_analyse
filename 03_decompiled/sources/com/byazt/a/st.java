package com.byazt.a;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.File;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public int ix;
    public File[] st;

    public st(File[] fileArr, int i) {
        this.st = fileArr;
        this.ix = i;
    }

    public int ix() {
        return this.ix;
    }

    public File[] st() {
        return this.st;
    }
}
