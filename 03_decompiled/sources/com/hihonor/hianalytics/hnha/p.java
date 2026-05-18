package com.hihonor.hianalytics.hnha;

import android.os.Build;
import android.text.TextUtils;
import com.hihonor.hianalytics.util.SystemUtils;
import com.hihonor.secure.android.common.encrypt.keystore.aes.AesGcmKS;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
class p {

    /* renamed from: a, reason: collision with root package name */
    private File f5110a = null;
    private RandomAccessFile b = null;
    private FileChannel c = null;
    private FileLock d = null;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;

    private String a(File file, String str) {
        if (!file.exists()) {
            return "";
        }
        return com.hihonor.hianalytics.util.f.c(new File(file.getPath(), "hianalytics_" + str));
    }

    private String f() {
        return y1.a(y1.a() + d1.a() + w1.a(), 4);
    }

    private String g() {
        if (TextUtils.isEmpty(this.f)) {
            this.f = h();
        }
        return this.f;
    }

    private String h() {
        return y1.a(f(), a("secondAssembly", "aprpap"), a("thirdAssembly", "febdoc"), a("fourthAssembly", "marfil"), a("fiveAssembly", "maywnj"));
    }

    private String i() {
        if (TextUtils.isEmpty(this.e)) {
            this.e = com.hihonor.hianalytics.util.f.a();
        }
        return this.e;
    }

    private boolean j() {
        return true;
    }

    private void k() {
        FileLock fileLock = this.d;
        if (fileLock != null) {
            try {
                fileLock.release();
            } catch (Throwable th) {
                j2.a("DataEncryptor", "releaseLockFile failE=" + SystemUtils.getDesensitizedException(th));
            }
        }
        com.hihonor.hianalytics.util.k.a(this.c);
        com.hihonor.hianalytics.util.k.a(this.b);
    }

    private void l() {
        try {
            if (!a()) {
                StringBuilder sb = new StringBuilder();
                sb.append("requestLockFile failByFile=");
                sb.append(this.f5110a);
                sb.append(",len=");
                File file = this.f5110a;
                sb.append(file == null ? 0L : file.length());
                j2.a("DataEncryptor", sb.toString());
                return;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.f5110a, "rw");
            this.b = randomAccessFile;
            this.c = randomAccessFile.getChannel();
            int i = 0;
            while (i < 5) {
                try {
                    this.d = this.c.lock();
                    j2.a("DataEncryptor", "requestLockFile retryTimes=" + i + ",success");
                    return;
                } catch (Throwable th) {
                    i++;
                    j2.a("DataEncryptor", "requestLockFile retryTimes=" + i + ",fail=" + SystemUtils.getDesensitizedException(th));
                    com.hihonor.hianalytics.util.k.a(1000L);
                }
            }
        } catch (Throwable th2) {
            j2.g("DataEncryptor", "requestLockFile failE=" + SystemUtils.getDesensitizedException(th2));
        }
    }

    public synchronized String b() {
        try {
            if (TextUtils.isEmpty(this.g)) {
                try {
                    l();
                    String e = e();
                    if (TextUtils.isEmpty(e)) {
                        String b = w1.b();
                        String b2 = b(b);
                        c(b2);
                        this.g = b;
                        e = b2;
                    } else {
                        this.g = a(e);
                    }
                    this.h = k.c().b(this.g);
                    this.i = k.c().b(e);
                    j2.a("DataEncryptor", "getAesKey nowKey=" + this.g + ",keyMd5=" + this.h + ",storeAesKey=" + e + ",storeKeyMd5=" + this.i);
                    k();
                } catch (Throwable th) {
                    k();
                    throw th;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.g;
    }

    public String c() {
        return this.h;
    }

    public String d() {
        return this.i;
    }

    public String e() {
        return u.b();
    }

    private String a(String str) {
        StringBuilder sb;
        String decrypt = j() ? AesGcmKS.decrypt("analytics_keystore_formal_new", str) : "";
        if (TextUtils.isEmpty(decrypt)) {
            j2.c("DataEncryptor", "deCrypt work key first version=" + Build.VERSION.SDK_INT);
            decrypt = (String) s1.a(str, g()).second;
            if (TextUtils.isEmpty(decrypt)) {
                decrypt = w1.b();
                c(b(decrypt));
                if (j()) {
                    sb = new StringBuilder();
                    sb.append(i());
                    sb.append("/");
                    sb.append("hianalytics");
                    v1.a(sb.toString());
                }
            } else if (j()) {
                c(b(decrypt));
                sb = new StringBuilder();
                sb.append(i());
                sb.append("/");
                sb.append("hianalytics");
                v1.a(sb.toString());
            }
        }
        return decrypt;
    }

    private String b(String str) {
        return j() ? AesGcmKS.encrypt("analytics_keystore_formal_new", str) : (String) s1.b(str, g()).second;
    }

    public void c(String str) {
        u.b(str);
        u.a(System.currentTimeMillis());
    }

    private String a(String str, String str2) {
        File file;
        StringBuilder sb = new StringBuilder();
        sb.append(i());
        String str3 = File.separator;
        sb.append(str3);
        sb.append(str);
        String a2 = a(new File(sb.toString()), str);
        if (TextUtils.isEmpty(a2)) {
            a2 = a(new File(i() + str3 + "hianalytics" + str3 + str2), str2);
            if (TextUtils.isEmpty(a2)) {
                a2 = w1.c();
                File file2 = new File(i() + str3 + "hianalytics" + str3 + str2);
                if (!file2.exists() && file2.mkdirs()) {
                    j2.g("HianalyticsSDK", "The secret key file creates the OK!");
                }
                file = new File(i() + str3 + "hianalytics" + str3 + str2, "hianalytics_" + str2);
            }
            return a2;
        }
        File file3 = new File(i() + str3 + str);
        v1.b(file3);
        if (file3.isDirectory() && file3.delete()) {
            j2.g("HianalyticsSDK", "The secret key file is Directory del! change new file");
        }
        File file4 = new File(i() + str3 + "hianalytics" + str3 + str2);
        if (!file4.exists() && file4.mkdirs()) {
            j2.g("HianalyticsSDK", "The secret key file creates the OK!");
        }
        file = new File(i() + str3 + "hianalytics" + str3 + str2, "hianalytics_" + str2);
        com.hihonor.hianalytics.util.f.a(file, a2);
        return a2;
    }

    private boolean a() {
        if (this.f5110a == null) {
            this.f5110a = new File(i(), "ha_lock_help");
        }
        if (!com.hihonor.hianalytics.util.f.a(this.f5110a)) {
            return false;
        }
        if (this.f5110a.length() <= 0) {
            com.hihonor.hianalytics.util.f.a(this.f5110a, "God is a dog!");
        }
        return this.f5110a.length() > 0;
    }
}
