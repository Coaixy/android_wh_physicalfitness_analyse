package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class gc {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f12230a = false;

    public static class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private Context f12231a;

        /* renamed from: a, reason: collision with other field name */
        private gf f528a;

        public a(Context context, gf gfVar) {
            this.f528a = gfVar;
            this.f12231a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            gc.c(this.f12231a, this.f528a);
        }
    }

    private static void a(Context context) {
        File file = new File(context.getFilesDir() + "/tdReadTemp");
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    private static void b(Context context) {
        SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 4).edit();
        edit.putLong("last_tiny_data_upload_timestamp", System.currentTimeMillis() / 1000);
        edit.commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void c(android.content.Context r9, com.xiaomi.push.gf r10) {
        /*
            java.lang.String r0 = "/tdReadTemp/tiny_data.data"
            boolean r1 = com.xiaomi.push.gc.f12230a
            if (r1 != 0) goto Ld1
            r1 = 1
            com.xiaomi.push.gc.f12230a = r1
            java.io.File r1 = new java.io.File
            java.io.File r2 = r9.getFilesDir()
            java.lang.String r3 = "tiny_data.data"
            r1.<init>(r2, r3)
            boolean r2 = r1.exists()
            java.lang.String r3 = "TinyData no ready file to get data."
            if (r2 != 0) goto L20
            com.xiaomi.channel.commonutils.logger.b.m131a(r3)
            return
        L20:
            a(r9)
            byte[] r2 = com.xiaomi.push.service.ba.a(r9)
            r4 = 0
            java.io.File r5 = new java.io.File     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            java.io.File r6 = r9.getFilesDir()     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            java.lang.String r7 = "tiny_data.lock"
            r5.<init>(r6, r7)     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            com.xiaomi.push.x.m849a(r5)     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            java.io.RandomAccessFile r6 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            java.lang.String r7 = "rw"
            r6.<init>(r5, r7)     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7b
            java.nio.channels.FileChannel r5 = r6.getChannel()     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            java.nio.channels.FileLock r4 = r5.lock()     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            java.io.File r5 = new java.io.File     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            r7.<init>()     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            java.io.File r8 = r9.getFilesDir()     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            r7.append(r8)     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            r7.append(r0)     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            r5.<init>(r7)     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            r1.renameTo(r5)     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            if (r4 == 0) goto L70
            boolean r1 = r4.isValid()
            if (r1 == 0) goto L70
            r4.release()     // Catch: java.io.IOException -> L6c
            goto L70
        L6c:
            r1 = move-exception
        L6d:
            com.xiaomi.channel.commonutils.logger.b.a(r1)
        L70:
            com.xiaomi.push.x.a(r6)
            goto L8e
        L74:
            r9 = move-exception
            goto Lbd
        L76:
            r1 = move-exception
            goto L7d
        L78:
            r9 = move-exception
            r6 = r4
            goto Lbd
        L7b:
            r1 = move-exception
            r6 = r4
        L7d:
            com.xiaomi.channel.commonutils.logger.b.a(r1)     // Catch: java.lang.Throwable -> L74
            if (r4 == 0) goto L70
            boolean r1 = r4.isValid()
            if (r1 == 0) goto L70
            r4.release()     // Catch: java.io.IOException -> L8c
            goto L70
        L8c:
            r1 = move-exception
            goto L6d
        L8e:
            java.io.File r1 = new java.io.File
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.io.File r5 = r9.getFilesDir()
            r4.append(r5)
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            r1.<init>(r0)
            boolean r0 = r1.exists()
            if (r0 != 0) goto Lb0
            com.xiaomi.channel.commonutils.logger.b.m131a(r3)
            return
        Lb0:
            a(r9, r10, r1, r2)
            r10 = 0
            com.xiaomi.push.gb.a(r10)
            b(r9)
            com.xiaomi.push.gc.f12230a = r10
            return
        Lbd:
            if (r4 == 0) goto Lcd
            boolean r10 = r4.isValid()
            if (r10 == 0) goto Lcd
            r4.release()     // Catch: java.io.IOException -> Lc9
            goto Lcd
        Lc9:
            r10 = move-exception
            com.xiaomi.channel.commonutils.logger.b.a(r10)
        Lcd:
            com.xiaomi.push.x.a(r6)
            throw r9
        Ld1:
            java.lang.String r9 = "TinyData extractTinyData is running"
            com.xiaomi.channel.commonutils.logger.b.m131a(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.gc.c(android.content.Context, com.xiaomi.push.gf):void");
    }

    public static void a(Context context, gf gfVar) {
        af.a(context).a(new a(context, gfVar));
    }

    private static void a(Context context, gf gfVar, File file, byte[] bArr) {
        String concat;
        int a2;
        ArrayList arrayList = new ArrayList();
        byte[] bArr2 = new byte[4];
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                loop0: while (true) {
                    int i = 0;
                    int i2 = 0;
                    while (true) {
                        try {
                            int read = bufferedInputStream2.read(bArr2);
                            if (read != -1) {
                                if (read == 4) {
                                    a2 = z.a(bArr2);
                                    if (a2 <= 0 || a2 > 30720) {
                                        break loop0;
                                    }
                                    byte[] bArr3 = new byte[a2];
                                    int read2 = bufferedInputStream2.read(bArr3);
                                    if (read2 != a2) {
                                        concat = "TinyData read from cache file failed cause buffer size not equal length. size:" + read2 + "__length:" + a2;
                                        break loop0;
                                    }
                                    byte[] a3 = h.a(bArr, bArr3);
                                    if (a3 != null && a3.length != 0) {
                                        gk gkVar = new gk();
                                        hq.a(gkVar, a3);
                                        gkVar.a("item_size", String.valueOf(a3.length));
                                        arrayList.add(gkVar);
                                        i++;
                                        i2 += a3.length;
                                        if (i >= 8 || i2 >= 30720) {
                                        }
                                    }
                                    com.xiaomi.channel.commonutils.logger.b.d("TinyData read from cache file failed cause decrypt fail");
                                } else {
                                    concat = "TinyData read from cache file failed cause lengthBuffer error. size:".concat(String.valueOf(read));
                                    break loop0;
                                }
                            } else {
                                break loop0;
                            }
                        } catch (Exception e) {
                            e = e;
                            bufferedInputStream = bufferedInputStream2;
                            com.xiaomi.channel.commonutils.logger.b.a(e);
                            x.a((Closeable) bufferedInputStream);
                            return;
                        } catch (Throwable th) {
                            th = th;
                            bufferedInputStream = bufferedInputStream2;
                            x.a((Closeable) bufferedInputStream);
                            throw th;
                        }
                    }
                    gd.a(context, gfVar, arrayList);
                    arrayList.clear();
                }
                concat = "TinyData read from cache file failed cause lengthBuffer < 1 || too big. length:".concat(String.valueOf(a2));
                com.xiaomi.channel.commonutils.logger.b.d(concat);
                gd.a(context, gfVar, arrayList);
                if (file != null && file.exists() && !file.delete()) {
                    com.xiaomi.channel.commonutils.logger.b.m131a("TinyData delete reading temp file failed");
                }
                x.a((Closeable) bufferedInputStream2);
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
