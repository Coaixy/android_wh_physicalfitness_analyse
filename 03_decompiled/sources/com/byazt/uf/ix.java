package com.byazt.uf;

import android.os.HandlerThread;
import com.byazt.hd.ab;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.WeakReference;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_STALL_COUNTER, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends ab implements l {
    public final HandlerThread ix;

    public ix(HandlerThread handlerThread, ab.st stVar) {
        super(handlerThread.getLooper(), stVar);
        this.ix = handlerThread;
    }

    public void ix() {
        HandlerThread handlerThread = this.ix;
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }

    @Override // com.byazt.uf.l
    public void st() {
        removeCallbacksAndMessages(null);
        WeakReference<ab.st> weakReference = this.st;
        if (weakReference != null) {
            weakReference.clear();
            this.st = null;
        }
    }

    public void st(ab.st stVar) {
        this.st = new WeakReference<>(stVar);
    }
}
