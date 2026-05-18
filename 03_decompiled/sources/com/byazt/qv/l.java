package com.byazt.qv;

import android.os.Handler;
import android.os.Message;
import androidx.annotation.NonNull;
import com.byazt.hd.lg;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements Handler.Callback {
    public Handler st;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static class st {
        public static final l st = new l();
    }

    public static l st() {
        return st.st;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        ((Runnable) message.obj).run();
        return false;
    }

    private l() {
        this.st = new Handler(lg.st().getLooper(), this);
    }

    public void st(Runnable runnable) {
        Message obtain = Message.obtain();
        obtain.obj = runnable;
        this.st.sendMessage(obtain);
    }

    public void st(Runnable runnable, long j) {
        this.st.postDelayed(runnable, j);
    }
}
