package com.byazt.iq;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_BACKGROUND_STATUS, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends g {
    public static final long ix;
    public static final long k;
    public static st st;
    public boolean eb;
    public long mi;
    public st re;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_BACKGROUND_STATUS, 230})
    /* renamed from: com.byazt.iq.st$st, reason: collision with other inner class name */
    public static final class C0193st extends com.byazt.yo.l {
        public C0193st() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0017, code lost:
        
            r1.m_();
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r3 = this;
            L0:
                java.lang.Class<com.byazt.iq.st> r0 = com.byazt.iq.st.class
                monitor-enter(r0)     // Catch: java.lang.InterruptedException -> L0 java.lang.Throwable -> L1d
                com.byazt.iq.st r1 = com.byazt.iq.st.k()     // Catch: java.lang.Throwable -> Lb
                if (r1 != 0) goto Ld
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
                goto L0
            Lb:
                r1 = move-exception
                goto L1b
            Ld:
                com.byazt.iq.st r2 = com.byazt.iq.st.st     // Catch: java.lang.Throwable -> Lb
                if (r1 != r2) goto L16
                r1 = 0
                com.byazt.iq.st.st = r1     // Catch: java.lang.Throwable -> Lb
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
                return
            L16:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
                r1.m_()     // Catch: java.lang.InterruptedException -> L0 java.lang.Throwable -> L1d
                goto L0
            L1b:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
                throw r1     // Catch: java.lang.InterruptedException -> L0 java.lang.Throwable -> L1d
            L1d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.byazt.iq.st.C0193st.run():void");
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        ix = millis;
        k = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public static st k() throws InterruptedException {
        st stVar = st.re;
        if (stVar == null) {
            long nanoTime = System.nanoTime();
            st.class.wait(ix);
            if (st.re != null || System.nanoTime() - nanoTime < k) {
                return null;
            }
            return st;
        }
        long ix2 = stVar.ix(System.nanoTime());
        if (ix2 > 0) {
            long j = ix2 / 1000000;
            st.class.wait(j, (int) (ix2 - (1000000 * j)));
            return null;
        }
        st.re = stVar.re;
        stVar.re = null;
        return stVar;
    }

    public final boolean ix() {
        if (!this.eb) {
            return false;
        }
        this.eb = false;
        return st(this);
    }

    public void m_() {
    }

    public final void st() {
        if (this.eb) {
            return;
        }
        long n_ = n_();
        boolean l = l();
        if (n_ != 0 || l) {
            this.eb = true;
            st(this, n_, l);
        }
    }

    private long ix(long j) {
        return this.mi - j;
    }

    public IOException ix(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    private static synchronized void st(st stVar, long j, boolean z) {
        synchronized (st.class) {
            if (st == null) {
                st = new st();
                C0193st c0193st = new C0193st();
                c0193st.setName("csj_watch_dog");
                try {
                    c0193st.start();
                } catch (Throwable unused) {
                }
            }
            long nanoTime = System.nanoTime();
            if (j != 0 && z) {
                stVar.mi = Math.min(j, stVar.o_() - nanoTime) + nanoTime;
            } else if (j != 0) {
                stVar.mi = j + nanoTime;
            } else if (z) {
                stVar.mi = stVar.o_();
            } else {
                throw new AssertionError();
            }
            long ix2 = stVar.ix(nanoTime);
            st stVar2 = st;
            while (true) {
                st stVar3 = stVar2.re;
                if (stVar3 == null || ix2 < stVar3.ix(nanoTime)) {
                    break;
                } else {
                    stVar2 = stVar2.re;
                }
            }
            stVar.re = stVar2.re;
            stVar2.re = stVar;
            if (stVar2 == st) {
                st.class.notify();
            }
        }
    }

    private static synchronized boolean st(st stVar) {
        synchronized (st.class) {
            st stVar2 = st;
            while (stVar2 != null) {
                st stVar3 = stVar2.re;
                if (stVar3 == stVar) {
                    stVar2.re = stVar.re;
                    stVar.re = null;
                    return false;
                }
                stVar2 = stVar3;
            }
            return true;
        }
    }

    public final f st(final f fVar) {
        return new f() { // from class: com.byazt.iq.st.1
            @Override // com.byazt.iq.f
            public void a_(l lVar, long j) throws IOException {
                try {
                    jf.st(lVar.ix, 0L, j);
                    while (true) {
                        long j2 = 0;
                        if (j <= 0) {
                            return;
                        }
                        ek ekVar = lVar.st;
                        while (true) {
                            if (j2 >= 65536) {
                                break;
                            }
                            j2 += ekVar.l - ekVar.ix;
                            if (j2 >= j) {
                                j2 = j;
                                break;
                            }
                            ekVar = ekVar.re;
                        }
                        st.this.st();
                        try {
                            try {
                                fVar.a_(lVar, j2);
                                j -= j2;
                                st.this.st(true);
                            } catch (IOException e) {
                                throw st.this.st(e);
                            }
                        } catch (Throwable th) {
                            st.this.st(false);
                            throw th;
                        }
                    }
                } catch (Exception e2) {
                    throw new IOException(e2);
                }
            }

            @Override // com.byazt.iq.f, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                st.this.st();
                try {
                    try {
                        fVar.close();
                        st.this.st(true);
                    } catch (IOException e) {
                        throw st.this.st(e);
                    }
                } catch (Throwable th) {
                    st.this.st(false);
                    throw th;
                }
            }

            @Override // com.byazt.iq.f, java.io.Flushable
            public void flush() throws IOException {
                st.this.st();
                try {
                    try {
                        fVar.flush();
                        st.this.st(true);
                    } catch (IOException e) {
                        throw st.this.st(e);
                    }
                } catch (Throwable th) {
                    st.this.st(false);
                    throw th;
                }
            }

            @Override // com.byazt.iq.f
            public g st() {
                return st.this;
            }

            public String toString() {
                return "AsyncTimeout.sink(" + fVar + ")";
            }
        };
    }

    public final q st(final q qVar) {
        return new q() { // from class: com.byazt.iq.st.2
            @Override // com.byazt.iq.q, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                st.this.st();
                try {
                    try {
                        qVar.close();
                        st.this.st(true);
                    } catch (IOException e) {
                        throw st.this.st(e);
                    }
                } catch (Throwable th) {
                    st.this.st(false);
                    throw th;
                }
            }

            @Override // com.byazt.iq.q
            public long st(l lVar, long j) throws IOException {
                st.this.st();
                try {
                    try {
                        long st2 = qVar.st(lVar, j);
                        st.this.st(true);
                        return st2;
                    } catch (IOException e) {
                        throw st.this.st(e);
                    }
                } catch (Throwable th) {
                    st.this.st(false);
                    throw th;
                }
            }

            public String toString() {
                return "AsyncTimeout.source(" + qVar + ")";
            }

            @Override // com.byazt.iq.q
            public g st() {
                return st.this;
            }
        };
    }

    public final void st(boolean z) throws IOException {
        if (ix() && z) {
            throw ix((IOException) null);
        }
    }

    public final IOException st(IOException iOException) throws IOException {
        return !ix() ? iOException : ix(iOException);
    }
}
