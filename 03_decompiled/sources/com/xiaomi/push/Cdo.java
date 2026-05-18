package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.xiaomi.push.af;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.xiaomi.push.do, reason: invalid class name */
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class Cdo extends af.a {

    /* renamed from: a, reason: collision with root package name */
    private Context f12145a;

    /* renamed from: a, reason: collision with other field name */
    private SharedPreferences f303a;

    /* renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.service.ah f304a;

    public Cdo(Context context) {
        this.f12145a = context;
        this.f303a = context.getSharedPreferences("mipush_extra", 0);
        this.f304a = com.xiaomi.push.service.ah.a(context);
    }

    private boolean b() {
        if (!this.f304a.a(gl.Upload3GSwitch.a(), true)) {
            return false;
        }
        return Math.abs((System.currentTimeMillis() / 1000) - this.f303a.getLong("last_upload_data_timestamp", -1L)) > ((long) Math.max(86400, this.f304a.a(gl.Upload3GFrequency.a(), 432000)));
    }

    private boolean c() {
        if (!this.f304a.a(gl.Upload4GSwitch.a(), true)) {
            return false;
        }
        return Math.abs((System.currentTimeMillis() / 1000) - this.f303a.getLong("last_upload_data_timestamp", -1L)) > ((long) Math.max(86400, this.f304a.a(gl.Upload4GFrequency.a(), 259200)));
    }

    @Override // com.xiaomi.push.af.a
    /* renamed from: a */
    public String mo266a() {
        return "1";
    }

    @Override // java.lang.Runnable
    public void run() {
        File file = new File(this.f12145a.getFilesDir(), "push_cdata.data");
        if (!av.c(this.f12145a)) {
            if (file.length() > 1863680) {
                file.delete();
                return;
            }
            return;
        }
        if (!m357a() && file.exists()) {
            List<go> a2 = a(file);
            if (!aa.a(a2)) {
                int size = a2.size();
                if (size > 4000) {
                    a2 = a2.subList(size + AVMDLDataLoader.AVMDLErrorIsInvalidRequestInfo, size);
                }
                gz gzVar = new gz();
                gzVar.a(a2);
                byte[] a3 = x.a(hq.a(gzVar));
                hf hfVar = new hf("-1", false);
                hfVar.c(gq.DataCollection.f569a);
                hfVar.a(a3);
                dg m352a = dh.a().m352a();
                if (m352a != null) {
                    m352a.a(hfVar, gg.Notification, null);
                }
                a();
            }
            file.delete();
        }
    }

    private List<go> a(File file) {
        RandomAccessFile randomAccessFile;
        FileInputStream fileInputStream;
        dg m352a = dh.a().m352a();
        String a2 = m352a == null ? "" : m352a.a();
        FileLock fileLock = null;
        if (TextUtils.isEmpty(a2)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        byte[] bArr = new byte[4];
        synchronized (dk.f12141a) {
            try {
                File file2 = new File(this.f12145a.getFilesDir(), "push_cdata.lock");
                x.m849a(file2);
                randomAccessFile = new RandomAccessFile(file2, "rw");
                try {
                    FileLock lock = randomAccessFile.getChannel().lock();
                    try {
                        fileInputStream = new FileInputStream(file);
                        while (fileInputStream.read(bArr) == 4) {
                            try {
                                int a3 = z.a(bArr);
                                byte[] bArr2 = new byte[a3];
                                if (fileInputStream.read(bArr2) != a3) {
                                    break;
                                }
                                byte[] a4 = dj.a(a2, bArr2);
                                if (a4 != null && a4.length != 0) {
                                    go goVar = new go();
                                    hq.a(goVar, a4);
                                    arrayList.add(goVar);
                                    a(goVar);
                                }
                            } catch (Exception unused) {
                                fileLock = lock;
                                if (fileLock != null && fileLock.isValid()) {
                                    try {
                                        fileLock.release();
                                    } catch (IOException unused2) {
                                    }
                                }
                                x.a((Closeable) fileInputStream);
                                x.a(randomAccessFile);
                                return arrayList;
                            } catch (Throwable th) {
                                th = th;
                                fileLock = lock;
                                if (fileLock != null && fileLock.isValid()) {
                                    try {
                                        fileLock.release();
                                    } catch (IOException unused3) {
                                    }
                                }
                                x.a((Closeable) fileInputStream);
                                x.a(randomAccessFile);
                                throw th;
                            }
                        }
                        if (lock != null && lock.isValid()) {
                            try {
                                lock.release();
                            } catch (IOException unused4) {
                            }
                        }
                        x.a((Closeable) fileInputStream);
                    } catch (Exception unused5) {
                        fileInputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = null;
                    }
                } catch (Exception unused6) {
                    fileInputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    fileInputStream = null;
                }
            } catch (Exception unused7) {
                randomAccessFile = null;
                fileInputStream = null;
            } catch (Throwable th4) {
                th = th4;
                randomAccessFile = null;
                fileInputStream = null;
            }
            x.a(randomAccessFile);
        }
        return arrayList;
    }

    private void a() {
        SharedPreferences.Editor edit = this.f303a.edit();
        edit.putLong("last_upload_data_timestamp", System.currentTimeMillis() / 1000);
        edit.commit();
    }

    private void a(go goVar) {
        if (goVar.f560a != gi.AppInstallList || goVar.f561a.startsWith("same_")) {
            return;
        }
        SharedPreferences.Editor edit = this.f303a.edit();
        edit.putLong("dc_job_result_time_4", goVar.f559a);
        edit.putString("dc_job_result_4", bc.a(goVar.f561a));
        edit.commit();
    }

    /* renamed from: a, reason: collision with other method in class */
    private boolean m357a() {
        if (av.d(this.f12145a)) {
            return false;
        }
        if ((av.f(this.f12145a) || av.e(this.f12145a)) && !c()) {
            return true;
        }
        return (av.g(this.f12145a) && !b()) || av.h(this.f12145a);
    }
}
