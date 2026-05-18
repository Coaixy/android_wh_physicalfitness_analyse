package cn.fly.verify;

import android.text.TextUtils;
import cn.fly.tools.network.NetCommunicator;
import com.tianmu.http.constant.HttpConstant;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private static String f1603a;
    private static String b;
    private static String c;
    private static String d;

    public static String a() {
        if (TextUtils.isEmpty(f1603a)) {
            f1603a = "api-auth.zztfly.com";
        }
        return f1603a;
    }

    public static String b() {
        if (TextUtils.isEmpty(b)) {
            b = "conf-auth.zztfly.com";
        }
        return b;
    }

    public static String c() {
        if (TextUtils.isEmpty(c)) {
            c = "cdn-api-auth.zztfly.com";
        }
        return c;
    }

    public static String d() {
        if (TextUtils.isEmpty(d)) {
            d = "log-auth.zztfly.com";
        }
        return d;
    }

    public static String a(int i) {
        return a(i, null);
    }

    public static String a(int i, d dVar) {
        StringBuilder sb;
        String a2;
        String str;
        if (i != 1) {
            if (i == 2) {
                a2 = a(HttpConstant.HTTPS + b());
                str = "conf";
            } else if (i == 3) {
                a2 = a(HttpConstant.HTTPS + c());
                str = "cdn";
            } else if (i == 4) {
                a2 = a(HttpConstant.HTTPS + d());
                str = "log";
            } else {
                sb = new StringBuilder();
            }
            return a(a2, str, false, dVar);
        }
        sb = new StringBuilder();
        sb.append(HttpConstant.HTTPS);
        sb.append(a());
        return a(a(sb.toString()), "api", false, dVar);
    }

    private static String a(String str) {
        if (TextUtils.isEmpty(str) || str.endsWith("/")) {
            return str;
        }
        return str + "/";
    }

    private static String a(String str, String str2, boolean z, d dVar) {
        String str3;
        String str4;
        if (dVar != null) {
            try {
                dVar.a("bsdm_start", str2);
            } catch (Throwable th) {
                e.a().a(th);
                str3 = null;
            }
        }
        str3 = cn.fly.verify.util.a.a(FlyVerify.sdkTag, str2, str, z);
        if (dVar != null) {
            dVar.a("bsdm_end", str2);
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = str;
        }
        if (!str3.startsWith(HttpConstant.HTTPS)) {
            str3 = a(HttpConstant.HTTPS + str3);
        }
        try {
            str4 = NetCommunicator.dynamicModifyUrl(str3);
        } catch (Throwable th2) {
            e.a().a(th2);
            str4 = HttpConstant.HTTPS + str;
        }
        if (dVar != null) {
            dVar.a(str4.startsWith("https") ? "ck_https" : "ck_http", str2);
        }
        return str4;
    }
}
