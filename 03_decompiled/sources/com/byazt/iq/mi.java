package com.byazt.iq;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_BACKGROUND_STATUS, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class mi implements f {
    public final f st;

    public mi(f fVar) {
        if (fVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.st = fVar;
    }

    @Override // com.byazt.iq.f
    public void a_(l lVar, long j) throws IOException {
        this.st.a_(lVar, j);
    }

    @Override // com.byazt.iq.f, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.st.close();
    }

    @Override // com.byazt.iq.f, java.io.Flushable
    public void flush() throws IOException {
        this.st.flush();
    }

    @Override // com.byazt.iq.f
    public g st() {
        return this.st.st();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.st.toString() + ")";
    }
}
