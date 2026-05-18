package com.byazt.iq;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_BACKGROUND_STATUS, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg extends g {
    public g st;

    public lg(g gVar) {
        if (gVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.st = gVar;
    }

    @Override // com.byazt.iq.g
    public g eb() {
        return this.st.eb();
    }

    @Override // com.byazt.iq.g
    public boolean l() {
        return this.st.l();
    }

    @Override // com.byazt.iq.g
    public void mi() throws IOException {
        this.st.mi();
    }

    @Override // com.byazt.iq.g
    public long n_() {
        return this.st.n_();
    }

    @Override // com.byazt.iq.g
    public long o_() {
        return this.st.o_();
    }

    @Override // com.byazt.iq.g
    public g re() {
        return this.st.re();
    }

    public final g st() {
        return this.st;
    }

    public final lg st(g gVar) {
        if (gVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.st = gVar;
        return this;
    }

    @Override // com.byazt.iq.g
    public g st(long j, TimeUnit timeUnit) {
        return this.st.st(j, timeUnit);
    }

    @Override // com.byazt.iq.g
    public g st(long j) {
        return this.st.st(j);
    }
}
