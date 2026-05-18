package com.byazt.gv;

import com.byazt.hd.ax;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 729, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb implements com.byazt.xs.ix, com.byazt.xs.st {
    public static Method ix = null;
    public static boolean l = false;
    public static Method st;
    public final boolean eb;
    public final com.byazt.yk.st k;

    static {
        try {
            Class<?> cls = Class.forName("com.android.internal.util.XmlUtils");
            st = cls.getDeclaredMethod("readMapXml", InputStream.class);
            ix = cls.getDeclaredMethod("writeMapXml", Map.class, OutputStream.class);
            st.setAccessible(true);
            ix.setAccessible(true);
            l = true;
        } catch (Exception unused) {
            l = false;
        }
    }

    public eb(com.byazt.yk.st stVar) {
        this.k = stVar;
        this.eb = false;
    }

    public static boolean st() {
        return l;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.byazt.xs.st
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<java.lang.String, java.lang.Object> st(java.io.File r7) {
        /*
            r6 = this;
            boolean r0 = com.byazt.gv.eb.l
            if (r0 == 0) goto L71
            boolean r0 = r7.exists()
            if (r0 == 0) goto L71
            boolean r0 = r7.canRead()
            r1 = 0
            if (r0 != 0) goto L21
            java.lang.String r7 = java.lang.String.valueOf(r7)
            java.lang.String r0 = "can't read file "
            java.lang.String r7 = r0.concat(r7)
            java.lang.String r0 = "PropReaderWriter"
            com.byazt.hd.ax.ix(r0, r7)
            return r1
        L21:
            java.io.BufferedInputStream r0 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            r2.<init>(r7)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            r3 = 49152(0xc000, float:6.8877E-41)
            r0.<init>(r2, r3)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            java.lang.reflect.Method r2 = com.byazt.gv.eb.st     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4e
            java.lang.Object[] r3 = new java.lang.Object[]{r0}     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4e
            java.lang.Object r1 = r2.invoke(r1, r3)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4e
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4e
            com.byazt.om.ix r2 = new com.byazt.om.ix     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4e
            r2.<init>()     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4e
            com.byazt.yk.st r3 = r6.k     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4e
            boolean r4 = r6.eb     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4e
            java.util.Map r7 = r2.st(r1, r3, r4)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4e
            r0.close()     // Catch: java.io.IOException -> L4a
        L4a:
            return r7
        L4b:
            r7 = move-exception
            r1 = r0
            goto L6b
        L4e:
            r1 = move-exception
            goto L56
        L50:
            r7 = move-exception
            goto L6b
        L52:
            r0 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
        L56:
            java.lang.String r2 = "XmlReader"
            java.lang.String r3 = "read file exception: "
            java.lang.String r7 = java.lang.String.valueOf(r7)     // Catch: java.lang.Throwable -> L4b
            java.lang.String r7 = r3.concat(r7)     // Catch: java.lang.Throwable -> L4b
            com.byazt.hd.ax.ix(r2, r7, r1)     // Catch: java.lang.Throwable -> L4b
            if (r0 == 0) goto L71
            r0.close()     // Catch: java.io.IOException -> L71
            goto L71
        L6b:
            if (r1 == 0) goto L70
            r1.close()     // Catch: java.io.IOException -> L70
        L70:
            throw r7
        L71:
            java.util.Map r7 = java.util.Collections.emptyMap()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.gv.eb.st(java.io.File):java.util.Map");
    }

    public eb(com.byazt.yk.st stVar, boolean z) {
        this.k = stVar;
        this.eb = z;
    }

    @Override // com.byazt.xs.ix
    public void st(Map<String, Object> map, File file) throws IOException {
        FileOutputStream fileOutputStream;
        if (!l || file == null) {
            return;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        if (file.exists()) {
            file.delete();
        } else {
            file.getParentFile().mkdirs();
        }
        file.createNewFile();
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            ix.invoke(null, new com.byazt.om.ix().st(map, this.k, this.eb), fileOutputStream);
            try {
                fileOutputStream.close();
            } catch (IOException unused) {
            }
        } catch (Exception e2) {
            e = e2;
            fileOutputStream2 = fileOutputStream;
            ax.ix("XmlReader", "write: to file exception: ".concat(String.valueOf(file)), e);
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused2) {
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused3) {
                }
            }
            throw th;
        }
    }
}
