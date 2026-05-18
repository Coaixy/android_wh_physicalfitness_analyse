package com.xiaomi.push;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.acse.ottn.p3;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.igexin.assist.control.xiaomi.XmSystemUtils;
import com.igexin.assist.sdk.AssistPushConsts;
import com.opos.acs.st.STManager;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private static volatile int f12288a = 0;

    /* renamed from: a, reason: collision with other field name */
    private static Map<String, n> f879a = null;
    private static int b = -1;

    public static int a() {
        int i;
        if (f12288a == 0) {
            try {
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.a("get isMIUI failed", th);
                f12288a = 0;
            }
            if (TextUtils.isEmpty(m705a(XmSystemUtils.KEY_VERSION_CODE)) && TextUtils.isEmpty(m705a(XmSystemUtils.KEY_VERSION_MIUI)) && TextUtils.isEmpty(m705a("ro.mi.os.version.code")) && TextUtils.isEmpty(m705a("ro.mi.os.version.name"))) {
                i = 2;
                f12288a = i;
                com.xiaomi.channel.commonutils.logger.b.b("isMIUI's value is: " + f12288a);
            }
            i = 1;
            f12288a = i;
            com.xiaomi.channel.commonutils.logger.b.b("isMIUI's value is: " + f12288a);
        }
        return f12288a;
    }

    public static int b() {
        String m705a = m705a("ro.mi.os.version.code");
        if (TextUtils.isEmpty(m705a) || !TextUtils.isDigitsOnly(m705a)) {
            return 0;
        }
        return Integer.parseInt(m705a);
    }

    public static String c() {
        return m705a("ro.mi.os.version.name");
    }

    public static String d() {
        return m705a("ro.mi.os.version.incremental");
    }

    public static String e() {
        return m715e() ? d() : Build.VERSION.INCREMENTAL;
    }

    public static String f() {
        return m705a(XmSystemUtils.KEY_VERSION_MIUI);
    }

    public static String g() {
        return m705a("ro.build.characteristics");
    }

    public static String h() {
        return m705a("ro.product.manufacturer");
    }

    public static int a(Context context) {
        String m705a = m705a(XmSystemUtils.KEY_VERSION_CODE);
        if (TextUtils.isEmpty(m705a) || !TextUtils.isDigitsOnly(m705a)) {
            return 0;
        }
        return Integer.parseInt(m705a);
    }

    public static int b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 0).versionCode;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: c, reason: collision with other method in class */
    public static boolean m713c() {
        if (b < 0) {
            b = !m716f() ? 1 : 0;
        }
        return b > 0;
    }

    /* renamed from: d, reason: collision with other method in class */
    public static boolean m714d() {
        return !n.China.name().equalsIgnoreCase(a(m710b()).name());
    }

    /* renamed from: e, reason: collision with other method in class */
    public static boolean m715e() {
        return a(1);
    }

    /* renamed from: f, reason: collision with other method in class */
    public static boolean m716f() {
        String str;
        String str2 = "";
        try {
            str = q.a(XmSystemUtils.KEY_VERSION_CODE, "");
        } catch (Exception unused) {
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            try {
                str2 = q.a("ro.mi.os.version.code", "");
            } catch (Exception unused2) {
            }
        } else {
            str2 = str;
        }
        return !TextUtils.isEmpty(str2);
    }

    public static n a(String str) {
        n b2 = b(str);
        return b2 == null ? n.Global : b2;
    }

    private static n b(String str) {
        m706a();
        return f879a.get(str.toUpperCase());
    }

    /* renamed from: a, reason: collision with other method in class */
    public static String m704a() {
        int a2 = s.a();
        return (!m707a() || a2 <= 0) ? "" : a2 < 2 ? "alpha" : a2 < 3 ? "development" : "stable";
    }

    /* renamed from: b, reason: collision with other method in class */
    public static String m710b() {
        String a2 = q.a("ro.miui.region", "");
        if (TextUtils.isEmpty(a2)) {
            a2 = q.a("persist.sys.oppo.region", "");
        }
        if (TextUtils.isEmpty(a2)) {
            a2 = q.a("ro.oppo.regionmark", "");
        }
        if (TextUtils.isEmpty(a2)) {
            a2 = q.a("ro.vendor.oplus.regionmark", "");
        }
        if (TextUtils.isEmpty(a2)) {
            a2 = q.a(com.huawei.openalliance.ad.utils.n.Code, "");
        }
        if (TextUtils.isEmpty(a2)) {
            a2 = q.a("ro.csc.countryiso_code", "");
        }
        if (TextUtils.isEmpty(a2)) {
            a2 = m711b(q.a("ro.product.country.region", ""));
        }
        if (TextUtils.isEmpty(a2)) {
            a2 = q.a("gsm.vivo.countrycode", "");
        }
        if (TextUtils.isEmpty(a2)) {
            a2 = q.a("persist.sys.oem.region", "");
        }
        if (TextUtils.isEmpty(a2)) {
            a2 = q.a("ro.product.locale.region", "");
        }
        if (TextUtils.isEmpty(a2)) {
            a2 = q.a("persist.sys.country", "");
        }
        if (!TextUtils.isEmpty(a2)) {
            com.xiaomi.channel.commonutils.logger.b.m131a("get region from system, region = ".concat(String.valueOf(a2)));
        }
        if (!TextUtils.isEmpty(a2)) {
            return a2;
        }
        String country = Locale.getDefault().getCountry();
        com.xiaomi.channel.commonutils.logger.b.m131a("locale.default.country = ".concat(String.valueOf(country)));
        return country;
    }

    public static String a(Intent intent) {
        if (intent == null) {
            return null;
        }
        return intent.toString() + PPSLabelView.Code + a(intent.getExtras());
    }

    /* renamed from: b, reason: collision with other method in class */
    private static String m711b(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String[] split = str.split("-");
        return split.length > 0 ? split[0] : str;
    }

    public static String a(Bundle bundle) {
        String a2;
        StringBuilder sb = new StringBuilder("Bundle[");
        if (bundle == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            boolean z = true;
            for (String str : bundle.keySet()) {
                if (!z) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append('=');
                Object obj = bundle.get(str);
                if (obj instanceof int[]) {
                    a2 = Arrays.toString((int[]) obj);
                } else if (obj instanceof byte[]) {
                    a2 = Arrays.toString((byte[]) obj);
                } else if (obj instanceof boolean[]) {
                    a2 = Arrays.toString((boolean[]) obj);
                } else if (obj instanceof short[]) {
                    a2 = Arrays.toString((short[]) obj);
                } else if (obj instanceof long[]) {
                    a2 = Arrays.toString((long[]) obj);
                } else if (obj instanceof float[]) {
                    a2 = Arrays.toString((float[]) obj);
                } else if (obj instanceof double[]) {
                    a2 = Arrays.toString((double[]) obj);
                } else if (obj instanceof String[]) {
                    a2 = Arrays.toString((String[]) obj);
                } else if (obj instanceof CharSequence[]) {
                    a2 = Arrays.toString((CharSequence[]) obj);
                } else if (obj instanceof Parcelable[]) {
                    a2 = Arrays.toString((Parcelable[]) obj);
                } else if (obj instanceof Bundle) {
                    a2 = a((Bundle) obj);
                } else {
                    sb.append(obj);
                    z = false;
                }
                sb.append(a2);
                z = false;
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* renamed from: b, reason: collision with other method in class */
    public static boolean m712b() {
        return a() == 2;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static String m705a(String str) {
        try {
            try {
                return (String) ax.a("android.os.SystemProperties", p3.f, str, "");
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.d("fail to get property. ".concat(String.valueOf(e)));
                return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    private static void m706a() {
        if (f879a != null) {
            return;
        }
        HashMap hashMap = new HashMap();
        f879a = hashMap;
        hashMap.put("CN", n.China);
        Map<String, n> map = f879a;
        n nVar = n.Europe;
        map.put("FI", nVar);
        f879a.put("SE", nVar);
        f879a.put("NO", nVar);
        f879a.put("FO", nVar);
        f879a.put("EE", nVar);
        f879a.put("LV", nVar);
        f879a.put("LT", nVar);
        f879a.put("BY", nVar);
        f879a.put("MD", nVar);
        f879a.put("UA", nVar);
        f879a.put("PL", nVar);
        f879a.put("CZ", nVar);
        f879a.put("SK", nVar);
        f879a.put("HU", nVar);
        f879a.put("DE", nVar);
        f879a.put("AT", nVar);
        f879a.put("CH", nVar);
        f879a.put("LI", nVar);
        f879a.put("GB", nVar);
        f879a.put("IE", nVar);
        f879a.put("NL", nVar);
        f879a.put("BE", nVar);
        f879a.put("LU", nVar);
        f879a.put("FR", nVar);
        f879a.put("RO", nVar);
        f879a.put("BG", nVar);
        f879a.put("RS", nVar);
        f879a.put("MK", nVar);
        f879a.put("AL", nVar);
        f879a.put("GR", nVar);
        f879a.put("SI", nVar);
        f879a.put("HR", nVar);
        f879a.put("IT", nVar);
        f879a.put("SM", nVar);
        f879a.put("MT", nVar);
        f879a.put("ES", nVar);
        f879a.put(AssistPushConsts.MSG_VALUE_PAYLOAD, nVar);
        f879a.put("AD", nVar);
        f879a.put("CY", nVar);
        f879a.put("DK", nVar);
        f879a.put("IS", nVar);
        f879a.put("UK", nVar);
        f879a.put("EL", nVar);
        f879a.put("RU", n.Russia);
        f879a.put(STManager.REGION_OF_IN, n.India);
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m707a() {
        return a() == 1;
    }

    public static boolean a(int i) {
        String m705a = m705a("ro.mi.os.version.code");
        return !TextUtils.isEmpty(m705a) && TextUtils.isDigitsOnly(m705a) && Integer.parseInt(m705a) >= i;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m708a(Context context) {
        return context != null && m709a(context.getPackageName());
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m709a(String str) {
        return "com.xiaomi.xmsf".equals(str);
    }
}
