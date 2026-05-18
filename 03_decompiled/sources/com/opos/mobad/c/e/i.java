package com.opos.mobad.c.e;

import android.os.SystemClock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class i implements d {

    /* renamed from: a, reason: collision with root package name */
    private long f8051a = 0;
    private int b;

    public i(int i) {
        this.b = i;
    }

    @Override // com.opos.mobad.c.e.d
    public boolean a(Object obj) {
        long j = this.f8051a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (j <= 0) {
            this.f8051a = elapsedRealtime;
            return false;
        }
        if (elapsedRealtime - this.f8051a < this.b) {
            return false;
        }
        this.f8051a = SystemClock.elapsedRealtime();
        return true;
    }
}
