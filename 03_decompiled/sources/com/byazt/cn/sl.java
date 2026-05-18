package com.byazt.cn;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.util.concurrent.CountDownLatch;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class sl {
    public final CountDownLatch st = new CountDownLatch(1);
    public long ix = -1;
    public long l = -1;

    public void ix() {
        if (this.l != -1 || this.ix == -1) {
            throw new IllegalStateException();
        }
        this.l = System.nanoTime();
        this.st.countDown();
    }

    public void l() {
        if (this.l == -1) {
            long j = this.ix;
            if (j != -1) {
                this.l = j - 1;
                this.st.countDown();
                return;
            }
        }
        throw new IllegalStateException();
    }

    public void st() {
        if (this.ix != -1) {
            throw new IllegalStateException();
        }
        this.ix = System.nanoTime();
    }
}
