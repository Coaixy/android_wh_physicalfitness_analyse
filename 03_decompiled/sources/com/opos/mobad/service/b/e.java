package com.opos.mobad.service.b;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.util.zip.ZipInputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e {
    public static int a(Context context, String str, com.opos.mobad.service.i.a<String> aVar) {
        String str2;
        if (context == null || TextUtils.isEmpty(str)) {
            str2 = "prepare failed!zipPath or destPath is empty!";
        } else {
            if (new File(str).exists()) {
                File a2 = f.a(context, str);
                if (a2 == null) {
                    com.opos.cmn.an.f.a.b("Dynamic-ZipTool", "prepare but null dirFile!");
                    return 2;
                }
                String absolutePath = a2.getAbsolutePath();
                com.opos.cmn.an.f.a.c("Dynamic-ZipTool", "destPath:" + absolutePath);
                int i = 0;
                if (!a2.exists()) {
                    a2.mkdirs();
                } else if (!a(a2)) {
                    return 0;
                }
                long currentTimeMillis = System.currentTimeMillis();
                boolean a3 = a(str, absolutePath);
                com.opos.cmn.an.f.a.c("Dynamic-ZipTool", "unzipFile result:" + a3);
                if (a3) {
                    if (aVar != null) {
                        aVar.a(absolutePath);
                    }
                    if (a(a2)) {
                        a(absolutePath);
                        i = 4;
                    }
                } else {
                    a(absolutePath);
                    i = 3;
                }
                int i2 = i;
                com.opos.cmn.an.f.a.b("Dynamic-ZipTool", "prepare result:", Boolean.valueOf(a3), "zipPath =", str, ",destPath:", absolutePath, ",costTime", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                return i2;
            }
            str2 = "prepare failed!zipPath not exist";
        }
        com.opos.cmn.an.f.a.d("Dynamic-ZipTool", str2);
        return 1;
    }

    private static void c(final File file) {
        com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.service.b.e.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    e.d(file);
                    com.opos.cmn.an.f.a.b("Dynamic-ZipTool", "clear succ");
                } catch (Exception e) {
                    com.opos.cmn.an.f.a.b("", "clear temp fail", e);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return;
        }
        File[] listFiles = file.listFiles();
        if (listFiles.length > 0) {
            for (File file2 : listFiles) {
                d(file2);
            }
        }
        file.delete();
    }

    public static void a(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                File file2 = new File(str + "_dirty");
                if (file2.exists()) {
                    com.opos.cmn.an.f.a.b("Dynamic-ZipTool", "rn but exists");
                    d(file2);
                }
                if (file.renameTo(file2)) {
                    c(file2);
                } else {
                    com.opos.cmn.an.f.a.b("Dynamic-ZipTool", "rn fail");
                }
            }
        } catch (Throwable th) {
            com.opos.cmn.an.f.a.b("Dynamic-ZipTool", "clear temp fail", th);
        }
    }

    public static boolean a(File file) {
        if (file == null || !file.isDirectory()) {
            return false;
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null && listFiles.length > 0) {
            for (File file2 : listFiles) {
                if (!a(file2)) {
                    return false;
                }
            }
            com.opos.cmn.an.f.a.b("Dynamic-ZipTool", "is dir empty " + file.getAbsolutePath());
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(java.lang.String r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "unzipFile"
            boolean r1 = com.opos.cmn.an.d.a.a(r6)
            if (r1 != 0) goto Lac
            boolean r1 = com.opos.cmn.an.d.a.a(r7)
            if (r1 != 0) goto Lac
            java.io.File r1 = new java.io.File
            r1.<init>(r6)
            boolean r6 = r1.exists()
            java.lang.String r2 = "Dynamic-ZipTool"
            if (r6 == 0) goto L93
            r6 = 0
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L73 java.lang.Exception -> L77
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L73 java.lang.Exception -> L77
            java.util.zip.CheckedInputStream r1 = new java.util.zip.CheckedInputStream     // Catch: java.lang.Throwable -> L65
            java.util.zip.CRC32 r4 = new java.util.zip.CRC32     // Catch: java.lang.Throwable -> L65
            r4.<init>()     // Catch: java.lang.Throwable -> L65
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L65
            java.lang.String r4 = "gbk"
            java.nio.charset.Charset r4 = java.nio.charset.Charset.forName(r4)     // Catch: java.lang.Throwable -> L57
            java.util.zip.ZipInputStream r5 = new java.util.zip.ZipInputStream     // Catch: java.lang.Throwable -> L57
            r5.<init>(r1, r4)     // Catch: java.lang.Throwable -> L57
            java.io.File r6 = new java.io.File     // Catch: java.lang.Throwable -> L55
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L55
            boolean r6 = a(r5, r6)     // Catch: java.lang.Throwable -> L55
            r1.close()     // Catch: java.lang.Throwable -> L53
            r3.close()     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L51
            r5.close()     // Catch: java.lang.Exception -> L4a
            goto L4e
        L4a:
            r7 = move-exception
            com.opos.cmn.an.f.a.d(r2, r0, r7)
        L4e:
            return r6
        L4f:
            r6 = move-exception
            goto L88
        L51:
            r6 = move-exception
            goto L7a
        L53:
            r6 = move-exception
            goto L68
        L55:
            r6 = move-exception
            goto L5a
        L57:
            r7 = move-exception
            r5 = r6
            r6 = r7
        L5a:
            throw r6     // Catch: java.lang.Throwable -> L5b
        L5b:
            r7 = move-exception
            r1.close()     // Catch: java.lang.Throwable -> L60
            goto L64
        L60:
            r1 = move-exception
            r6.addSuppressed(r1)     // Catch: java.lang.Throwable -> L53
        L64:
            throw r7     // Catch: java.lang.Throwable -> L53
        L65:
            r7 = move-exception
            r5 = r6
            r6 = r7
        L68:
            throw r6     // Catch: java.lang.Throwable -> L69
        L69:
            r7 = move-exception
            r3.close()     // Catch: java.lang.Throwable -> L6e
            goto L72
        L6e:
            r1 = move-exception
            r6.addSuppressed(r1)     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L51
        L72:
            throw r7     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L51
        L73:
            r7 = move-exception
            r5 = r6
            r6 = r7
            goto L88
        L77:
            r7 = move-exception
            r5 = r6
            r6 = r7
        L7a:
            com.opos.cmn.an.f.a.d(r2, r0, r6)     // Catch: java.lang.Throwable -> L4f
            if (r5 == 0) goto Lac
            r5.close()     // Catch: java.lang.Exception -> L83
            goto Lac
        L83:
            r6 = move-exception
            com.opos.cmn.an.f.a.d(r2, r0, r6)
            goto Lac
        L88:
            if (r5 == 0) goto L92
            r5.close()     // Catch: java.lang.Exception -> L8e
            goto L92
        L8e:
            r7 = move-exception
            com.opos.cmn.an.f.a.d(r2, r0, r7)
        L92:
            throw r6
        L93:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "zip file not exist!"
            r6.append(r7)
            java.lang.String r7 = r1.getAbsolutePath()
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            com.opos.cmn.an.f.a.d(r2, r6)
        Lac:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.service.b.e.a(java.lang.String, java.lang.String):boolean");
    }

    private static boolean a(ZipInputStream zipInputStream, File file) {
        return false;
    }
}
