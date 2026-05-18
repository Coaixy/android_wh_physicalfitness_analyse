package com.byazt.cw;

import android.os.Handler;

@com.byazt.od.st(st = {0, 1, 855, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class st implements Runnable {
    public final long ix;
    public final long l;
    public Handler st;

    public st(Handler handler, long j, long j2) {
        this.st = handler;
        this.ix = j;
        this.l = j2;
    }

    public long ix() {
        return this.ix;
    }

    public long l() {
        return this.l;
    }

    public void st() {
        if (ix() > 0) {
            this.st.postDelayed(this, ix());
        } else {
            this.st.post(this);
        }
    }

    public void st(long j) {
        if (j > 0) {
            this.st.postDelayed(this, j);
        } else {
            this.st.post(this);
        }
    }
}
