package com.kwad.framework.filedownloader.download;

import android.database.sqlite.SQLiteFullException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import com.kwad.framework.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.kwad.framework.filedownloader.exception.FileDownloadOutOfSpaceException;
import com.kwad.sdk.crash.utils.h;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.LockSupport;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d implements Handler.Callback {
    private final com.kwad.framework.filedownloader.d.c aAD;
    private final a aBl;
    private final int aBm;
    private final int aBn;
    private final int aBo;
    private long aBp;
    private HandlerThread aBq;
    private volatile boolean aBt;
    private volatile Thread azY;
    private Handler handler;
    private volatile boolean aBr = false;
    private volatile long aAX = 0;
    private final AtomicLong aBs = new AtomicLong();
    private boolean aBu = true;
    private final com.kwad.framework.filedownloader.b.a aAy = b.BZ().Cb();

    public static class a {
        private boolean aBv;
        private Exception aBw;
        private int aBx;

        public final int AK() {
            return this.aBx;
        }

        public final boolean CB() {
            return this.aBv;
        }

        public final void bw(boolean z) {
            this.aBv = z;
        }

        public final void cC(int i) {
            this.aBx = i;
        }

        public final void f(Exception exc) {
            this.aBw = exc;
        }

        public final Exception getException() {
            return this.aBw;
        }
    }

    public d(com.kwad.framework.filedownloader.d.c cVar, int i, int i2, int i3) {
        this.aAD = cVar;
        this.aBn = i2 < 5 ? 5 : i2;
        this.aBo = i3;
        this.aBl = new a();
        this.aBm = i;
    }

    private void CA() {
        this.aAD.d((byte) -2);
        this.aAy.d(this.aAD.getId(), this.aAD.CW());
        c((byte) -2);
    }

    private void Cx() {
        String Co = this.aAD.Co();
        String targetFilePath = this.aAD.getTargetFilePath();
        File file = new File(Co);
        try {
            File file2 = new File(targetFilePath);
            if (file2.exists()) {
                long length = file2.length();
                if (!file2.delete()) {
                    throw new IOException(com.kwad.framework.filedownloader.f.f.c("Can't delete the old file([%s], [%d]), so can't replace it with the new downloaded one.", targetFilePath, Long.valueOf(length)));
                }
                com.kwad.framework.filedownloader.f.d.d(this, "The target file([%s], [%d]) will be replaced with the new downloaded file[%d]", targetFilePath, Long.valueOf(length), Long.valueOf(file.length()));
            }
            if (!file.renameTo(file2)) {
                throw new IOException(com.kwad.framework.filedownloader.f.f.c("Can't rename the  temp downloaded file(%s) to the target file(%s)", Co, targetFilePath));
            }
            if (!file.exists() || file.delete()) {
                return;
            }
            com.kwad.framework.filedownloader.f.d.d(this, "delete the temp file(%s) failed, on completed downloading.", Co);
        } catch (Throwable th) {
            if (file.exists() && !file.delete()) {
                com.kwad.framework.filedownloader.f.d.d(this, "delete the temp file(%s) failed, on completed downloading.", Co);
            }
            throw th;
        }
    }

    private void Cy() {
        Cx();
        this.aAD.d((byte) -3);
        this.aAy.c(this.aAD.getId(), this.aAD.getTotal());
        this.aAy.cu(this.aAD.getId());
        c((byte) -3);
        if (com.kwad.framework.filedownloader.f.e.Dy().aCT) {
            com.kwad.framework.filedownloader.services.f.f(this.aAD);
        }
    }

    private boolean Cz() {
        if (this.aAD.isChunked()) {
            com.kwad.framework.filedownloader.d.c cVar = this.aAD;
            cVar.ae(cVar.CW());
            return false;
        }
        if (this.aAD.CW() == this.aAD.getTotal()) {
            return false;
        }
        c(new FileDownloadGiveUpRetryException(com.kwad.framework.filedownloader.f.f.c("sofar[%d] not equal total[%d]", Long.valueOf(this.aAD.CW()), Long.valueOf(this.aAD.getTotal()))));
        return true;
    }

    private boolean Z(long j) {
        if (!this.aBu) {
            return this.aBp != -1 && this.aBs.get() >= this.aBp && j - this.aAX >= ((long) this.aBn);
        }
        this.aBu = false;
        return true;
    }

    private synchronized void b(Message message) {
        if (!this.aBq.isAlive()) {
            if (com.kwad.framework.filedownloader.f.d.aCM) {
                com.kwad.framework.filedownloader.f.d.c(this, "require callback %d but the host thread of the flow has already dead, what is occurred because of there are several reason can final this flow on different thread.", Integer.valueOf(message.what));
            }
            return;
        }
        try {
            this.handler.sendMessage(message);
        } catch (IllegalStateException e) {
            if (this.aBq.isAlive()) {
                throw e;
            }
            if (com.kwad.framework.filedownloader.f.d.aCM) {
                com.kwad.framework.filedownloader.f.d.c(this, "require callback %d but the host thread of the flow has already dead, what is occurred because of there are several reason can final this flow on different thread.", Integer.valueOf(message.what));
            }
        }
    }

    private Exception d(Exception exc) {
        long length;
        String Co = this.aAD.Co();
        if ((!this.aAD.isChunked() && !com.kwad.framework.filedownloader.f.e.Dy().aCS) || !(exc instanceof IOException) || !new File(Co).exists()) {
            return exc;
        }
        long availableBytes = h.getAvailableBytes(Co);
        if (availableBytes > 4096) {
            return exc;
        }
        File file = new File(Co);
        if (file.exists()) {
            length = file.length();
        } else {
            com.kwad.framework.filedownloader.f.d.a(this, exc, "Exception with: free space isn't enough, and the target file not exist.", new Object[0]);
            length = 0;
        }
        return new FileDownloadOutOfSpaceException(availableBytes, 4096L, length, exc);
    }

    private void e(Exception exc) {
        Exception exc2;
        Exception d = d(exc);
        if (d instanceof SQLiteFullException) {
            a((SQLiteFullException) d);
            exc2 = d;
        } else {
            try {
                this.aAD.d((byte) -1);
                this.aAD.cf(exc.toString());
                this.aAy.a(this.aAD.getId(), d, this.aAD.CW());
                exc2 = d;
            } catch (SQLiteFullException e) {
                SQLiteFullException sQLiteFullException = e;
                a(sQLiteFullException);
                exc2 = sQLiteFullException;
            }
        }
        this.aBl.f(exc2);
        c((byte) -1);
    }

    private static long h(long j, long j2) {
        if (j2 <= 0) {
            return -1L;
        }
        if (j == -1) {
            return 1L;
        }
        long j3 = j / (j2 + 1);
        if (j3 <= 0) {
            return 1L;
        }
        return j3;
    }

    public final void Cr() {
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.aBq.quit();
            this.azY = Thread.currentThread();
            while (this.aBr) {
                LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(100L));
            }
            this.azY = null;
        }
    }

    public final void Cs() {
        this.aAD.d((byte) 1);
        this.aAy.cw(this.aAD.getId());
        c((byte) 1);
    }

    public final void Ct() {
        this.aAD.d((byte) 6);
        c((byte) 6);
        this.aAy.cr(this.aAD.getId());
    }

    public final void Cu() {
        HandlerThread handlerThread = new HandlerThread("source-status-callback", 10);
        this.aBq = handlerThread;
        handlerThread.start();
        this.handler = new Handler(this.aBq.getLooper(), this);
    }

    public final void Cv() {
        CA();
    }

    public final void Cw() {
        if (Cz()) {
            return;
        }
        Cy();
    }

    public final void a(boolean z, long j, String str, String str2) {
        String CX = this.aAD.CX();
        if (CX != null && !CX.equals(str)) {
            throw new IllegalArgumentException(com.kwad.framework.filedownloader.f.f.c("callback onConnected must with precondition succeed, but the etag is changes(%s != %s)", str, CX));
        }
        this.aBl.bw(z);
        this.aAD.d((byte) 2);
        this.aAD.ae(j);
        this.aAD.ce(str);
        this.aAD.cg(str2);
        this.aAy.a(this.aAD.getId(), j, str, str2);
        c((byte) 2);
        this.aBp = h(j, this.aBo);
        this.aBt = true;
    }

    public final void c(Exception exc) {
        e(exc);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean handleMessage(android.os.Message r5) {
        /*
            r4 = this;
            r0 = 1
            r4.aBr = r0
            int r1 = r5.what
            r2 = 3
            r3 = 0
            if (r1 == r2) goto L19
            r2 = 5
            if (r1 == r2) goto Ld
            goto L20
        Ld:
            java.lang.Object r1 = r5.obj     // Catch: java.lang.Throwable -> L17
            java.lang.Exception r1 = (java.lang.Exception) r1     // Catch: java.lang.Throwable -> L17
            int r5 = r5.arg1     // Catch: java.lang.Throwable -> L17
            r4.a(r1, r5)     // Catch: java.lang.Throwable -> L17
            goto L20
        L17:
            r5 = move-exception
            goto L2c
        L19:
            long r1 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L17
            r4.b(r1, r0)     // Catch: java.lang.Throwable -> L17
        L20:
            r4.aBr = r3
            java.lang.Thread r5 = r4.azY
            if (r5 == 0) goto L2b
            java.lang.Thread r5 = r4.azY
            java.util.concurrent.locks.LockSupport.unpark(r5)
        L2b:
            return r0
        L2c:
            r4.aBr = r3
            java.lang.Thread r0 = r4.azY
            if (r0 == 0) goto L37
            java.lang.Thread r0 = r4.azY
            java.util.concurrent.locks.LockSupport.unpark(r0)
        L37:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwad.framework.filedownloader.download.d.handleMessage(android.os.Message):boolean");
    }

    public final boolean isAlive() {
        HandlerThread handlerThread = this.aBq;
        return handlerThread != null && handlerThread.isAlive();
    }

    public final void onProgress(long j) {
        this.aBs.addAndGet(j);
        this.aAD.ad(j);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean Z = Z(elapsedRealtime);
        Handler handler = this.handler;
        if (handler == null) {
            b(elapsedRealtime, Z);
        } else if (Z) {
            b(handler.obtainMessage(3));
        }
    }

    private void c(byte b) {
        if (b != -2) {
            com.kwad.framework.filedownloader.message.e.CQ().s(com.kwad.framework.filedownloader.message.f.a(b, this.aAD, this.aBl));
        } else if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.c(this, "High concurrent cause, Already paused and we don't need to call-back to Task in here, %d", Integer.valueOf(this.aAD.getId()));
        }
    }

    private void b(long j, boolean z) {
        if (this.aAD.CW() == this.aAD.getTotal()) {
            this.aAy.b(this.aAD.getId(), this.aAD.CW());
            return;
        }
        if (this.aBt) {
            this.aBt = false;
            this.aAD.d((byte) 3);
        }
        if (z) {
            this.aAX = j;
            c((byte) 3);
            this.aBs.set(0L);
        }
    }

    public final void a(Exception exc, int i, long j) {
        this.aBs.set(0L);
        this.aAD.ad(-j);
        Handler handler = this.handler;
        if (handler == null) {
            a(exc, i);
        } else {
            b(handler.obtainMessage(5, i, 0, exc));
        }
    }

    private void a(SQLiteFullException sQLiteFullException) {
        int id = this.aAD.getId();
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.c(this, "the data of the task[%d] is dirty, because the SQLite full exception[%s], so remove it from the database directly.", Integer.valueOf(id), sQLiteFullException.toString());
        }
        this.aAD.cf(sQLiteFullException.toString());
        this.aAD.d((byte) -1);
        this.aAy.cv(id);
        this.aAy.cu(id);
    }

    private void a(Exception exc, int i) {
        Exception d = d(exc);
        this.aBl.f(d);
        this.aBl.cC(this.aBm - i);
        this.aAD.d((byte) 5);
        this.aAD.cf(d.toString());
        this.aAy.a(this.aAD.getId(), d);
        c((byte) 5);
    }
}
