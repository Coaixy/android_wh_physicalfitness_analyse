package com.igexin.push.g;

import android.content.Context;
import android.os.Build;
import android.util.Base64;
import com.getui.gtc.base.GtcProvider;
import com.getui.gtc.base.util.CommonUtil;
import com.getui.gtc.base.util.io.IOUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.igexin.push.core.ServiceManager;
import com.igexin.sdk.main.SdkInitSwitch;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public static String f6296a = null;
    public static String b = null;
    public static String c = null;
    public static String d = null;
    public static String e = null;
    public static String f = null;
    public static String g = null;
    private static final String h = "FileUtils";
    private static final Object i = new Object();
    private static String j;

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002b, code lost:
    
        if (r1.canRead() == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(java.lang.String r4) {
        /*
            java.lang.String r0 = ""
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L5e
            r1.<init>()     // Catch: java.lang.Exception -> L5e
            java.lang.String r2 = com.igexin.push.g.k.f     // Catch: java.lang.Exception -> L5e
            r1.append(r2)     // Catch: java.lang.Exception -> L5e
            java.lang.String r4 = com.igexin.assist.util.a.a(r4)     // Catch: java.lang.Exception -> L5e
            r1.append(r4)     // Catch: java.lang.Exception -> L5e
            java.lang.String r4 = ".bin"
            r1.append(r4)     // Catch: java.lang.Exception -> L5e
            java.lang.String r4 = r1.toString()     // Catch: java.lang.Exception -> L5e
            java.io.File r1 = new java.io.File     // Catch: java.lang.Exception -> L2e
            r1.<init>(r4)     // Catch: java.lang.Exception -> L2e
            boolean r2 = r1.exists()     // Catch: java.lang.Exception -> L2e
            if (r2 == 0) goto L30
            boolean r1 = r1.canRead()     // Catch: java.lang.Exception -> L2e
            if (r1 != 0) goto L65
            goto L30
        L2e:
            r0 = move-exception
            goto L62
        L30:
            android.content.Context r4 = com.igexin.push.core.e.l     // Catch: java.lang.Exception -> L5e
            android.content.pm.PackageManager r4 = r4.getPackageManager()     // Catch: java.lang.Exception -> L5e
            java.lang.String r1 = "android.permission.WRITE_EXTERNAL_STORAGE"
            android.content.Context r2 = com.igexin.push.core.e.l     // Catch: java.lang.Exception -> L5e
            java.lang.String r2 = r2.getPackageName()     // Catch: java.lang.Exception -> L5e
            int r4 = r4.checkPermission(r1, r2)     // Catch: java.lang.Exception -> L5e
            if (r4 == 0) goto L66
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L5e
            r4.<init>()     // Catch: java.lang.Exception -> L5e
            android.content.Context r1 = com.igexin.push.core.e.l     // Catch: java.lang.Exception -> L5e
            java.io.File r1 = r1.getCacheDir()     // Catch: java.lang.Exception -> L5e
            r4.append(r1)     // Catch: java.lang.Exception -> L5e
            java.lang.String r1 = "/ImgCache/"
            r4.append(r1)     // Catch: java.lang.Exception -> L5e
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Exception -> L5e
            com.igexin.push.g.k.f = r4     // Catch: java.lang.Exception -> L5e
            goto L66
        L5e:
            r4 = move-exception
            r3 = r0
            r0 = r4
            r4 = r3
        L62:
            com.igexin.c.a.c.a.a(r0)
        L65:
            r0 = r4
        L66:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.igexin.push.g.k.a(java.lang.String):java.lang.String");
    }

    public static String b(Context context) {
        return context.getExternalFilesDir("gtpush") + "/log/";
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004f, code lost:
    
        if (r0.equals(com.igexin.push.core.b.m) != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String c() {
        /*
            boolean r0 = p()
            r1 = 0
            r2 = 0
            if (r0 != 0) goto L1e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "FileUtils | read file cid no permission , v-"
            r0.<init>(r3)
            int r3 = android.os.Build.VERSION.SDK_INT
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            com.igexin.c.a.c.a.a(r0, r1)
            return r2
        L1e:
            java.lang.String r0 = com.igexin.push.g.k.b     // Catch: java.lang.Exception -> L2e
            byte[] r0 = b(r0)     // Catch: java.lang.Exception -> L2e
            if (r0 != 0) goto L30
            java.lang.String r0 = "FileUtils | read file cid id = null"
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch: java.lang.Exception -> L2e
            com.igexin.c.a.c.a.a(r0, r3)     // Catch: java.lang.Exception -> L2e
            return r2
        L2e:
            r0 = move-exception
            goto L58
        L30:
            java.lang.String r3 = new java.lang.String     // Catch: java.lang.Exception -> L2e
            java.lang.String r4 = com.igexin.push.core.e.M     // Catch: java.lang.Exception -> L2e
            byte[] r0 = com.igexin.c.a.a.a.a(r0, r4)     // Catch: java.lang.Exception -> L2e
            r3.<init>(r0)     // Catch: java.lang.Exception -> L2e
            java.lang.String r0 = "\\|"
            java.lang.String[] r0 = r3.split(r0)     // Catch: java.lang.Exception -> L2e
            int r3 = r0.length     // Catch: java.lang.Exception -> L2e
            r4 = 2
            if (r3 <= r4) goto L5b
            r0 = r0[r4]     // Catch: java.lang.Exception -> L2e
            if (r0 == 0) goto L52
            java.lang.String r3 = "null"
            boolean r3 = r0.equals(r3)     // Catch: java.lang.Exception -> L54
            if (r3 == 0) goto L52
            goto L5b
        L52:
            r2 = r0
            goto L5b
        L54:
            r2 = move-exception
            r5 = r2
            r2 = r0
            r0 = r5
        L58:
            com.igexin.c.a.c.a.a(r0)
        L5b:
            java.lang.String r0 = java.lang.String.valueOf(r2)
            java.lang.String r3 = "FileUtils|get cid from file cid = "
            java.lang.String r0 = r3.concat(r0)
            java.lang.Object[] r1 = new java.lang.Object[r1]
            com.igexin.c.a.c.a.a(r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.igexin.push.g.k.c():java.lang.String");
    }

    public static String d() {
        String str = null;
        if (!k()) {
            com.igexin.c.a.c.a.a("FileUtils | get device id from file no permission , v-" + Build.VERSION.SDK_INT, new Object[0]);
            return null;
        }
        try {
            com.igexin.c.a.c.a.a("FileUtils|get device id from file : " + c, new Object[0]);
            byte[] b2 = b(c);
            if (b2 == null) {
                com.igexin.c.a.c.a.a(h, "read file device id = null");
                com.igexin.c.a.c.a.a("FileUtils|read file device id = null", new Object[0]);
                return null;
            }
            String str2 = new String(b2, s.b);
            try {
                com.igexin.c.a.c.a.a("FileUtils|read file device id = ".concat(str2), new Object[0]);
                return str2;
            } catch (Exception e2) {
                e = e2;
                str = str2;
                com.igexin.c.a.c.a.a(e);
                com.igexin.c.a.c.a.a("FileUtils|get device id from file : " + e.toString(), new Object[0]);
                return str;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public static long e() {
        byte[] b2;
        long j2 = 0;
        if (!p()) {
            com.igexin.c.a.c.a.a("FileUtils | get session from file no permission , v-" + Build.VERSION.SDK_INT, new Object[0]);
            return 0L;
        }
        try {
            b2 = b(b);
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a(h, e2.toString());
            com.igexin.c.a.c.a.a("FileUtils|" + e2.toString(), new Object[0]);
        }
        if (b2 == null) {
            com.igexin.c.a.c.a.a(h, "read session from file, not exist");
            com.igexin.c.a.c.a.a("FileUtils|read session from file, not exist", new Object[0]);
            return 0L;
        }
        String str = new String(com.igexin.c.a.a.a.a(b2, com.igexin.push.core.e.M));
        String substring = str.contains(com.igexin.push.core.b.m) ? str.substring(7) : str.substring(20);
        int indexOf = substring.indexOf(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        if (indexOf >= 0) {
            substring = substring.substring(0, indexOf);
        }
        long parseLong = Long.parseLong(substring);
        if (parseLong != 0) {
            j2 = parseLong;
        }
        com.igexin.c.a.c.a.a("FileUtils|session : ".concat(String.valueOf(j2)), new Object[0]);
        return j2;
    }

    public static void f() {
        if (com.igexin.push.core.e.H == null) {
            return;
        }
        if (!k()) {
            com.igexin.c.a.c.a.a("FileUtils | save device id to file no permission , v-" + Build.VERSION.SDK_INT, new Object[0]);
            return;
        }
        com.igexin.c.a.c.a.a("FileUtils|save device id to file : " + c, new Object[0]);
        ReentrantReadWriteLock.WriteLock writeLock = new ReentrantReadWriteLock().writeLock();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                if (writeLock.tryLock()) {
                    File file = new File(c);
                    if (!file.exists() && !file.createNewFile()) {
                        com.igexin.c.a.c.a.a("FileUtils|create file : " + file.toString() + " failed !!!", new Object[0]);
                        writeLock.unlock();
                        return;
                    }
                    FileOutputStream fileOutputStream2 = new FileOutputStream(c);
                    try {
                        byte[] bytes = com.igexin.push.core.e.H.getBytes(s.b);
                        new String(bytes, s.b);
                        fileOutputStream2.write(bytes);
                        fileOutputStream = fileOutputStream2;
                    } catch (Exception e2) {
                        e = e2;
                        fileOutputStream = fileOutputStream2;
                        com.igexin.c.a.c.a.a(e);
                        com.igexin.c.a.c.a.a("FileUtils|" + e.toString(), new Object[0]);
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e3) {
                                com.igexin.c.a.c.a.a(e3);
                            }
                        }
                        writeLock.unlock();
                        return;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e4) {
                                com.igexin.c.a.c.a.a(e4);
                            }
                        }
                        writeLock.unlock();
                        throw th;
                    }
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e5) {
                        com.igexin.c.a.c.a.a(e5);
                    }
                }
                writeLock.unlock();
            } catch (Exception e6) {
                e = e6;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void g() {
        byte[] bytes = com.igexin.push.core.e.A.getBytes();
        byte[] bArr = new byte[bytes.length];
        for (int i2 = 0; i2 < bytes.length; i2++) {
            bArr[i2] = (byte) (bytes[i2] ^ com.igexin.push.core.e.ad[i2]);
        }
        com.igexin.push.core.d.d.a().a("c", Base64.encodeToString(bArr, 0));
    }

    public static void h() {
        File[] listFiles;
        File file = new File(f);
        if (file.exists() && (listFiles = file.listFiles(new FileFilter() { // from class: com.igexin.push.g.k.1

            /* renamed from: a, reason: collision with root package name */
            final long f6297a = System.currentTimeMillis();
            final long b = 604800000;

            @Override // java.io.FileFilter
            public final boolean accept(File file2) {
                return this.f6297a - file2.lastModified() >= 604800000;
            }
        })) != null) {
            for (File file2 : listFiles) {
                file2.delete();
            }
        }
    }

    public static void i() {
        File[] listFiles;
        if (k()) {
            File file = new File(GtcProvider.getSdcardPath() + "/Sdk/WebCache/");
            if (file.exists() && (listFiles = file.listFiles(new FileFilter() { // from class: com.igexin.push.g.k.2

                /* renamed from: a, reason: collision with root package name */
                final long f6298a = System.currentTimeMillis();
                final long b = 604800000;

                @Override // java.io.FileFilter
                public final boolean accept(File file2) {
                    return this.f6298a - file2.lastModified() >= 604800000;
                }
            })) != null) {
                for (File file2 : listFiles) {
                    if (file2.exists()) {
                        a(file2);
                    }
                }
            }
        }
    }

    public static void j() {
        if (!k()) {
            com.igexin.c.a.c.a.a("FileUtilsupdateDeviceId no permission , v-" + Build.VERSION.SDK_INT, new Object[0]);
            return;
        }
        String n = n();
        String str = com.igexin.push.core.e.H;
        com.igexin.c.a.c.a.a("FileUtils|read deviceId.db = " + n + "; CoreRuntimeInfo.deviceId = " + com.igexin.push.core.e.H, new Object[0]);
        if (n != null) {
            if (n.equals(com.igexin.push.core.e.H)) {
                return;
            }
            com.igexin.push.core.e.H = n;
            try {
                com.igexin.push.core.e.f.a().a(n);
                return;
            } catch (Throwable th) {
                com.igexin.c.a.c.a.a(th);
                return;
            }
        }
        String str2 = com.igexin.push.core.e.H;
        if (str2 == null) {
            return;
        }
        if (!k()) {
            com.igexin.c.a.c.a.a("FileUtils | saveDeviceIdToNewFile no permission , v-" + Build.VERSION.SDK_INT, new Object[0]);
            return;
        }
        com.igexin.c.a.c.a.a("FileUtils|save deviceId = " + str2 + " to " + j, new Object[0]);
        ReentrantReadWriteLock.WriteLock writeLock = new ReentrantReadWriteLock().writeLock();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                if (writeLock.tryLock()) {
                    File file = new File(j);
                    if (!file.exists() && !file.createNewFile()) {
                        com.igexin.c.a.c.a.a("FileUtils|create file " + file.toString() + " failed", new Object[0]);
                        com.igexin.c.a.b.g.a((Closeable) null);
                        writeLock.unlock();
                        return;
                    }
                    FileOutputStream fileOutputStream2 = new FileOutputStream(j);
                    try {
                        fileOutputStream2.write(com.igexin.c.b.a.b("V1|".concat(String.valueOf(str2)).getBytes(s.b)));
                        fileOutputStream = fileOutputStream2;
                    } catch (Exception e2) {
                        e = e2;
                        fileOutputStream = fileOutputStream2;
                        com.igexin.c.a.c.a.a(e);
                        com.igexin.c.a.c.a.a("FileUtils|" + e.toString(), new Object[0]);
                        com.igexin.c.a.b.g.a(fileOutputStream);
                        writeLock.unlock();
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = fileOutputStream2;
                        com.igexin.c.a.b.g.a(fileOutputStream);
                        writeLock.unlock();
                        throw th;
                    }
                }
                com.igexin.c.a.b.g.a(fileOutputStream);
                writeLock.unlock();
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static boolean k() {
        boolean z;
        boolean z2;
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                return false;
            }
            String[] split = com.igexin.push.config.d.ab.split("\\|");
            boolean z3 = true;
            if (split.length == 2) {
                String binaryString = Integer.toBinaryString(Integer.parseInt(split[0]));
                z2 = binaryString.length() >= 2 && binaryString.charAt(binaryString.length() - 2) == '1';
                if (!"2".equals(split[1]) && (!"1".equals(split[1]) || !CommonUtil.isAppForeground())) {
                    z = false;
                }
                z = true;
            } else {
                z = false;
                z2 = false;
            }
            boolean hasPermission = CommonUtil.hasPermission(com.igexin.push.core.e.l, "android.permission.WRITE_EXTERNAL_STORAGE", false);
            if (!z2 || !z || !hasPermission) {
                z3 = false;
            }
            if (z3) {
                File file = new File("/sdcard/libs");
                if (file.exists() && file.isFile()) {
                    com.igexin.c.a.c.a.a(h, "libs is file not directory, delete libs file +++++");
                    com.igexin.c.a.c.a.a("FileUtils|libs is file not directory, delete libs file ++++", new Object[0]);
                    file.delete();
                }
                if (!file.exists() && !file.mkdir()) {
                    com.igexin.c.a.c.a.a(h, "create libs directory failed ++++++++");
                    com.igexin.c.a.c.a.a("FileUtils|create libs directory failed ++++++", new Object[0]);
                }
            }
            return z3;
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
            return false;
        }
    }

    public static boolean l() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x012c A[Catch: all -> 0x00eb, TryCatch #5 {all -> 0x00eb, blocks: (B:8:0x0038, B:11:0x0044, B:14:0x004b, B:17:0x0052, B:19:0x0055, B:21:0x0059, B:23:0x005f, B:25:0x006b, B:27:0x0077, B:29:0x0083, B:31:0x008f, B:33:0x009b, B:35:0x00b6, B:37:0x00c2, B:49:0x00e4, B:51:0x012c, B:54:0x0145, B:58:0x015a, B:75:0x0174, B:77:0x0179, B:78:0x017c, B:68:0x0121, B:70:0x0126), top: B:7:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0145 A[Catch: all -> 0x00eb, TRY_LEAVE, TryCatch #5 {all -> 0x00eb, blocks: (B:8:0x0038, B:11:0x0044, B:14:0x004b, B:17:0x0052, B:19:0x0055, B:21:0x0059, B:23:0x005f, B:25:0x006b, B:27:0x0077, B:29:0x0083, B:31:0x008f, B:33:0x009b, B:35:0x00b6, B:37:0x00c2, B:49:0x00e4, B:51:0x012c, B:54:0x0145, B:58:0x015a, B:75:0x0174, B:77:0x0179, B:78:0x017c, B:68:0x0121, B:70:0x0126), top: B:7:0x0038 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.util.List<org.json.JSONObject> m() {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.igexin.push.g.k.m():java.util.List");
    }

    private static String n() {
        ByteArrayOutputStream byteArrayOutputStream;
        FileInputStream fileInputStream;
        String str = null;
        str = null;
        str = null;
        str = null;
        FileInputStream fileInputStream2 = null;
        if (!p()) {
            com.igexin.c.a.c.a.a("FileUtils | getDeviceIdFromNewFile no permission , v-" + Build.VERSION.SDK_INT, new Object[0]);
            return null;
        }
        File file = new File(j);
        if (!c(file)) {
            return null;
        }
        if (file.exists()) {
            byte[] bArr = new byte[1024];
            try {
                fileInputStream = new FileInputStream(j);
            } catch (Exception e2) {
                e = e2;
                fileInputStream = null;
                byteArrayOutputStream = null;
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = null;
                com.igexin.c.a.b.g.a(fileInputStream2);
                com.igexin.c.a.b.g.a(byteArrayOutputStream);
                throw th;
            }
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    try {
                        try {
                            int read = fileInputStream.read(bArr);
                            if (read == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, read);
                        } catch (Exception e3) {
                            e = e3;
                            com.igexin.c.a.c.a.a(e);
                            com.igexin.c.a.b.g.a(fileInputStream);
                            com.igexin.c.a.b.g.a(byteArrayOutputStream);
                            return str;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream2 = fileInputStream;
                        com.igexin.c.a.b.g.a(fileInputStream2);
                        com.igexin.c.a.b.g.a(byteArrayOutputStream);
                        throw th;
                    }
                }
                String[] split = new String(com.igexin.c.b.a.c(byteArrayOutputStream.toByteArray()), s.b).split("\\|");
                if (split.length > 1 && com.igexin.push.core.g.e.equals(split[0])) {
                    str = split[1];
                }
            } catch (Exception e4) {
                e = e4;
                byteArrayOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                byteArrayOutputStream = null;
                fileInputStream2 = fileInputStream;
                com.igexin.c.a.b.g.a(fileInputStream2);
                com.igexin.c.a.b.g.a(byteArrayOutputStream);
                throw th;
            }
            com.igexin.c.a.b.g.a(fileInputStream);
            com.igexin.c.a.b.g.a(byteArrayOutputStream);
        }
        return str;
    }

    private static void o() {
        File file = new File("/sdcard/libs");
        if (file.exists() && file.isFile()) {
            com.igexin.c.a.c.a.a(h, "libs is file not directory, delete libs file +++++");
            com.igexin.c.a.c.a.a("FileUtils|libs is file not directory, delete libs file ++++", new Object[0]);
            file.delete();
        }
        if (file.exists() || file.mkdir()) {
            return;
        }
        com.igexin.c.a.c.a.a(h, "create libs directory failed ++++++++");
        com.igexin.c.a.c.a.a("FileUtils|create libs directory failed ++++++", new Object[0]);
    }

    private static boolean p() {
        boolean z;
        boolean z2;
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                return false;
            }
            String[] split = com.igexin.push.config.d.ab.split(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            if (split.length == 2) {
                String binaryString = Integer.toBinaryString(Integer.parseInt(split[0]));
                z2 = binaryString.length() >= 2 && binaryString.charAt(binaryString.length() - 2) == '1';
                if (!"2".equals(split[1]) && (!"1".equals(split[1]) || !CommonUtil.isAppForeground())) {
                    z = false;
                }
                z = true;
            } else {
                z = false;
                z2 = false;
            }
            return z2 && z && CommonUtil.hasPermission(com.igexin.push.core.e.l, "android.permission.READ_EXTERNAL_STORAGE", false);
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
            return false;
        }
    }

    public static void a() {
        try {
            String packageName = com.igexin.push.core.e.l.getPackageName();
            b = "/sdcard/libs/" + packageName + com.umeng.analytics.process.a.d;
            c = "/sdcard/libs/com.igexin.sdk.deviceId.db";
            f6296a = "/sdcard/libs/" + packageName + ".properties";
            d = "/sdcard/libs/" + packageName + ".bin";
            e = com.igexin.push.core.e.l.getFilesDir().getPath() + "/" + packageName + ".properties";
            g = com.igexin.push.core.e.l.getFilesDir().getPath() + "/" + packageName + "-guard.properties";
            StringBuilder sb = new StringBuilder();
            sb.append(com.igexin.push.core.e.l.getCacheDir());
            sb.append("/ImgCache/");
            f = sb.toString();
            j = "/sdcard/libs/com.getui.sdk.deviceId.db";
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
    }

    public static void b() {
        if (!k()) {
            com.igexin.c.a.c.a.a("FileUtils | save session to file no permission , v-" + Build.VERSION.SDK_INT, new Object[0]);
            return;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                File file = new File(b);
                if (!file.exists() && !file.createNewFile()) {
                    com.igexin.c.a.c.a.a("FileUtils | create file : " + file.toString() + " failed !!!", new Object[0]);
                    return;
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream(b);
                try {
                    String str = com.igexin.push.config.c.v + o.c();
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append(com.igexin.push.core.e.z);
                    sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    sb.append(com.igexin.push.core.e.f6143a);
                    sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    sb.append(com.igexin.push.core.e.A);
                    sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    ServiceManager.getInstance();
                    sb.append(ServiceManager.d(com.igexin.push.core.e.l));
                    fileOutputStream2.write(com.igexin.c.a.a.a.b(sb.toString().getBytes(), com.igexin.push.core.e.M));
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e2) {
                        com.igexin.c.a.c.a.a(e2);
                    }
                } catch (Exception e3) {
                    e = e3;
                    fileOutputStream = fileOutputStream2;
                    com.igexin.c.a.c.a.a(e);
                    com.igexin.c.a.c.a.a("FileUtils | " + e.toString(), new Object[0]);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e4) {
                            com.igexin.c.a.c.a.a(e4);
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e5) {
                            com.igexin.c.a.c.a.a(e5);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e6) {
            e = e6;
        }
    }

    private static void c(String str) {
        if (!k()) {
            com.igexin.c.a.c.a.a("FileUtils | saveDeviceIdToNewFile no permission , v-" + Build.VERSION.SDK_INT, new Object[0]);
            return;
        }
        com.igexin.c.a.c.a.a("FileUtils|save deviceId = " + str + " to " + j, new Object[0]);
        ReentrantReadWriteLock.WriteLock writeLock = new ReentrantReadWriteLock().writeLock();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                if (writeLock.tryLock()) {
                    File file = new File(j);
                    if (!file.exists() && !file.createNewFile()) {
                        com.igexin.c.a.c.a.a("FileUtils|create file " + file.toString() + " failed", new Object[0]);
                        com.igexin.c.a.b.g.a((Closeable) null);
                        writeLock.unlock();
                        return;
                    }
                    FileOutputStream fileOutputStream2 = new FileOutputStream(j);
                    try {
                        fileOutputStream2.write(com.igexin.c.b.a.b("V1|".concat(String.valueOf(str)).getBytes(s.b)));
                        fileOutputStream = fileOutputStream2;
                    } catch (Exception e2) {
                        e = e2;
                        fileOutputStream = fileOutputStream2;
                        com.igexin.c.a.c.a.a(e);
                        com.igexin.c.a.c.a.a("FileUtils|" + e.toString(), new Object[0]);
                        com.igexin.c.a.b.g.a(fileOutputStream);
                        writeLock.unlock();
                        return;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        com.igexin.c.a.b.g.a(fileOutputStream);
                        writeLock.unlock();
                        throw th;
                    }
                }
                com.igexin.c.a.b.g.a(fileOutputStream);
                writeLock.unlock();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    private static void d(String str) {
        try {
            com.igexin.push.core.e.f.a().a(str);
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
    }

    private static void a(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                while (file2.exists()) {
                    if (file2.isFile()) {
                        file2.delete();
                    } else if (!file2.delete()) {
                        a(file2);
                    }
                }
            }
        }
        file.delete();
    }

    private static boolean b(File file) {
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
            return file.canWrite();
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
            return false;
        }
    }

    private static boolean c(File file) {
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
            return file.canRead();
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
            return false;
        }
    }

    public static void a(byte[] bArr, String str) {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                if (!str.startsWith("/sdcard/libs") || k()) {
                    File file = new File(str);
                    if (b(file)) {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file, false);
                        try {
                            fileOutputStream2.write(bArr);
                            try {
                                fileOutputStream2.close();
                            } catch (Exception e2) {
                                com.igexin.c.a.c.a.a(e2);
                            }
                        } catch (Exception e3) {
                            e = e3;
                            fileOutputStream = fileOutputStream2;
                            com.igexin.c.a.c.a.a(e);
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (Exception e4) {
                                    com.igexin.c.a.c.a.a(e4);
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream = fileOutputStream2;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (Exception e5) {
                                    com.igexin.c.a.c.a.a(e5);
                                }
                            }
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e6) {
            e = e6;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.io.Closeable] */
    private static byte[] b(String str) {
        ?? r6;
        ByteArrayOutputStream byteArrayOutputStream;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        byte[] bArr = null;
        if (!new File(str).exists()) {
            com.igexin.c.a.c.a.a(h, "get data from file = " + str + " file not exist ######");
            com.igexin.c.a.c.a.a("FileUtils|get data from file = " + str + " file not exist ######", new Object[0]);
            return null;
        }
        if (!c(new File(str))) {
            return null;
        }
        byte[] bArr2 = new byte[1024];
        try {
            try {
                fileInputStream = new FileInputStream(str);
            } catch (Throwable th) {
                th = th;
            }
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    try {
                        int read = fileInputStream.read(bArr2);
                        if (read == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr2, 0, read);
                    } catch (Exception e2) {
                        e = e2;
                        com.igexin.c.a.c.a.a(e);
                        com.igexin.c.a.c.a.a("FileUtils|" + e.toString(), new Object[0]);
                        IOUtils.safeClose(fileInputStream);
                        IOUtils.safeClose(byteArrayOutputStream);
                        return bArr;
                    }
                }
                bArr = byteArrayOutputStream.toByteArray();
            } catch (Exception e3) {
                e = e3;
                byteArrayOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                str = null;
                fileInputStream2 = fileInputStream;
                r6 = str;
                IOUtils.safeClose(fileInputStream2);
                IOUtils.safeClose(r6);
                throw th;
            }
        } catch (Exception e4) {
            e = e4;
            byteArrayOutputStream = null;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            r6 = 0;
            IOUtils.safeClose(fileInputStream2);
            IOUtils.safeClose(r6);
            throw th;
        }
        IOUtils.safeClose(fileInputStream);
        IOUtils.safeClose(byteArrayOutputStream);
        return bArr;
    }

    public static boolean a(Context context) {
        return (new File(context.getFilesDir().getAbsolutePath(), com.igexin.push.core.d.d.f6132a).exists() || new SdkInitSwitch(context).isSwitchOn()) ? false : true;
    }
}
