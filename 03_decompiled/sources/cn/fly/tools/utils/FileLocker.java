package cn.fly.tools.utils;

import android.text.TextUtils;
import cn.fly.commons.C1257r;
import cn.fly.commons.x;
import cn.fly.tools.FlyLog;
import cn.fly.tools.proguard.PublicMemberKeeper;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class FileLocker implements PublicMemberKeeper {

    /* renamed from: a, reason: collision with root package name */
    private RandomAccessFile f1498a;
    private FileLock b;
    private FileChannel c;
    private volatile boolean d = false;

    private boolean a(boolean z) throws Throwable {
        if (z) {
            this.b = this.c.lock();
        } else {
            this.b = this.c.tryLock();
        }
        return this.b != null;
    }

    public synchronized boolean lock(boolean z) {
        return lock(z, z ? 1000L : 500L, 16L);
    }

    public synchronized void release() {
        if (this.d && this.f1498a == null && this.c == null && this.b == null) {
            return;
        }
        try {
            unlock();
        } finally {
            a();
            this.d = true;
        }
    }

    public synchronized void setLockFile(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        release();
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(str, x.b("002Ncief"));
            this.f1498a = randomAccessFile;
            this.c = randomAccessFile.getChannel();
            this.d = false;
        } catch (Throwable th) {
            a();
            FlyLog.getInstance().w(th);
        }
    }

    public synchronized void unlock() {
        FileLock fileLock = this.b;
        if (fileLock == null) {
            return;
        }
        try {
            fileLock.release();
        } finally {
            try {
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0076 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean lock(boolean r9, long r10, long r12) {
        /*
            r8 = this;
            monitor-enter(r8)
            boolean r0 = r8.d     // Catch: java.lang.Throwable -> L24
            r1 = 0
            if (r0 == 0) goto L8
            monitor-exit(r8)
            return r1
        L8:
            java.io.RandomAccessFile r0 = r8.f1498a     // Catch: java.lang.Throwable -> L24
            if (r0 != 0) goto Le
            monitor-exit(r8)
            return r1
        Le:
            boolean r9 = r8.a(r9)     // Catch: java.lang.Throwable -> L14
            monitor-exit(r8)
            return r9
        L14:
            r0 = move-exception
            r2 = 0
            int r4 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r4 <= 0) goto L6b
            boolean r4 = r0 instanceof java.nio.channels.OverlappingFileLockException     // Catch: java.lang.Throwable -> L24
            if (r4 != 0) goto L26
            boolean r4 = r0 instanceof java.io.IOException     // Catch: java.lang.Throwable -> L24
            if (r4 == 0) goto L6b
            goto L26
        L24:
            r9 = move-exception
            goto L81
        L26:
            long r4 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L24
            long r4 = r4 + r10
        L2b:
            int r6 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r6 <= 0) goto L64
            boolean r6 = r8.d     // Catch: java.lang.Throwable -> L24
            if (r6 == 0) goto L34
            goto L64
        L34:
            java.lang.Thread.sleep(r12)     // Catch: java.lang.Throwable -> L37
        L37:
            long r10 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L42
            long r10 = r4 - r10
            boolean r9 = r8.a(r9)     // Catch: java.lang.Throwable -> L42
            goto L65
        L42:
            r6 = move-exception
            boolean r7 = r6 instanceof java.nio.channels.OverlappingFileLockException     // Catch: java.lang.Throwable -> L24
            if (r7 != 0) goto L56
            boolean r6 = r6 instanceof java.io.IOException     // Catch: java.lang.Throwable -> L24
            if (r6 == 0) goto L4c
            goto L56
        L4c:
            cn.fly.tools.log.NLog r10 = cn.fly.tools.FlyLog.getInstance()     // Catch: java.lang.Throwable -> L24
            r10.w(r0)     // Catch: java.lang.Throwable -> L24
            r10 = -1
            goto L2b
        L56:
            int r6 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r6 > 0) goto L2b
            cn.fly.tools.log.NLog r6 = cn.fly.tools.FlyLog.getInstance()     // Catch: java.lang.Throwable -> L24
            java.lang.String r7 = "OverlappingFileLockException or IOExcept timeout"
            r6.w(r7)     // Catch: java.lang.Throwable -> L24
            goto L2b
        L64:
            r9 = r1
        L65:
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r10 <= 0) goto L72
            monitor-exit(r8)
            return r9
        L6b:
            cn.fly.tools.log.NLog r9 = cn.fly.tools.FlyLog.getInstance()     // Catch: java.lang.Throwable -> L24
            r9.w(r0)     // Catch: java.lang.Throwable -> L24
        L72:
            java.nio.channels.FileLock r9 = r8.b     // Catch: java.lang.Throwable -> L24
            if (r9 == 0) goto L7c
            r9.release()     // Catch: java.lang.Throwable -> L79
        L79:
            r9 = 0
            r8.b = r9     // Catch: java.lang.Throwable -> L24
        L7c:
            r8.a()     // Catch: java.lang.Throwable -> L24
            monitor-exit(r8)
            return r1
        L81:
            monitor-exit(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.tools.utils.FileLocker.lock(boolean, long, long):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a() {
        try {
            C1257r.a(this.f1498a);
        } finally {
            try {
            } finally {
            }
        }
    }

    public synchronized void lock(Runnable runnable, boolean z) {
        if (runnable != null) {
            if (lock(z)) {
                runnable.run();
            }
        }
    }
}
