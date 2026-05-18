package com.xiaomi.channel.commonutils.logger;

import android.content.Context;
import android.os.Process;
import com.xiaomi.push.j;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static int f11776a = 2;

    /* renamed from: a, reason: collision with other field name */
    private static Context f31a = null;

    /* renamed from: a, reason: collision with other field name */
    private static boolean f37a = false;

    /* renamed from: b, reason: collision with other field name */
    private static boolean f38b = false;

    /* renamed from: a, reason: collision with other field name */
    private static String f34a = "XMPush-" + Process.myPid();

    /* renamed from: a, reason: collision with other field name */
    private static LoggerInterface f32a = new a();

    /* renamed from: a, reason: collision with other field name */
    private static final HashMap<Integer, Long> f35a = new HashMap<>();
    private static final HashMap<Integer, String> b = new HashMap<>();

    /* renamed from: a, reason: collision with other field name */
    private static final Integer f33a = -1;

    /* renamed from: a, reason: collision with other field name */
    private static AtomicInteger f36a = new AtomicInteger(1);

    public static class a implements LoggerInterface {

        /* renamed from: a, reason: collision with root package name */
        private String f11777a = b.f34a;

        @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
        public void log(String str) {
        }

        @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
        public void setTag(String str) {
            this.f11777a = str;
        }

        @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
        public void log(String str, Throwable th) {
        }
    }

    public static int a() {
        return f11776a;
    }

    private static String b() {
        return "[Tid:" + Thread.currentThread().getId() + "] ";
    }

    public static void c(String str) {
        if (m135a(0)) {
            a(1, m130a(str));
        }
    }

    public static void d(String str) {
        if (m135a(4)) {
            a(4, m130a(str));
        }
    }

    public static void e(String str) {
        if (f37a) {
            m131a(str);
            return;
        }
        m130a(str);
        if (f38b) {
            return;
        }
        m131a(str);
    }

    public static Integer a(String str) {
        if (f11776a > 1) {
            return f33a;
        }
        Integer valueOf = Integer.valueOf(f36a.incrementAndGet());
        f35a.put(valueOf, Long.valueOf(System.currentTimeMillis()));
        b.put(valueOf, str);
        f32a.log(str + " starts");
        return valueOf;
    }

    private static String b(String str, String str2) {
        return b() + a(str, str2);
    }

    public static void c(String str, String str2) {
        if (m135a(4)) {
            a(4, b(str, str2));
        }
    }

    public static void d(String str, String str2) {
        if (f37a) {
            m132a(str, str2);
            return;
        }
        b(str, str2);
        if (f38b) {
            return;
        }
        m132a(str, str2);
    }

    public static void b(String str) {
        if (m135a(0)) {
            a(0, m130a(str));
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    private static String m130a(String str) {
        return b() + str;
    }

    /* renamed from: b, reason: collision with other method in class */
    public static void m136b(String str, String str2) {
        if (m135a(1)) {
            a(1, b(str, str2));
        }
    }

    public static String a(String str, String str2) {
        return "[" + str + "] " + str2;
    }

    public static void b(String str, Object... objArr) {
        if (m135a(1)) {
            a(1, a(str, objArr));
        }
    }

    private static String a(String str, Object... objArr) {
        StringBuilder sb = new StringBuilder();
        sb.append("[Tid:");
        sb.append(Thread.currentThread().getId());
        sb.append("] ");
        sb.append("[");
        sb.append(str);
        sb.append("] ");
        if (objArr != null && objArr.length > 0) {
            for (Object obj : objArr) {
                sb.append(obj);
            }
        }
        return sb.toString();
    }

    public static void a(int i) {
        if (i < 0 || i > 5) {
            a(2, "set log level as ".concat(String.valueOf(i)));
        }
        f11776a = i;
    }

    public static void a(int i, String str) {
        if (i >= f11776a) {
            f32a.log(str);
        } else if (m134a()) {
            StringBuilder sb = new StringBuilder("-->log(");
            sb.append(i);
            sb.append("): ");
            sb.append(str);
        }
    }

    public static void a(int i, String str, Throwable th) {
        if (i >= f11776a) {
            f32a.log(str, th);
        } else if (m134a()) {
            StringBuilder sb = new StringBuilder("-->log(");
            sb.append(i);
            sb.append("): ");
            sb.append(str);
        }
    }

    public static void a(int i, Throwable th) {
        if (i >= f11776a) {
            f32a.log("", th);
        } else if (m134a()) {
            StringBuilder sb = new StringBuilder("-->log(");
            sb.append(i);
            sb.append("): ");
        }
    }

    public static void a(Context context) {
        f31a = context;
        if (j.m708a(context)) {
            f37a = true;
        }
        if (j.m707a()) {
            f38b = true;
        }
    }

    public static void a(LoggerInterface loggerInterface) {
        f32a = loggerInterface;
    }

    public static void a(Integer num) {
        if (f11776a <= 1) {
            HashMap<Integer, Long> hashMap = f35a;
            if (hashMap.containsKey(num)) {
                long longValue = hashMap.remove(num).longValue();
                String remove = b.remove(num);
                long currentTimeMillis = System.currentTimeMillis() - longValue;
                f32a.log(remove + " ends in " + currentTimeMillis + " ms");
            }
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m131a(String str) {
        if (m135a(2)) {
            a(2, m130a(str));
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m132a(String str, String str2) {
        if (m135a(2)) {
            a(2, b(str, str2));
        }
    }

    public static void a(String str, Throwable th) {
        if (m135a(4)) {
            a(4, m130a(str), th);
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m133a(String str, Object... objArr) {
        if (m135a(2)) {
            a(2, a(str, objArr));
        }
    }

    public static void a(Throwable th) {
        if (m135a(4)) {
            a(4, th);
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    private static boolean m134a() {
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    private static boolean m135a(int i) {
        return i >= f11776a || m134a();
    }
}
