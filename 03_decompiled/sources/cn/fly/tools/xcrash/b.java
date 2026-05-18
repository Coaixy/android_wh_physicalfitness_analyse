package cn.fly.tools.xcrash;

import com.huawei.hms.framework.common.BundleUtil;
import java.io.File;
import java.io.FilenameFilter;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
class b {
    private static final b l = new b();

    /* renamed from: a, reason: collision with root package name */
    private String f1567a = "placeholder";
    private String b = ".clean.xcrash";
    private String c = ".dirty.xcrash";
    private String d = null;
    private int e = 0;
    private int f = 0;
    private int g = 1;
    private int h = 0;
    private int i = 0;
    private int j = 0;
    private AtomicInteger k = new AtomicInteger();

    private b() {
    }

    public static b a() {
        return l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (e.a(this.d)) {
            File file = new File(this.d);
            try {
                b(file);
            } catch (Exception e) {
                XCrash.getLogger().b("NCRASH", "FileManager doMaintainTombstone failed", e);
            }
            try {
                c(file);
            } catch (Exception e2) {
                XCrash.getLogger().b("NCRASH", "FileManager doMaintainPlaceholder failed", e2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00aa A[Catch: Exception -> 0x00ad, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x00ad, blocks: (B:38:0x00aa, B:54:0x0097), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean d(java.io.File r17) {
        /*
            r16 = this;
            r1 = r16
            r0 = 1024(0x400, float:1.435E-42)
            r2 = 0
            r3 = 0
            byte[] r4 = new byte[r0]     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2d
            java.util.Arrays.fill(r4, r3)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2d
            int r5 = r1.i     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2d
            long r5 = (long) r5     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2d
            long r7 = r17.length()     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2d
            int r9 = r1.i     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2d
            int r9 = r9 * r0
            long r9 = (long) r9     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2d
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            r9 = 0
            r11 = 1024(0x400, double:5.06E-321)
            if (r0 <= 0) goto L32
            long r5 = r7 / r11
            long r13 = r7 % r11
            int r0 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r0 == 0) goto L32
            r13 = 1
            long r5 = r5 + r13
            goto L32
        L2a:
            r0 = move-exception
            goto Lb3
        L2d:
            r0 = move-exception
            r4 = r17
            goto L9d
        L32:
            java.io.FileOutputStream r13 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2d
            java.io.File r0 = r17.getAbsoluteFile()     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2d
            r13.<init>(r0, r3)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2d
            r0 = r3
        L3c:
            long r14 = (long) r0
            int r2 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r2 >= 0) goto L61
            int r0 = r0 + 1
            long r14 = (long) r0
            int r2 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r2 != 0) goto L5d
            long r14 = r7 % r11
            int r2 = (r14 > r9 ? 1 : (r14 == r9 ? 0 : -1))
            if (r2 == 0) goto L5d
            long r14 = r7 % r11
            int r2 = (int) r14     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L58
            r13.write(r4, r3, r2)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L58
            goto L3c
        L55:
            r0 = move-exception
            r2 = r13
            goto Lb3
        L58:
            r0 = move-exception
            r4 = r17
        L5b:
            r2 = r13
            goto L9d
        L5d:
            r13.write(r4)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L58
            goto L3c
        L61:
            r13.flush()     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L58
            java.util.Locale r0 = java.util.Locale.US     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L58
            java.lang.String r2 = "%s/%s_%020d%s"
            java.lang.String r4 = r1.d     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L58
            java.lang.String r5 = r1.f1567a     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L58
            java.util.Date r6 = new java.util.Date     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L58
            r6.<init>()     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L58
            long r6 = r6.getTime()     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L58
            r8 = 1000(0x3e8, double:4.94E-321)
            long r6 = r6 * r8
            int r8 = r16.d()     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L58
            long r8 = (long) r8     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L58
            long r6 = r6 + r8
            java.lang.Long r6 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L58
            java.lang.String r7 = r1.b     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L58
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r5, r6, r7}     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L58
            java.lang.String r0 = java.lang.String.format(r0, r2, r4)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L58
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L58
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L58
            r4 = r17
            boolean r3 = r4.renameTo(r2)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L9b
            r13.close()     // Catch: java.lang.Exception -> Lad
            goto Lad
        L9b:
            r0 = move-exception
            goto L5b
        L9d:
            cn.fly.tools.xcrash.a r5 = cn.fly.tools.xcrash.XCrash.getLogger()     // Catch: java.lang.Throwable -> L2a
            java.lang.String r6 = "NCRASH"
            java.lang.String r7 = "FileManager cleanTheDirtyFile failed"
            r5.b(r6, r7, r0)     // Catch: java.lang.Throwable -> L2a
            if (r2 == 0) goto Lad
            r2.close()     // Catch: java.lang.Exception -> Lad
        Lad:
            if (r3 != 0) goto Lb2
            r17.delete()     // Catch: java.lang.Exception -> Lb2
        Lb2:
            return r3
        Lb3:
            if (r2 == 0) goto Lb8
            r2.close()     // Catch: java.lang.Exception -> Lb8
        Lb8:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.tools.xcrash.b.d(java.io.File):boolean");
    }

    public void b() {
        int i;
        if (this.d == null || (i = this.j) < 0) {
            return;
        }
        try {
            if (i == 0) {
                new Thread(new Runnable() { // from class: cn.fly.tools.xcrash.b.1
                    @Override // java.lang.Runnable
                    public void run() {
                        b.this.c();
                    }
                }, "xcrash_file_mgr").start();
            } else {
                new Timer("xcrash_file_mgr").schedule(new TimerTask() { // from class: cn.fly.tools.xcrash.b.2
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        b.this.c();
                    }
                }, this.j);
            }
        } catch (Exception e) {
            XCrash.getLogger().b("NCRASH", "FileManager maintain start failed", e);
        }
    }

    public void a(String str, int i, int i2, int i3, int i4, int i5) {
        File[] listFiles;
        this.d = str;
        this.e = i;
        this.f = i2;
        this.h = i3;
        this.i = i4;
        this.j = i5;
        try {
            File file = new File(str);
            if (file.exists() && file.isDirectory() && (listFiles = file.listFiles()) != null) {
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                for (File file2 : listFiles) {
                    if (file2.isFile()) {
                        String name = file2.getName();
                        if (!name.startsWith("tombstone_")) {
                            if (name.startsWith(this.f1567a + BundleUtil.UNDERLINE_TAG)) {
                                if (name.endsWith(this.b)) {
                                    i9++;
                                } else if (name.endsWith(this.c)) {
                                    i10++;
                                }
                            }
                        } else if (name.endsWith(".java.xcrash")) {
                            i6++;
                        } else if (name.endsWith(".native.xcrash")) {
                            i7++;
                        } else if (!name.endsWith(".anr.xcrash") && name.endsWith(".trace.xcrash")) {
                            i8++;
                        }
                    }
                }
                int i11 = this.e;
                if (i6 <= i11 && i7 <= this.f && i8 <= this.g && i9 == this.h && i10 == 0) {
                    this.j = -1;
                    return;
                }
                if (i6 <= i11 + 10) {
                    int i12 = this.f;
                    if (i7 <= i12 + 10) {
                        int i13 = this.g;
                        if (i8 <= i13 + 10) {
                            int i14 = this.h;
                            if (i9 <= i14 + 10 && i10 <= 10) {
                                if (i6 > i11 || i7 > i12 || i8 > i13 || i9 > i14 || i10 > 0) {
                                    this.j = 0;
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
                c();
                this.j = -1;
            }
        } catch (Exception e) {
            XCrash.getLogger().b("NCRASH", "FileManager init failed", e);
        }
    }

    private void b(File file) {
        a(file, ".native.xcrash", this.f);
        a(file, ".java.xcrash", this.e);
        a(file, ".trace.xcrash", this.g);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007e A[EDGE_INSN: B:19:0x007e->B:20:0x007e BREAK  A[LOOP:0: B:9:0x001f->B:37:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[LOOP:0: B:9:0x001f->B:37:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void c(java.io.File r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            cn.fly.tools.xcrash.b$6 r2 = new cn.fly.tools.xcrash.b$6
            r2.<init>()
            java.io.File[] r2 = r1.listFiles(r2)
            if (r2 != 0) goto L10
            return
        L10:
            cn.fly.tools.xcrash.b$7 r3 = new cn.fly.tools.xcrash.b$7
            r3.<init>()
            java.io.File[] r3 = r1.listFiles(r3)
            if (r3 != 0) goto L1c
            return
        L1c:
            int r4 = r2.length
            int r5 = r3.length
            r7 = 0
        L1f:
            int r8 = r0.h
            if (r4 >= r8) goto L7c
            if (r5 <= 0) goto L36
            int r8 = r5 + (-1)
            r8 = r3[r8]
            boolean r8 = r0.d(r8)
            if (r8 == 0) goto L31
            int r4 = r4 + 1
        L31:
            int r5 = r5 + (-1)
        L33:
            r17 = r7
            goto L73
        L36:
            java.io.File r8 = new java.io.File     // Catch: java.lang.Exception -> L33
            java.util.Locale r9 = java.util.Locale.US     // Catch: java.lang.Exception -> L33
            java.lang.String r10 = "%s/%s_%020d%s"
            java.lang.String r11 = r0.d     // Catch: java.lang.Exception -> L33
            java.lang.String r12 = r0.f1567a     // Catch: java.lang.Exception -> L33
            java.util.Date r13 = new java.util.Date     // Catch: java.lang.Exception -> L33
            r13.<init>()     // Catch: java.lang.Exception -> L33
            long r13 = r13.getTime()     // Catch: java.lang.Exception -> L33
            r15 = 1000(0x3e8, double:4.94E-321)
            long r13 = r13 * r15
            int r15 = r18.d()     // Catch: java.lang.Exception -> L33
            r17 = r7
            long r6 = (long) r15
            long r13 = r13 + r6
            java.lang.Long r6 = java.lang.Long.valueOf(r13)     // Catch: java.lang.Exception -> L73
            java.lang.String r7 = r0.c     // Catch: java.lang.Exception -> L73
            java.lang.Object[] r6 = new java.lang.Object[]{r11, r12, r6, r7}     // Catch: java.lang.Exception -> L73
            java.lang.String r6 = java.lang.String.format(r9, r10, r6)     // Catch: java.lang.Exception -> L73
            r8.<init>(r6)     // Catch: java.lang.Exception -> L73
            boolean r6 = r8.createNewFile()     // Catch: java.lang.Exception -> L73
            if (r6 == 0) goto L73
            boolean r6 = r0.d(r8)     // Catch: java.lang.Exception -> L73
            if (r6 == 0) goto L73
            int r4 = r4 + 1
        L73:
            int r7 = r17 + 1
            int r6 = r0.h
            int r6 = r6 * 2
            if (r7 <= r6) goto L1f
            goto L7e
        L7c:
            r17 = r7
        L7e:
            if (r7 <= 0) goto L92
            cn.fly.tools.xcrash.b$8 r2 = new cn.fly.tools.xcrash.b$8
            r2.<init>()
            java.io.File[] r2 = r1.listFiles(r2)
            cn.fly.tools.xcrash.b$9 r3 = new cn.fly.tools.xcrash.b$9
            r3.<init>()
            java.io.File[] r3 = r1.listFiles(r3)
        L92:
            if (r2 == 0) goto La8
            int r1 = r2.length
            int r4 = r0.h
            if (r1 <= r4) goto La8
            r1 = 0
        L9a:
            int r4 = r2.length
            int r5 = r0.h
            int r4 = r4 - r5
            if (r1 >= r4) goto La8
            r4 = r2[r1]
            r4.delete()
            int r1 = r1 + 1
            goto L9a
        La8:
            if (r3 == 0) goto Lb6
            int r1 = r3.length
            r6 = 0
        Lac:
            if (r6 >= r1) goto Lb6
            r2 = r3[r6]
            r2.delete()
            int r6 = r6 + 1
            goto Lac
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.tools.xcrash.b.c(java.io.File):void");
    }

    private int d() {
        int incrementAndGet = this.k.incrementAndGet();
        if (incrementAndGet >= 999) {
            this.k.set(0);
        }
        return incrementAndGet;
    }

    public boolean a(String str, String str2) {
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                randomAccessFile = new RandomAccessFile(str, "rws");
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            long j = 0;
            if (randomAccessFile.length() > 0) {
                MappedByteBuffer map = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, randomAccessFile.length());
                long length = randomAccessFile.length();
                while (length > 0 && map.get(((int) length) - 1) == 0) {
                    length--;
                }
                j = length;
            }
            randomAccessFile.seek(j);
            randomAccessFile.write(str2.getBytes("UTF-8"));
            try {
                randomAccessFile.close();
            } catch (Exception unused) {
            }
            return true;
        } catch (Exception e2) {
            e = e2;
            randomAccessFile2 = randomAccessFile;
            XCrash.getLogger().b("NCRASH", "FileManager appendText failed", e);
            if (randomAccessFile2 == null) {
                return false;
            }
            try {
                randomAccessFile2.close();
                return false;
            } catch (Exception unused2) {
                return false;
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile2 = randomAccessFile;
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.close();
                } catch (Exception unused3) {
                }
            }
            throw th;
        }
    }

    public boolean a(File file) {
        if (file == null) {
            return false;
        }
        if (this.d != null && this.h > 0) {
            try {
                File[] listFiles = new File(this.d).listFiles(new FilenameFilter() { // from class: cn.fly.tools.xcrash.b.3
                    @Override // java.io.FilenameFilter
                    public boolean accept(File file2, String str) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(b.this.f1567a);
                        sb.append(BundleUtil.UNDERLINE_TAG);
                        return str.startsWith(sb.toString()) && str.endsWith(b.this.b);
                    }
                });
                if (listFiles != null && listFiles.length >= this.h) {
                    try {
                        return file.delete();
                    } catch (Exception unused) {
                        return false;
                    }
                }
                File file2 = new File(String.format(Locale.US, "%s/%s_%020d%s", this.d, this.f1567a, Long.valueOf((new Date().getTime() * 1000) + d()), this.c));
                if (!file.renameTo(file2)) {
                    try {
                        return file.delete();
                    } catch (Exception unused2) {
                        return false;
                    }
                }
                return d(file2);
            } catch (Exception e) {
                XCrash.getLogger().b("NCRASH", "FileManager recycleLogFile failed", e);
                try {
                    return file.delete();
                } catch (Exception unused3) {
                    return false;
                }
            }
        }
        try {
            return file.delete();
        } catch (Exception unused4) {
            return false;
        }
    }

    private boolean a(File file, final String str, int i) {
        File[] listFiles = file.listFiles(new FilenameFilter() { // from class: cn.fly.tools.xcrash.b.4
            @Override // java.io.FilenameFilter
            public boolean accept(File file2, String str2) {
                return str2.startsWith("tombstone_") && str2.endsWith(str);
            }
        });
        boolean z = true;
        if (listFiles != null && listFiles.length > i) {
            if (i > 0) {
                Arrays.sort(listFiles, new Comparator<File>() { // from class: cn.fly.tools.xcrash.b.5
                    @Override // java.util.Comparator
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public int compare(File file2, File file3) {
                        return file2.getName().compareTo(file3.getName());
                    }
                });
            }
            for (int i2 = 0; i2 < listFiles.length - i; i2++) {
                if (!a(listFiles[i2])) {
                    z = false;
                }
            }
        }
        return z;
    }
}
