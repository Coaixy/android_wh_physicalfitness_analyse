package cn.fly.commons;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class x {

    /* renamed from: a, reason: collision with root package name */
    public static volatile String f1297a = null;
    public static volatile String b = null;
    public static volatile String c = null;
    public static volatile String d = null;
    public static volatile InternationalDomain e = null;
    public static volatile boolean f = true;
    public static volatile boolean g = false;
    public static volatile boolean h = false;
    public static volatile boolean i = true;
    public static volatile boolean j = false;
    public static volatile boolean k = true;
    public static volatile String l;
    private static AtomicBoolean m = new AtomicBoolean(false);
    private static final String n = b("011Kdk^gcYciIe2dkekhbckce1h");
    private static final String o = b("010AgbcjeefkcfehOg!ckceKh");
    private static final String p = b("0129dkSebVfj-e_cichdedbckceIh");
    private static final String q = b("009Vdkgbdkdkekhbckce8h");
    private static final String r = b("010 gbcjeeedch0dIdgckceYh");
    private static HashMap<String, HashMap<String, Object>> s = new HashMap<>();

    public static void a(Context context) {
        try {
            if (m.compareAndSet(false, true)) {
                try {
                    if (f1297a == null) {
                        String str = (String) FlyMeta.get(null, "custom-AppKey", String.class, null);
                        if (TextUtils.isEmpty(str)) {
                            str = (String) FlyMeta.get(null, b("0107gbcjeegjec iiYhb*ePdb"), String.class, null);
                        }
                        if (TextUtils.isEmpty(str)) {
                            String l2 = ae.b().l();
                            if (TextUtils.isEmpty(l2)) {
                                l2 = aa.i();
                            }
                            if (!TextUtils.isEmpty(l2)) {
                                c = l2;
                                ae.b().e(l2);
                            }
                        } else {
                            f1297a = str;
                            c = str;
                            ae.b().e(str);
                        }
                    }
                    if (b == null) {
                        String str2 = (String) FlyMeta.get(null, "custom-AppSecret", String.class, null);
                        if (TextUtils.isEmpty(str2)) {
                            str2 = (String) FlyMeta.get(null, b("013GgbcjeegjecBiiPdk$ebYciYeh"), String.class, null);
                        }
                        if (TextUtils.isEmpty(str2)) {
                            str2 = (String) FlyMeta.get(null, b("012!gbcjeegjecMiiEdk<e,ci.eh"), String.class, null);
                        }
                        if (TextUtils.isEmpty(str2)) {
                            String m2 = ae.b().m();
                            if (!TextUtils.isEmpty(m2)) {
                                d = m2;
                            }
                        } else {
                            b = str2;
                            d = str2;
                            ae.b().f(str2);
                        }
                    }
                } catch (Throwable unused) {
                }
                try {
                    String str3 = (String) FlyMeta.get(null, "custom-Domain", String.class, null);
                    if (TextUtils.isEmpty(str3)) {
                        str3 = (String) FlyMeta.get(null, b("006Qekcjce]cVch;d"), String.class, null);
                    }
                    if (str3 != null) {
                        e = InternationalDomain.domainOf(str3);
                    }
                } catch (Throwable unused2) {
                    e = InternationalDomain.DEFAULT;
                }
                l = (String) FlyMeta.get(null, "custom-OdVivoAppId", String.class, null);
                if (TextUtils.isEmpty(l)) {
                    l = (String) FlyMeta.get(null, b("015;gbcjeegjfgcbfjchcccjecQii>ddcb"), String.class, null);
                }
                Class cls = Boolean.TYPE;
                Boolean bool = Boolean.FALSE;
                f = ((Boolean) FlyMeta.get(null, "custom-Https", cls, bool)).booleanValue();
                g = ((Boolean) FlyMeta.get(null, b("009Wgbcjeegjej9hhiKeh"), cls, bool)).booleanValue();
                Object obj = FlyMeta.get(null, "custom-V6", cls);
                if (obj != null) {
                    h = ((Boolean) obj).booleanValue();
                } else {
                    h = ((Boolean) FlyMeta.get(null, b("006(gbcjeegjfjgg"), cls, bool)).booleanValue();
                }
                Object obj2 = FlyMeta.get(null, "custom-elog", cls);
                if (obj2 != null) {
                    i = ((Boolean) obj2).booleanValue();
                } else {
                    i = ((Boolean) FlyMeta.get(null, b("008IgbcjeegjLefQcjdi"), cls, Boolean.TRUE)).booleanValue();
                }
                Object obj3 = FlyMeta.get(null, "custom-GPP", cls);
                if (obj3 != null) {
                    j = ((Boolean) obj3).booleanValue();
                } else {
                    j = ((Boolean) FlyMeta.get(null, b("0076gbcjeegjhcfkfk"), cls, bool)).booleanValue();
                }
                Object obj4 = FlyMeta.get(null, "custom-Nerr", cls);
                if (obj4 != null) {
                    k = ((Boolean) obj4).booleanValue();
                }
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }

    public static String b(String str) {
        return C1257r.a(str, 98);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0059 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T> T a(java.lang.String r8, java.lang.Class<T> r9, cn.fly.commons.FlyProduct r10) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.commons.x.a(java.lang.String, java.lang.Class, cn.fly.commons.FlyProduct):java.lang.Object");
    }

    public static <T> T a(String str) {
        try {
            Bundle bundle = cn.fly.tools.b.c.a(FlySDK.getContext()).d().a(FlySDK.getContext().getPackageName(), 128).metaData;
            if (bundle == null) {
                return null;
            }
            T t = (T) bundle.get(str);
            if (b("0090gbcjeegjejNhhi7eh").equals(str) && t != null && (t instanceof String)) {
                return (T) Boolean.valueOf(b("003Ndb:eCeh").equalsIgnoreCase(String.valueOf(t)));
            }
            if (t != null) {
                return t;
            }
            return null;
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return null;
        }
    }

    private static String a(FlyProduct flyProduct) {
        String str = "FlySDK.mt";
        if (flyProduct != null) {
            try {
                String productTag = flyProduct.getProductTag();
                if (b("008Kdkejecfifhdkekhb").equals(productTag)) {
                    str = n;
                } else if (b("006Idkgbdkdkekhb").equals(productTag)) {
                    str = q;
                } else if (b("007Lgbfgeieddddfhb").equals(productTag)) {
                    str = r;
                } else if (b("007Fgbfgeifkdjdkej").equals(productTag)) {
                    str = o;
                } else if (b("009<dkfhdcfjfhfiddfbhk").equals(productTag)) {
                    str = p;
                }
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
        return str;
    }
}
