package com.oplus.log.core;

import android.os.StatFs;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class h extends Thread {

    /* renamed from: a, reason: collision with root package name */
    i f7138a;
    private boolean f;
    private File g;
    private boolean h;
    private long i;
    private f j;
    private ConcurrentLinkedQueue<e> k;
    private String l;
    private String m;
    private String n;
    private long o;
    private long p;
    private long q;
    private String r;
    private String s;
    private int t;
    private ExecutorService v;
    private final Object b = new Object();
    private final Object c = new Object();
    private volatile boolean e = true;
    private ConcurrentLinkedQueue<e> u = new ConcurrentLinkedQueue<>();
    private final a d = new a();
    private final com.oplus.log.c.a w = new com.oplus.log.c.a();

    public h(ConcurrentLinkedQueue<e> concurrentLinkedQueue, String str, String str2, long j, long j2, long j3, String str3, String str4, String str5) {
        this.k = concurrentLinkedQueue;
        this.l = str;
        this.m = str2;
        this.n = str5;
        this.o = j;
        this.p = j2;
        this.q = j3;
        this.r = str3;
        this.s = str4;
    }

    private boolean c() {
        try {
            StatFs statFs = new StatFs(this.m);
            return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize()) > this.q;
        } catch (IllegalArgumentException e) {
            if (!com.oplus.log.b.c()) {
                return false;
            }
            e.printStackTrace();
            return false;
        }
    }

    public final void b() {
        boolean z = b.b;
        f fVar = this.j;
        if (fVar != null) {
            fVar.logan_flush();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x0054, code lost:
    
        if (r3.f7135a == com.oplus.log.core.e.a.c) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a A[Catch: all -> 0x0023, InterruptedException -> 0x0026, Merged into TryCatch #1 {all -> 0x0023, InterruptedException -> 0x0026, blocks: (B:8:0x000b, B:11:0x000e, B:13:0x0018, B:14:0x027b, B:16:0x0029, B:18:0x002d, B:20:0x0031, B:22:0x0035, B:25:0x0056, B:27:0x005a, B:28:0x0080, B:30:0x0086, B:32:0x008e, B:33:0x0097, B:35:0x00a8, B:37:0x00b4, B:39:0x00c1, B:42:0x013e, B:44:0x014c, B:45:0x0158, B:47:0x015c, B:49:0x0160, B:50:0x016c, B:51:0x00d0, B:53:0x00ee, B:55:0x00f9, B:56:0x00fe, B:58:0x010c, B:59:0x0124, B:61:0x0180, B:63:0x0186, B:64:0x0188, B:100:0x0260, B:104:0x0261, B:106:0x0265, B:108:0x026c, B:109:0x003c, B:111:0x0042, B:113:0x0046, B:116:0x0050, B:120:0x0270, B:122:0x0276, B:123:0x0279), top: B:7:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0086 A[Catch: all -> 0x0023, InterruptedException -> 0x0026, Merged into TryCatch #1 {all -> 0x0023, InterruptedException -> 0x0026, blocks: (B:8:0x000b, B:11:0x000e, B:13:0x0018, B:14:0x027b, B:16:0x0029, B:18:0x002d, B:20:0x0031, B:22:0x0035, B:25:0x0056, B:27:0x005a, B:28:0x0080, B:30:0x0086, B:32:0x008e, B:33:0x0097, B:35:0x00a8, B:37:0x00b4, B:39:0x00c1, B:42:0x013e, B:44:0x014c, B:45:0x0158, B:47:0x015c, B:49:0x0160, B:50:0x016c, B:51:0x00d0, B:53:0x00ee, B:55:0x00f9, B:56:0x00fe, B:58:0x010c, B:59:0x0124, B:61:0x0180, B:63:0x0186, B:64:0x0188, B:100:0x0260, B:104:0x0261, B:106:0x0265, B:108:0x026c, B:109:0x003c, B:111:0x0042, B:113:0x0046, B:116:0x0050, B:120:0x0270, B:122:0x0276, B:123:0x0279), top: B:7:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x017e  */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 641
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.log.core.h.run():void");
    }

    public final void a() {
        if (this.f) {
            return;
        }
        synchronized (this.b) {
            this.b.notify();
        }
    }

    private void a(long j) {
        File[] listFiles;
        File file = new File(this.m);
        if (!file.isDirectory() || (listFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : listFiles) {
            if (file2 != null) {
                try {
                    if (file2.lastModified() <= j) {
                        file2.delete();
                    }
                } catch (Exception e) {
                    if (com.oplus.log.b.c()) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.FileOutputStream] */
    private static boolean a(String str, String str2) {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(new File((String) str));
                try {
                    str = new FileOutputStream(new File(str2));
                } catch (FileNotFoundException e) {
                    e = e;
                    str = 0;
                } catch (IOException e2) {
                    e = e2;
                    str = 0;
                } catch (Throwable th) {
                    th = th;
                    str = 0;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read >= 0) {
                        str.write(bArr, 0, read);
                        str.flush();
                    } else {
                        try {
                            break;
                        } catch (Exception e3) {
                            if (com.oplus.log.b.c()) {
                                e3.printStackTrace();
                            }
                        }
                    }
                }
                fileInputStream.close();
                try {
                    str.close();
                } catch (Exception e4) {
                    if (com.oplus.log.b.c()) {
                        e4.printStackTrace();
                    }
                }
                return true;
            } catch (FileNotFoundException e5) {
                e = e5;
                fileInputStream2 = fileInputStream;
                fileOutputStream2 = str;
                if (com.oplus.log.b.c()) {
                    e.printStackTrace();
                }
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (Exception e6) {
                        if (com.oplus.log.b.c()) {
                            e6.printStackTrace();
                        }
                    }
                }
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                        return false;
                    } catch (Exception e7) {
                        e = e7;
                        if (!com.oplus.log.b.c()) {
                            return false;
                        }
                        e.printStackTrace();
                        return false;
                    }
                }
                return false;
            } catch (IOException e8) {
                e = e8;
                fileInputStream2 = fileInputStream;
                fileOutputStream = str;
                if (com.oplus.log.b.c()) {
                    e.printStackTrace();
                }
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (Exception e9) {
                        if (com.oplus.log.b.c()) {
                            e9.printStackTrace();
                        }
                    }
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                        return false;
                    } catch (Exception e10) {
                        e = e10;
                        if (!com.oplus.log.b.c()) {
                            return false;
                        }
                        e.printStackTrace();
                        return false;
                    }
                }
                return false;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream2 = fileInputStream;
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (Exception e11) {
                        if (com.oplus.log.b.c()) {
                            e11.printStackTrace();
                        }
                    }
                }
                if (str != 0) {
                    try {
                        str.close();
                    } catch (Exception e12) {
                        if (com.oplus.log.b.c()) {
                            e12.printStackTrace();
                        }
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException e13) {
            e = e13;
            fileOutputStream2 = null;
        } catch (IOException e14) {
            e = e14;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            str = 0;
        }
    }
}
