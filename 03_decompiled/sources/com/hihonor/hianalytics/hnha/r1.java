package com.hihonor.hianalytics.hnha;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.hihonor.hianalytics.util.SystemUtils;
import com.hihonor.secure.android.common.encrypt.keystore.aes.AesGcmKS;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class r1 {
    private static r1 f;

    /* renamed from: a, reason: collision with root package name */
    private String f5119a;
    private String b;
    private Context c;
    private String d;
    private final com.hihonor.hianalytics.util.a e;

    private r1() {
        Context context = SystemUtils.getContext();
        this.c = context;
        this.d = context.getFilesDir().getPath();
        this.e = com.hihonor.hianalytics.util.g.d();
        a();
    }

    private String a(File file, String str) {
        if (!file.exists()) {
            return "";
        }
        return com.hihonor.hianalytics.util.f.c(new File(file.getPath(), "hianalytics_" + str));
    }

    public static r1 c() {
        r1 r1Var;
        synchronized (r1.class) {
            try {
                if (f == null) {
                    f = new r1();
                }
                r1Var = f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return r1Var;
    }

    public static String d() {
        return y1.a(y1.a() + d1.a() + w1.a(), 4);
    }

    private String e() {
        if (TextUtils.isEmpty(this.f5119a)) {
            this.f5119a = f();
        }
        return this.f5119a;
    }

    private String f() {
        return y1.a(d(), a("secondAssembly", "aprpap"), a("thirdAssembly", "febdoc"), a("fourthAssembly", "marfil"), a("fiveAssembly", "maywnj"));
    }

    private String g() {
        return this.d;
    }

    private boolean h() {
        return true;
    }

    public synchronized String b() {
        String a2;
        try {
            if (TextUtils.isEmpty(this.b)) {
                String a3 = this.e.a("oldKey", "");
                if (TextUtils.isEmpty(a3)) {
                    String a4 = this.e.a("PrivacyData", "");
                    if (TextUtils.isEmpty(a4)) {
                        a2 = w1.b();
                        c(b(a2));
                    } else {
                        a2 = a(a4);
                    }
                } else {
                    a2 = a(a3);
                }
                this.b = a2;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.b;
    }

    private String a(String str) {
        StringBuilder sb;
        String decrypt = h() ? AesGcmKS.decrypt("analytics_keystore_formal", str) : "";
        if (TextUtils.isEmpty(decrypt)) {
            j2.c("Aes128Key", "deCrypt work key first version=" + Build.VERSION.SDK_INT);
            decrypt = (String) s1.a(str, e()).second;
            if (TextUtils.isEmpty(decrypt)) {
                decrypt = w1.b();
                c(b(decrypt));
                if (h()) {
                    sb = new StringBuilder();
                    sb.append(SystemUtils.getContext().getFilesDir().getPath());
                    sb.append("/");
                    sb.append("hianalytics");
                    v1.a(sb.toString());
                }
            } else if (h()) {
                c(b(decrypt));
                sb = new StringBuilder();
                sb.append(SystemUtils.getContext().getFilesDir().getPath());
                sb.append("/");
                sb.append("hianalytics");
                v1.a(sb.toString());
            }
        }
        return decrypt;
    }

    private String b(String str) {
        return h() ? AesGcmKS.encrypt("analytics_keystore_formal", str) : (String) s1.b(str, e()).second;
    }

    private void c(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        this.e.b("PrivacyData", str);
        this.e.b("flashKeyTime", currentTimeMillis);
    }

    private String a(String str, String str2) {
        File file;
        StringBuilder sb = new StringBuilder();
        sb.append(g());
        String str3 = File.separator;
        sb.append(str3);
        sb.append(str);
        String a2 = a(new File(sb.toString()), str);
        if (TextUtils.isEmpty(a2)) {
            a2 = a(new File(g() + str3 + "hianalytics" + str3 + str2), str2);
            if (TextUtils.isEmpty(a2)) {
                a2 = w1.c();
                File file2 = new File(g() + str3 + "hianalytics" + str3 + str2);
                if (!file2.exists() && file2.mkdirs()) {
                    j2.g("HianalyticsSDK", "The secret key file creates the OK!");
                }
                file = new File(g() + str3 + "hianalytics" + str3 + str2, "hianalytics_" + str2);
            }
            return a2;
        }
        File file3 = new File(g() + str3 + str);
        v1.b(file3);
        if (file3.isDirectory() && file3.delete()) {
            j2.g("HianalyticsSDK", "The secret key file is Directory del! change new file");
        }
        File file4 = new File(g() + str3 + "hianalytics" + str3 + str2);
        if (!file4.exists() && file4.mkdirs()) {
            j2.g("HianalyticsSDK", "The secret key file creates the OK!");
        }
        file = new File(g() + str3 + "hianalytics" + str3 + str2, "hianalytics_" + str2);
        com.hihonor.hianalytics.util.f.a(file, a2);
        return a2;
    }

    private void a() {
        String str;
        if (this.e.a("isNewProcessMode", false)) {
            j2.a("Aes128Key", "checkToMoveSp alreadyNewMode");
            return;
        }
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            String a2 = com.hihonor.hianalytics.util.p.a("analytics_key", "analytics_key", "");
            this.e.b("oldKey", a2);
            try {
                long a3 = com.hihonor.hianalytics.util.p.a("analytics_key", "flashKeyTime", -1L);
                this.e.b("oldKeyTime", a3);
                String a4 = com.hihonor.hianalytics.util.p.a("Privacy_MY", "PrivacyData", "");
                this.e.b("PrivacyData", a4);
                long a5 = com.hihonor.hianalytics.util.p.a("Privacy_MY", "flashKeyTime", -1L);
                this.e.b("flashKeyTime", a5);
                long a6 = com.hihonor.hianalytics.util.p.a("Privacy_MY", "assemblyFlash", -1L);
                this.e.b("assemblyFlash", a6);
                str = "Aes128Key";
                try {
                    j2.a(str, "checkToMoveSp finished,componentTime=" + a6 + ",oldTime=" + a3 + ",newTime=" + a5 + ",spendTime=" + (SystemClock.elapsedRealtime() - elapsedRealtime) + ",oldHaKey=" + SystemUtils.a(a2) + ",newHaKey=" + SystemUtils.a(a4));
                } catch (Throwable th) {
                    th = th;
                    try {
                        j2.g(str, "checkToMoveSp fail=" + SystemUtils.getDesensitizedException(th));
                    } finally {
                        this.e.c("isNewProcessMode", true);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                str = "Aes128Key";
            }
        } catch (Throwable th3) {
            th = th3;
            str = "Aes128Key";
        }
    }
}
