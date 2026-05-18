package cn.fly.commons;

import android.content.Context;
import android.text.TextUtils;
import cn.fly.commons.a;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetCommunicator;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    static volatile String f1257a = null;
    private static volatile Boolean b = null;
    private static volatile String c = null;
    private static volatile boolean d = false;
    private static HashSet<String> e = new HashSet<>();

    public static boolean a() {
        return !c.b();
    }

    public static String b() {
        if (a()) {
            return null;
        }
        if (TextUtils.isEmpty(f1257a)) {
            String d2 = a.a().d();
            if (!TextUtils.isEmpty(d2) && TextUtils.isEmpty(f1257a)) {
                f1257a = d2;
            }
        }
        return f1257a;
    }

    public static HashMap<String, Object> c() {
        return a.a().f();
    }

    public static a.c d() {
        a.a();
        return a.b();
    }

    public static String a(Context context) {
        return cn.fly.tools.b.c.a(context).d().ap();
    }

    public static String a(FlyProduct flyProduct) {
        HashMap<String, Object> b2 = b(flyProduct);
        if (b2 != null) {
            return (String) b2.get(NetCommunicator.KEY_DUID);
        }
        return null;
    }

    public static synchronized HashMap<String, Object> b(FlyProduct flyProduct) {
        boolean z;
        HashMap<String, Object> hashMap;
        synchronized (f.class) {
            if (flyProduct != null) {
                try {
                    ad.a(flyProduct);
                    z = !e.contains(flyProduct.getProductTag());
                    if (z) {
                        e.add(flyProduct.getProductTag());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                z = false;
            }
            if (TextUtils.isEmpty(f1257a)) {
                f1257a = a.a().e();
                z = true;
            }
            FlyLog.getInstance().d("aut pro: " + flyProduct + ", ndReg: " + z + ", hsReged: " + d, new Object[0]);
            if (z || !d) {
                a.a().a(flyProduct, new cn.fly.tools.utils.d<Void>() { // from class: cn.fly.commons.f.1
                    @Override // cn.fly.tools.utils.d
                    public void a(Void r1) {
                    }
                });
                d = true;
            }
            if (b == null) {
                String b2 = ae.b().b("key_curr_passed_duid", (String) null);
                c = b2;
                if (!TextUtils.isEmpty(b2) && !b2.equals(f1257a)) {
                    b = Boolean.TRUE;
                } else {
                    b = Boolean.FALSE;
                }
                ae.b().a("key_curr_passed_duid", f1257a);
            }
            hashMap = new HashMap<>();
            hashMap.put(NetCommunicator.KEY_DUID, f1257a);
            Boolean bool = b;
            bool.booleanValue();
            hashMap.put("isModified", bool);
            hashMap.put("duidPrevious", c);
        }
        return hashMap;
    }
}
