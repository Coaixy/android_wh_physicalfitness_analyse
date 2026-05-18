package com.byazt.tg;

import android.os.Handler;
import android.util.Log;
import com.byazt.hd.ax;
import com.byazt.hd.lg;
import com.byazt.hv.dm;
import com.tencent.smtt.sdk.TbsListener;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.concurrent.Callable;
import javax.net.ssl.SSLException;

@com.byazt.od.st(st = {0, 1, 149, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb<T> {
    public volatile Thread dm;
    public final long eb;
    public int ix;
    public final int k;
    public final Callable<T> l;
    public long lg;
    public volatile boolean m;
    public final ix<T> mi;
    public volatile boolean re;
    public final Runnable sl;
    public final Handler st;
    public volatile boolean v;

    public interface ix<T> {
        boolean st(Exception exc);

        boolean st(T t);
    }

    @com.byazt.od.st(st = {0, 1, 149, 163})
    public static class st<T> {
        public ix<T> ix;
        public final Callable<T> st;
        public int l = 5;
        public long k = 0;
        public long eb = 1000;

        public st(Callable<T> callable) {
            this.st = callable;
        }

        public st<T> st(int i) {
            this.l = i;
            return this;
        }

        public st<T> st(long j) {
            this.k = j;
            return this;
        }

        public eb<T> st() {
            return new eb<>(this);
        }

        public st(Callable<T> callable, ix<T> ixVar) {
            this.st = callable;
            this.ix = ixVar;
        }
    }

    public static /* synthetic */ int eb(eb ebVar) {
        int i = ebVar.ix;
        ebVar.ix = i + 1;
        return i;
    }

    public static boolean st(int i) {
        return i >= 500 || i == 429;
    }

    private eb(st<T> stVar) {
        this.st = lg.l();
        this.ix = 0;
        this.re = false;
        this.lg = 0L;
        this.m = false;
        this.v = false;
        this.sl = new Runnable() { // from class: com.byazt.tg.eb.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (eb.this.ix < eb.this.k && !eb.this.v) {
                        if (dm.iy().wy()) {
                            eb.this.l();
                            return;
                        }
                        long re = eb.this.re();
                        eb.eb(eb.this);
                        eb.this.l.call();
                        eb.this.st.postDelayed(eb.this.sl, re);
                    }
                } catch (Exception e) {
                    ax.st(e);
                }
            }
        };
        this.l = stVar.st;
        this.mi = stVar.ix;
        this.k = stVar.l;
        this.eb = stVar.k;
        this.lg = stVar.eb;
    }

    private void eb() {
        try {
            Thread.sleep(re());
        } catch (InterruptedException unused) {
            this.re = true;
        }
    }

    private void k() {
        if (this.re) {
            return;
        }
        this.ix++;
        eb();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long re() {
        return (long) ((this.lg * Math.pow(2.0d, this.ix)) + this.eb);
    }

    public void ix() {
        this.st.removeCallbacks(this.sl);
        if (this.ix >= this.k || this.m) {
            return;
        }
        if (dm.iy().wy()) {
            l();
            return;
        }
        long re = re();
        this.m = true;
        this.st.postDelayed(this.sl, re);
    }

    public void l() {
        this.st.removeCallbacks(this.sl);
        this.ix = 0;
        this.m = false;
        this.v = true;
    }

    public T st() throws Exception {
        this.dm = Thread.currentThread();
        this.ix = 0;
        T t = null;
        while (this.ix < this.k && !this.re) {
            try {
            } catch (Exception e) {
                ix<T> ixVar = this.mi;
                if (ixVar != null && ixVar.st(e)) {
                    k();
                } else {
                    Log.getStackTraceString(e);
                    throw e;
                }
            }
            if (dm.iy().wy()) {
                this.re = true;
                break;
            }
            t = this.l.call();
            ix<T> ixVar2 = this.mi;
            if (ixVar2 == null || !ixVar2.st((ix<T>) t)) {
                break;
            }
            k();
        }
        return t;
    }

    public static boolean st(Throwable th) {
        String message;
        if ((th instanceof UnknownHostException) || (th instanceof SSLException) || (th instanceof InterruptedIOException) || (th instanceof EOFException) || (th instanceof SocketException)) {
            return true;
        }
        if (!(th instanceof IOException) || (message = th.getMessage()) == null) {
            return false;
        }
        String lowerCase = message.toLowerCase();
        return lowerCase.contains("canceled") || lowerCase.contains("timeout") || lowerCase.contains("etimedout") || lowerCase.contains("enetunreach") || lowerCase.contains("econnreset") || lowerCase.contains("connection abort") || lowerCase.contains("software caused connection abort");
    }
}
