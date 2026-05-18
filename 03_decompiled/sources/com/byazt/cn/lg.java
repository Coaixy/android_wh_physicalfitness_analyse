package com.byazt.cn;

import com.byazt.iq.f;
import com.byazt.iq.g;
import com.byazt.iq.q;
import com.huawei.openalliance.ad.constant.ai;
import com.tencent.smtt.sdk.TbsListener;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class lg {
    public static final /* synthetic */ boolean lg = true;
    public final st eb;
    public long ix;
    public final mi k;
    public final int l;
    public final List<com.byazt.cn.l> m;
    public boolean sl;
    public final ix t;
    public List<com.byazt.cn.l> v;
    public long st = 0;
    public final l re = new l();
    public final l mi = new l();
    public com.byazt.cn.ix dm = null;

    @com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, 1346})
    public class l extends com.byazt.iq.st {
        public l() {
        }

        public void dm() throws IOException {
            if (ix()) {
                throw ix((IOException) null);
            }
        }

        @Override // com.byazt.iq.st
        public IOException ix(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // com.byazt.iq.st
        public void m_() {
            lg.this.ix(com.byazt.cn.ix.CANCEL);
        }
    }

    public lg(int i, mi miVar, boolean z, boolean z2, List<com.byazt.cn.l> list) {
        if (miVar == null) {
            throw new NullPointerException("connection == null");
        }
        if (list == null) {
            throw new NullPointerException("requestHeaders == null");
        }
        this.l = i;
        this.k = miVar;
        this.ix = miVar.t.k();
        ix ixVar = new ix(miVar.sl.k());
        this.t = ixVar;
        st stVar = new st();
        this.eb = stVar;
        ixVar.ix = z2;
        stVar.ix = z;
        this.m = list;
    }

    public f dm() {
        synchronized (this) {
            try {
                if (!this.sl && !l()) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.eb;
    }

    public g eb() {
        return this.re;
    }

    public synchronized boolean ix() {
        try {
            if (this.dm != null) {
                return false;
            }
            ix ixVar = this.t;
            if (!ixVar.ix) {
                if (ixVar.st) {
                }
                return true;
            }
            st stVar = this.eb;
            if (stVar.ix || stVar.st) {
                if (this.sl) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized List<com.byazt.cn.l> k() throws IOException {
        List<com.byazt.cn.l> list;
        if (!l()) {
            throw new IllegalStateException("servers cannot read response headers");
        }
        this.re.st();
        while (this.v == null && this.dm == null) {
            try {
                sl();
            } catch (Throwable th) {
                this.re.dm();
                throw th;
            }
        }
        this.re.dm();
        list = this.v;
        if (list == null) {
            throw new ek(this.dm);
        }
        this.v = null;
        return list;
    }

    public boolean l() {
        return this.k.ix == ((this.l & 1) == 1);
    }

    public void lg() {
        boolean ix2;
        if (!lg && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            this.t.ix = true;
            ix2 = ix();
            notifyAll();
        }
        if (ix2) {
            return;
        }
        this.k.ix(this.l);
    }

    public void m() throws IOException {
        boolean z;
        boolean ix2;
        if (!lg && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            try {
                ix ixVar = this.t;
                if (!ixVar.ix && ixVar.st) {
                    st stVar = this.eb;
                    if (!stVar.ix) {
                        if (stVar.st) {
                        }
                    }
                    z = true;
                    ix2 = ix();
                }
                z = false;
                ix2 = ix();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            st(com.byazt.cn.ix.CANCEL);
        } else {
            if (ix2) {
                return;
            }
            this.k.ix(this.l);
        }
    }

    public q mi() {
        return this.t;
    }

    public g re() {
        return this.mi;
    }

    public void sl() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            throw new InterruptedIOException();
        }
    }

    public int st() {
        return this.l;
    }

    public void v() throws IOException {
        st stVar = this.eb;
        if (stVar.st) {
            throw new IOException("stream closed");
        }
        if (stVar.ix) {
            throw new IOException("stream finished");
        }
        if (this.dm != null) {
            throw new ek(this.dm);
        }
    }

    public void st(com.byazt.cn.ix ixVar) throws IOException {
        if (k(ixVar)) {
            this.k.ix(this.l, ixVar);
        }
    }

    public synchronized void l(com.byazt.cn.ix ixVar) {
        if (this.dm == null) {
            this.dm = ixVar;
            notifyAll();
        }
    }

    public void st(List<com.byazt.cn.l> list) {
        boolean z;
        if (!lg && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            z = true;
            try {
                this.sl = true;
                if (this.v == null) {
                    this.v = list;
                    z = ix();
                    notifyAll();
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(this.v);
                    arrayList.add(null);
                    arrayList.addAll(list);
                    this.v = arrayList;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            return;
        }
        this.k.ix(this.l);
    }

    public void ix(com.byazt.cn.ix ixVar) {
        if (k(ixVar)) {
            this.k.st(this.l, ixVar);
        }
    }

    private boolean k(com.byazt.cn.ix ixVar) {
        if (!lg && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            try {
                if (this.dm != null) {
                    return false;
                }
                if (this.t.ix && this.eb.ix) {
                    return false;
                }
                this.dm = ixVar;
                notifyAll();
                this.k.ix(this.l);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, ai.s})
    public final class st implements f {
        public static final /* synthetic */ boolean l = true;
        public final com.byazt.iq.l eb = new com.byazt.iq.l();
        public boolean ix;
        public boolean st;

        public st() {
        }

        private void st(boolean z) throws IOException {
            lg lgVar;
            long min;
            lg lgVar2;
            synchronized (lg.this) {
                lg.this.mi.st();
                while (true) {
                    try {
                        lgVar = lg.this;
                        if (lgVar.ix > 0 || this.ix || this.st || lgVar.dm != null) {
                            break;
                        } else {
                            lgVar.sl();
                        }
                    } finally {
                        lg.this.mi.dm();
                    }
                }
                lgVar.mi.dm();
                lg.this.v();
                min = Math.min(lg.this.ix, this.eb.ix());
                lgVar2 = lg.this;
                lgVar2.ix -= min;
            }
            lgVar2.mi.st();
            try {
                lg lgVar3 = lg.this;
                lgVar3.k.st(lgVar3.l, z && min == this.eb.ix(), this.eb, min);
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // com.byazt.iq.f
        public void a_(com.byazt.iq.l lVar, long j) throws IOException {
            if (!l && Thread.holdsLock(lg.this)) {
                throw new AssertionError();
            }
            this.eb.a_(lVar, j);
            while (this.eb.ix() >= 16384) {
                st(false);
            }
        }

        @Override // com.byazt.iq.f, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!l && Thread.holdsLock(lg.this)) {
                throw new AssertionError();
            }
            synchronized (lg.this) {
                try {
                    if (this.st) {
                        return;
                    }
                    if (!lg.this.eb.ix) {
                        if (this.eb.ix() > 0) {
                            while (this.eb.ix() > 0) {
                                st(true);
                            }
                        } else {
                            lg lgVar = lg.this;
                            lgVar.k.st(lgVar.l, true, (com.byazt.iq.l) null, 0L);
                        }
                    }
                    synchronized (lg.this) {
                        this.st = true;
                    }
                    lg.this.k.ix();
                    lg.this.m();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.byazt.iq.f, java.io.Flushable
        public void flush() throws IOException {
            if (!l && Thread.holdsLock(lg.this)) {
                throw new AssertionError();
            }
            synchronized (lg.this) {
                lg.this.v();
            }
            while (this.eb.ix() > 0) {
                st(false);
                lg.this.k.ix();
            }
        }

        @Override // com.byazt.iq.f
        public g st() {
            return lg.this.mi;
        }
    }

    public void st(com.byazt.iq.eb ebVar, int i) throws IOException {
        if (!lg && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        this.t.st(ebVar, i);
    }

    @com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, 51})
    public final class ix implements q {
        public static final /* synthetic */ boolean l = true;
        public boolean ix;
        public final long mi;
        public boolean st;
        public final com.byazt.iq.l eb = new com.byazt.iq.l();
        public final com.byazt.iq.l re = new com.byazt.iq.l();

        public ix(long j) {
            this.mi = j;
        }

        private void ix() throws IOException {
            lg.this.re.st();
            while (this.re.ix() == 0 && !this.ix && !this.st) {
                try {
                    lg lgVar = lg.this;
                    if (lgVar.dm != null) {
                        break;
                    } else {
                        lgVar.sl();
                    }
                } finally {
                    lg.this.re.dm();
                }
            }
        }

        private void l() throws IOException {
            if (this.st) {
                throw new IOException("stream closed");
            }
            if (lg.this.dm != null) {
                throw new ek(lg.this.dm);
            }
        }

        @Override // com.byazt.iq.q, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (lg.this) {
                this.st = true;
                this.re.f();
                lg.this.notifyAll();
            }
            lg.this.m();
        }

        @Override // com.byazt.iq.q
        public long st(com.byazt.iq.l lVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
            }
            synchronized (lg.this) {
                try {
                    ix();
                    l();
                    if (this.re.ix() == 0) {
                        return -1L;
                    }
                    com.byazt.iq.l lVar2 = this.re;
                    long st = lVar2.st(lVar, Math.min(j, lVar2.ix()));
                    lg lgVar = lg.this;
                    long j2 = lgVar.st + st;
                    lgVar.st = j2;
                    if (j2 >= lgVar.k.sl.k() / 2) {
                        lg lgVar2 = lg.this;
                        lgVar2.k.st(lgVar2.l, lgVar2.st);
                        lg.this.st = 0L;
                    }
                    synchronized (lg.this.k) {
                        try {
                            mi miVar = lg.this.k;
                            long j3 = miVar.m + st;
                            miVar.m = j3;
                            if (j3 >= miVar.sl.k() / 2) {
                                mi miVar2 = lg.this.k;
                                miVar2.st(0, miVar2.m);
                                lg.this.k.m = 0L;
                            }
                        } finally {
                        }
                    }
                    return st;
                } finally {
                }
            }
        }

        public void st(com.byazt.iq.eb ebVar, long j) throws IOException {
            boolean z;
            boolean z2;
            if (!l && Thread.holdsLock(lg.this)) {
                throw new AssertionError();
            }
            while (j > 0) {
                synchronized (lg.this) {
                    z = this.ix;
                    z2 = this.re.ix() + j > this.mi;
                }
                if (z2) {
                    ebVar.dm(j);
                    lg.this.ix(com.byazt.cn.ix.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z) {
                    ebVar.dm(j);
                    return;
                }
                long st = ebVar.st(this.eb, j);
                if (st != -1) {
                    j -= st;
                    synchronized (lg.this) {
                        try {
                            boolean z3 = this.re.ix() == 0;
                            this.re.st(this.eb);
                            if (z3) {
                                lg.this.notifyAll();
                            }
                        } finally {
                        }
                    }
                } else {
                    throw new EOFException();
                }
            }
        }

        @Override // com.byazt.iq.q
        public g st() {
            return lg.this.re;
        }
    }

    public void st(long j) {
        this.ix += j;
        if (j > 0) {
            notifyAll();
        }
    }
}
