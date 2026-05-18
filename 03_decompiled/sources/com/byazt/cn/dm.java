package com.byazt.cn;

import com.byazt.cn.k;
import com.byazt.iq.g;
import com.byazt.iq.q;
import com.tencent.smtt.sdk.TbsListener;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class dm implements Closeable {
    public static final Logger st = Logger.getLogger(eb.class.getName());
    public final boolean eb;
    public final k.st ix;
    public final st k;
    public final com.byazt.iq.eb l;

    public interface ix {
        void st(int i, int i2, List<l> list) throws IOException;

        void st(int i, long j);

        void st(int i, com.byazt.cn.ix ixVar);

        void st(int i, com.byazt.cn.ix ixVar, com.byazt.iq.re reVar);

        void st(boolean z, int i, int i2);

        void st(boolean z, int i, int i2, List<l> list);

        void st(boolean z, int i, com.byazt.iq.eb ebVar, int i2) throws IOException;

        void st(boolean z, ax axVar);
    }

    public dm(com.byazt.iq.eb ebVar, boolean z) {
        this.l = ebVar;
        this.eb = z;
        st stVar = new st(ebVar);
        this.k = stVar;
        this.ix = new k.st(4096, stVar);
    }

    private void dm(ix ixVar, int i, byte b, int i2) throws IOException {
        if (i < 8) {
            throw eb.ix("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i));
        }
        if (i2 != 0) {
            throw eb.ix("TYPE_GOAWAY streamId != 0", new Object[0]);
        }
        int m = this.l.m();
        int m2 = this.l.m();
        int i3 = i - 8;
        com.byazt.cn.ix st2 = com.byazt.cn.ix.st(m2);
        if (st2 == null) {
            throw eb.ix("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(m2));
        }
        com.byazt.iq.re reVar = com.byazt.iq.re.ix;
        if (i3 > 0) {
            reVar = this.l.l(i3);
        }
        ixVar.st(m, st2, reVar);
    }

    private void eb(ix ixVar, int i, byte b, int i2) throws IOException {
        if (i2 != 0) {
            throw eb.ix("TYPE_SETTINGS streamId != 0", new Object[0]);
        }
        if ((b & 1) != 0) {
            if (i != 0) {
                throw eb.ix("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
            }
            return;
        }
        if (i % 6 != 0) {
            throw eb.ix("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i));
        }
        ax axVar = new ax();
        for (int i3 = 0; i3 < i; i3 += 6) {
            short lg = this.l.lg();
            int m = this.l.m();
            if (lg != 2) {
                if (lg == 3) {
                    lg = 4;
                } else if (lg == 4) {
                    if (m < 0) {
                        throw eb.ix("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                    }
                    lg = 7;
                } else if (lg == 5 && (m < 16384 || m > 16777215)) {
                    throw eb.ix("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(m));
                }
            } else if (m != 0 && m != 1) {
                throw eb.ix("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
            }
            axVar.st(lg, m);
        }
        ixVar.st(false, axVar);
    }

    private void ix(ix ixVar, int i, byte b, int i2) throws IOException {
        if (i2 == 0) {
            throw eb.ix("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
        }
        boolean z = (b & 1) != 0;
        if ((b & 32) != 0) {
            throw eb.ix("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        }
        short dm = (b & 8) != 0 ? (short) (this.l.dm() & 255) : (short) 0;
        ixVar.st(z, i2, this.l, st(i, b, dm));
        this.l.dm(dm);
    }

    private void k(ix ixVar, int i, byte b, int i2) throws IOException {
        if (i != 4) {
            throw eb.ix("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i));
        }
        if (i2 == 0) {
            throw eb.ix("TYPE_RST_STREAM streamId == 0", new Object[0]);
        }
        int m = this.l.m();
        com.byazt.cn.ix st2 = com.byazt.cn.ix.st(m);
        if (st2 == null) {
            throw eb.ix("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(m));
        }
        ixVar.st(i2, st2);
    }

    private void l(ix ixVar, int i, byte b, int i2) throws IOException {
        if (i != 5) {
            throw eb.ix("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i));
        }
        if (i2 == 0) {
            throw eb.ix("TYPE_PRIORITY streamId == 0", new Object[0]);
        }
        st(ixVar, i2);
    }

    private void lg(ix ixVar, int i, byte b, int i2) throws IOException {
        if (i != 4) {
            throw eb.ix("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i));
        }
        long m = this.l.m() & 2147483647L;
        if (m == 0) {
            throw eb.ix("windowSizeIncrement was 0", Long.valueOf(m));
        }
        ixVar.st(i2, m);
    }

    private void mi(ix ixVar, int i, byte b, int i2) throws IOException {
        if (i != 8) {
            throw eb.ix("TYPE_PING length != 8: %s", Integer.valueOf(i));
        }
        if (i2 != 0) {
            throw eb.ix("TYPE_PING streamId != 0", new Object[0]);
        }
        ixVar.st((b & 1) != 0, this.l.m(), this.l.m());
    }

    private void re(ix ixVar, int i, byte b, int i2) throws IOException {
        if (i2 == 0) {
            throw eb.ix("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
        }
        short dm = (b & 8) != 0 ? (short) (this.l.dm() & 255) : (short) 0;
        ixVar.st(i2, this.l.m() & Integer.MAX_VALUE, st(st(i - 4, b, dm), dm, b, i2));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.l.close();
    }

    public void st(ix ixVar) throws IOException {
        if (this.eb) {
            if (!st(true, ixVar)) {
                throw eb.ix("Required SETTINGS preface not received", new Object[0]);
            }
            return;
        }
        com.byazt.iq.eb ebVar = this.l;
        com.byazt.iq.re reVar = eb.st;
        com.byazt.iq.re l = ebVar.l(reVar.mi());
        Logger logger = st;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(com.byazt.jj.l.st("<< CONNECTION %s", l.eb()));
        }
        if (!reVar.equals(l)) {
            throw eb.ix("Expected a connection header but was %s", l.st());
        }
    }

    @com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, 109})
    public static final class st implements q {
        public short eb;
        public byte ix;
        public int k;
        public int l;
        public final com.byazt.iq.eb re;
        public int st;

        public st(com.byazt.iq.eb ebVar) {
            this.re = ebVar;
        }

        private void ix() throws IOException {
            int i = this.l;
            int st = dm.st(this.re);
            this.k = st;
            this.st = st;
            byte dm = (byte) (this.re.dm() & 255);
            this.ix = (byte) (this.re.dm() & 255);
            Logger logger = dm.st;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(eb.st(true, this.l, this.st, dm, this.ix));
            }
            int m = this.re.m() & Integer.MAX_VALUE;
            this.l = m;
            if (dm != 9) {
                throw eb.ix("%s != TYPE_CONTINUATION", Byte.valueOf(dm));
            }
            if (m != i) {
                throw eb.ix("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }

        @Override // com.byazt.iq.q, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // com.byazt.iq.q
        public long st(com.byazt.iq.l lVar, long j) throws IOException {
            while (true) {
                int i = this.k;
                if (i != 0) {
                    long st = this.re.st(lVar, Math.min(j, i));
                    if (st == -1) {
                        return -1L;
                    }
                    this.k = (int) (this.k - st);
                    return st;
                }
                this.re.dm(this.eb);
                this.eb = (short) 0;
                if ((this.ix & 4) != 0) {
                    return -1L;
                }
                ix();
            }
        }

        @Override // com.byazt.iq.q
        public g st() {
            return this.re.st();
        }
    }

    public boolean st(boolean z, ix ixVar) throws IOException {
        try {
            this.l.st(9L);
            int st2 = st(this.l);
            if (st2 >= 0 && st2 <= 16384) {
                byte dm = (byte) (this.l.dm() & 255);
                if (z && dm != 4) {
                    throw eb.ix("Expected a SETTINGS frame but was %s", Byte.valueOf(dm));
                }
                byte dm2 = (byte) (this.l.dm() & 255);
                int m = this.l.m() & Integer.MAX_VALUE;
                Logger logger = st;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(eb.st(true, m, st2, dm, dm2));
                }
                switch (dm) {
                    case 0:
                        ix(ixVar, st2, dm2, m);
                        return true;
                    case 1:
                        st(ixVar, st2, dm2, m);
                        return true;
                    case 2:
                        l(ixVar, st2, dm2, m);
                        return true;
                    case 3:
                        k(ixVar, st2, dm2, m);
                        return true;
                    case 4:
                        eb(ixVar, st2, dm2, m);
                        return true;
                    case 5:
                        re(ixVar, st2, dm2, m);
                        return true;
                    case 6:
                        mi(ixVar, st2, dm2, m);
                        return true;
                    case 7:
                        dm(ixVar, st2, dm2, m);
                        return true;
                    case 8:
                        lg(ixVar, st2, dm2, m);
                        return true;
                    default:
                        this.l.dm(st2);
                        return true;
                }
            }
            throw eb.ix("FRAME_SIZE_ERROR: %s", Integer.valueOf(st2));
        } catch (IOException unused) {
            return false;
        }
    }

    private void st(ix ixVar, int i, byte b, int i2) throws IOException {
        if (i2 != 0) {
            boolean z = (b & 1) != 0;
            short dm = (b & 8) != 0 ? (short) (this.l.dm() & 255) : (short) 0;
            if ((b & 32) != 0) {
                st(ixVar, i2);
                i -= 5;
            }
            ixVar.st(z, i2, -1, st(st(i, b, dm), dm, b, i2));
            return;
        }
        throw eb.ix("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
    }

    private List<l> st(int i, short s, byte b, int i2) throws IOException {
        st stVar = this.k;
        stVar.k = i;
        stVar.st = i;
        stVar.eb = s;
        stVar.ix = b;
        stVar.l = i2;
        this.ix.st();
        return this.ix.ix();
    }

    private void st(ix ixVar, int i) throws IOException {
        this.l.m();
        this.l.dm();
    }

    public static int st(com.byazt.iq.eb ebVar) throws IOException {
        return (ebVar.dm() & 255) | ((ebVar.dm() & 255) << 16) | ((ebVar.dm() & 255) << 8);
    }

    public static int st(int i, byte b, short s) throws IOException {
        if ((b & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        throw eb.ix("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
    }
}
