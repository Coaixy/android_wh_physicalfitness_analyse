package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.gk;
import com.xiaomi.push.hq;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ba {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f12379a = new Object();

    public static void a(final Context context, final gk gkVar) {
        if (az.a(gkVar.e())) {
            com.xiaomi.push.af.a(context).a(new Runnable() { // from class: com.xiaomi.push.service.ba.1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v10, types: [java.io.IOException, java.lang.Throwable] */
                /* JADX WARN: Type inference failed for: r1v6, types: [java.io.IOException, java.lang.Throwable] */
                @Override // java.lang.Runnable
                public final void run() {
                    RandomAccessFile randomAccessFile;
                    synchronized (ba.f12379a) {
                        FileLock fileLock = null;
                        r1 = null;
                        FileLock fileLock2 = null;
                        fileLock = null;
                        try {
                            try {
                                File file = new File(context.getFilesDir(), "tiny_data.lock");
                                com.xiaomi.push.x.m849a(file);
                                randomAccessFile = new RandomAccessFile(file, "rw");
                                try {
                                    fileLock2 = randomAccessFile.getChannel().lock();
                                    ba.c(context, gkVar);
                                    fileLock = fileLock2;
                                    if (fileLock2 != null) {
                                        boolean isValid = fileLock2.isValid();
                                        fileLock = fileLock2;
                                        if (isValid) {
                                            try {
                                                fileLock2.release();
                                                fileLock = fileLock2;
                                            } catch (IOException e) {
                                                com.xiaomi.channel.commonutils.logger.b.a((Throwable) e);
                                                fileLock = e;
                                            }
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    com.xiaomi.channel.commonutils.logger.b.a(e);
                                    fileLock = fileLock2;
                                    if (fileLock2 != null) {
                                        boolean isValid2 = fileLock2.isValid();
                                        fileLock = fileLock2;
                                        if (isValid2) {
                                            try {
                                                fileLock2.release();
                                                fileLock = fileLock2;
                                            } catch (IOException e3) {
                                                com.xiaomi.channel.commonutils.logger.b.a((Throwable) e3);
                                                fileLock = e3;
                                            }
                                        }
                                    }
                                    com.xiaomi.push.x.a(randomAccessFile);
                                }
                            } catch (Throwable th) {
                                th = th;
                                if (fileLock != null && fileLock.isValid()) {
                                    try {
                                        fileLock.release();
                                    } catch (IOException e4) {
                                        com.xiaomi.channel.commonutils.logger.b.a(e4);
                                    }
                                }
                                com.xiaomi.push.x.a(randomAccessFile);
                                throw th;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            randomAccessFile = null;
                        } catch (Throwable th2) {
                            th = th2;
                            randomAccessFile = null;
                            if (fileLock != null) {
                                fileLock.release();
                            }
                            com.xiaomi.push.x.a(randomAccessFile);
                            throw th;
                        }
                        com.xiaomi.push.x.a(randomAccessFile);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.Closeable] */
    public static void c(Context context, gk gkVar) {
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2;
        ?? a2 = a(context);
        try {
            try {
                byte[] b = com.xiaomi.push.h.b(a2, hq.a(gkVar));
                if (b != null && b.length > 0) {
                    if (b.length > 30720) {
                        com.xiaomi.channel.commonutils.logger.b.m131a("TinyData write to cache file failed case too much data content item:" + gkVar.d() + "  ts:" + System.currentTimeMillis());
                        com.xiaomi.push.x.a((Closeable) null);
                        com.xiaomi.push.x.a((Closeable) null);
                        return;
                    }
                    BufferedOutputStream bufferedOutputStream3 = new BufferedOutputStream(new FileOutputStream(new File(context.getFilesDir(), "tiny_data.data"), true));
                    try {
                        bufferedOutputStream3.write(com.xiaomi.push.z.a(b.length));
                        bufferedOutputStream3.write(b);
                        bufferedOutputStream3.flush();
                        com.xiaomi.push.x.a((Closeable) null);
                        com.xiaomi.push.x.a(bufferedOutputStream3);
                        return;
                    } catch (IOException e) {
                        bufferedOutputStream2 = bufferedOutputStream3;
                        e = e;
                        com.xiaomi.channel.commonutils.logger.b.a("TinyData write to cache file failed cause io exception item:" + gkVar.d(), e);
                        com.xiaomi.push.x.a((Closeable) null);
                        com.xiaomi.push.x.a(bufferedOutputStream2);
                        return;
                    } catch (Exception e2) {
                        bufferedOutputStream = bufferedOutputStream3;
                        e = e2;
                        com.xiaomi.channel.commonutils.logger.b.a("TinyData write to cache file  failed item:" + gkVar.d(), e);
                        com.xiaomi.push.x.a((Closeable) null);
                        com.xiaomi.push.x.a(bufferedOutputStream);
                        return;
                    } catch (Throwable th) {
                        a2 = bufferedOutputStream3;
                        th = th;
                        com.xiaomi.push.x.a((Closeable) null);
                        com.xiaomi.push.x.a((Closeable) a2);
                        throw th;
                    }
                }
                com.xiaomi.channel.commonutils.logger.b.m131a("TinyData write to cache file failed case encryption fail item:" + gkVar.d() + "  ts:" + System.currentTimeMillis());
                com.xiaomi.push.x.a((Closeable) null);
                com.xiaomi.push.x.a((Closeable) null);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e3) {
            e = e3;
            bufferedOutputStream2 = null;
        } catch (Exception e4) {
            e = e4;
            bufferedOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            a2 = 0;
        }
    }

    public static byte[] a(Context context) {
        String a2 = com.xiaomi.push.o.a(context).a("mipush", "td_key", "");
        if (TextUtils.isEmpty(a2)) {
            a2 = com.xiaomi.push.bc.a(20);
            com.xiaomi.push.o.a(context).m718a("mipush", "td_key", a2);
        }
        return a(a2);
    }

    private static byte[] a(String str) {
        byte[] copyOf = Arrays.copyOf(com.xiaomi.push.az.m244a(str), 16);
        copyOf[0] = 68;
        copyOf[15] = 84;
        return copyOf;
    }
}
