package com.alipay.sdk.app.statistic;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.packet.impl.d;
import com.alipay.sdk.packet.impl.e;
import com.alipay.sdk.util.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class a {

    /* renamed from: com.alipay.sdk.app.statistic.a$a, reason: collision with other inner class name */
    public static final class C0072a {

        /* renamed from: a, reason: collision with root package name */
        private static final String f2363a = "RecordPref";
        private static final String b = "alipay_cashier_statistic_record";

        private C0072a() {
        }

        public static synchronized String a(Context context, String str, String str2) {
            synchronized (C0072a.class) {
                try {
                    com.alipay.sdk.util.c.a(f2363a, "stat append " + str2 + " , " + str);
                    if (context != null && !TextUtils.isEmpty(str)) {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = UUID.randomUUID().toString();
                        }
                        C0073a b2 = b(context);
                        if (b2.f2364a.size() > 20) {
                            b2.f2364a.clear();
                        }
                        b2.f2364a.put(str2, str);
                        a(context, b2);
                        return str2;
                    }
                    return null;
                } finally {
                }
            }
        }

        private static synchronized C0073a b(Context context) {
            synchronized (C0072a.class) {
                try {
                    String b2 = g.b(null, context, b, null);
                    if (TextUtils.isEmpty(b2)) {
                        return new C0073a();
                    }
                    return new C0073a(b2);
                } catch (Throwable th) {
                    com.alipay.sdk.util.c.a(th);
                    return new C0073a();
                }
            }
        }

        /* renamed from: com.alipay.sdk.app.statistic.a$a$a, reason: collision with other inner class name */
        public static final class C0073a {

            /* renamed from: a, reason: collision with root package name */
            final LinkedHashMap<String, String> f2364a = new LinkedHashMap<>();

            public C0073a() {
            }

            public String a() {
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (Map.Entry<String, String> entry : this.f2364a.entrySet()) {
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(entry.getKey()).put(entry.getValue());
                        jSONArray.put(jSONArray2);
                    }
                    return jSONArray.toString();
                } catch (Throwable th) {
                    com.alipay.sdk.util.c.a(th);
                    return new JSONArray().toString();
                }
            }

            public C0073a(String str) {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                        this.f2364a.put(jSONArray2.getString(0), jSONArray2.getString(1));
                    }
                } catch (Throwable th) {
                    com.alipay.sdk.util.c.a(th);
                }
            }
        }

        public static synchronized String a(Context context) {
            synchronized (C0072a.class) {
                com.alipay.sdk.util.c.a(f2363a, "stat peek");
                if (context == null) {
                    return null;
                }
                C0073a b2 = b(context);
                if (b2.f2364a.isEmpty()) {
                    return null;
                }
                try {
                    return b2.f2364a.entrySet().iterator().next().getValue();
                } catch (Throwable th) {
                    com.alipay.sdk.util.c.a(th);
                    return null;
                }
            }
        }

        public static synchronized int a(Context context, String str) {
            synchronized (C0072a.class) {
                com.alipay.sdk.util.c.a(f2363a, "stat remove " + str);
                if (context != null && !TextUtils.isEmpty(str)) {
                    C0073a b2 = b(context);
                    if (b2.f2364a.isEmpty()) {
                        return 0;
                    }
                    try {
                        ArrayList arrayList = new ArrayList();
                        for (Map.Entry<String, String> entry : b2.f2364a.entrySet()) {
                            if (str.equals(entry.getValue())) {
                                arrayList.add(entry.getKey());
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            b2.f2364a.remove((String) it.next());
                        }
                        a(context, b2);
                        return arrayList.size();
                    } catch (Throwable th) {
                        com.alipay.sdk.util.c.a(th);
                        int size = b2.f2364a.size();
                        a(context, new C0073a());
                        return size;
                    }
                }
                return 0;
            }
        }

        private static synchronized void a(Context context, C0073a c0073a) {
            synchronized (C0072a.class) {
                if (c0073a == null) {
                    try {
                        c0073a = new C0073a();
                    } catch (Throwable th) {
                        com.alipay.sdk.util.c.a(th);
                    }
                }
                g.a(null, context, b, c0073a.a());
            }
        }
    }

    public static final class b {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static synchronized boolean b(Context context, String str) {
            synchronized (b.class) {
                try {
                    com.alipay.sdk.util.c.a(com.alipay.sdk.cons.a.x, "stat sub " + str);
                    try {
                        if ((com.alipay.sdk.data.a.p().g() ? new d() : new e()).a((com.alipay.sdk.sys.a) null, context, str) == null) {
                            return false;
                        }
                        C0072a.a(context, str);
                        return true;
                    } catch (Throwable th) {
                        com.alipay.sdk.util.c.a(th);
                        return false;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public static synchronized void a(Context context, com.alipay.sdk.app.statistic.b bVar, String str, String str2) {
            synchronized (b.class) {
                if (context == null || bVar == null || str == null) {
                    return;
                }
                a(context, bVar.a(str), str2);
            }
        }

        public static synchronized void a(Context context) {
            synchronized (b.class) {
                a(context, null, null);
            }
        }

        private static synchronized void a(final Context context, final String str, String str2) {
            synchronized (b.class) {
                if (context == null) {
                    return;
                }
                try {
                    if (!TextUtils.isEmpty(str)) {
                        C0072a.a(context, str, str2);
                    }
                    new Thread(new Runnable() { // from class: com.alipay.sdk.app.statistic.a.b.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (TextUtils.isEmpty(str) || b.b(context, str)) {
                                for (int i = 0; i < 4; i++) {
                                    String a2 = C0072a.a(context);
                                    if (TextUtils.isEmpty(a2) || !b.b(context, a2)) {
                                        return;
                                    }
                                }
                            }
                        }
                    }).start();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        private static final String f2366a = "alipay_cashier_statistic_v";

        public static synchronized long a(Context context) {
            long j;
            synchronized (c.class) {
                long j2 = 0;
                try {
                    String b = g.b(null, context, f2366a, null);
                    if (!TextUtils.isEmpty(b)) {
                        j2 = Long.parseLong(b);
                    }
                } catch (Throwable unused) {
                }
                j = j2 + 1;
                try {
                    g.a(null, context, f2366a, Long.toString(j));
                } catch (Throwable unused2) {
                }
            }
            return j;
        }
    }

    private a() {
    }

    public static synchronized void a(Context context, com.alipay.sdk.sys.a aVar, String str, String str2) {
        synchronized (a.class) {
            if (context == null || aVar == null) {
                return;
            }
            try {
                C0072a.a(context, aVar.u.a(str), str2);
            } catch (Throwable th) {
                com.alipay.sdk.util.c.a(th);
            }
        }
    }

    public static synchronized void b(Context context, com.alipay.sdk.sys.a aVar, String str, String str2) {
        synchronized (a.class) {
            if (context == null || aVar == null) {
                return;
            }
            b.a(context, aVar.u, str, str2);
        }
    }

    public static void b(com.alipay.sdk.sys.a aVar, String str, String str2, String str3) {
        if (aVar == null) {
            return;
        }
        aVar.u.b(str, str2, str3);
    }

    public static synchronized void a(Context context) {
        synchronized (a.class) {
            b.a(context);
        }
    }

    public static void a(com.alipay.sdk.sys.a aVar, String str, Throwable th) {
        if (aVar == null || th == null) {
            return;
        }
        aVar.u.a(str, th.getClass().getSimpleName(), th);
    }

    public static void a(com.alipay.sdk.sys.a aVar, String str, String str2, Throwable th, String str3) {
        if (aVar == null) {
            return;
        }
        aVar.u.a(str, str2, th, str3);
    }

    public static void a(com.alipay.sdk.sys.a aVar, String str, String str2, Throwable th) {
        if (aVar == null) {
            return;
        }
        aVar.u.a(str, str2, th);
    }

    public static void a(com.alipay.sdk.sys.a aVar, String str, String str2, String str3) {
        if (aVar == null) {
            return;
        }
        aVar.u.a(str, str2, str3);
    }

    public static void a(com.alipay.sdk.sys.a aVar, String str, String str2) {
        if (aVar == null) {
            return;
        }
        aVar.u.a(str, str2);
    }
}
