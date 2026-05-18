package com.byazt.jz;

import android.os.Process;
import com.byazt.eox.re;
import com.byazt.hd.ax;
import com.byazt.kwm.e;
import com.byazt.leu.BaseException;
import java.io.InputStream;
import java.util.concurrent.Future;

@com.byazt.od.st(st = {0, 1, 433, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements ix {
    public volatile Throwable ax;
    public com.byazt.kwm.st dm;
    public int e;
    public volatile Future ek;
    public final int ix;
    public final int l;
    public com.byazt.kwm.st lg;
    public com.byazt.kwm.st m;
    public com.byazt.kwm.st mi;
    public com.byazt.kwm.st re;
    public volatile boolean sl;
    public final InputStream st;
    public volatile boolean t;
    public com.byazt.kwm.st v;
    public final Object k = new Object();
    public final Object eb = new Object();
    public final Runnable iy = new Runnable() { // from class: com.byazt.jz.st.1
        @Override // java.lang.Runnable
        public void run() {
            com.byazt.kwm.st k;
            Process.setThreadPriority(10);
            do {
                try {
                    k = st.this.k();
                    k.l = st.this.st.read(k.st);
                    st.this.l(k);
                } catch (Throwable th) {
                    try {
                        st.this.ax = th;
                        ax.st(th);
                        synchronized (st.this.eb) {
                            st.this.t = true;
                            st.this.eb.notify();
                            re.st(st.this.st);
                            return;
                        }
                    } catch (Throwable th2) {
                        synchronized (st.this.eb) {
                            st.this.t = true;
                            st.this.eb.notify();
                            re.st(st.this.st);
                            throw th2;
                        }
                    }
                }
            } while (k.l != -1);
            synchronized (st.this.eb) {
                st.this.t = true;
                st.this.eb.notify();
            }
            re.st(st.this.st);
        }
    };

    public st(InputStream inputStream, int i, int i2) throws Throwable {
        this.st = inputStream;
        this.ix = i;
        if (i2 <= 0) {
            i2 = 1;
        } else if (i2 > 64) {
            i2 = 64;
        }
        this.l = i2;
        l();
    }

    private com.byazt.kwm.st eb() throws BaseException, InterruptedException {
        com.byazt.kwm.st stVar;
        com.byazt.kwm.st stVar2 = this.v;
        if (stVar2 != null) {
            this.v = stVar2.k;
            stVar2.k = null;
            return stVar2;
        }
        synchronized (this.eb) {
            try {
                stVar = this.lg;
                if (stVar == null) {
                    do {
                        if (this.t) {
                            re();
                        }
                        this.eb.wait();
                        stVar = this.lg;
                    } while (stVar == null);
                }
                this.v = stVar.k;
                this.m = null;
                this.lg = null;
                stVar.k = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return stVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.byazt.kwm.st k() throws e, InterruptedException {
        int i;
        com.byazt.kwm.st stVar = this.dm;
        if (stVar != null) {
            if (this.sl) {
                throw new e("");
            }
            this.dm = stVar.k;
            stVar.k = null;
            return stVar;
        }
        synchronized (this.k) {
            try {
                if (this.sl) {
                    throw new e("");
                }
                com.byazt.kwm.st stVar2 = this.re;
                if (stVar2 == null && (i = this.e) < this.l) {
                    this.e = i + 1;
                    return new com.byazt.kwm.st(this.ix);
                }
                while (stVar2 == null) {
                    this.k.wait();
                    if (this.sl) {
                        throw new e("");
                    }
                    stVar2 = this.re;
                }
                this.dm = stVar2.k;
                this.mi = null;
                this.re = null;
                stVar2.k = null;
                return stVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void re() throws BaseException {
        Throwable th = this.ax;
        if (th != null) {
            if (th instanceof e) {
                throw new BaseException(1068, "async reader closed!");
            }
            re.st(th, "async_read");
        }
        throw new BaseException(1069, "async reader terminated!");
    }

    private void l() throws Throwable {
        this.ek = com.byazt.juy.l.iy().submit(this.iy);
    }

    @Override // com.byazt.jz.ix
    public void ix() {
        synchronized (this.k) {
            this.sl = true;
            this.k.notify();
        }
        Future future = this.ek;
        if (future != null) {
            try {
                future.cancel(true);
            } catch (Throwable unused) {
            }
            this.ek = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(com.byazt.kwm.st stVar) {
        synchronized (this.eb) {
            try {
                com.byazt.kwm.st stVar2 = this.m;
                if (stVar2 == null) {
                    this.m = stVar;
                    this.lg = stVar;
                    this.eb.notify();
                } else {
                    stVar2.k = stVar;
                    this.m = stVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.byazt.jz.ix
    public com.byazt.kwm.st st() throws BaseException, InterruptedException {
        return eb();
    }

    @Override // com.byazt.jz.ix
    public void st(com.byazt.kwm.st stVar) {
        ix(stVar);
    }

    private void ix(com.byazt.kwm.st stVar) {
        synchronized (this.k) {
            try {
                com.byazt.kwm.st stVar2 = this.mi;
                if (stVar2 == null) {
                    this.mi = stVar;
                    this.re = stVar;
                    this.k.notify();
                } else {
                    stVar2.k = stVar;
                    this.mi = stVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
