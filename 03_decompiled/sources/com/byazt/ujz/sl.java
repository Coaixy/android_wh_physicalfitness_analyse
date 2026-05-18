package com.byazt.ujz;

import com.byakv.o.YogaNative;
import com.byakv.o.YogaNodeJNIBase;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_TIMESCALE_ENABLE, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class sl extends YogaNodeJNIBase {
    public void finalize() throws Throwable {
        try {
            t();
        } finally {
            super.finalize();
        }
    }

    public void t() {
        long j = this.st;
        if (j != 0) {
            this.st = 0L;
            YogaNative.jni_YGNodeFinalizeJNI(j);
        }
    }
}
