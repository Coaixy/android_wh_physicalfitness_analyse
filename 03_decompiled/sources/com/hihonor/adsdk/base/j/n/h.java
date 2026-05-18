package com.hihonor.adsdk.base.j.n;

import android.os.Handler;
import android.os.Looper;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class h implements i {
    private static final long hnadsc = 1800000;
    private long hnadsa;
    private final Handler hnadsb = new Handler(Looper.getMainLooper());

    public class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j.hnadsb().hnadsb(1);
            h.this.hnadsb.postDelayed(h.this.new b(), 1800000L);
        }
    }

    @Override // com.hihonor.adsdk.base.j.n.i
    public void hnadsa() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.hnadsa > 1800000 || j.hnadsb().hnadsd() == null) {
            j.hnadsb().hnadsb(1);
        }
        this.hnadsa = currentTimeMillis;
        this.hnadsb.postDelayed(new b(), 1800000L);
    }
}
