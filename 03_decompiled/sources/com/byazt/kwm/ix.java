package com.byazt.kwm;

import androidx.annotation.NonNull;

@com.byazt.od.st(st = {0, 1, 1858, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements eb, k, l {
    public st dm;
    public st eb;
    public final int ix;
    public st lg;
    public volatile boolean m;
    public st mi;
    public st re;
    public final int st;
    public int v;
    public final Object l = new Object();
    public final Object k = new Object();

    public ix(int i, int i2) {
        i = i < 64 ? 64 : i;
        i2 = i2 < 8192 ? 8192 : i2;
        this.st = i;
        this.ix = i2;
    }

    @Override // com.byazt.kwm.l
    @NonNull
    public st ix() throws e, InterruptedException {
        synchronized (this.l) {
            try {
                if (this.m) {
                    throw new e("obtain");
                }
                st stVar = this.eb;
                if (stVar == null) {
                    int i = this.v;
                    if (i < this.st) {
                        this.v = i + 1;
                        return new st(this.ix);
                    }
                    do {
                        this.l.wait();
                        if (this.m) {
                            throw new e("obtain");
                        }
                        stVar = this.eb;
                    } while (stVar == null);
                }
                this.eb = stVar.k;
                if (stVar == this.re) {
                    this.re = null;
                }
                stVar.k = null;
                return stVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void l() {
        this.m = true;
        synchronized (this.l) {
            this.l.notifyAll();
        }
        synchronized (this.k) {
            this.k.notifyAll();
        }
    }

    @Override // com.byazt.kwm.k
    @NonNull
    public st st() throws e, InterruptedException {
        st stVar;
        st stVar2 = this.lg;
        if (stVar2 != null) {
            this.lg = stVar2.k;
            stVar2.k = null;
            return stVar2;
        }
        synchronized (this.k) {
            try {
                stVar = this.mi;
                while (stVar == null) {
                    if (this.m) {
                        throw new e("read");
                    }
                    this.k.wait();
                    stVar = this.mi;
                }
                this.lg = stVar.k;
                this.dm = null;
                this.mi = null;
                stVar.k = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return stVar;
    }

    @Override // com.byazt.kwm.l
    public void st(@NonNull st stVar) {
        synchronized (this.l) {
            try {
                st stVar2 = this.re;
                if (stVar2 == null) {
                    this.re = stVar;
                    this.eb = stVar;
                } else {
                    stVar2.k = stVar;
                    this.re = stVar;
                }
                this.l.notify();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.byazt.kwm.eb
    public void ix(@NonNull st stVar) {
        synchronized (this.k) {
            try {
                st stVar2 = this.dm;
                if (stVar2 == null) {
                    this.dm = stVar;
                    this.mi = stVar;
                    this.k.notify();
                } else {
                    stVar2.k = stVar;
                    this.dm = stVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
