package com.tencent.smtt.utils;

import android.os.Handler;
import android.os.HandlerThread;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class l implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public static String f10283a = "TBSFileLock";
    private static Object f = new Object();
    private static Object g = new Object();
    private static HashMap<l, Object> h;
    private static Handler i;
    File b;
    RandomAccessFile c = null;
    FileLock d = null;
    long e = 0;

    public l(File file, String str) {
        this.b = null;
        this.b = new File(file, com.alibaba.idst.nui.FileUtil.FILE_EXTENSION_SEPARATOR + str + ".lock");
    }

    public Handler a() {
        if (i == null) {
            synchronized (l.class) {
                try {
                    if (i == null) {
                        HandlerThread handlerThread = new HandlerThread("QBFileLock.Thread");
                        handlerThread.start();
                        i = new Handler(handlerThread.getLooper());
                    }
                } finally {
                }
            }
        }
        return i;
    }

    public synchronized void b() {
        FileChannel channel;
        try {
            this.c = new RandomAccessFile(this.b, "rw");
        } catch (Exception e) {
            e.printStackTrace();
        }
        RandomAccessFile randomAccessFile = this.c;
        if (randomAccessFile != null && (channel = randomAccessFile.getChannel()) != null) {
            if (this.e > 0) {
                a().postDelayed(this, this.e);
            }
            long currentTimeMillis = System.currentTimeMillis();
            FileLock fileLock = null;
            do {
                try {
                    fileLock = channel.lock();
                    if (fileLock != null) {
                        break;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException e3) {
                    e3.printStackTrace();
                }
            } while (Math.abs(System.currentTimeMillis() - currentTimeMillis) < 1000);
            this.d = fileLock;
            StringBuilder sb = new StringBuilder();
            sb.append(">>> lock [");
            sb.append(this.b.getName());
            sb.append("] cost: ");
            sb.append(System.currentTimeMillis() - currentTimeMillis);
        }
        if (this.d != null) {
            c();
        }
    }

    public void c() {
        synchronized (g) {
            try {
                if (h == null) {
                    h = new HashMap<>();
                }
                h.put(this, f);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d() {
        synchronized (g) {
            try {
                HashMap<l, Object> hashMap = h;
                if (hashMap == null) {
                    return;
                }
                hashMap.remove(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e() {
        a(true);
    }

    @Override // java.lang.Runnable
    public void run() {
        e();
    }

    public synchronized void a(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(">>> release lock: ");
        sb.append(this.b.getName());
        FileLock fileLock = this.d;
        if (fileLock != null) {
            try {
                fileLock.release();
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.d = null;
        }
        RandomAccessFile randomAccessFile = this.c;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.c = null;
        }
        Handler handler = i;
        if (handler != null && this.e > 0) {
            handler.removeCallbacks(this);
        }
        if (z) {
            d();
        }
    }
}
