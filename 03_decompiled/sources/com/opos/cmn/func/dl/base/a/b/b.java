package com.opos.cmn.func.dl.base.a.b;

import android.os.SystemClock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b implements a {

    /* renamed from: a, reason: collision with root package name */
    private long f7439a;
    private long b;

    @Override // com.opos.cmn.func.dl.base.a.b.a
    public final long a(long j, long j2, long j3, long j4, float f, int i, float f2) {
        if ((SystemClock.uptimeMillis() - this.b > i || j4 - this.f7439a > Math.max(0.0f, Math.min(f * j, f2))) && SystemClock.uptimeMillis() - this.b > 50) {
            long uptimeMillis = SystemClock.uptimeMillis() - j3;
            this.f7439a = j4;
            this.b = SystemClock.uptimeMillis();
            long j5 = 0 != uptimeMillis ? (j4 - j2) / uptimeMillis : 0L;
            if (j5 >= 0) {
                return j5;
            }
        }
        return 0L;
    }
}
