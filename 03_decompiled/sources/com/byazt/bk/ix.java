package com.byazt.bk;

import android.net.TrafficStats;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.byazt.hd.ax;
import java.util.concurrent.atomic.AtomicInteger;

@com.byazt.od.st(st = {0, 1, 182, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public static volatile ix dm = null;
    public static final String ix = "ix";
    public static long mi = -1;
    public static volatile boolean st;
    public long re;
    public final v l = v.st();
    public final AtomicInteger k = new AtomicInteger();
    public final st eb = new st(com.byazt.zrc.eb.st());

    @com.byazt.od.st(st = {0, 1, 182, 29})
    public class st extends Handler {
        public st(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            ix.this.re();
            sendEmptyMessageDelayed(1, 1000L);
        }

        public void ix() {
            removeMessages(1);
        }

        public void st() {
            sendEmptyMessage(1);
        }
    }

    private ix() {
    }

    public static void eb() {
        st = com.byazt.eox.re.ix(com.byazt.juy.l.zw());
    }

    public static long k() {
        return TrafficStats.getTotalRxBytes() - TrafficStats.getMobileRxBytes();
    }

    public static ix st() {
        if (dm == null) {
            synchronized (ix.class) {
                try {
                    if (dm == null) {
                        dm = new ix();
                    }
                } finally {
                }
            }
        }
        return dm;
    }

    public void ix() {
        try {
            com.byazt.vej.st.l(ix, "startSampling: mSamplingCounter = " + this.k);
            if (this.k.getAndIncrement() == 0) {
                this.eb.st();
                this.re = SystemClock.uptimeMillis();
            }
        } catch (Throwable unused) {
        }
    }

    public void l() {
        try {
            com.byazt.vej.st.l(ix, "stopSampling: mSamplingCounter = " + this.k);
            if (this.k.decrementAndGet() == 0) {
                this.eb.ix();
                mi();
            }
        } catch (Throwable unused) {
        }
    }

    public void mi() {
        re();
        mi = -1L;
    }

    public void re() {
        try {
            eb();
            long k = st ? k() : TrafficStats.getMobileRxBytes();
            long j = mi;
            long j2 = k - j;
            if (j >= 0) {
                synchronized (this) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    this.l.st(j2, uptimeMillis - this.re);
                    this.re = uptimeMillis;
                }
            }
            mi = k;
        } catch (Exception e) {
            ax.st(e);
        }
    }
}
