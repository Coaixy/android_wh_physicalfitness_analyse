package com.kwad.components.core.t;

import android.os.SystemClock;
import android.view.View;
import androidx.annotation.NonNull;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class j {
    private static long akV;
    private long akU;
    private boolean akW;
    private long akX;

    public j() {
        this(false);
    }

    public final void a(View view, @NonNull View.OnClickListener onClickListener) {
        com.kwad.sdk.core.d.c.d("click", "cur:" + SystemClock.elapsedRealtime() + " pre:" + this.akU + " global:" + this.akW + " gt:" + akV);
        if (SystemClock.elapsedRealtime() - (this.akW ? akV : this.akU) > this.akX) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.akU = elapsedRealtime;
            akV = elapsedRealtime;
            onClickListener.onClick(view);
        }
    }

    public j(boolean z) {
        this(z, 1000L);
    }

    private j(boolean z, long j) {
        this.akW = z;
        this.akX = 1000L;
    }
}
