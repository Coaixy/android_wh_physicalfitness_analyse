package com.huawei.openalliance.ad.utils;

import android.text.TextUtils;
import com.huawei.hms.ads.dv;
import com.huawei.hms.ads.fh;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipInputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class bn {
    private static final String B = "../";
    private static final String C = "..\\";
    private static final String Code = "ZipUtil";
    private static final int I = 100;
    private static final int V = 524288000;
    private static final int Z = 4096;

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:20:0x002b
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1179)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    private static java.lang.String Code(java.lang.String r5) {
        /*
            java.lang.String r0 = "close zipFile IOException "
            java.lang.String r1 = "ZipUtil"
            java.lang.String r2 = "UTF-8"
            r3 = 0
            java.util.zip.ZipFile r4 = new java.util.zip.ZipFile     // Catch: java.lang.Throwable -> L2f java.io.IOException -> L31
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L2f java.io.IOException -> L31
            java.util.Enumeration r5 = r4.entries()     // Catch: java.lang.Throwable -> L1a java.io.IOException -> L25
        L10:
            boolean r3 = r5.hasMoreElements()     // Catch: java.lang.Throwable -> L1a java.io.IOException -> L25
            if (r3 == 0) goto L27
            r5.nextElement()     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            goto L10
        L1a:
            r5 = move-exception
            r3 = r4
            goto L3c
        L1d:
            java.lang.String r5 = "zipFile format exception"
            com.huawei.hms.ads.fh.I(r1, r5)     // Catch: java.lang.Throwable -> L1a java.io.IOException -> L25
            java.lang.String r2 = "GBK"
            goto L27
        L25:
            r3 = r4
            goto L31
        L27:
            r4.close()     // Catch: java.io.IOException -> L2b
            goto L3b
        L2b:
            com.huawei.hms.ads.fh.Z(r1, r0)
            goto L3b
        L2f:
            r5 = move-exception
            goto L3c
        L31:
            java.lang.String r5 = "zipFile create exception"
            com.huawei.hms.ads.fh.I(r1, r5)     // Catch: java.lang.Throwable -> L2f
            if (r3 == 0) goto L3b
            r3.close()     // Catch: java.io.IOException -> L2b
        L3b:
            return r2
        L3c:
            if (r3 == 0) goto L45
            r3.close()     // Catch: java.io.IOException -> L42
            goto L45
        L42:
            com.huawei.hms.ads.fh.Z(r1, r0)
        L45:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.openalliance.ad.utils.bn.Code(java.lang.String):java.lang.String");
    }

    private static void I(File file) {
        if (file == null || file.exists() || file.mkdirs()) {
            return;
        }
        fh.Z(Code, "mkdirs error , files exists or IOException.");
    }

    private static void V(File file) {
        if (file == null || file.delete()) {
            return;
        }
        fh.Z(Code, "delete file error");
    }

    private static void Code(File file) {
        if (file == null) {
            return;
        }
        if (file.isFile()) {
            V(file);
            return;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null || listFiles.length == 0) {
                V(file);
                return;
            }
            for (File file2 : listFiles) {
                Code(file2);
            }
            V(file);
        }
    }

    private static boolean V(String str) {
        return str.contains(B) || str.contains(C) || str.contains("..") || str.contains("./") || str.contains(".\\.\\") || str.contains("%00");
    }

    private static void Code(FileInputStream fileInputStream, BufferedOutputStream bufferedOutputStream, ZipInputStream zipInputStream, FileOutputStream fileOutputStream) {
        bb.Code((Closeable) fileInputStream);
        bb.Code(bufferedOutputStream);
        bb.Code((Closeable) zipInputStream);
        bb.Code(fileOutputStream);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:26:0x005a
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1179)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    private static boolean Code(java.lang.String r12, int r13, int r14) {
        /*
            java.lang.String r0 = "close zipFile IOException "
            java.lang.String r1 = "ZipUtil"
            r2 = 0
            r3 = 0
            java.lang.String r4 = Code(r12)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60
            java.util.zip.ZipFile r5 = new java.util.zip.ZipFile     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60
            java.nio.charset.Charset r4 = java.nio.charset.Charset.forName(r4)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60
            r5.<init>(r12, r4)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60
            java.util.Enumeration r12 = r5.entries()     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            r6 = 0
            r2 = r3
        L1a:
            boolean r4 = r12.hasMoreElements()     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            r8 = 1
            if (r4 == 0) goto L55
            java.lang.Object r4 = r12.nextElement()     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            java.util.zip.ZipEntry r4 = (java.util.zip.ZipEntry) r4     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            long r9 = r4.getSize()     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            long r6 = r6 + r9
            int r2 = r2 + r8
            java.lang.String r8 = r4.getName()     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            boolean r8 = V(r8)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            if (r8 != 0) goto L4f
            if (r2 >= r14) goto L4f
            long r8 = (long) r13     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            int r8 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r8 > 0) goto L4f
            long r8 = r4.getSize()     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            r10 = -1
            int r4 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r4 != 0) goto L1a
            goto L4f
        L49:
            r12 = move-exception
            r2 = r5
            goto L83
        L4c:
            r12 = move-exception
            r2 = r5
            goto L61
        L4f:
            java.lang.String r12 = "File name is invalid or too many files or too big"
            com.huawei.hms.ads.fh.Z(r1, r12)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            goto L56
        L55:
            r3 = r8
        L56:
            r5.close()     // Catch: java.io.IOException -> L5a
            goto L82
        L5a:
            com.huawei.hms.ads.fh.Z(r1, r0)
            goto L82
        L5e:
            r12 = move-exception
            goto L83
        L60:
            r12 = move-exception
        L61:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5e
            r13.<init>()     // Catch: java.lang.Throwable -> L5e
            java.lang.String r14 = "not a valid zip file, IOException : "
            r13.append(r14)     // Catch: java.lang.Throwable -> L5e
            java.lang.Class r12 = r12.getClass()     // Catch: java.lang.Throwable -> L5e
            java.lang.String r12 = r12.getSimpleName()     // Catch: java.lang.Throwable -> L5e
            r13.append(r12)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r12 = r13.toString()     // Catch: java.lang.Throwable -> L5e
            com.huawei.hms.ads.fh.Z(r1, r12)     // Catch: java.lang.Throwable -> L5e
            if (r2 == 0) goto L82
            r2.close()     // Catch: java.io.IOException -> L5a
        L82:
            return r3
        L83:
            if (r2 == 0) goto L8c
            r2.close()     // Catch: java.io.IOException -> L89
            goto L8c
        L89:
            com.huawei.hms.ads.fh.Z(r1, r0)
        L8c:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.openalliance.ad.utils.bn.Code(java.lang.String, int, int):boolean");
    }

    private static boolean Code(String str, String str2, int i, int i2) {
        String str3;
        if (TextUtils.isEmpty(str) || V(str)) {
            str3 = "zip file is not valid";
        } else {
            if (!TextUtils.isEmpty(str2) && !V(str2)) {
                if (Code(str, i, i2)) {
                    return true;
                }
                fh.Z(Code, "zip file contains valid chars or too many files");
                throw new dv("unsecure zipfile!");
            }
            str3 = "target directory is not valid";
        }
        fh.Z(Code, str3);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean Code(java.lang.String r15, java.lang.String r16, int r17, int r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.openalliance.ad.utils.bn.Code(java.lang.String, java.lang.String, int, int, boolean):boolean");
    }

    public static boolean Code(String str, String str2, boolean z) {
        return Code(str, str2, V, 100, z);
    }

    public static boolean Code(String str, String str2, boolean z, int i) {
        if (i <= 0) {
            i = 100;
        }
        return Code(str, str2, V, i, z);
    }

    private static boolean Code(List<File> list) {
        try {
            Iterator<File> it = list.iterator();
            while (it.hasNext()) {
                Code(it.next());
            }
            return true;
        } catch (Exception e) {
            fh.Z(Code, "unzip fail delete file failed" + e.getClass().getSimpleName());
            return false;
        }
    }
}
