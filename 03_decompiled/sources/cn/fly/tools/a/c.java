package cn.fly.tools.a;

import android.content.Context;
import cn.fly.commons.x;
import cn.fly.commons.z;
import cn.fly.tools.utils.DH;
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
public class c implements cn.fly.tools.a.a {

    public static class b {

        public static class a {

            /* renamed from: a, reason: collision with root package name */
            private boolean f1359a;
        }

        /* renamed from: cn.fly.tools.a.c$b$b, reason: collision with other inner class name */
        public static final class C0029b {

            /* renamed from: a, reason: collision with root package name */
            private transient ClassLoader f1360a;
            private transient Class<?> b;
            private transient Object c;
            private transient Object d;
            private transient Object[] e;
            private transient String f;
            private transient Class<?> g;
            private transient Object h;
            private transient long i;
            private transient long j;
            private transient long k;
            private transient int l;
            private transient int m;
            private transient int n;
            private transient int o;
            private transient int p;
            private volatile transient int q;
            private transient int r;
            private transient int s;
            private transient int t;
            private transient int u;
            private transient int v;
            private transient int w;
            private transient int x;
            private transient short y;
            private transient short z;
        }

        /* renamed from: cn.fly.tools.a.c$b$c, reason: collision with other inner class name */
        public static final class C0030c extends a {

            /* renamed from: a, reason: collision with root package name */
            private C0029b f1361a;
            private C0029b b;
            private Object[] c;
            private long d;
            private int e;
        }

        public static final class d {

            /* renamed from: a, reason: collision with root package name */
            private final f f1362a = null;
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
            private MethodType d;
            private f e;
            private final MethodType c = null;

            /* renamed from: a, reason: collision with root package name */
            protected final int f1363a = 0;
            protected final long b = 0;
        }

        public static final class g extends f {
            private final C0029b c = null;
        }

        public static class h {

            /* renamed from: a, reason: collision with root package name */
            private static int f1364a;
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
        private static long f1358a = 0;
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
        private static long l = 0;
        private static boolean m = false;

        private static synchronized void a(int i2) {
            synchronized (a.class) {
                z.a().a("usf", Integer.valueOf(i2)).h();
            }
        }

        private static synchronized boolean b() {
            synchronized (a.class) {
                int intValue = ((Integer) z.a().b("usf", -1)).intValue();
                if (intValue == 1) {
                    f.a("3xu ckFe f", new String[0]);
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
                    f.a("3xu ckHpCz " + str, new String[0]);
                    return false;
                }
                int length2 = b.g.class.getDeclaredFields().length;
                String str2 = str + "|f" + length2;
                if (length2 != 1) {
                    f.a("3xu ckHpCz " + str2, new String[0]);
                    return false;
                }
                int length3 = b.d.class.getDeclaredFields().length;
                String str3 = str2 + "|f" + length3;
                if (length3 != 2) {
                    f.a("3xu ckHpCz " + str3, new String[0]);
                    return false;
                }
                int length4 = b.C0029b.class.getDeclaredFields().length;
                String str4 = str3 + "|f" + length4;
                if (length4 != 26) {
                    f.a("3xu ckHpCz " + str4, new String[0]);
                    return false;
                }
                int length5 = b.a.class.getDeclaredFields().length;
                String str5 = str4 + "|f" + length5;
                if (length5 != 1) {
                    f.a("3xu ckHpCz " + str5, new String[0]);
                    return false;
                }
                int length6 = b.C0030c.class.getDeclaredFields().length;
                String str6 = str5 + "|f" + length6;
                if (length6 != 5) {
                    f.a("3xu ckHpCz " + str6, new String[0]);
                    return false;
                }
                int length7 = b.h.class.getDeclaredFields().length;
                String str7 = str6 + "|f" + length7;
                if (length7 != 4) {
                    f.a("3xu ckHpCz " + str7, new String[0]);
                    return false;
                }
                int length8 = b.i.class.getDeclaredMethods().length;
                String str8 = str7 + "|m" + length8;
                if (length8 < 2) {
                    f.a("3xu ckHpCz " + str8, new String[0]);
                    return false;
                }
                int length9 = b.e.class.getDeclaredMethods().length;
                String str9 = str8 + "|m" + length9;
                if (length9 >= 1) {
                    return true;
                }
                f.a("3xu ckHpCz " + str9, new String[0]);
                return false;
            } catch (Throwable th) {
                f.a(th);
                return false;
            }
        }

