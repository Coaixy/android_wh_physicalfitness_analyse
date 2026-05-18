package com.kwad.sdk.utils;

import android.content.Context;
import android.os.PowerManager;
import android.os.SystemClock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ay {
    private static volatile ay boU = new ay();
    private volatile boolean boV;
    private volatile long boW = 0;
    private volatile PowerManager boX;

    public static ay VO() {
        return boU;
    }

    public final boolean dK(Context context) {
        if (this.boW > 0 && SystemClock.elapsedRealtime() - this.boW < 600) {
            return this.boV;
        }
        if (this.boX == null && context != null) {
            synchronized (this) {
                try {
                    if (this.boX == null) {
                        this.boX = (PowerManager) context.getApplicationContext().getSystemService("power");
                    }
                } finally {
                }
            }
        }
        this.boV = this.boX != null ? this.boX.isInteractive() : false;
        this.boW = SystemClock.elapsedRealtime();
        return this.boV;
    }
}
