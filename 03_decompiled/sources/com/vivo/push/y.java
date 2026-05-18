package com.vivo.push;

import android.os.SystemClock;
import com.google.android.exoplayer2.ExoPlayer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    private volatile long f11733a = -1;

    public final synchronized boolean a() {
        boolean z;
        long j = this.f11733a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        z = j != -1 && elapsedRealtime > j && elapsedRealtime < j + ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
        this.f11733a = SystemClock.elapsedRealtime();
        return z;
    }
}
