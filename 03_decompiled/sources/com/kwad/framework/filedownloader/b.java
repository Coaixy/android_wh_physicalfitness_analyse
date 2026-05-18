package com.kwad.framework.filedownloader;

import android.os.SystemClock;
import com.kwad.framework.filedownloader.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b implements s.a, s.b {
    private long aym;
    private long ayn;
    private long ayo;
    private int ayp;
    private int ayq = 1000;
    private long mStartTime;

    @Override // com.kwad.framework.filedownloader.s.b
    public final void X(long j) {
        if (this.ayq <= 0) {
            return;
        }
        if (this.aym != 0) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.aym;
            if (uptimeMillis < this.ayq && (this.ayp != 0 || uptimeMillis <= 0)) {
                return;
            }
            int i = (int) ((j - this.ayn) / uptimeMillis);
            this.ayp = i;
            this.ayp = Math.max(0, i);
        }
        this.ayn = j;
        this.aym = SystemClock.uptimeMillis();
    }

    @Override // com.kwad.framework.filedownloader.s.b
    public final void end(long j) {
        if (this.mStartTime <= 0) {
            return;
        }
        long j2 = j - this.ayo;
        this.aym = 0L;
        long uptimeMillis = SystemClock.uptimeMillis() - this.mStartTime;
        if (uptimeMillis <= 0) {
            this.ayp = (int) j2;
        } else {
            this.ayp = (int) (j2 / uptimeMillis);
        }
    }

    @Override // com.kwad.framework.filedownloader.s.a
    public final int getSpeed() {
        return this.ayp;
    }

    @Override // com.kwad.framework.filedownloader.s.b
    public final void reset() {
        this.ayp = 0;
        this.aym = 0L;
    }

    @Override // com.kwad.framework.filedownloader.s.b
    public final void start(long j) {
        this.mStartTime = SystemClock.uptimeMillis();
        this.ayo = j;
    }
}
