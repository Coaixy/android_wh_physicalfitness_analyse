package org.xutils.common.util;

import android.text.TextUtils;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.nio.channels.FileLock;
import java.text.DecimalFormat;
import org.xutils.x;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class ProcessLock implements Closeable {
    private static final DecimalFormat FORMAT;
    private static final String LOCK_FILE_DIR = "process_lock";
    private static final DoubleKeyValueMap<String, Integer, ProcessLock> LOCK_MAP = new DoubleKeyValueMap<>();
    private final File mFile;
    private final FileLock mFileLock;
    private final String mLockName;
    private final Closeable mStream;
    private final boolean mWriteMode;

    static {
        IOUtil.deleteFileOrDir(x.app().getDir(LOCK_FILE_DIR, 0));
        FORMAT = new DecimalFormat("0.##################");
    }

    private ProcessLock(String str, File file, FileLock fileLock, Closeable closeable, boolean z) {
        this.mLockName = str;
        this.mFileLock = fileLock;
        this.mFile = file;
        this.mStream = closeable;
        this.mWriteMode = z;
    }

    private static String customHash(String str) {
        if (TextUtils.isEmpty(str)) {
            return "0";
        }
        byte[] bytes = str.getBytes();
        double d = 0.0d;
        for (int i = 0; i < str.length(); i++) {
            d = ((d * 255.0d) + bytes[i]) * 0.005d;
        }
        return FORMAT.format(d);
    }

    public static ProcessLock tryLock(String str, boolean z) {
        return tryLockInternal(str, customHash(str), z);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:3|4|(2:8|(4:11|(3:17|18|(3:32|33|34)(2:20|(3:29|30|31)(2:22|(3:24|25|26)(1:28))))(3:13|14|15)|16|9))|35|36|(4:38|(1:40)|41|42)|(1:44)(1:59)|45|(3:47|48|(3:50|51|52)(3:53|41|42))(2:54|55)) */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ad, code lost:
    
        r15 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ae, code lost:
    
        r15 = r14;
        r14 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00d1, code lost:
    
        org.xutils.common.util.LogUtil.d("tryLock: " + r13 + ", " + r14.getMessage());
        org.xutils.common.util.IOUtil.closeQuietly(r15);
        org.xutils.common.util.IOUtil.closeQuietly(r1);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static org.xutils.common.util.ProcessLock tryLockInternal(java.lang.String r13, java.lang.String r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.xutils.common.util.ProcessLock.tryLockInternal(java.lang.String, java.lang.String, boolean):org.xutils.common.util.ProcessLock");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        release();
    }

    public void finalize() throws Throwable {
        super.finalize();
        release();
    }

    public boolean isValid() {
        return isValid(this.mFileLock);
    }

    public void release() {
        release(this.mLockName, this.mFileLock, this.mFile, this.mStream);
    }

    public String toString() {
        return this.mLockName + ": " + this.mFile.getName();
    }

    private static boolean isValid(FileLock fileLock) {
        return fileLock != null && fileLock.isValid();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002c A[Catch: all -> 0x001d, TRY_LEAVE, TryCatch #2 {all -> 0x001d, blocks: (B:10:0x0005, B:12:0x0016, B:15:0x0022, B:17:0x002c, B:21:0x001f), top: B:9:0x0005, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void release(java.lang.String r2, java.nio.channels.FileLock r3, java.io.File r4, java.io.Closeable r5) {
        /*
            org.xutils.common.util.DoubleKeyValueMap<java.lang.String, java.lang.Integer, org.xutils.common.util.ProcessLock> r0 = org.xutils.common.util.ProcessLock.LOCK_MAP
            monitor-enter(r0)
            if (r3 == 0) goto L4e
            int r1 = r3.hashCode()     // Catch: java.lang.Throwable -> L1d
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L1d
            r0.remove(r2, r1)     // Catch: java.lang.Throwable -> L1d
            java.util.concurrent.ConcurrentHashMap r2 = r0.get(r2)     // Catch: java.lang.Throwable -> L1d
            if (r2 == 0) goto L1f
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L1d
            if (r2 == 0) goto L22
            goto L1f
        L1d:
            r2 = move-exception
            goto L39
        L1f:
            org.xutils.common.util.IOUtil.deleteFileOrDir(r4)     // Catch: java.lang.Throwable -> L1d
        L22:
            java.nio.channels.FileChannel r2 = r3.channel()     // Catch: java.lang.Throwable -> L1d
            boolean r2 = r2.isOpen()     // Catch: java.lang.Throwable -> L1d
            if (r2 == 0) goto L2f
            r3.release()     // Catch: java.lang.Throwable -> L1d
        L2f:
            java.nio.channels.FileChannel r2 = r3.channel()     // Catch: java.lang.Throwable -> L37
        L33:
            org.xutils.common.util.IOUtil.closeQuietly(r2)     // Catch: java.lang.Throwable -> L37
            goto L4e
        L37:
            r2 = move-exception
            goto L53
        L39:
            java.lang.String r4 = r2.getMessage()     // Catch: java.lang.Throwable -> L45
            org.xutils.common.util.LogUtil.e(r4, r2)     // Catch: java.lang.Throwable -> L45
            java.nio.channels.FileChannel r2 = r3.channel()     // Catch: java.lang.Throwable -> L37
            goto L33
        L45:
            r2 = move-exception
            java.nio.channels.FileChannel r3 = r3.channel()     // Catch: java.lang.Throwable -> L37
            org.xutils.common.util.IOUtil.closeQuietly(r3)     // Catch: java.lang.Throwable -> L37
            throw r2     // Catch: java.lang.Throwable -> L37
        L4e:
            org.xutils.common.util.IOUtil.closeQuietly(r5)     // Catch: java.lang.Throwable -> L37
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L37
            return
        L53:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L37
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.xutils.common.util.ProcessLock.release(java.lang.String, java.nio.channels.FileLock, java.io.File, java.io.Closeable):void");
    }

    public static ProcessLock tryLock(String str, boolean z, long j) throws InterruptedException {
        long currentTimeMillis = System.currentTimeMillis() + j;
        String customHash = customHash(str);
        ProcessLock processLock = null;
        while (System.currentTimeMillis() < currentTimeMillis && (processLock = tryLockInternal(str, customHash, z)) == null) {
            try {
                Thread.sleep(1L);
            } catch (InterruptedException e) {
                throw e;
            } catch (Throwable unused) {
            }
        }
        return processLock;
    }
}
