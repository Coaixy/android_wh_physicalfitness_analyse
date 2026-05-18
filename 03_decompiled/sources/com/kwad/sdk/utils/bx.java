package com.kwad.sdk.utils;

import android.os.SystemClock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class bx {
    private long bqt;
    private long bqu;
    private boolean bqv;

    public bx() {
        reset();
    }

    private void reset() {
        this.bqt = 0L;
        this.bqu = -1L;
    }

    public final void WV() {
        if (this.bqv && this.bqu < 0) {
            this.bqu = SystemClock.elapsedRealtime();
        }
    }

    public final void WW() {
        if (this.bqv && this.bqu > 0) {
            this.bqt += SystemClock.elapsedRealtime() - this.bqu;
            this.bqu = -1L;
        }
    }

    public final long WX() {
        if (!this.bqv) {
            return 0L;
        }
        this.bqv = false;
        if (this.bqu > 0) {
            this.bqt += SystemClock.elapsedRealtime() - this.bqu;
            this.bqu = -1L;
        }
        return this.bqt;
    }

    public final long getTime() {
        return this.bqu > 0 ? (this.bqt + SystemClock.elapsedRealtime()) - this.bqu : this.bqt;
    }

    public final void startTiming() {
        reset();
        this.bqv = true;
        this.bqu = SystemClock.elapsedRealtime();
    }
}
