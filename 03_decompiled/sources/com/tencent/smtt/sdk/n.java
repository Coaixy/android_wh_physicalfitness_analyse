package com.tencent.smtt.sdk;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class n {

    /* renamed from: a, reason: collision with root package name */
    private static n f10209a;
    private static Context b;

    private n() {
    }

    public static n a(Context context) {
        if (f10209a == null) {
            synchronized (n.class) {
                try {
                    if (f10209a == null) {
                        f10209a = new n();
                    }
                } finally {
                }
            }
        }
        b = context.getApplicationContext();
        return f10209a;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0048 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.Properties e() {
        /*
            r5 = this;
            r0 = 0
            java.io.File r1 = r5.a()     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L34
            java.util.Properties r2 = new java.util.Properties     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L34
            r2.<init>()     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L34
            if (r1 == 0) goto L29
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L24
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L24
            java.io.BufferedInputStream r1 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L24
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L24
            r2.load(r1)     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L1d
            r0 = r1
            goto L29
        L1b:
            r0 = move-exception
            goto L46
        L1d:
            r0 = move-exception
            goto L38
        L1f:
            r1 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
            goto L46
        L24:
            r1 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
            goto L38
        L29:
            if (r0 == 0) goto L33
            r0.close()     // Catch: java.io.IOException -> L2f
            goto L33
        L2f:
            r0 = move-exception
            r0.printStackTrace()
        L33:
            return r2
        L34:
            r1 = move-exception
            r2 = r0
            r0 = r1
            r1 = r2
        L38:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L1b
            if (r1 == 0) goto L45
            r1.close()     // Catch: java.io.IOException -> L41
            goto L45
        L41:
            r0 = move-exception
            r0.printStackTrace()
        L45:
            return r2
        L46:
            if (r1 == 0) goto L50
            r1.close()     // Catch: java.io.IOException -> L4c
            goto L50
        L4c:
            r1 = move-exception
            r1.printStackTrace()
        L50:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.n.e():java.util.Properties");
    }

    public int b() {
        return c("install_core_ver");
    }

    public int c() {
        return b("install_status");
    }

    public int d() {
        return b("incrupdate_status");
    }

    public File a() {
        p.a();
        File file = new File(p.t(b), "tbscoreinstall.txt");
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            }
        }
        return file;
    }

    public int b(String str) {
        Properties e = e();
        if (e == null || e.getProperty(str) == null) {
            return -1;
        }
        return Integer.parseInt(e.getProperty(str));
    }

    public int c(String str) {
        Properties e = e();
        if (e == null || e.getProperty(str) == null) {
            return 0;
        }
        return Integer.parseInt(e.getProperty(str));
    }

    public String d(String str) {
        Properties e = e();
        if (e == null || e.getProperty(str) == null) {
            return null;
        }
        return e.getProperty(str);
    }

    public void a(int i) {
        a("dexopt_retry_num", i);
    }

    public void b(int i) {
        a("unzip_retry_num", i);
    }

    public void c(int i) {
        a("incrupdate_status", i);
    }

    public void d(int i) {
        a("unlzma_status", i);
    }

    public void a(int i, int i2) {
        a("copy_core_ver", i);
        a("copy_status", i2);
    }

    public void b(int i, int i2) {
        a("tpatch_ver", i);
        a("tpatch_status", i2);
    }

    public void c(int i, int i2) {
        a("install_core_ver", i);
        a("install_status", i2);
    }

    public void a(String str) {
        a("install_apk_path", str);
    }

    public void a(String str, int i) {
        a(str, String.valueOf(i));
    }

    public void a(String str, String str2) {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    Properties e = e();
                    if (e != null) {
                        e.setProperty(str, str2);
                        File a2 = a();
                        if (a2 != null) {
                            FileOutputStream fileOutputStream2 = new FileOutputStream(a2);
                            try {
                                e.store(fileOutputStream2, "update " + str + " and status!");
                                fileOutputStream = fileOutputStream2;
                            } catch (Exception e2) {
                                e = e2;
                                fileOutputStream = fileOutputStream2;
                                e.printStackTrace();
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                                return;
                            } catch (Throwable th) {
                                th = th;
                                fileOutputStream = fileOutputStream2;
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (IOException e3) {
                                        e3.printStackTrace();
                                    }
                                }
                                throw th;
                            }
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                }
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e5) {
            e5.printStackTrace();
        }
    }
}
