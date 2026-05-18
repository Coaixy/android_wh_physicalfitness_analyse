package com.byazt.d;

import android.content.Context;
import com.byazt.lx.ax;
import com.byazt.lx.sl;
import com.byazt.o.re;
import com.byazt.ze.lg;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.kuaishou.weapon.p0.t;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix implements l {
    public static final HashMap<String, ix> st = new HashMap<>();
    public File eb;
    public volatile long ix;
    public File k;
    public RandomAccessFile m;
    public long re;
    public ix sl;
    public com.byazt.o.ix t;
    public final re v;
    public final Object l = new Object();
    public volatile long mi = -1;
    public volatile boolean dm = false;
    public volatile boolean lg = false;
    public AtomicBoolean ax = new AtomicBoolean(false);

    public ix(Context context, com.byazt.o.ix ixVar, re reVar) {
        this.ix = -2147483648L;
        this.re = 0L;
        this.m = null;
        this.v = reVar;
        this.t = ixVar;
        try {
            this.k = com.byazt.b.l.ix(reVar.getCacheParentDir(), reVar.getFileNameKey());
            this.eb = com.byazt.b.l.l(reVar.getCacheParentDir(), reVar.getFileNameKey());
            if (mi()) {
                this.m = new RandomAccessFile(this.eb, t.k);
            } else {
                this.m = new RandomAccessFile(this.k, "rw");
            }
            if (mi()) {
                return;
            }
            long length = this.k.length();
            this.re = length;
            if (length == reVar.getVideoSize() && this.re != 0) {
                boolean st2 = com.byazt.k.ix.st(com.byazt.k.ix.st(this.k), reVar.getFileNameKey());
                reVar.getFileNameKey();
                if (st2) {
                    st(this.re);
                    this.ix = this.re;
                    return;
                }
            }
            if (!k()) {
                com.byazt.k.l.ix("CSJ_MediaDLPlay", "no process lock, no download " + eb());
                return;
            }
            synchronized (ix.class) {
                try {
                    if (re()) {
                        dm();
                    } else {
                        ix ixVar2 = this.sl;
                        if (ixVar2 != null) {
                            this.ix = ixVar2.st();
                        }
                    }
                } finally {
                }
            }
        } catch (Throwable unused) {
            com.byazt.k.l.ix("CSJ_MediaDLPlay", "Error using file ", reVar.getUrl(), " as disc cache");
        }
    }

    private void dm() {
        sl.st ix = com.byazt.fo.ix.l() != null ? com.byazt.fo.ix.l().ix() : new sl.st("v_cache");
        long connectTimeOutMills = this.v.getConnectTimeOutMills();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ix.st(connectTimeOutMills, timeUnit).ix(this.v.getReadTimeOutMills(), timeUnit).l(this.v.getWriteTimeOutMills(), timeUnit);
        sl st2 = ix.st();
        this.v.getFileNameKey();
        st2.st(new ax.st().st("RANGE", "bytes=" + this.re + "-").st(this.v.getUrl()).st().ix()).st(new com.byazt.lx.l() { // from class: com.byazt.d.ix.1
            @Override // com.byazt.lx.l
            public void onFailure(com.byazt.lx.ix ixVar, IOException iOException) {
                ix.this.lg = false;
                ix.this.ix = -1L;
                ix.this.st(true);
            }

            /* JADX WARN: Code restructure failed: missing block: B:107:0x023f, code lost:
            
                r3.close();
             */
            /* JADX WARN: Code restructure failed: missing block: B:108:0x0242, code lost:
            
                if (r6 == null) goto L113;
             */
            /* JADX WARN: Code restructure failed: missing block: B:109:0x0244, code lost:
            
                r6.close();
             */
            /* JADX WARN: Code restructure failed: missing block: B:110:0x024a, code lost:
            
                r20.close();
                r2 = r18.st.k.length();
             */
            /* JADX WARN: Code restructure failed: missing block: B:111:0x025d, code lost:
            
                if (r18.st.lg == false) goto L215;
             */
            /* JADX WARN: Code restructure failed: missing block: B:113:0x0267, code lost:
            
                if (r2 != r18.st.ix) goto L216;
             */
            /* JADX WARN: Code restructure failed: missing block: B:115:0x026b, code lost:
            
                if (r2 <= 0) goto L217;
             */
            /* JADX WARN: Code restructure failed: missing block: B:116:0x026d, code lost:
            
                r0 = r18.st;
                r0.st(r0.ix);
             */
            /* JADX WARN: Code restructure failed: missing block: B:117:0x0276, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:119:?, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:120:?, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:121:?, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:122:0x0248, code lost:
            
                r0 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:124:0x0277, code lost:
            
                com.byazt.k.l.ix("CSJ_MediaDLPlay", "close stream error", r0);
             */
            /* JADX WARN: Code restructure failed: missing block: B:125:0x027e, code lost:
            
                return;
             */
            @Override // com.byazt.lx.l
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onResponse(com.byazt.lx.ix r19, com.byazt.lx.e r20) throws java.io.IOException {
                /*
                    Method dump skipped, instructions count: 925
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.byazt.d.ix.AnonymousClass1.onResponse(com.byazt.lx.ix, com.byazt.lx.e):void");
            }
        });
    }

    private String eb() {
        re reVar = this.v;
        return reVar == null ? "" : reVar.getFileNameKey();
    }

    private boolean k() {
        RandomAccessFile randomAccessFile = this.m;
        if (randomAccessFile == null) {
            return false;
        }
        try {
            FileLock tryLock = randomAccessFile.getChannel().tryLock();
            if (tryLock == null) {
                if (tryLock != null) {
                    try {
                        tryLock.close();
                    } catch (IOException unused) {
                    }
                }
                return false;
            }
            try {
                tryLock.close();
                return true;
            } catch (IOException unused2) {
                return true;
            }
        } catch (IOException unused3) {
            return false;
        }
    }

    private long lg() {
        return mi() ? this.eb.length() : this.k.length();
    }

    private boolean mi() {
        return this.eb.exists() && this.eb.length() > 0;
    }

    private boolean re() {
        String eb = eb();
        synchronized (ix.class) {
            try {
                HashMap<String, ix> hashMap = st;
                ix ixVar = hashMap.get(eb);
                this.sl = ixVar;
                if (ixVar != null) {
                    return false;
                }
                hashMap.put(eb, this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.byazt.d.l
    public long l() throws IOException {
        if (!mi()) {
            synchronized (this.l) {
                int i = 0;
                do {
                    try {
                        if (this.ix == -2147483648L) {
                            try {
                                ix ixVar = this.sl;
                                if (ixVar != null) {
                                    this.ix = ixVar.st();
                                }
                                i += 15;
                                this.l.wait(5L);
                            } catch (InterruptedException e) {
                                com.byazt.hd.ax.st(e);
                                throw new IOException("total length InterruptException");
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } while (i <= 10000);
                return -1L;
            }
        }
        this.ix = this.eb.length();
        com.byazt.k.l.st("CSJ_MediaDLPlay", "totalLength= ", Long.valueOf(this.ix));
        return this.ix;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(boolean z) {
        String eb = eb();
        synchronized (ix.class) {
            try {
                if (z) {
                    st.remove(eb);
                } else {
                    HashMap<String, ix> hashMap = st;
                    if (hashMap.get(eb) == this) {
                        hashMap.remove(eb);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    @Override // com.byazt.d.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void ix() {
        /*
            r4 = this;
            r0 = 0
            boolean r1 = r4.dm     // Catch: java.lang.Throwable -> Lb
            if (r1 != 0) goto Ld
            java.io.RandomAccessFile r1 = r4.m     // Catch: java.lang.Throwable -> Lb
            r1.close()     // Catch: java.lang.Throwable -> Lb
            goto Ld
        Lb:
            r1 = move-exception
            goto L27
        Ld:
            java.io.File r1 = r4.k     // Catch: java.lang.Throwable -> Lb
            if (r1 == 0) goto L18
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lb
            r1.setLastModified(r2)     // Catch: java.lang.Throwable -> Lb
        L18:
            java.io.File r1 = r4.eb     // Catch: java.lang.Throwable -> Lb
            if (r1 == 0) goto L23
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lb
            r1.setLastModified(r2)     // Catch: java.lang.Throwable -> Lb
        L23:
            r4.st(r0)
            goto L2f
        L27:
            java.lang.String r2 = "CSJ_MediaDLPlay"
            java.lang.String r3 = "close error"
            com.byazt.k.l.ix(r2, r3, r1)     // Catch: java.lang.Throwable -> L3a
            goto L23
        L2f:
            java.lang.Object r1 = r4.l
            monitor-enter(r1)
            r0 = 1
            r4.dm = r0     // Catch: java.lang.Throwable -> L37
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L37
            return
        L37:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L37
            throw r0
        L3a:
            r1 = move-exception
            r4.st(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.d.ix.ix():void");
    }

    public long st() {
        return this.ix;
    }

    private void st(long j, long j2, long j3, long j4, boolean z, long j5) {
        lg lgVar;
        if ((z || this.ax.compareAndSet(false, true)) && (lgVar = (lg) com.byazt.zx.l.st("event")) != null) {
            JSONObject jSONObject = new JSONObject();
            com.byazt.o.ix ixVar = this.t;
            if (ixVar != null) {
                jSONObject = ixVar.st();
            }
            try {
                jSONObject.put("totalLength", j);
                jSONObject.put("position", j2);
                jSONObject.put("cacheLength", j3);
                jSONObject.put(HiAnalyticsConstant.HaKey.BI_KEY_WAITTIME, j4);
                re reVar = this.v;
                if (reVar != null) {
                    jSONObject.put("videoUrl", reVar.getUrl());
                }
                jSONObject.put("startSaveLength", j5);
            } catch (Exception unused) {
            }
            lgVar.onExceptionEvent("video_wait", jSONObject, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:? -> B:34:0x0070). Please report as a decompilation issue!!! */
    @Override // com.byazt.d.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int st(long r26, byte[] r28, int r29, int r30) throws java.io.IOException {
        /*
            r25 = this;
            r13 = r25
            r14 = r26
            long r0 = r13.ix     // Catch: java.lang.Throwable -> L94
            int r0 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            r16 = -1
            if (r0 != 0) goto Ld
            return r16
        Ld:
            r17 = -1
            r0 = 0
            r19 = r0
            r1 = r17
        L14:
            boolean r3 = r13.dm     // Catch: java.lang.Throwable -> L94
            if (r3 != 0) goto L98
            java.lang.Object r11 = r13.l     // Catch: java.lang.Throwable -> L94
            monitor-enter(r11)     // Catch: java.lang.Throwable -> L94
            long r6 = r25.lg()     // Catch: java.lang.Throwable -> L42
            int r3 = (r1 > r17 ? 1 : (r1 == r17 ? 0 : -1))
            if (r3 != 0) goto L26
            r20 = r6
            goto L28
        L26:
            r20 = r1
        L28:
            int r1 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r1 >= 0) goto L46
            java.io.RandomAccessFile r1 = r13.m     // Catch: java.lang.Throwable -> L42
            r1.seek(r14)     // Catch: java.lang.Throwable -> L42
            java.io.RandomAccessFile r1 = r13.m     // Catch: java.lang.Throwable -> L42
            r12 = r28
            r10 = r29
            r8 = r30
            int r1 = r1.read(r12, r10, r8)     // Catch: java.lang.Throwable -> L42
            r19 = r1
        L3f:
            r22 = r11
            goto L72
        L42:
            r0 = move-exception
            r22 = r11
            goto L96
        L46:
            r12 = r28
            r10 = r29
            r8 = r30
            int r0 = r0 + 33
            java.lang.Object r1 = r13.l     // Catch: java.lang.Throwable -> L42
            r2 = 33
            r1.wait(r2)     // Catch: java.lang.Throwable -> L42
            r1 = 4000(0xfa0, float:5.605E-42)
            if (r0 < r1) goto L3f
            long r2 = r13.ix     // Catch: java.lang.Throwable -> L42
            long r4 = (long) r0
            r22 = 0
            r1 = r25
            r23 = r4
            r4 = r26
            r8 = r23
            r10 = r22
            r22 = r11
            r11 = r20
            r1.st(r2, r4, r6, r8, r10, r11)     // Catch: java.lang.Throwable -> L70
            goto L72
        L70:
            r0 = move-exception
            goto L96
        L72:
            monitor-exit(r22)     // Catch: java.lang.Throwable -> L70
            if (r19 <= 0) goto L76
            return r19
        L76:
            r1 = 10000(0x2710, float:1.4013E-41)
            if (r0 >= r1) goto L7d
            r1 = r20
            goto L14
        L7d:
            long r2 = r13.ix     // Catch: java.lang.Throwable -> L94
            long r6 = r25.lg()     // Catch: java.lang.Throwable -> L94
            long r8 = (long) r0     // Catch: java.lang.Throwable -> L94
            r10 = 1
            r1 = r25
            r4 = r26
            r11 = r20
            r1.st(r2, r4, r6, r8, r10, r11)     // Catch: java.lang.Throwable -> L94
            java.net.SocketTimeoutException r0 = new java.net.SocketTimeoutException     // Catch: java.lang.Throwable -> L94
            r0.<init>()     // Catch: java.lang.Throwable -> L94
            throw r0     // Catch: java.lang.Throwable -> L94
        L94:
            r0 = move-exception
            goto L99
        L96:
            monitor-exit(r22)     // Catch: java.lang.Throwable -> L70
            throw r0     // Catch: java.lang.Throwable -> L94
        L98:
            return r16
        L99:
            boolean r1 = r0 instanceof java.io.IOException
            if (r1 == 0) goto La0
            java.io.IOException r0 = (java.io.IOException) r0
            throw r0
        La0:
            java.io.IOException r0 = new java.io.IOException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.d.ix.st(long, byte[], int, int):int");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(long j) throws IOException {
        synchronized (this.l) {
            if (this.eb.exists() && this.eb.length() >= j) {
                this.v.getUrl();
                this.v.getFileNameKey();
                return;
            }
            try {
            } finally {
                return;
            }
            if (this.k.renameTo(this.eb)) {
                RandomAccessFile randomAccessFile = this.m;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                if (!this.dm) {
                    this.m = new RandomAccessFile(this.eb, "rw");
                }
                this.v.getFileNameKey();
                this.v.getUrl();
                return;
            }
            throw new IOException("Error renaming file " + this.k + " to " + this.eb + " for completion!");
        }
    }
}
