package com.byazt.iq;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_BACKGROUND_STATUS, 173})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class g {
    public static final g l = new g() { // from class: com.byazt.iq.g.1
        @Override // com.byazt.iq.g
        public void mi() throws IOException {
        }

        @Override // com.byazt.iq.g
        public g st(long j) {
            return this;
        }

        @Override // com.byazt.iq.g
        public g st(long j, TimeUnit timeUnit) {
            return this;
        }
    };
    public long ix;
    public long k;
    public boolean st;

    public g eb() {
        this.k = 0L;
        return this;
    }

    public boolean l() {
        return this.st;
    }

    public void mi() throws IOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
        if (this.st && this.ix - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public long n_() {
        return this.k;
    }

    public long o_() {
        if (this.st) {
            return this.ix;
        }
        throw new IllegalStateException("No deadline");
    }

    public g re() {
        this.st = false;
        return this;
    }

    public g st(long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException("timeout < 0: ".concat(String.valueOf(j)));
        }
        if (timeUnit == null) {
            throw new IllegalArgumentException("unit == null");
        }
        this.k = timeUnit.toNanos(j);
        return this;
    }

    public g st(long j) {
        this.st = true;
        this.ix = j;
        return this;
    }
}
