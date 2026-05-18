package com.byazt.jg;

import com.byazt.cn.ek;
import com.byazt.gq.e;
import com.byazt.gq.g;
import com.byazt.gq.m;
import com.byazt.gq.p;
import com.byazt.gq.wy;
import com.byazt.jg.re;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 742, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class mi {
    public static final /* synthetic */ boolean k = true;
    public boolean ax;
    public final Object dm;
    public re.st eb;
    public com.byazt.dt.l ek;
    public final com.byazt.gq.eb ix;
    public final e l;
    public final re lg;
    public int m;
    public final m mi;
    public wy re;
    public boolean sl;
    public final com.byazt.gq.st st;
    public boolean t;
    public l v;

    @com.byazt.od.st(st = {0, 1, 742, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_UNRELIABLE})
    public static final class st extends WeakReference<mi> {
        public final Object st;

        public st(mi miVar, Object obj) {
            super(miVar);
            this.st = obj;
        }
    }

    public mi(m mVar, com.byazt.gq.st stVar, com.byazt.gq.eb ebVar, e eVar, Object obj) throws IOException {
        this.mi = mVar;
        this.st = stVar;
        this.ix = ebVar;
        this.l = eVar;
        this.lg = new re(stVar, dm(), ebVar, eVar);
        this.dm = obj;
    }

    private k dm() {
        return com.byazt.jj.st.st.st(this.mi);
    }

    private Socket mi() {
        if (!k && !Thread.holdsLock(this.mi)) {
            throw new AssertionError();
        }
        l lVar = this.v;
        if (lVar == null || !lVar.st) {
            return null;
        }
        return st(false, false, true);
    }

    public void eb() {
        com.byazt.dt.l lVar;
        l lVar2;
        synchronized (this.mi) {
            this.ax = true;
            lVar = this.ek;
            lVar2 = this.v;
        }
        if (lVar != null) {
            lVar.l();
        } else if (lVar2 != null) {
            lVar2.ix();
        }
    }

    public synchronized l ix() {
        return this.v;
    }

    public void k() {
        Socket st2;
        synchronized (this.mi) {
            st2 = st(true, false, false);
        }
        com.byazt.jj.l.st(st2);
    }

    public void l() {
        Socket st2;
        synchronized (this.mi) {
            st2 = st(false, true, false);
        }
        com.byazt.jj.l.st(st2);
    }

    public boolean re() {
        if (this.re != null) {
            return true;
        }
        re.st stVar = this.eb;
        return (stVar != null && stVar.st()) || this.lg.st();
    }

    public com.byazt.dt.l st(p pVar, g.st stVar, boolean z) {
        try {
            com.byazt.dt.l st2 = st(stVar.ix(), stVar.l(), stVar.k(), pVar.f(), z).st(pVar, stVar, this);
            synchronized (this.mi) {
                this.ek = st2;
            }
            return st2;
        } catch (IOException e) {
            throw new eb(e);
        }
    }

    public String toString() {
        l ix = ix();
        return ix != null ? ix.toString() : this.st.toString();
    }

    private void ix(l lVar) {
        int size = lVar.k.size();
        for (int i = 0; i < size; i++) {
            if (lVar.k.get(i).get() == this) {
                lVar.k.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }

    private l st(int i, int i2, int i3, boolean z, boolean z2) throws IOException {
        while (true) {
            l st2 = st(i, i2, i3, z);
            synchronized (this.mi) {
                try {
                    if (st2.ix == 0) {
                        return st2;
                    }
                    if (st2.st(z2)) {
                        return st2;
                    }
                    k();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private l st(int i, int i2, int i3, boolean z) throws IOException {
        Socket mi;
        l lVar;
        Socket socket;
        wy wyVar;
        boolean z2;
        boolean z3;
        re.st stVar;
        synchronized (this.mi) {
            try {
                if (!this.t) {
                    if (this.ek == null) {
                        if (!this.ax) {
                            mi = mi();
                            lVar = this.v;
                            socket = null;
                            if (lVar == null) {
                                lVar = null;
                            }
                            if (lVar == null) {
                                com.byazt.jj.st.st.st(this.mi, this.st, this, null);
                                l lVar2 = this.v;
                                if (lVar2 != null) {
                                    z2 = true;
                                    lVar = lVar2;
                                    wyVar = null;
                                } else {
                                    wyVar = this.re;
                                }
                            } else {
                                wyVar = null;
                            }
                            z2 = false;
                        } else {
                            throw new IOException("Canceled");
                        }
                    } else {
                        throw new IllegalStateException("codec != null");
                    }
                } else {
                    throw new IllegalStateException("released");
                }
            } finally {
            }
        }
        com.byazt.jj.l.st(mi);
        if (lVar != null) {
            return lVar;
        }
        if (wyVar != null || ((stVar = this.eb) != null && stVar.st())) {
            z3 = false;
        } else {
            this.eb = this.lg.ix();
            z3 = true;
        }
        synchronized (this.mi) {
            try {
                if (this.ax) {
                    throw new IOException("Canceled");
                }
                if (z3) {
                    List<wy> l = this.eb.l();
                    int size = l.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        wy wyVar2 = l.get(i4);
                        com.byazt.jj.st.st.st(this.mi, this.st, this, wyVar2);
                        l lVar3 = this.v;
                        if (lVar3 != null) {
                            this.re = wyVar2;
                            z2 = true;
                            lVar = lVar3;
                            break;
                        }
                        i4++;
                    }
                }
                if (!z2) {
                    if (wyVar == null) {
                        wyVar = this.eb.ix();
                    }
                    this.re = wyVar;
                    this.m = 0;
                    lVar = new l(this.mi, wyVar);
                    st(lVar, false);
                }
            } finally {
            }
        }
        if (z2) {
            return lVar;
        }
        lVar.st(i, i2, i3, z, this.ix, this.l);
        dm().ix(lVar.st());
        synchronized (this.mi) {
            try {
                this.sl = true;
                com.byazt.jj.st.st.ix(this.mi, lVar);
                if (lVar.eb()) {
                    socket = com.byazt.jj.st.st.st(this.mi, this.st, this);
                    lVar = this.v;
                }
            } finally {
            }
        }
        com.byazt.jj.l.st(socket);
        return lVar;
    }

    public void st(boolean z, com.byazt.dt.l lVar, long j, IOException iOException) {
        Socket st2;
        synchronized (this.mi) {
            if (lVar != null) {
                try {
                    if (lVar == this.ek) {
                        if (!z) {
                            this.v.ix++;
                        }
                        st2 = st(z, false, true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            throw new IllegalStateException("expected " + this.ek + " but was " + lVar);
        }
        com.byazt.jj.l.st(st2);
        if (iOException != null) {
            this.l.st(this.ix, iOException);
        }
    }

    public com.byazt.dt.l st() {
        com.byazt.dt.l lVar;
        synchronized (this.mi) {
            lVar = this.ek;
        }
        return lVar;
    }

    private Socket st(boolean z, boolean z2, boolean z3) {
        Socket socket;
        if (!k && !Thread.holdsLock(this.mi)) {
            throw new AssertionError();
        }
        if (z3) {
            this.ek = null;
        }
        if (z2) {
            this.t = true;
        }
        l lVar = this.v;
        if (lVar == null) {
            return null;
        }
        if (z) {
            lVar.st = true;
        }
        if (this.ek != null) {
            return null;
        }
        if (!this.t && !lVar.st) {
            return null;
        }
        ix(lVar);
        if (this.v.k.isEmpty()) {
            this.v.eb = System.nanoTime();
            if (com.byazt.jj.st.st.st(this.mi, this.v)) {
                socket = this.v.l();
                this.v = null;
                return socket;
            }
        }
        socket = null;
        this.v = null;
        return socket;
    }

    public void st(IOException iOException) {
        boolean z;
        Socket st2;
        synchronized (this.mi) {
            try {
                if (iOException instanceof ek) {
                    com.byazt.cn.ix ixVar = ((ek) iOException).st;
                    com.byazt.cn.ix ixVar2 = com.byazt.cn.ix.REFUSED_STREAM;
                    if (ixVar == ixVar2) {
                        this.m++;
                    }
                    if (ixVar != ixVar2 || this.m > 1) {
                        this.re = null;
                        z = true;
                    }
                    z = false;
                } else {
                    l lVar = this.v;
                    if (lVar != null && (!lVar.eb() || (iOException instanceof com.byazt.cn.st))) {
                        if (this.v.ix == 0) {
                            wy wyVar = this.re;
                            if (wyVar != null && iOException != null) {
                                this.lg.st(wyVar, iOException);
                            }
                            this.re = null;
                        }
                        z = true;
                    }
                    z = false;
                }
                st2 = st(z, false, true);
            } catch (Throwable th) {
                throw th;
            }
        }
        com.byazt.jj.l.st(st2);
    }

    public void st(l lVar, boolean z) {
        if (!k && !Thread.holdsLock(this.mi)) {
            throw new AssertionError();
        }
        if (this.v == null) {
            this.v = lVar;
            this.sl = z;
            lVar.k.add(new st(this, this.dm));
            return;
        }
        throw new IllegalStateException();
    }

    public Socket st(l lVar) {
        if (!k && !Thread.holdsLock(this.mi)) {
            throw new AssertionError();
        }
        if (this.ek == null && this.v.k.size() == 1) {
            Reference<mi> reference = this.v.k.get(0);
            Socket st2 = st(true, false, false);
            this.v = lVar;
            lVar.k.add(reference);
            return st2;
        }
        throw new IllegalStateException();
    }
}