        public static synchronized boolean a() throws Throwable {
            Field[] declaredFields;
            synchronized (a.class) {
                f.a("3xu ck", new String[0]);
                if (DH.SyncMtd.getOSVersionIntForFly() < 29) {
                    return false;
                }
                if (C0031c.a()) {
                    if (!b() || !d()) {
                        return false;
                    }
                    try {
                        declaredFields = b.C0030c.class.getDeclaredFields();
                        int length = declaredFields.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length) {
                                break;
                            }
                            Field field = declaredFields[i2];
                            if (field.getType() == Long.TYPE) {
                                f1358a = C0031c.a(field);
                                break;
                            }
                            i2++;
                        }
                    } catch (Throwable unused) {
                    }
                    if (a("", f1358a)) {
                        return false;
                    }
                    int length2 = declaredFields.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length2) {
                            break;
                        }
                        Field field2 = declaredFields[i3];
                        if (field2.getType() == b.C0029b.class) {
                            b = C0031c.a(field2);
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
                            c = C0031c.a(field3);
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
                        if (field4.getType() == b.C0029b.class) {
                            d = C0031c.a(field4);
                            break;
                        }
                        i5++;
                    }
                    if (a("", d)) {
                        return false;
                    }
                    Field[] declaredFields4 = b.C0029b.class.getDeclaredFields();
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
                                f = C0031c.a(field5);
                            } else if (i7 == 2) {
                                e = C0031c.a(field5);
                            } else if (i7 == 3) {
                                g = C0031c.a(field5);
                                break;
                            }
                            i7++;
                        }
                        i6++;
                    }
                    if (a("", f)) {
                        return false;
                    }
                    if (a("", e)) {
                        return false;
                    }
                    if (a("", g)) {
                        return false;
                    }
                    Field[] declaredFields5 = b.d.class.getDeclaredFields();
                    int length6 = declaredFields5.length;
                    int i8 = 0;
                    while (true) {
                        if (i8 >= length6) {
                            break;
                        }
                        Field field6 = declaredFields5[i8];
                        if (field6.getType() == Member.class) {
                            h = C0031c.a(field6);
                            break;
                        }
                        i8++;
                    }
                    if (a("", h)) {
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
                                j3 = C0031c.a(MethodHandles.lookup().unreflect(method), c);
                                i10++;
                            } else if (i10 == 2) {
                                method.setAccessible(true);
                                j2 = C0031c.a(MethodHandles.lookup().unreflect(method), c);
                                break;
                            }
                        }
                        i9++;
                    }
                    long j4 = j2 - j3;
                    i = j4;
                    if (a("", j4)) {
                        return false;
                    }
                    long a2 = (j3 - C0031c.a(b.i.class, e)) - i;
                    j = a2;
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
                    long a3 = C0031c.a(methodHandle2, c);
                    long a4 = C0031c.a(methodHandle, c) - a3;
                    k = a4;
                    if (a("", a4)) {
                        return false;
                    }
                    long a5 = a3 - C0031c.a(b.h.class, f);
                    l = a5;
                    if (a("", a5)) {
                        return false;
                    }
                    c.b();
                    c();
                }
                m = true;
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
                    if (m && b2) {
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
                            long a2 = C0031c.a(cls, e);
                            if (a2 != 0) {
                                int a3 = C0031c.a(a2);
                                for (int i3 = 0; i3 < a3; i3++) {
                                    long j2 = (i3 * i) + a2 + j;
                                    C0031c.a(method, f1358a, j2);
                                    if (x.b("006^hdch6d;ch>hBhf").equals(method.getName())) {
                                        C0031c.a(declaredConstructor, f1358a, j2);
                                        C0031c.a(declaredConstructor, b, cls);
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
                    throw new Throwable("x1 " + m + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + b2);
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
                    if (m && b2) {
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
                            long a2 = C0031c.a(cls, e);
                            if (a2 != 0) {
                                int a3 = C0031c.a(a2);
                                for (int i3 = 0; i3 < a3; i3++) {
                                    C0031c.a(method, f1358a, (i3 * i) + a2 + j);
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
                    throw new Throwable("x2 " + m + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + b2);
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
                    if (m && b2) {
                        if (DH.SyncMtd.getOSVersionIntForFly() >= 26) {
                            for (Field field : b.h.class.getDeclaredFields()) {
                                if (field.getType() == Integer.TYPE && (obj != null || (field.getModifiers() & 8) != 0)) {
                                    field.setAccessible(true);
                                    methodHandle = MethodHandles.lookup().unreflectGetter(field);
                                    break;
                                }
                            }
                            methodHandle = null;
                            if (methodHandle != null) {
                                long a2 = C0031c.a(cls, obj == null ? g : f);
                                if (a2 != 0) {
                                    int a3 = C0031c.a(a2);
                                    for (int i2 = 0; i2 < a3; i2++) {
                                        C0031c.a(methodHandle, c, (i2 * k) + a2 + l);
                                        C0031c.a(methodHandle, d, (Object) null);
                                        try {
                                            MethodHandles.Lookup lookup = MethodHandles.lookup();
                                            Method method = lookup.getClass().getMethod(x.b("012=ciYe.cc[ecf=ekchciNebh"), MethodHandle.class);
                                            method.setAccessible(true);
                                            method.invoke(lookup, methodHandle);
                                        } catch (Throwable unused) {
                                        }
                                        Field field2 = (Field) C0031c.b(C0031c.b(methodHandle, d), h);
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
                        throw new Throwable("x33");
                    }
                    throw new Throwable("x3 " + m + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + b2);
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
                f.a("3xu ckZr " + str2.substring(0, str2.length() - 1), new String[0]);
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
            String str = ("" + fVar.c + fVar.d + fVar.e + "00") + "" + new b.g().c;
            b.d dVar = new b.d();
            String str2 = str + "" + dVar.b + dVar.f1362a;
            b.C0029b c0029b = new b.C0029b();
            String str3 = (str2 + "" + c0029b.f1360a + c0029b.b + c0029b.c + c0029b.d + Arrays.toString(c0029b.e) + c0029b.f + c0029b.g + c0029b.h + c0029b.i + c0029b.j + c0029b.k + c0029b.l + c0029b.m + c0029b.n + c0029b.o + c0029b.p + c0029b.q + c0029b.r + c0029b.s + c0029b.t + c0029b.u + c0029b.v + c0029b.w + c0029b.x + ((int) c0029b.y) + ((int) c0029b.z)) + "" + new b.a().f1359a;
            b.C0030c c0030c = new b.C0030c();
            String str4 = str3 + "" + c0030c.f1361a + c0030c.b + Arrays.toString(c0030c.c) + c0030c.d + c0030c.e;
            b.h hVar = new b.h();
            String str5 = str4 + "" + hVar.c + hVar.d + b.h.f1364a + b.h.b;
            new b.i();
            b.i.c();
            b.i.d();
            b.e.b(new Object[0]);
            new b.e(new Object[]{str5});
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

    /* renamed from: cn.fly.tools.a.c$c, reason: collision with other inner class name */
    public static class C0031c {

        /* renamed from: a, reason: collision with root package name */
        private static Object f1365a;
        private static Method b;

        public static boolean a() throws Throwable {
            Object invoke = a(Class.forName(x.b("015IehcfTd[ckcechehMbMckdj_dLehJc@deXe")), x.b("009(diYeh3dj:dFeh_c2de!e"), new Class[0]).invoke(null, null);
            f1365a = invoke;
            return invoke != null;
        }

        public static Object b(Object obj, long j) throws Throwable {
            return a(f1365a.getClass(), x.b("009DdiReh%fgeegfYebh"), Object.class, Long.TYPE).invoke(f1365a, obj, Long.valueOf(j));
        }

        public static long a(Object obj, long j) throws Throwable {
            return ((Long) a(f1365a.getClass(), x.b("007(di*ehRedcjPdGdi"), Object.class, Long.TYPE).invoke(f1365a, obj, Long.valueOf(j))).longValue();
        }

        public static void a(Object obj, long j, long j2) throws Throwable {
            Class<?> cls = f1365a.getClass();
            String b2 = x.b("007iEcfBhJedcjGdLdi");
            Class cls2 = Long.TYPE;
            a(cls, b2, Object.class, cls2, cls2).invoke(f1365a, obj, Long.valueOf(j), Long.valueOf(j2));
        }

        public static void a(Object obj, long j, Object obj2) throws Throwable {
            a(f1365a.getClass(), x.b("009iQcf.h+fgeegf.ebh"), Object.class, Long.TYPE, Object.class).invoke(f1365a, obj, Long.valueOf(j), obj2);
        }

        public static int a(long j) throws Throwable {
            return ((Integer) a(f1365a.getClass(), x.b("006Sdi:eh;ddSdh"), Long.TYPE).invoke(f1365a, Long.valueOf(j))).intValue();
        }

        public static long a(Field field) throws Throwable {
            return ((Long) a(f1365a.getClass(), x.b("017Zcjeegf;ebh.fbch*efYcbfgdedeeh_eh"), Field.class).invoke(f1365a, field)).longValue();
        }

        private static Method a(Class cls, String str, Class... clsArr) throws Throwable {
            try {
                if (b == null) {
                    b = Class.class.getDeclaredMethod(x.b("017,diZeh4ekWebfcQciXe2cbgb5ehgPcjcb"), String.class, Class[].class);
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
