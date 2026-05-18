package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.push.af;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class dm extends af.a {

    /* renamed from: a, reason: collision with root package name */
    protected int f12144a;

    /* renamed from: a, reason: collision with other field name */
    protected Context f302a;

    public dm(Context context, int i) {
        this.f12144a = i;
        this.f302a = context;
    }

    public static void a(Context context, go goVar) {
        dg m352a = dh.a().m352a();
        String a2 = m352a == null ? "" : m352a.a();
        if (TextUtils.isEmpty(a2) || TextUtils.isEmpty(goVar.a())) {
            return;
        }
        a(context, goVar, a2);
    }

    private String c() {
        return "dc_job_result_time_" + mo266a();
    }

    private String d() {
        return "dc_job_result_" + mo266a();
    }

    public abstract gi a();

    public abstract String b();

    /* renamed from: b, reason: collision with other method in class */
    public boolean m355b() {
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        String b = b();
        if (TextUtils.isEmpty(b)) {
            return;
        }
        if (m354a()) {
            com.xiaomi.channel.commonutils.logger.b.m131a("DC run job mutual: " + mo266a());
            return;
        }
        dg m352a = dh.a().m352a();
        String a2 = m352a == null ? "" : m352a.a();
        if (!TextUtils.isEmpty(a2) && m355b()) {
            if (m356c()) {
                SharedPreferences sharedPreferences = this.f302a.getSharedPreferences("mipush_extra", 0);
                if (bc.a(b).equals(sharedPreferences.getString(d(), null))) {
                    long j = sharedPreferences.getLong(c(), 0L);
                    int a3 = com.xiaomi.push.service.ah.a(this.f302a).a(gl.DCJobUploadRepeatedInterval.a(), 604800);
                    if ((System.currentTimeMillis() - j) / 1000 < this.f12144a) {
                        return;
                    }
                    if ((System.currentTimeMillis() - j) / 1000 < a3) {
                        b = "same_".concat(String.valueOf(j));
                    }
                }
            }
            go goVar = new go();
            goVar.a(b);
            goVar.a(System.currentTimeMillis());
            goVar.a(a());
            a(this.f302a, goVar, a2);
        }
    }

    private static void a(Context context, go goVar, String str) {
        BufferedOutputStream bufferedOutputStream;
        RandomAccessFile randomAccessFile;
        byte[] b = dj.b(str, hq.a(goVar));
        if (b == null || b.length == 0) {
            return;
        }
        synchronized (dk.f12141a) {
            FileLock fileLock = null;
            BufferedOutputStream bufferedOutputStream2 = null;
            fileLock = null;
            fileLock = null;
            fileLock = null;
            try {
                File file = new File(context.getFilesDir(), "push_cdata.lock");
                x.m849a(file);
                randomAccessFile = new RandomAccessFile(file, "rw");
                try {
                    FileLock lock = randomAccessFile.getChannel().lock();
                    try {
                        File file2 = new File(context.getFilesDir(), "push_cdata.data");
                        if (w.m848a(file2)) {
                            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2, true));
                            try {
                                bufferedOutputStream.write(z.a(b.length));
                                bufferedOutputStream.write(b);
                                bufferedOutputStream.flush();
                                file2.setLastModified(0L);
                                bufferedOutputStream2 = bufferedOutputStream;
                            } catch (IOException e) {
                                e = e;
                                fileLock = lock;
                                try {
                                    e.printStackTrace();
                                    if (fileLock != null && fileLock.isValid()) {
                                        try {
                                            fileLock.release();
                                        } catch (IOException unused) {
                                        }
                                    }
                                    x.a(bufferedOutputStream);
                                    x.a(randomAccessFile);
                                } catch (Throwable th) {
                                    th = th;
                                    if (fileLock != null && fileLock.isValid()) {
                                        try {
                                            fileLock.release();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    x.a(bufferedOutputStream);
                                    x.a(randomAccessFile);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                fileLock = lock;
                                if (fileLock != null) {
                                    fileLock.release();
                                }
                                x.a(bufferedOutputStream);
                                x.a(randomAccessFile);
                                throw th;
                            }
                        }
                        if (lock != null && lock.isValid()) {
                            try {
                                lock.release();
                            } catch (IOException unused3) {
                            }
                        }
                        x.a(bufferedOutputStream2);
                    } catch (IOException e2) {
                        e = e2;
                        bufferedOutputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedOutputStream = null;
                    }
                } catch (IOException e3) {
                    e = e3;
                    bufferedOutputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    bufferedOutputStream = null;
                }
            } catch (IOException e4) {
                e = e4;
                bufferedOutputStream = null;
                randomAccessFile = null;
            } catch (Throwable th5) {
                th = th5;
                bufferedOutputStream = null;
                randomAccessFile = null;
            }
            x.a(randomAccessFile);
        }
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m356c() {
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m354a() {
        return dj.a(this.f302a, String.valueOf(mo266a()), this.f12144a);
    }
}
