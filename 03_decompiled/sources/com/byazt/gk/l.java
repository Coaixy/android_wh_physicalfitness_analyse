package com.byazt.gk;

import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1488, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class l {
    public boolean ix;
    public boolean k;
    public boolean l;
    public boolean st;

    public l(boolean z, boolean z2) {
        this.ix = z;
        this.l = z2;
        this.k = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String st(java.lang.String r8, java.lang.String r9) {
        /*
            r7 = this;
            java.lang.String r0 = android.os.Environment.getExternalStorageState()
            java.lang.String r1 = "mounted"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Ld
            return r9
        Ld:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.io.File r1 = android.os.Environment.getExternalStorageDirectory()
            java.lang.String r1 = r1.getPath()
            r0.append(r1)
            java.lang.String r1 = "/Android/data/com.snssdk.api.embed/cache"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r2 = "/"
            r1.append(r2)
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            r1 = 0
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L4d java.io.IOException -> L51
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L4d java.io.IOException -> L51
            boolean r0 = r2.exists()     // Catch: java.lang.Throwable -> L4d java.io.IOException -> L51
            if (r0 != 0) goto L54
            boolean r0 = r2.mkdirs()     // Catch: java.lang.Throwable -> L4d java.io.IOException -> L51
            if (r0 != 0) goto L54
            return r9
        L4d:
            r8 = move-exception
            r0 = r1
            goto Ld3
        L51:
            r8 = move-exception
            r0 = r1
            goto Laf
        L54:
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L4d java.io.IOException -> L51
            r0.<init>(r8)     // Catch: java.lang.Throwable -> L4d java.io.IOException -> L51
            java.io.RandomAccessFile r8 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L4d java.io.IOException -> L51
            java.lang.String r2 = "rwd"
            r8.<init>(r0, r2)     // Catch: java.lang.Throwable -> L4d java.io.IOException -> L51
            java.nio.channels.FileChannel r2 = r8.getChannel()     // Catch: java.lang.Throwable -> L91 java.io.IOException -> L95
            java.nio.channels.FileLock r1 = r2.lock()     // Catch: java.lang.Throwable -> L91 java.io.IOException -> L95
            boolean r0 = r0.isFile()     // Catch: java.lang.Throwable -> L91 java.io.IOException -> L95
            java.lang.String r2 = "UTF-8"
            if (r0 == 0) goto L9a
            r0 = 129(0x81, float:1.81E-43)
            byte[] r3 = new byte[r0]     // Catch: java.lang.Throwable -> L91 java.io.IOException -> L95
            r4 = 0
            int r5 = r8.read(r3, r4, r0)     // Catch: java.lang.Throwable -> L91 java.io.IOException -> L95
            if (r5 <= 0) goto L9a
            if (r5 >= r0) goto L9a
            java.lang.String r0 = new java.lang.String     // Catch: java.lang.Throwable -> L91 java.io.IOException -> L95
            r0.<init>(r3, r4, r5, r2)     // Catch: java.lang.Throwable -> L91 java.io.IOException -> L95
            boolean r3 = com.byazt.gk.lg.st(r0)     // Catch: java.lang.Throwable -> L91 java.io.IOException -> L95
            if (r3 == 0) goto L9a
            if (r1 == 0) goto L8d
            r1.release()     // Catch: java.lang.Exception -> L8d
        L8d:
            r8.close()     // Catch: java.lang.Exception -> L90
        L90:
            return r0
        L91:
            r9 = move-exception
            r0 = r8
            r8 = r9
            goto Ld3
        L95:
            r0 = move-exception
            r6 = r0
            r0 = r8
            r8 = r6
            goto Laf
        L9a:
            byte[] r0 = r9.getBytes(r2)     // Catch: java.lang.Throwable -> L91 java.io.IOException -> L95
            r2 = 0
            r8.setLength(r2)     // Catch: java.lang.Throwable -> L91 java.io.IOException -> L95
            r8.write(r0)     // Catch: java.lang.Throwable -> L91 java.io.IOException -> L95
            if (r1 == 0) goto Lab
            r1.release()     // Catch: java.lang.Exception -> Lab
        Lab:
            r8.close()     // Catch: java.lang.Exception -> Lae
        Lae:
            return r9
        Laf:
            com.byazt.yw.k r2 = com.byazt.yw.k.eb()     // Catch: java.lang.Throwable -> Lcb
            android.app.Application r2 = r2.st     // Catch: java.lang.Throwable -> Lcb
            java.lang.String r3 = "android.permission.READ_EXTERNAL_STORAGE"
            int r2 = r2.checkSelfPermission(r3)     // Catch: java.lang.Throwable -> Lcb
            if (r2 != 0) goto Lcd
            com.byazt.oeb.m.ix(r8)     // Catch: java.lang.Throwable -> Lcb
            if (r1 == 0) goto Lc5
            r1.release()     // Catch: java.lang.Exception -> Lc5
        Lc5:
            if (r0 == 0) goto Lca
            r0.close()     // Catch: java.lang.Exception -> Lca
        Lca:
            return r9
        Lcb:
            r8 = move-exception
            goto Ld3
        Lcd:
            java.lang.SecurityException r9 = new java.lang.SecurityException     // Catch: java.lang.Throwable -> Lcb
            r9.<init>(r8)     // Catch: java.lang.Throwable -> Lcb
            throw r9     // Catch: java.lang.Throwable -> Lcb
        Ld3:
            if (r1 == 0) goto Ld8
            r1.release()     // Catch: java.lang.Exception -> Ld8
        Ld8:
            if (r0 == 0) goto Ldd
            r0.close()     // Catch: java.lang.Exception -> Ldd
        Ldd:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.gk.l.st(java.lang.String, java.lang.String):java.lang.String");
    }

    public abstract boolean st(JSONObject jSONObject) throws JSONException, SecurityException;

    public l(boolean z, boolean z2, boolean z3) {
        this.ix = z;
        this.l = z2;
        this.k = z3;
    }
}
