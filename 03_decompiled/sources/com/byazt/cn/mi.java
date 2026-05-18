package com.byazt.cn;

import android.os.SystemClock;
import com.byazt.cn.dm;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class mi implements Closeable {
    public static final /* synthetic */ boolean q = true;
    public static final ExecutorService st = new com.byazt.yo.k(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), com.byazt.jj.l.st("OkHttp Http2Connection", true));
    public boolean ax;
    public boolean dm;
    public final m e;
    public final String eb;
    public final Socket ek;
    public final Set<Integer> f;
    public final ExecutorService g;
    public int i;
    public final boolean ix;
    public final l iy;
    public Map<Integer, sl> jf;
    public final ix l;
    public final t lg;
    public int mi;
    public int re;
    public final ax t;
    public long v;
    public final Map<Integer, lg> k = new LinkedHashMap();
    public long m = 0;
    public ax sl = new ax();

    @com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, 875})
    public static abstract class ix {
        public static final ix re = new ix() { // from class: com.byazt.cn.mi.ix.1
            @Override // com.byazt.cn.mi.ix
            public void st(lg lgVar) throws IOException {
                lgVar.st(com.byazt.cn.ix.REFUSED_STREAM);
            }
        };

        public abstract void st(lg lgVar) throws IOException;

        public void st(mi miVar) {
        }
    }

    public mi(st stVar) {
        ax axVar = new ax();
        this.t = axVar;
        this.ax = false;
        this.f = new LinkedHashSet();
        this.lg = stVar.re;
        boolean z = stVar.mi;
        this.ix = z;
        this.l = stVar.eb;
        int i = z ? 1 : 2;
        this.mi = i;
        if (z) {
            this.mi = i + 2;
        }
        this.i = z ? 1 : 2;
        if (z) {
            this.sl.st(7, 16777216);
        }
        String str = stVar.ix;
        this.eb = str;
        this.g = new com.byazt.yo.k(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), com.byazt.jj.l.st(com.byazt.jj.l.st("OkHttp %s Push Observer", str), true));
        axVar.st(7, 65535);
        axVar.st(5, 16384);
        this.v = axVar.k();
        this.ek = stVar.st;
        this.e = new m(stVar.k, z);
        this.iy = new l(new dm(stVar.l, z));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        st(com.byazt.cn.ix.NO_ERROR, com.byazt.cn.ix.CANCEL);
    }

    public synchronized lg ix(int i) {
        lg remove;
        remove = this.k.remove(Integer.valueOf(i));
        notifyAll();
        return remove;
    }

    public boolean k(int i) {
        return i != 0 && (i & 1) == 0;
    }

    public synchronized sl l(int i) {
        Map<Integer, sl> map = this.jf;
        if (map == null) {
            return null;
        }
        return map.remove(Integer.valueOf(i));
    }

    public synchronized lg st(int i) {
        return this.k.get(Integer.valueOf(i));
    }

    public synchronized boolean k() {
        return this.dm;
    }

    public void l() throws IOException {
        st(true);
    }

    public synchronized int st() {
        return this.t.l(Integer.MAX_VALUE);
    }

    public void l(final int i, final com.byazt.cn.ix ixVar) {
        this.g.execute(new com.byazt.jj.ix("OkHttp %s Push Reset[%s]", new Object[]{this.eb, Integer.valueOf(i)}) { // from class: com.byazt.cn.mi.7
            @Override // com.byazt.jj.ix
            public void l() {
                synchronized (mi.this) {
                    mi.this.f.remove(Integer.valueOf(i));
                }
            }
        });
    }

    public lg st(List<com.byazt.cn.l> list, boolean z) throws IOException {
        return ix(0, list, z);
    }

    @com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_UNRELIABLE})
    public static class st {
        public String ix;
        public com.byazt.iq.k k;
        public com.byazt.iq.eb l;
        public boolean mi;
        public Socket st;
        public ix eb = ix.re;
        public t re = t.st;

        public st(boolean z) {
            this.mi = z;
        }

        public st st(Socket socket, String str, com.byazt.iq.eb ebVar, com.byazt.iq.k kVar) {
            this.st = socket;
            this.ix = str;
            this.l = ebVar;
            this.k = kVar;
            return this;
        }

        public st st(ix ixVar) {
            this.eb = ixVar;
            return this;
        }

        public mi st() {
            return new mi(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037 A[Catch: all -> 0x002e, TryCatch #1 {all -> 0x002e, blocks: (B:6:0x0006, B:8:0x000a, B:10:0x001d, B:12:0x0025, B:16:0x0031, B:18:0x0037, B:19:0x0040, B:33:0x0065, B:34:0x006a), top: B:5:0x0006, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.byazt.cn.lg ix(int r11, java.util.List<com.byazt.cn.l> r12, boolean r13) throws java.io.IOException {
        /*
            r10 = this;
            r6 = r13 ^ 1
            com.byazt.cn.m r7 = r10.e
            monitor-enter(r7)
            monitor-enter(r10)     // Catch: java.lang.Throwable -> L49
            boolean r0 = r10.dm     // Catch: java.lang.Throwable -> L2e
            if (r0 != 0) goto L65
            int r8 = r10.mi     // Catch: java.lang.Throwable -> L2e
            int r0 = r8 + 2
            r10.mi = r0     // Catch: java.lang.Throwable -> L2e
            com.byazt.cn.lg r9 = new com.byazt.cn.lg     // Catch: java.lang.Throwable -> L2e
            r4 = 0
            r0 = r9
            r1 = r8
            r2 = r10
            r3 = r6
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L2e
            if (r13 == 0) goto L30
            long r0 = r10.v     // Catch: java.lang.Throwable -> L2e
            r2 = 0
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 == 0) goto L30
            long r0 = r9.ix     // Catch: java.lang.Throwable -> L2e
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 != 0) goto L2c
            goto L30
        L2c:
            r13 = 0
            goto L31
        L2e:
            r11 = move-exception
            goto L6b
        L30:
            r13 = 1
        L31:
            boolean r0 = r9.ix()     // Catch: java.lang.Throwable -> L2e
            if (r0 == 0) goto L40
            java.util.Map<java.lang.Integer, com.byazt.cn.lg> r0 = r10.k     // Catch: java.lang.Throwable -> L2e
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L2e
            r0.put(r1, r9)     // Catch: java.lang.Throwable -> L2e
        L40:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L2e
            if (r11 != 0) goto L4b
            com.byazt.cn.m r0 = r10.e     // Catch: java.lang.Throwable -> L49
            r0.st(r6, r8, r11, r12)     // Catch: java.lang.Throwable -> L49
            goto L54
        L49:
            r11 = move-exception
            goto L6d
        L4b:
            boolean r0 = r10.ix     // Catch: java.lang.Throwable -> L49
            if (r0 != 0) goto L5d
            com.byazt.cn.m r0 = r10.e     // Catch: java.lang.Throwable -> L49
            r0.st(r11, r8, r12)     // Catch: java.lang.Throwable -> L49
        L54:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L49
            if (r13 == 0) goto L5c
            com.byazt.cn.m r11 = r10.e
            r11.ix()
        L5c:
            return r9
        L5d:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L49
            java.lang.String r12 = "client streams shouldn't have associated stream IDs"
            r11.<init>(r12)     // Catch: java.lang.Throwable -> L49
            throw r11     // Catch: java.lang.Throwable -> L49
        L65:
            com.byazt.cn.st r11 = new com.byazt.cn.st     // Catch: java.lang.Throwable -> L2e
            r11.<init>()     // Catch: java.lang.Throwable -> L2e
            throw r11     // Catch: java.lang.Throwable -> L2e
        L6b:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L2e
            throw r11     // Catch: java.lang.Throwable -> L49
        L6d:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L49
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.cn.mi.ix(int, java.util.List, boolean):com.byazt.cn.lg");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0032, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r4), r8.e.l());
        r6 = r2;
        r8.v -= r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void st(int r9, boolean r10, com.byazt.iq.l r11, long r12) throws java.io.IOException {
        /*
            r8 = this;
            r0 = 0
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto Ld
            com.byazt.cn.m r12 = r8.e
            r12.st(r10, r9, r11, r3)
            return
        Ld:
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 <= 0) goto L60
            monitor-enter(r8)
        L12:
            long r4 = r8.v     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 > 0) goto L32
            java.util.Map<java.lang.Integer, com.byazt.cn.lg> r2 = r8.k     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            boolean r2 = r2.containsKey(r4)     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            if (r2 == 0) goto L2a
            r8.wait()     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            goto L12
        L28:
            r9 = move-exception
            goto L5e
        L2a:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            throw r9     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
        L32:
            long r4 = java.lang.Math.min(r12, r4)     // Catch: java.lang.Throwable -> L28
            int r2 = (int) r4     // Catch: java.lang.Throwable -> L28
            com.byazt.cn.m r4 = r8.e     // Catch: java.lang.Throwable -> L28
            int r4 = r4.l()     // Catch: java.lang.Throwable -> L28
            int r2 = java.lang.Math.min(r2, r4)     // Catch: java.lang.Throwable -> L28
            long r4 = r8.v     // Catch: java.lang.Throwable -> L28
            long r6 = (long) r2     // Catch: java.lang.Throwable -> L28
            long r4 = r4 - r6
            r8.v = r4     // Catch: java.lang.Throwable -> L28
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L28
            long r12 = r12 - r6
            com.byazt.cn.m r4 = r8.e
            if (r10 == 0) goto L53
            int r5 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r5 != 0) goto L53
            r5 = 1
            goto L54
        L53:
            r5 = r3
        L54:
            r4.st(r5, r9, r11, r2)
            goto Ld
        L58:
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L28
            r9.<init>()     // Catch: java.lang.Throwable -> L28
            throw r9     // Catch: java.lang.Throwable -> L28
        L5e:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L28
            throw r9
        L60:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.cn.mi.st(int, boolean, com.byazt.iq.l, long):void");
    }

    @com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, 2116})
    public class l extends com.byazt.jj.ix implements dm.ix {
        public final dm st;

        public l(dm dmVar) {
            super("OkHttp %s", mi.this.eb);
            this.st = dmVar;
        }

        @Override // com.byazt.jj.ix
        public void l() {
            com.byazt.cn.ix ixVar;
            mi miVar;
            com.byazt.cn.ix ixVar2 = com.byazt.cn.ix.INTERNAL_ERROR;
            try {
            } catch (Throwable th) {
                th = th;
            }
            try {
                try {
                    this.st.st(this);
                    while (this.st.st(false, (dm.ix) this)) {
                    }
                } catch (Exception unused) {
                }
                try {
                    mi.this.st(com.byazt.cn.ix.NO_ERROR, com.byazt.cn.ix.CANCEL);
                } catch (IOException unused2) {
                    ixVar = com.byazt.cn.ix.PROTOCOL_ERROR;
                    miVar = mi.this;
                    miVar.st(ixVar, ixVar);
                    com.byazt.jj.l.st(this.st);
                } catch (NullPointerException unused3) {
                    ixVar = com.byazt.cn.ix.PROTOCOL_ERROR;
                    miVar = mi.this;
                    miVar.st(ixVar, ixVar);
                    com.byazt.jj.l.st(this.st);
                }
            } catch (IOException unused4) {
            } catch (NullPointerException unused5) {
            } catch (Throwable th2) {
                th = th2;
                try {
                    mi.this.st(ixVar2, ixVar2);
                } catch (Exception unused6) {
                }
                com.byazt.jj.l.st(this.st);
                throw th;
            }
            com.byazt.jj.l.st(this.st);
        }

        @Override // com.byazt.cn.dm.ix
        public void st(boolean z, int i, com.byazt.iq.eb ebVar, int i2) throws IOException {
            if (mi.this.k(i)) {
                mi.this.st(i, ebVar, i2, z);
                return;
            }
            lg st = mi.this.st(i);
            if (st == null) {
                mi.this.st(i, com.byazt.cn.ix.PROTOCOL_ERROR);
                ebVar.dm(i2);
            } else {
                st.st(ebVar, i2);
                if (z) {
                    st.lg();
                }
            }
        }

        @Override // com.byazt.cn.dm.ix
        public void st(boolean z, int i, int i2, List<com.byazt.cn.l> list) {
            if (mi.this.k(i)) {
                mi.this.st(i, list, z);
                return;
            }
            synchronized (mi.this) {
                try {
                    lg st = mi.this.st(i);
                    if (st == null) {
                        mi miVar = mi.this;
                        if (miVar.dm) {
                            return;
                        }
                        if (i <= miVar.re) {
                            return;
                        }
                        if (i % 2 == miVar.mi % 2) {
                            return;
                        }
                        final lg lgVar = new lg(i, mi.this, false, z, list);
                        mi miVar2 = mi.this;
                        miVar2.re = i;
                        miVar2.k.put(Integer.valueOf(i), lgVar);
                        try {
                            mi.st.execute(new com.byazt.jj.ix("OkHttp %s stream %d", new Object[]{mi.this.eb, Integer.valueOf(i)}) { // from class: com.byazt.cn.mi.l.1
                                @Override // com.byazt.jj.ix
                                public void l() {
                                    try {
                                        mi.this.l.st(lgVar);
                                    } catch (IOException e) {
                                        com.byazt.wt.eb.ix().st(4, "Http2Connection.Listener failure for " + mi.this.eb, e);
                                        try {
                                            lgVar.st(com.byazt.cn.ix.PROTOCOL_ERROR);
                                        } catch (IOException unused) {
                                        }
                                    }
                                }
                            });
                        } catch (Throwable unused) {
                        }
                        return;
                    }
                    st.st(list);
                    if (z) {
                        st.lg();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.byazt.cn.dm.ix
        public void st(int i, com.byazt.cn.ix ixVar) {
            if (mi.this.k(i)) {
                mi.this.l(i, ixVar);
                return;
            }
            lg ix = mi.this.ix(i);
            if (ix != null) {
                ix.l(ixVar);
            }
        }

        @Override // com.byazt.cn.dm.ix
        public void st(boolean z, ax axVar) {
            lg[] lgVarArr;
            long j;
            synchronized (mi.this) {
                try {
                    int k = mi.this.t.k();
                    if (z) {
                        mi.this.t.st();
                    }
                    mi.this.t.st(axVar);
                    st(axVar);
                    int k2 = mi.this.t.k();
                    lgVarArr = null;
                    if (k2 == -1 || k2 == k) {
                        j = 0;
                    } else {
                        j = k2 - k;
                        mi miVar = mi.this;
                        if (!miVar.ax) {
                            miVar.st(j);
                            mi.this.ax = true;
                        }
                        if (!mi.this.k.isEmpty()) {
                            lgVarArr = (lg[]) mi.this.k.values().toArray(new lg[mi.this.k.size()]);
                        }
                    }
                    try {
                        mi.st.execute(new com.byazt.jj.ix("OkHttp %s settings", mi.this.eb) { // from class: com.byazt.cn.mi.l.2
                            @Override // com.byazt.jj.ix
                            public void l() {
                                mi miVar2 = mi.this;
                                miVar2.l.st(miVar2);
                            }
                        });
                    } catch (Throwable unused) {
                    }
                } finally {
                }
            }
            if (lgVarArr == null || j == 0) {
                return;
            }
            for (lg lgVar : lgVarArr) {
                synchronized (lgVar) {
                    lgVar.st(j);
                }
            }
        }

        private void st(final ax axVar) {
            try {
                mi.st.execute(new com.byazt.jj.ix("OkHttp %s ACK Settings", new Object[]{mi.this.eb}) { // from class: com.byazt.cn.mi.l.3
                    @Override // com.byazt.jj.ix
                    public void l() {
                        try {
                            mi.this.e.st(axVar);
                        } catch (IOException unused) {
                        }
                    }
                });
            } catch (Throwable unused) {
            }
        }

        @Override // com.byazt.cn.dm.ix
        public void st(boolean z, int i, int i2) {
            if (z) {
                sl l = mi.this.l(i);
                if (l != null) {
                    l.ix();
                    return;
                }
                return;
            }
            mi.this.st(true, i, i2, (sl) null);
        }

        @Override // com.byazt.cn.dm.ix
        public void st(int i, com.byazt.cn.ix ixVar, com.byazt.iq.re reVar) {
            lg[] lgVarArr;
            synchronized (mi.this) {
                lgVarArr = (lg[]) mi.this.k.values().toArray(new lg[mi.this.k.size()]);
                mi.this.dm = true;
            }
            for (lg lgVar : lgVarArr) {
                if (lgVar.st() > i && lgVar.l()) {
                    lgVar.l(com.byazt.cn.ix.REFUSED_STREAM);
                    mi.this.ix(lgVar.st());
                }
            }
        }

        @Override // com.byazt.cn.dm.ix
        public void st(int i, long j) {
            if (i == 0) {
                synchronized (mi.this) {
                    mi miVar = mi.this;
                    miVar.v += j;
                    miVar.notifyAll();
                }
                return;
            }
            lg st = mi.this.st(i);
            if (st != null) {
                synchronized (st) {
                    st.st(j);
                }
            }
        }

        @Override // com.byazt.cn.dm.ix
        public void st(int i, int i2, List<com.byazt.cn.l> list) {
            mi.this.st(i2, list);
        }
    }

    public void st(long j) {
        this.v += j;
        if (j > 0) {
            notifyAll();
        }
    }

    public void st(final int i, final com.byazt.cn.ix ixVar) {
        try {
            st.execute(new com.byazt.jj.ix("OkHttp %s stream %d", new Object[]{this.eb, Integer.valueOf(i)}) { // from class: com.byazt.cn.mi.1
                @Override // com.byazt.jj.ix
                public void l() {
                    try {
                        mi.this.ix(i, ixVar);
                    } catch (IOException unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    public void st(final int i, final long j) {
        try {
            st.execute(new com.byazt.jj.ix("OkHttp Window Update %s stream %d", new Object[]{this.eb, Integer.valueOf(i)}) { // from class: com.byazt.cn.mi.2
                @Override // com.byazt.jj.ix
                public void l() {
                    try {
                        mi.this.e.st(i, j);
                    } catch (IOException unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    public void st(final boolean z, final int i, final int i2, final sl slVar) {
        try {
            st.execute(new com.byazt.jj.ix("OkHttp %s ping %08x%08x", new Object[]{this.eb, Integer.valueOf(i), Integer.valueOf(i2)}) { // from class: com.byazt.cn.mi.3
                @Override // com.byazt.jj.ix
                public void l() {
                    try {
                        mi.this.ix(z, i, i2, slVar);
                    } catch (IOException unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    public void ix(int i, com.byazt.cn.ix ixVar) throws IOException {
        this.e.st(i, ixVar);
    }

    public void ix(boolean z, int i, int i2, sl slVar) throws IOException {
        synchronized (this.e) {
            if (slVar != null) {
                try {
                    slVar.st();
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.e.st(z, i, i2);
        }
    }

    public void st(com.byazt.cn.ix ixVar) throws IOException {
        synchronized (this.e) {
            synchronized (this) {
                if (this.dm) {
                    return;
                }
                this.dm = true;
                this.e.st(this.re, ixVar, com.byazt.jj.l.st);
            }
        }
    }

    public void ix() throws IOException {
        this.e.ix();
    }

    public void st(com.byazt.cn.ix ixVar, com.byazt.cn.ix ixVar2) throws IOException {
        lg[] lgVarArr;
        if (!q && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        sl[] slVarArr = null;
        try {
            st(ixVar);
            e = null;
        } catch (IOException e) {
            e = e;
        }
        synchronized (this) {
            try {
                if (this.k.isEmpty()) {
                    lgVarArr = null;
                } else {
                    lgVarArr = (lg[]) this.k.values().toArray(new lg[this.k.size()]);
                    this.k.clear();
                }
                Map<Integer, sl> map = this.jf;
                if (map != null) {
                    sl[] slVarArr2 = (sl[]) map.values().toArray(new sl[this.jf.size()]);
                    this.jf = null;
                    slVarArr = slVarArr2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (lgVarArr != null) {
            for (lg lgVar : lgVarArr) {
                try {
                    lgVar.st(ixVar2);
                } catch (IOException e2) {
                    if (e != null) {
                        e = e2;
                    }
                }
            }
        }
        if (slVarArr != null) {
            for (sl slVar : slVarArr) {
                slVar.l();
            }
        }
        try {
            this.e.close();
        } catch (IOException e3) {
            if (e == null) {
                e = e3;
            }
        }
        try {
            this.ek.close();
        } catch (IOException e4) {
            e = e4;
        }
        if (e != null) {
            throw e;
        }
    }

    public void st(boolean z) throws IOException {
        if (z) {
            this.e.st();
            this.e.ix(this.sl);
            if (this.sl.k() != 65535) {
                this.e.st(0, r5 - 65535);
            }
        }
        com.byazt.yo.l lVar = new com.byazt.yo.l(this.iy, "Http2Connection");
        lVar.setName("csj_http2_connection" + SystemClock.uptimeMillis());
        lVar.start();
    }

    public void st(final int i, final List<com.byazt.cn.l> list) {
        synchronized (this) {
            try {
                if (this.f.contains(Integer.valueOf(i))) {
                    st(i, com.byazt.cn.ix.PROTOCOL_ERROR);
                } else {
                    this.f.add(Integer.valueOf(i));
                    this.g.execute(new com.byazt.jj.ix("OkHttp %s Push Request[%s]", new Object[]{this.eb, Integer.valueOf(i)}) { // from class: com.byazt.cn.mi.4
                        @Override // com.byazt.jj.ix
                        public void l() {
                            if (mi.this.lg.st(i, list)) {
                                try {
                                    mi.this.e.st(i, com.byazt.cn.ix.CANCEL);
                                    synchronized (mi.this) {
                                        mi.this.f.remove(Integer.valueOf(i));
                                    }
                                } catch (IOException unused) {
                                }
                            }
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void st(final int i, final List<com.byazt.cn.l> list, final boolean z) {
        this.g.execute(new com.byazt.jj.ix("OkHttp %s Push Headers[%s]", new Object[]{this.eb, Integer.valueOf(i)}) { // from class: com.byazt.cn.mi.5
            @Override // com.byazt.jj.ix
            public void l() {
                boolean st2 = mi.this.lg.st(i, list, z);
                if (st2) {
                    try {
                        mi.this.e.st(i, com.byazt.cn.ix.CANCEL);
                    } catch (IOException unused) {
                        return;
                    }
                }
                if (!st2 && !z) {
                    return;
                }
                synchronized (mi.this) {
                    mi.this.f.remove(Integer.valueOf(i));
                }
            }
        });
    }

    public void st(final int i, com.byazt.iq.eb ebVar, final int i2, final boolean z) throws IOException {
        final com.byazt.iq.l lVar = new com.byazt.iq.l();
        long j = i2;
        ebVar.st(j);
        ebVar.st(lVar, j);
        if (lVar.ix() == j) {
            this.g.execute(new com.byazt.jj.ix("OkHttp %s Push Data[%s]", new Object[]{this.eb, Integer.valueOf(i)}) { // from class: com.byazt.cn.mi.6
                @Override // com.byazt.jj.ix
                public void l() {
                    try {
                        boolean st2 = mi.this.lg.st(i, lVar, i2, z);
                        if (st2) {
                            mi.this.e.st(i, com.byazt.cn.ix.CANCEL);
                        }
                        if (!st2 && !z) {
                            return;
                        }
                        synchronized (mi.this) {
                            mi.this.f.remove(Integer.valueOf(i));
                        }
                    } catch (IOException unused) {
                    }
                }
            });
        } else {
            throw new IOException(lVar.ix() + " != " + i2);
        }
    }
}
