package com.kwad.components.core.video;

import android.os.SystemClock;
import androidx.annotation.NonNull;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class j {
    private volatile boolean anl;
    private long anm;
    private a ann = new a();

    public static class a {
        private long ano = 0;
        private int anp = 0;

        public final void accumulate(long j) {
            this.ano += j;
            this.anp++;
        }

        public final void reset() {
            this.ano = 0L;
            this.anp = 0;
        }

        public final int xU() {
            return this.anp;
        }

        public final long xV() {
            return this.ano;
        }
    }

    public final void reset() {
        this.anl = false;
        this.anm = 0L;
        this.ann.reset();
    }

    public final void xP() {
        if (this.anl) {
            return;
        }
        this.anl = true;
        this.anm = SystemClock.elapsedRealtime();
        com.kwad.sdk.core.video.a.a.a.fq("videoStartBlock");
    }

    public final void xQ() {
        if (this.anl) {
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.anm;
            this.ann.accumulate(elapsedRealtime);
            this.anl = false;
            com.kwad.sdk.core.video.a.a.a.fq("videoEndBlock");
            com.kwad.sdk.core.video.a.a.a.fq("videoBlockTime_" + elapsedRealtime);
        }
    }

    public final boolean xR() {
        return this.anl;
    }

    @NonNull
    public final a xS() {
        if (this.anl) {
            this.ann.accumulate(SystemClock.elapsedRealtime() - this.anm);
            this.anl = false;
        }
        return this.ann;
    }

    public final long xT() {
        return this.anm;
    }
}
