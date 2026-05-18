package com.tencent.smtt.utils;

import android.util.Log;
import java.io.IOException;
import java.io.OutputStream;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class LogFileUtils {

    /* renamed from: a, reason: collision with root package name */
    private static OutputStream f10252a;

    public static void closeOutputStream(OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e) {
                Log.e("LOG_FILE", "Couldn't close stream!", e);
            }
        }
    }

    public static byte[] createHeaderText(String str, String str2) {
        try {
            byte[] encryptKey = encryptKey(str, str2);
            String format = String.format("%03d", Integer.valueOf(encryptKey.length));
            byte[] bArr = new byte[encryptKey.length + 3];
            bArr[0] = (byte) format.charAt(0);
            bArr[1] = (byte) format.charAt(1);
            bArr[2] = (byte) format.charAt(2);
            System.arraycopy(encryptKey, 0, bArr, 3, encryptKey.length);
            return bArr;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String createKey() {
        return String.valueOf(System.currentTimeMillis());
    }

    public static byte[] encrypt(String str, String str2) {
        try {
            byte[] bytes = str2.getBytes("UTF-8");
            Cipher cipher = Cipher.getInstance("RC4");
            cipher.init(1, new SecretKeySpec(str.getBytes("UTF-8"), "RC4"));
            return cipher.update(bytes);
        } catch (Throwable th) {
            Log.e("LOG_FILE", "encrypt exception:" + th.getMessage());
            return null;
        }
    }

    public static byte[] encryptKey(String str, String str2) {
        try {
            byte[] bytes = str2.getBytes("UTF-8");
            Cipher cipher = Cipher.getInstance("RC4");
            cipher.init(1, new SecretKeySpec(str.getBytes("UTF-8"), "RC4"));
            return cipher.update(bytes);
        } catch (Throwable th) {
            Log.e("LOG_FILE", "encrypt exception:" + th.getMessage());
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0064, code lost:
    
        if (r5 != null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0066, code lost:
    
        r5.flush();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006e, code lost:
    
        if (r5 == null) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized void writeDataToStorage(java.io.File r5, java.lang.String r6, byte[] r7, java.lang.String r8, boolean r9) {
        /*
            java.lang.Class<com.tencent.smtt.utils.LogFileUtils> r0 = com.tencent.smtt.utils.LogFileUtils.class
            monitor-enter(r0)
            byte[] r6 = encrypt(r6, r8)     // Catch: java.lang.Throwable -> L6a
            r1 = 0
            if (r6 == 0) goto Lc
            r8 = r1
            goto Ld
        Lc:
            r6 = r1
        Ld:
            java.io.File r1 = r5.getParentFile()     // Catch: java.lang.Throwable -> L6c
            r1.mkdirs()     // Catch: java.lang.Throwable -> L6c
            boolean r1 = r5.isFile()     // Catch: java.lang.Throwable -> L6c
            if (r1 == 0) goto L31
            boolean r1 = r5.exists()     // Catch: java.lang.Throwable -> L6c
            if (r1 == 0) goto L31
            long r1 = r5.length()     // Catch: java.lang.Throwable -> L6c
            r3 = 2097152(0x200000, double:1.036131E-317)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L31
            r5.delete()     // Catch: java.lang.Throwable -> L6c
            r5.createNewFile()     // Catch: java.lang.Throwable -> L6c
        L31:
            java.io.OutputStream r1 = com.tencent.smtt.utils.LogFileUtils.f10252a     // Catch: java.lang.Throwable -> L6c
            if (r1 != 0) goto L41
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L6c
            r1.<init>(r5, r9)     // Catch: java.lang.Throwable -> L6c
            java.io.BufferedOutputStream r5 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L6c
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L6c
            com.tencent.smtt.utils.LogFileUtils.f10252a = r5     // Catch: java.lang.Throwable -> L6c
        L41:
            if (r8 == 0) goto L4d
            java.io.OutputStream r5 = com.tencent.smtt.utils.LogFileUtils.f10252a     // Catch: java.lang.Throwable -> L6c
            byte[] r6 = r8.getBytes()     // Catch: java.lang.Throwable -> L6c
            r5.write(r6)     // Catch: java.lang.Throwable -> L6c
            goto L62
        L4d:
            java.io.OutputStream r5 = com.tencent.smtt.utils.LogFileUtils.f10252a     // Catch: java.lang.Throwable -> L6c
            r5.write(r7)     // Catch: java.lang.Throwable -> L6c
            java.io.OutputStream r5 = com.tencent.smtt.utils.LogFileUtils.f10252a     // Catch: java.lang.Throwable -> L6c
            r5.write(r6)     // Catch: java.lang.Throwable -> L6c
            java.io.OutputStream r5 = com.tencent.smtt.utils.LogFileUtils.f10252a     // Catch: java.lang.Throwable -> L6c
            r6 = 2
            byte[] r6 = new byte[r6]     // Catch: java.lang.Throwable -> L6c
            r6 = {x0076: FILL_ARRAY_DATA , data: [10, 10} // fill-array     // Catch: java.lang.Throwable -> L6c
            r5.write(r6)     // Catch: java.lang.Throwable -> L6c
        L62:
            java.io.OutputStream r5 = com.tencent.smtt.utils.LogFileUtils.f10252a     // Catch: java.lang.Throwable -> L6a
            if (r5 == 0) goto L71
        L66:
            r5.flush()     // Catch: java.lang.Throwable -> L71
            goto L71
        L6a:
            r5 = move-exception
            goto L73
        L6c:
            java.io.OutputStream r5 = com.tencent.smtt.utils.LogFileUtils.f10252a     // Catch: java.lang.Throwable -> L6a
            if (r5 == 0) goto L71
            goto L66
        L71:
            monitor-exit(r0)
            return
        L73:
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.LogFileUtils.writeDataToStorage(java.io.File, java.lang.String, byte[], java.lang.String, boolean):void");
    }
}
