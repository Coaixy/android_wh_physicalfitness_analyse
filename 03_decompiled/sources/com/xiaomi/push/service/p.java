package com.xiaomi.push.service;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.igexin.sdk.PushConsts;
import com.xiaomi.push.service.am;
import com.xiaomi.push.t;
import java.util.Locale;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    public final int f12402a;

    /* renamed from: a, reason: collision with other field name */
    public final String f1039a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public p(String str, String str2, String str3, String str4, String str5, String str6, int i) {
        this.f1039a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.f12402a = i;
    }

    private static boolean b(Context context) {
        return context.getPackageName().equals("com.xiaomi.xmsf");
    }

    public am.b a(XMPushService xMPushService) {
        am.b bVar = new am.b(xMPushService);
        a(bVar, xMPushService, xMPushService.m749b(), "c");
        return bVar;
    }

    public am.b a(am.b bVar, Context context, h hVar, String str) {
        bVar.f970a = context.getPackageName();
        bVar.f973b = this.f1039a;
        bVar.h = this.c;
        bVar.c = this.b;
        bVar.g = "5";
        bVar.d = "XMPUSH-PASS";
        bVar.f972a = false;
        t.a aVar = new t.a();
        aVar.a("sdk_ver", 48).a("cpvn", "6_0_1-C").a("cpvc", Integer.valueOf(PushConsts.MIN_OPEN_FEEDBACK_ACTION)).a("country_code", b.a(context).b()).a("region", b.a(context).a()).a("miui_vn", com.xiaomi.push.j.f()).a("miui_vc", Integer.valueOf(com.xiaomi.push.j.a(context))).a("xmsf_vc", Integer.valueOf(com.xiaomi.push.g.a(context, "com.xiaomi.xmsf"))).a("android_ver", Integer.valueOf(Build.VERSION.SDK_INT)).a("n_belong_to_app", Boolean.valueOf(af.m763a(context))).a("systemui_vc", Integer.valueOf(com.xiaomi.push.r.a(context)));
        if (com.xiaomi.push.j.m715e()) {
            aVar.a("os_vm", com.xiaomi.push.j.c());
            aVar.a("os_vc", Integer.valueOf(com.xiaomi.push.j.b()));
        }
        String a2 = a(context);
        if (!TextUtils.isEmpty(a2)) {
            aVar.a("latest_country_code", a2);
        }
        String g = com.xiaomi.push.j.g();
        if (!TextUtils.isEmpty(g)) {
            aVar.a("device_ch", g);
        }
        String h = com.xiaomi.push.j.h();
        if (!TextUtils.isEmpty(h)) {
            aVar.a("device_mfr", h);
        }
        bVar.e = aVar.toString();
        String str2 = b(context) ? "1000271" : this.d;
        t.a aVar2 = new t.a();
        aVar2.a("appid", str2).a("locale", Locale.getDefault().toString()).a("sync", 1);
        if (m824a(context)) {
            aVar2.a("ab", str);
        }
        bVar.f = aVar2.toString();
        bVar.f969a = hVar;
        return bVar;
    }

    private static String a(Context context) {
        if (!"com.xiaomi.xmsf".equals(context)) {
            return com.xiaomi.push.j.m710b();
        }
        if (!TextUtils.isEmpty(null)) {
            return null;
        }
        String m705a = com.xiaomi.push.j.m705a("ro.miui.region");
        return TextUtils.isEmpty(m705a) ? com.xiaomi.push.j.m705a("ro.product.locale.region") : m705a;
    }

    public static boolean a() {
        try {
            return com.xiaomi.push.s.a(null, "miui.os.Build").getField("IS_ALPHA_BUILD").getBoolean(null);
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m824a(Context context) {
        return "com.xiaomi.xmsf".equals(context.getPackageName()) && a();
    }
}
