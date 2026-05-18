package com.opos.exoplayer.core.i;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class aa implements e {
    @Override // com.opos.exoplayer.core.i.e
    public long a() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.opos.exoplayer.core.i.e
    public long b() {
        return SystemClock.uptimeMillis();
    }

    @Override // com.opos.exoplayer.core.i.e
    public j a(Looper looper, @Nullable Handler.Callback callback) {
        return new ab(new Handler(looper, callback));
    }
}
