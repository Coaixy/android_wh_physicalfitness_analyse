package com.kwad.components.core.t;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class h {
    private long Fh;
    private a akP;
    private long akN = 100;
    private long akO = 0;
    private boolean RI = false;

    @Nullable
    private Handler akQ = new Handler(Looper.getMainLooper());
    private Runnable akR = new Runnable() { // from class: com.kwad.components.core.t.h.1
        @Override // java.lang.Runnable
        public final void run() {
            if (h.this.akQ == null) {
                return;
            }
            if (h.this.RI) {
                h.this.akQ.postDelayed(this, h.this.akN / 2);
                return;
            }
            h.this.wJ();
            if (h.this.akQ != null) {
                h.this.akQ.postDelayed(this, h.this.akN);
            }
        }
    };

    public interface a {
        void onProgress(long j, long j2);
    }

    public h(long j) {
        this.Fh = j;
    }

    public final void pause() {
        this.RI = true;
    }

    public final void resume() {
        this.RI = false;
    }

    public final void start() {
        Handler handler = this.akQ;
        if (handler == null) {
            return;
        }
        handler.post(this.akR);
    }

    public final void stop() {
        Handler handler = this.akQ;
        if (handler != null) {
            handler.removeCallbacks(this.akR);
            this.akQ = null;
        }
    }

    public final void wJ() {
        a aVar = this.akP;
        if (aVar != null) {
            long j = this.Fh;
            long j2 = j - this.akO;
            aVar.onProgress(j2, j);
            if (j2 <= 0) {
                stop();
            }
        }
        this.akO += this.akN;
    }

    public final void a(a aVar) {
        this.akP = aVar;
    }
}
