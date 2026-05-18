package com.alipay.apmobilesecuritysdk.a;

import android.content.Context;
import android.os.Environment;
import com.alipay.apmobilesecuritysdk.d.e;
import com.alipay.apmobilesecuritysdk.e.b;
import com.alipay.apmobilesecuritysdk.e.g;
import com.alipay.apmobilesecuritysdk.e.h;
import com.alipay.apmobilesecuritysdk.e.i;
import com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper;
import com.alipay.security.mobile.module.http.model.c;
import com.alipay.security.mobile.module.http.model.d;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private Context f2329a;
    private com.alipay.apmobilesecuritysdk.b.a b = com.alipay.apmobilesecuritysdk.b.a.a();
    private int c = 4;

    public a(Context context) {
        this.f2329a = context;
    }

    private c b(Map<String, String> map) {
        String str;
        String str2;
        String str3;
        b b;
        b c;
        String str4 = "";
        try {
            Context context = this.f2329a;
            d dVar = new d();
            String a2 = com.alipay.security.mobile.module.a.a.a(map, "appName", "");
            String a3 = com.alipay.security.mobile.module.a.a.a(map, "sessionId", "");
            String a4 = com.alipay.security.mobile.module.a.a.a(map, "rpcVersion", "");
            String a5 = a(context, a2);
            String securityToken = UmidSdkWrapper.getSecurityToken(context);
            String d = h.d(context);
            if (com.alipay.security.mobile.module.a.a.b(a3)) {
                dVar.c = a3;
            } else {
                dVar.c = a5;
            }
            dVar.d = securityToken;
            dVar.e = d;
            dVar.f2442a = "android";
            com.alipay.apmobilesecuritysdk.e.c c2 = com.alipay.apmobilesecuritysdk.e.d.c(context);
            if (c2 != null) {
                str2 = c2.f2333a;
                str = c2.c;
            } else {
                str = "";
                str2 = str;
            }
            if (com.alipay.security.mobile.module.a.a.a(str2) && (c = com.alipay.apmobilesecuritysdk.e.a.c(context)) != null) {
                str2 = c.f2332a;
                str = c.c;
            }
            com.alipay.apmobilesecuritysdk.e.c b2 = com.alipay.apmobilesecuritysdk.e.d.b();
            if (b2 != null) {
                str4 = b2.f2333a;
                str3 = b2.c;
            } else {
                str3 = "";
            }
            if (com.alipay.security.mobile.module.a.a.a(str4) && (b = com.alipay.apmobilesecuritysdk.e.a.b()) != null) {
                str4 = b.f2332a;
                str3 = b.c;
            }
            dVar.h = str2;
            dVar.g = str4;
            dVar.j = a4;
            if (com.alipay.security.mobile.module.a.a.a(str2)) {
                dVar.b = str4;
                dVar.i = str3;
            } else {
                dVar.b = str2;
                dVar.i = str;
            }
            dVar.f = e.a(context, map);
            return com.alipay.security.mobile.module.http.d.b(this.f2329a, this.b.c()).a(dVar);
        } catch (Throwable th) {
            th.printStackTrace();
            com.alipay.apmobilesecuritysdk.c.a.a(th);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0201 A[Catch: Exception -> 0x0071, TryCatch #0 {Exception -> 0x0071, blocks: (B:3:0x0006, B:5:0x0037, B:8:0x0041, B:11:0x00c4, B:14:0x01e7, B:16:0x0201, B:18:0x0209, B:20:0x020f, B:22:0x0215, B:24:0x021b, B:30:0x00d8, B:32:0x00f0, B:37:0x00fd, B:38:0x010d, B:39:0x0114, B:44:0x0126, B:46:0x0176, B:48:0x0180, B:49:0x0188, B:51:0x0195, B:53:0x019f, B:54:0x01a7, B:55:0x01a3, B:56:0x0184, B:58:0x0058, B:60:0x0066, B:63:0x0074, B:65:0x007a, B:68:0x0085, B:71:0x008e, B:74:0x009b, B:78:0x00aa, B:81:0x00b7), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0209 A[Catch: Exception -> 0x0071, TryCatch #0 {Exception -> 0x0071, blocks: (B:3:0x0006, B:5:0x0037, B:8:0x0041, B:11:0x00c4, B:14:0x01e7, B:16:0x0201, B:18:0x0209, B:20:0x020f, B:22:0x0215, B:24:0x021b, B:30:0x00d8, B:32:0x00f0, B:37:0x00fd, B:38:0x010d, B:39:0x0114, B:44:0x0126, B:46:0x0176, B:48:0x0180, B:49:0x0188, B:51:0x0195, B:53:0x019f, B:54:0x01a7, B:55:0x01a3, B:56:0x0184, B:58:0x0058, B:60:0x0066, B:63:0x0074, B:65:0x007a, B:68:0x0085, B:71:0x008e, B:74:0x009b, B:78:0x00aa, B:81:0x00b7), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d8 A[Catch: Exception -> 0x0071, TryCatch #0 {Exception -> 0x0071, blocks: (B:3:0x0006, B:5:0x0037, B:8:0x0041, B:11:0x00c4, B:14:0x01e7, B:16:0x0201, B:18:0x0209, B:20:0x020f, B:22:0x0215, B:24:0x021b, B:30:0x00d8, B:32:0x00f0, B:37:0x00fd, B:38:0x010d, B:39:0x0114, B:44:0x0126, B:46:0x0176, B:48:0x0180, B:49:0x0188, B:51:0x0195, B:53:0x019f, B:54:0x01a7, B:55:0x01a3, B:56:0x0184, B:58:0x0058, B:60:0x0066, B:63:0x0074, B:65:0x007a, B:68:0x0085, B:71:0x008e, B:74:0x009b, B:78:0x00aa, B:81:0x00b7), top: B:2:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(java.util.Map<java.lang.String, java.lang.String> r10) {
        /*
            Method dump skipped, instructions count: 579
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.apmobilesecuritysdk.a.a.a(java.util.Map):int");
    }

    public static String a(Context context) {
        String b = b(context);
        return com.alipay.security.mobile.module.a.a.a(b) ? h.f(context) : b;
    }

    private static String b(Context context) {
        try {
            String b = i.b();
            if (!com.alipay.security.mobile.module.a.a.a(b)) {
                return b;
            }
            com.alipay.apmobilesecuritysdk.e.c b2 = com.alipay.apmobilesecuritysdk.e.d.b(context);
            if (b2 != null) {
                i.a(b2);
                String str = b2.f2333a;
                if (com.alipay.security.mobile.module.a.a.b(str)) {
                    return str;
                }
            }
            b b3 = com.alipay.apmobilesecuritysdk.e.a.b(context);
            if (b3 == null) {
                return "";
            }
            i.a(b3);
            String str2 = b3.f2332a;
            return com.alipay.security.mobile.module.a.a.b(str2) ? str2 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String a(Context context, String str) {
        try {
            b();
            String a2 = i.a(str);
            if (!com.alipay.security.mobile.module.a.a.a(a2)) {
                return a2;
            }
            String a3 = g.a(context, str);
            i.a(str, a3);
            return !com.alipay.security.mobile.module.a.a.a(a3) ? a3 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    private static void b() {
        try {
            String[] strArr = {"device_feature_file_name", "wallet_times", "wxcasxx_v3", "wxcasxx_v4", "wxxzyy_v1"};
            for (int i = 0; i < 5; i++) {
                String str = strArr[i];
                File file = new File(Environment.getExternalStorageDirectory(), ".SystemConfig/" + str);
                if (file.exists() && file.canWrite()) {
                    file.delete();
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static boolean a() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String[] strArr = {"2017-01-27 2017-01-28", "2017-11-10 2017-11-11", "2017-12-11 2017-12-12"};
        int random = (int) (Math.random() * 24.0d * 60.0d * 60.0d);
        for (int i = 0; i < 3; i++) {
            try {
                String[] split = strArr[i].split(PPSLabelView.Code);
                if (split != null && split.length == 2) {
                    Date date = new Date();
                    Date parse = simpleDateFormat.parse(split[0] + " 00:00:00");
                    Date parse2 = simpleDateFormat.parse(split[1] + " 23:59:59");
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(parse2);
                    calendar.add(13, random);
                    Date time = calendar.getTime();
                    if (date.after(parse) && date.before(time)) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
