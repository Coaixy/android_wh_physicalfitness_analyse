package com.tianmu.c.i.d;

import android.text.TextUtils;
import com.tianmu.TianmuSDK;
import com.tianmu.biz.utils.d1;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {
    private static b b;

    /* renamed from: a, reason: collision with root package name */
    private String f10656a;

    private b() {
        try {
            this.f10656a = TianmuSDK.getInstance().getContext().getPackageName();
        } catch (Exception unused) {
        }
    }

    public static b a() {
        if (b == null) {
            synchronized (b.class) {
                try {
                    if (b == null) {
                        b = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public void b(String str, String str2, String str3, boolean z) {
        com.tianmu.c.i.a.c a2 = a.b().a(str, str3);
        if (a2 != null) {
            a(a2, str2, z, str, true);
        } else {
            a("广告下载异常");
            com.tianmu.c.i.a.c.b(this.f10656a, str, str3);
        }
    }

    public void c(String str, String str2, String str3, boolean z) {
        com.tianmu.c.i.a.c a2 = a.b().a(str, str3);
        String a3 = com.tianmu.c.i.b.a.a(a2.d(), TianmuSDK.getInstance().getContext());
        a2.a(0L);
        try {
            File file = new File(a3);
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception unused) {
        }
        a2.l();
        com.tianmu.c.i.a.c.a(this.f10656a, str, str3);
    }

    private void a(com.tianmu.c.i.a.c cVar, String str, boolean z, String str2) {
        if (cVar != null) {
            cVar.a(str, z, str2);
        }
    }

    private void a(com.tianmu.c.i.a.c cVar, String str, boolean z, String str2, boolean z2) {
        if (cVar != null) {
            cVar.a(str, z, str2, z2);
        }
    }

    private void a(String str) {
        d1.a(str);
    }

    public void a(String str, String str2, String str3, String str4, boolean z, String str5, boolean z2) {
        String str6;
        try {
            String a2 = a.b().a(str);
            if (TextUtils.isEmpty(a2)) {
                a("下载地址有误");
                str6 = this.f10656a;
            } else {
                if (a.b().b(str2) != null) {
                    com.tianmu.c.i.a.c a3 = a.b().a(str2, str4);
                    if (a3 == null) {
                        a3 = a.b().a(str2, a2, str4, this.f10656a, str5);
                    }
                    a(a3, str3, z, str2, z2);
                    return;
                }
                a("下载信息有误");
                str6 = this.f10656a;
            }
            com.tianmu.c.i.a.c.b(str6, str2, str4);
        } catch (Exception e) {
            e.printStackTrace();
            a("下载失败了");
            com.tianmu.c.i.a.c.b(this.f10656a, str2, str4);
        }
    }

    public void a(String str, String str2, String str3, boolean z) {
        com.tianmu.c.i.a.c a2 = a.b().a(str, str3);
        if (a2 != null) {
            a(a2, str2, z, str);
        } else {
            a("广告暂停下载异常");
            com.tianmu.c.i.a.c.b(this.f10656a, str, str3);
        }
    }
}
