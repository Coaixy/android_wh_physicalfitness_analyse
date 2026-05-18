package com.byazt.iq;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_BACKGROUND_STATUS, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class dm implements q {
    public final q st;

    public dm(q qVar) {
        if (qVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.st = qVar;
    }

    @Override // com.byazt.iq.q, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.st.close();
    }

    public final q ix() {
        return this.st;
    }

    @Override // com.byazt.iq.q
    public long st(l lVar, long j) throws IOException {
        return this.st.st(lVar, j);
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.st.toString() + ")";
    }

    @Override // com.byazt.iq.q
    public g st() {
        return this.st.st();
    }
}
