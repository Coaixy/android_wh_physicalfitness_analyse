package cn.fly.tools.a;

import android.content.Context;
import android.os.Build;
import cn.fly.commons.m;
import cn.fly.commons.z;
import com.amap.api.col.p0003nsl.nt;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class d implements cn.fly.tools.a.a {

    public static class b {

        public static class a {

            /* renamed from: a, reason: collision with root package name */
            private boolean f1367a;
        }

        /* renamed from: cn.fly.tools.a.d$b$b, reason: collision with other inner class name */
        public static final class C0032b {

            /* renamed from: a, reason: collision with root package name */
            private transient ClassLoader f1368a;
            private transient Class<?> b;
            private transient Object c;
            private transient Object d;
            private transient Object[] e;
            private transient String f;
            private transient Class<?> g;
            private transient Object h;
            private transient long i;
            private transient long j;
            private transient int k;
            private transient int l;
            private transient int m;
            private transient int n;
            private transient int o;
            private volatile transient int p;
            private transient int q;
            private transient int r;
            private transient int s;
            private transient int t;
            private transient int u;
            private transient int v;
            private transient int w;
            private transient short x;
            private transient short y;
        }

        public static final class c extends a {

            /* renamed from: a, reason: collision with root package name */
            private C0032b f1369a;
            private C0032b b;
            private Object[] c;
            private long d;
            private int e;
        }

        /* renamed from: cn.fly.tools.a.d$b$d, reason: collision with other inner class name */
        public static final class C0033d {

            /* renamed from: a, reason: collision with root package name */
            private final f f1370a = null;
            private final Member b = null;
        }

        public static class e {
            /* JADX INFO: Access modifiers changed from: private */
            public static Object b(Object... objArr) {
                throw new IllegalStateException("i1");
            }

            private e(Object... objArr) {
                throw new IllegalStateException("i2");
            }
        }

        public static class f {
            private f d;
            private f e;
            private final MethodType c = null;

            /* renamed from: a, reason: collision with root package name */
            protected final int f1371a = 0;
            protected final long b = 0;
        }

        public static final class g extends f {
            private final Field c = null;
            private final C0032b d = null;
            private final long e = 0;
        }

        public static class h {

            /* renamed from: a, reason: collision with root package name */
            private static int f1372a;
            private static int b;
            private int c;
            private int d;
        }

        public static class i {
            /* JADX INFO: Access modifiers changed from: private */
            public static void c() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static void d() {
            }
        }
    }

    @Override // cn.fly.tools.a.a
    public Class b(String str) throws Throwable {
        return Class.forName(str);
    }

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static long f1366a = 0;
        private static long b = 0;
        private static long c = 0;
        private static long d = 0;
        private static long e = 0;
        private static long f = 0;
        private static long g = 0;
        private static long h = 0;
        private static long i = 0;
        private static long j = 0;
        private static long k = 0;
        private static boolean l = false;

        private static synchronized void a(int i2) {
            synchronized (a.class) {
                z.a().a("usf", Integer.valueOf(i2)).h();
            }
        }

        private static synchronized boolean b() {
            synchronized (a.class) {
                int intValue = ((Integer) z.a().b("usf", -1)).intValue();
                if (intValue == 1) {
                    f.a("36u ckFe f", new String[0]);
                    return false;
                }
                if (intValue != -1 && intValue != 0) {
                    return false;
                }
                a(1);
                return true;
            }
        }

        private static synchronized void c() {
            synchronized (a.class) {
                a(0);
            }
        }

        private static boolean d() {
            try {
                int length = b.f.class.getDeclaredFields().length;
                String str = "" + nt.i + length;
                if (length != 5) {
                    f.a("36u ckHpCz " + str, new String[0]);
                    return false;
                }
                int length2 = b.g.class.getDeclaredFields().length;
                String str2 = str + "|f" + length2;
                if (length2 != 3) {
                    f.a("36u ckHpCz " + str2, new String[0]);
                    return false;
                }
                int length3 = b.C0033d.class.getDeclaredFields().length;
                String str3 = str2 + "|f" + length3;
                if (length3 != 2) {
                    f.a("36u ckHpCz " + str3, new String[0]);
                    return false;
                }
                int length4 = b.C0032b.class.getDeclaredFields().length;
                String str4 = str3 + "|f" + length4;
                if (length4 != 25) {
                    f.a("36u ckHpCz " + str4, new String[0]);
                    return false;
                }
                int length5 = b.a.class.getDeclaredFields().length;
                String str5 = str4 + "|f" + length5;
                if (length5 != 1) {
                    f.a("36u ckHpCz " + str5, new String[0]);
                    return false;
                }
                int length6 = b.c.class.getDeclaredFields().length;
                String str6 = str5 + "|f" + length6;
                if (length6 != 5) {
                    f.a("36u ckHpCz " + str6, new String[0]);
                    return false;
                }
                int length7 = b.h.class.getDeclaredFields().length;
                String str7 = str6 + "|f" + length7;
                if (length7 != 4) {
                    f.a("36u ckHpCz " + str7, new String[0]);
                    return false;
                }
                int length8 = b.i.class.getDeclaredMethods().length;
                String str8 = str7 + "|m" + length8;
                if (length8 < 2) {
                    f.a("36u ckHpCz " + str8, new String[0]);
                    return false;
                }
                int length9 = b.e.class.getDeclaredMethods().length;
                String str9 = str8 + "|m" + length9;
                if (length9 >= 1) {
                    return true;
                }
                f.a("36u ckHpCz " + str9, new String[0]);
                return false;
            } catch (Throwable th) {
                f.a(th);
                return false;
            }
        }

        public static synchronized boolean a() throws Throwable {
            Field[] declaredFields;
            synchronized (a.class) {
                f.a("36u ck", new String[0]);
                if (Build.VERSION.SDK_INT < 29) {
                    return false;
                }
                if (c.a()) {
                    if (!b() || !d()) {
                        return false;
                    }
                    try {
                        declaredFields = b.c.class.getDeclaredFields();
                        int length = declaredFields.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length) {
                                break;
                            }
                            Field field = declaredFields[i2];
                            if (field.getType() == Long.TYPE) {
                                f1366a = c.a(field);
                                break;
                            }
                            i2++;
                        }
                    } catch (Throwable unused) {
                    }
                    if (a("", f1366a)) {
                        return false;
                    }
                    int length2 = declaredFields.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length2) {
                            break;
                        }
                        Field field2 = declaredFields[i3];
                        if (field2.getType() == b.C0032b.class) {
                            b = c.a(field2);
                            break;
                        }
                        i3++;
                    }
                    if (a("", b)) {
                        return false;
                    }
                    Field[] declaredFields2 = b.f.class.getDeclaredFields();
                    int length3 = declaredFields2.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length3) {
                            break;
                        }
                        Field field3 = declaredFields2[i4];
                        if (field3.getType() == Long.TYPE) {
                            c = c.a(field3);
                            break;
                        }
                        i4++;
                    }
                    if (a("", c)) {
                        return false;
                    }
                    Field[] declaredFields3 = b.g.class.getDeclaredFields();
                    int length4 = declaredFields3.length;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= length4) {
                            break;
                        }
                        Field field4 = declaredFields3[i5];
                        if (field4.getType() == b.C0032b.class) {
                            d = c.a(field4);
                            break;
                        }
                        i5++;
                    }
                    if (a("", d)) {
                        return false;
                    }
                    Field[] declaredFields4 = b.C0032b.class.getDeclaredFields();
                    int length5 = declaredFields4.length;
                    int i6 = 0;
                    int i7 = 1;
                    while (true) {
                        if (i6 >= length5) {
                            break;
                        }
                        Field field5 = declaredFields4[i6];
                        if (field5.getType() == Long.TYPE) {
                            if (i7 == 1) {
                                f = c.a(field5);
                                i7++;
                            } else if (i7 == 2) {
                                e = c.a(field5);
                                break;
                            }
                        }
                        i6++;
                    }
                    if (a("", f)) {
                        return false;
                    }
                    if (a("", e)) {
                        return false;
                    }
                    Field[] declaredFields5 = b.C0033d.class.getDeclaredFields();
                    int length6 = declaredFields5.length;
                    int i8 = 0;
                    while (true) {
                        if (i8 >= length6) {
                            break;
                        }
                        Field field6 = declaredFields5[i8];
                        if (field6.getType() == Member.class) {
                            g = c.a(field6);
                            break;
                        }
                        i8++;
                    }
                    if (a("", g)) {
                        return false;
                    }
                    Method[] declaredMethods = b.i.class.getDeclaredMethods();
                    int length7 = declaredMethods.length;
                    long j2 = 0;
                    int i9 = 0;
                    int i10 = 1;
                    long j3 = 0;
                    while (true) {
                        if (i9 >= length7) {
                            break;
                        }
                        Method method = declaredMethods[i9];
                        if (method.getReturnType() == Void.TYPE) {
                            if (i10 == 1) {
                                method.setAccessible(true);
                                j3 = c.a(MethodHandles.lookup().unreflect(method), c);
                                i10++;
                            } else if (i10 == 2) {
                                method.setAccessible(true);
                                j2 = c.a(MethodHandles.lookup().unreflect(method), c);
                                break;
                            }
                        }
                        i9++;
                    }
                    long j4 = j2 - j3;
                    h = j4;
                    if (a("", j4)) {
                        return false;
                    }
                    long a2 = (j3 - c.a(b.i.class, e)) - h;
                    i = a2;
                    if (a("", a2)) {
                        return false;
                    }
                    Field[] declaredFields6 = b.h.class.getDeclaredFields();
                    int length8 = declaredFields6.length;
                    MethodHandle methodHandle = null;
                    int i11 = 0;
                    int i12 = 1;
                    MethodHandle methodHandle2 = null;
                    while (true) {
                        if (i11 >= length8) {
                            break;
                        }
                        Field field7 = declaredFields6[i11];
                        if (field7.getType() == Integer.TYPE) {
                            if (i12 == 1) {
                                field7.setAccessible(true);
                                methodHandle2 = MethodHandles.lookup().unreflectGetter(field7);
                                i12++;
                            } else if (i12 == 2) {
                                field7.setAccessible(true);
                                methodHandle = MethodHandles.lookup().unreflectGetter(field7);
                                break;
                            }
                        }
                        i11++;
                    }
                    long a3 = c.a(methodHandle2, c);
                    long a4 = c.a(methodHandle, c) - a3;
                    j = a4;
                    if (a("", a4)) {
                        return false;
                    }
                    long a5 = a3 - c.a(b.h.class, f);
                    k = a5;
                    if (a("", a5)) {
                        return false;
                    }
                    d.b();
                    c();
                }
                l = true;
                return true;
            }
        }

        public static synchronized <T> T a(String str, Object... objArr) throws Throwable {
            T t;
            synchronized (a.class) {
                t = (T) a(Class.forName(str), objArr);
            }
            return t;
        }

        public static synchronized <T> T a(Class<?> cls, Object... objArr) throws Throwable {
            Method method;
            T t;
            synchronized (a.class) {
                try {
                    boolean b2 = b();
                    if (l && b2) {
                        Method[] declaredMethods = b.e.class.getDeclaredMethods();
                        int length = declaredMethods.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length) {
                                method = null;
                                break;
                            }
                            method = declaredMethods[i2];
                            if (method.getReturnType() == Object.class) {
                                break;
                            }
                            i2++;
                        }
                        if (method != null) {
                            Constructor declaredConstructor = b.e.class.getDeclaredConstructor(Object[].class);
                            declaredConstructor.setAccessible(true);
                            long a2 = c.a(cls, e);
                            if (a2 != 0) {
                                int a3 = c.a(a2);
                                for (int i3 = 0; i3 < a3; i3++) {
                                    long j2 = (i3 * h) + a2 + i;
                                    c.a(method, f1366a, j2);
                                    if (m.a("006'kgfk2gCfk'k;ki").equals(method.getName())) {
                                        c.a(declaredConstructor, f1366a, j2);
                                        c.a(declaredConstructor, b, cls);
                                        if (a(declaredConstructor.getParameterTypes(), objArr)) {
                                            try {
                                                t = (T) declaredConstructor.newInstance(objArr);
                                                c();
                                            } catch (Throwable unused) {
                                                continue;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                }
                            }
                            c();
                            throw new NoSuchMethodException("n1");
                        }
                        throw new Throwable("x22");
                    }
                    throw new Throwable("x1 " + l + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + b2);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return t;
        }

        public static synchronized <T> T a(String str, Object obj, String str2, Object... objArr) throws Throwable {
            T t;
            synchronized (a.class) {
                t = (T) a(Class.forName(str), obj, str2, objArr);
            }
            return t;
        }

        public static synchronized <T> T a(Class<?> cls, Object obj, String str, Object... objArr) throws Throwable {
            Method method;
            T t;
            synchronized (a.class) {
                try {
                    boolean b2 = b();
                    if (l && b2) {
                        Method[] declaredMethods = b.e.class.getDeclaredMethods();
                        int length = declaredMethods.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length) {
                                method = null;
                                break;
                            }
                            method = declaredMethods[i2];
                            if (method.getReturnType() == Object.class) {
                                break;
                            }
                            i2++;
                        }
                        if (method != null) {
                            method.setAccessible(true);
                            long a2 = c.a(cls, e);
                            if (a2 != 0) {
                                int a3 = c.a(a2);
                                for (int i3 = 0; i3 < a3; i3++) {
                                    c.a(method, f1366a, (i3 * h) + a2 + i);
                                    if (str.equals(method.getName()) && a(method.getParameterTypes(), objArr)) {
                                        try {
                                            t = (T) method.invoke(obj, objArr);
                                            c();
                                        } catch (Throwable unused) {
                                            continue;
                                        }
                                    }
                                }
                            }
                            c();
                            throw new NoSuchMethodException("n2");
                        }
                        throw new Throwable("x22");
                    }
                    throw new Throwable("x2 " + l + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + b2);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return t;
        }

        public static synchronized <T> T a(String str, String str2, Object obj) throws Throwable {
            T t;
            synchronized (a.class) {
                t = (T) a(Class.forName(str), str2, obj);
            }
            return t;
        }

        public static synchronized <T> T a(Class<?> cls, String str, Object obj) throws Throwable {
            MethodHandle methodHandle;
            T t;
            synchronized (a.class) {
                try {
                    boolean b2 = b();
                    if (l && b2) {
                        for (Field field : b.h.class.getDeclaredFields()) {
                            if (field.getType() == Integer.TYPE && (obj != null || (field.getModifiers() & 8) != 0)) {
                                field.setAccessible(true);
                                methodHandle = MethodHandles.lookup().unreflectGetter(field);
                                break;
                            }
                        }
                        methodHandle = null;
                        if (methodHandle != null) {
                            long a2 = c.a(cls, f);
                            if (a2 != 0) {
                                int a3 = c.a(a2);
                                for (int i2 = 0; i2 < a3; i2++) {
                                    c.a(methodHandle, c, (i2 * j) + a2 + k);
                                    c.a(methodHandle, d, (Object) null);
                                    try {
                                        MethodHandles.Lookup lookup = MethodHandles.lookup();
                                        Method method = lookup.getClass().getMethod(m.a("012Bfl)h6ff'hfiBhnfkflJhek"), MethodHandle.class);
                                        method.setAccessible(true);
                                        method.invoke(lookup, methodHandle);
                                    } catch (Throwable unused) {
                                    }
                                    Field field2 = (Field) c.b(c.b(methodHandle, d), g);
                                    if (field2.getName().equals(str)) {
                                        field2.setAccessible(true);
                                        try {
                                            t = (T) field2.get(obj);
                                            c();
                                        } catch (Throwable unused2) {
                                            continue;
                                        }
                                    }
                                }
                            }
                            c();
                            throw new NoSuchMethodException("n3");
                        }
                        throw new Throwable("x34");
                    }
                    throw new Throwable("x3 " + l + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + b2);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return t;
        }

        private static boolean a(String str, long j2) {
            if (j2 != 0) {
                return false;
            }
            try {
                String str2 = str + j2 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR;
                f.a("36u ckZr " + str2.substring(0, str2.length() - 1), new String[0]);
            } catch (Throwable unused) {
            }
            return true;
        }

        private static boolean a(Class<?>[] clsArr, Object[] objArr) {
            if ((clsArr != null && clsArr.length != 0) || (objArr != null && objArr.length != 0)) {
                if (clsArr.length != objArr.length) {
                    return false;
                }
                for (int i2 = 0; i2 < clsArr.length; i2++) {
                    if (clsArr[i2].isPrimitive()) {
                        Class<?> cls = clsArr[i2];
                        if (cls == Integer.TYPE && !(objArr[i2] instanceof Integer)) {
                            return false;
                        }
                        if (cls == Byte.TYPE && !(objArr[i2] instanceof Byte)) {
                            return false;
                        }
                        if (cls == Character.TYPE && !(objArr[i2] instanceof Character)) {
                            return false;
                        }
                        if (cls == Boolean.TYPE && !(objArr[i2] instanceof Boolean)) {
                            return false;
                        }
                        if (cls == Double.TYPE && !(objArr[i2] instanceof Double)) {
                            return false;
                        }
                        if (cls == Float.TYPE && !(objArr[i2] instanceof Float)) {
                            return false;
                        }
                        if (cls == Long.TYPE && !(objArr[i2] instanceof Long)) {
                            return false;
                        }
                        if (cls == Short.TYPE && !(objArr[i2] instanceof Short)) {
                            return false;
                        }
                    } else {
                        Object obj = objArr[i2];
                        if (obj != null && !clsArr[i2].isInstance(obj)) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b() {
        try {
            b.f fVar = new b.f();
            String str = "" + fVar.c + fVar.d + fVar.e + "00";
            b.g gVar = new b.g();
            String str2 = str + "" + gVar.d + gVar.c + 0L;
            b.C0033d c0033d = new b.C0033d();
            String str3 = str2 + "" + c0033d.b + c0033d.f1370a;
            b.C0032b c0032b = new b.C0032b();
            String str4 = (str3 + "" + c0032b.f1368a + c0032b.b + c0032b.c + c0032b.d + Arrays.toString(c0032b.e) + c0032b.f + c0032b.g + c0032b.h + c0032b.j + c0032b.i + c0032b.k + c0032b.l + c0032b.m + c0032b.n + c0032b.o + c0032b.p + c0032b.q + c0032b.r + c0032b.s + c0032b.t + c0032b.u + c0032b.v + c0032b.w + ((int) c0032b.x) + ((int) c0032b.y)) + "" + new b.a().f1367a;
            b.c cVar = new b.c();
            String str5 = str4 + "" + cVar.f1369a + cVar.b + Arrays.toString(cVar.c) + cVar.d + cVar.e;
            b.h hVar = new b.h();
            String str6 = str5 + "" + hVar.c + hVar.d + b.h.f1372a + b.h.b;
            new b.i();
            b.i.c();
            b.i.d();
            b.e.b(new Object[0]);
            new b.e(new Object[]{str6});
        } catch (Throwable unused) {
        }
    }

    public boolean a(Context context) {
        try {
            return a.a();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        private static Object f1373a;
        private static Method b;

        public static boolean a() throws Throwable {
            Object invoke = a(Class.forName(m.a("015Ahkfi=g,fnfhfkhkZeAfngm g]hkEf(gh2h")), m.a("009;gl2hkJgmUg3hkJfMgh4h"), new Class[0]).invoke(null, null);
            f1373a = invoke;
            return invoke != null;
        }

        public static Object b(Object obj, long j) throws Throwable {
            return a(f1373a.getClass(), m.a("009'gl@hkFijhhjiUhek"), Object.class, Long.TYPE).invoke(f1373a, obj, Long.valueOf(j));
        }

        public static long a(Object obj, long j) throws Throwable {
            return ((Long) a(f1373a.getClass(), m.a("007IglThkHhgfm@g_gl"), Object.class, Long.TYPE).invoke(f1373a, obj, Long.valueOf(j))).longValue();
        }

        public static void a(Object obj, long j, long j2) throws Throwable {
            Class<?> cls = f1373a.getClass();
            String a2 = m.a("007l=fiYkRhgfmSgYgl");
            Class cls2 = Long.TYPE;
            a(cls, a2, Object.class, cls2, cls2).invoke(f1373a, obj, Long.valueOf(j), Long.valueOf(j2));
        }

        public static void a(Object obj, long j, Object obj2) throws Throwable {
            a(f1373a.getClass(), m.a("009lHfiDkTijhhjiRhek"), Object.class, Long.TYPE, Object.class).invoke(f1373a, obj, Long.valueOf(j), obj2);
        }

        public static int a(long j) throws Throwable {
            return ((Integer) a(f1373a.getClass(), m.a("006%gl%hkZggKgk"), Long.TYPE).invoke(f1373a, Long.valueOf(j))).intValue();
        }

        public static long a(Field field) throws Throwable {
            return ((Long) a(f1373a.getClass(), m.a("017NfmhhjiThek$iefkRhiCfeijghghhkUhk"), Field.class).invoke(f1373a, field)).longValue();
        }

        private static Method a(Class cls, String str, Class... clsArr) throws Throwable {
            try {
                if (b == null) {
                    b = Class.class.getDeclaredMethod(m.a("017IglYhkEhn>heifHfl%hLfeje>hkj7fmfe"), String.class, Class[].class);
                }
                Method method = (Method) b.invoke(cls, str, clsArr);
                method.setAccessible(true);
                return method;
            } catch (Throwable unused) {
                Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            }
        }
    }

    @Override // cn.fly.tools.a.a
    public <T> T a(Class cls, Object obj, String str, Class[] clsArr, Object[] objArr, Class<?> cls2) throws Throwable {
        return (T) a.a((Class<?>) cls, obj, str, objArr);
    }

    @Override // cn.fly.tools.a.a
    public <T> T a(String str, Object obj, String str2, Class[] clsArr, Object[] objArr, Class<?> cls) throws Throwable {
        return (T) a.a(str, obj, str2, objArr);
    }

    @Override // cn.fly.tools.a.a
    public <T> T a(String str) throws Throwable {
        return (T) a.a(str, new Object[0]);
    }

    @Override // cn.fly.tools.a.a
    public <T> T a(String str, String str2, Object obj, Class<?> cls) throws Throwable {
        return (T) a.a(str, str2, obj);
    }

    @Override // cn.fly.tools.a.a
    public <T> T a(String str, Class[] clsArr, Object[] objArr) throws Throwable {
        return (T) a.a(str, objArr);
    }
}
