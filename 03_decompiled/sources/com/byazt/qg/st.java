package com.byazt.qg;

import android.os.FileObserver;
import android.os.SystemClock;
import android.text.TextUtils;

@com.byazt.od.st(st = {0, 1, 1591, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends FileObserver {
    public final int ix;
    public volatile boolean l;
    public final l st;

    @com.byazt.od.st(st = {0, 1, 1591, 230})
    /* renamed from: com.byazt.qg.st$st, reason: collision with other inner class name */
    public final class C0259st extends com.byazt.yo.l {
        public int ix;

        public C0259st(int i) {
            super("ANRFileObserver$RestartMonitorThread");
            this.ix = i;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            SystemClock.sleep(this.ix);
            st.this.l = true;
        }
    }

    public st(l lVar, String str, int i) {
        super(str, i);
        this.ix = 5000;
        this.l = true;
        if (lVar == null || TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("params is not right path is null or ANRManager is null");
        }
        this.st = lVar;
    }

    @Override // android.os.FileObserver
    public void onEvent(int i, String str) {
        if (this.l && i == 8 && !TextUtils.isEmpty(str) && str.contains("trace") && this.st != null) {
            this.l = false;
            this.st.st(200, "/data/anr/".concat(str), 80);
            new C0259st(5000).start();
        }
    }
}
