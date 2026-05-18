package cn.fly.tools.a;

import androidx.exifinterface.media.ExifInterface;
import cn.fly.commons.o;
import cn.fly.tools.xcrash.XCrash;
import com.alibaba.idst.nui.FileUtil;
import com.huawei.hms.ads.ContentClassification;
import java.util.AbstractMap;
import java.util.LinkedList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
class e implements cn.fly.tools.a.a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile e f1374a;

    public static final class a {

        /* renamed from: cn.fly.tools.a.e$a$a, reason: collision with other inner class name */
        public static final class C0034a {

            /* renamed from: a, reason: collision with root package name */
            private Object f1375a;
            private String b;
            private boolean c;

            public Object a(Class<?> cls) throws Throwable {
                return XCrash.get0(this.f1375a, this.b, this.c, a.c(cls));
            }

            private C0034a(Object obj, String str, boolean z) {
                this.f1375a = obj;
                this.b = str;
                this.c = z;
            }
        }

        public static final class b {

            /* renamed from: a, reason: collision with root package name */
            private Object f1376a;
            private String b;
            private boolean c;
            private LinkedList<AbstractMap.SimpleEntry<Class<?>, Object>> d;
            private Class<?> e;

            public <T, O extends T> b a(Class<T> cls, O o) {
                this.d.add(new AbstractMap.SimpleEntry<>(cls, o));
                return this;
            }

            private b(Object obj, String str, boolean z) {
                this.f1376a = obj;
                this.b = str;
                this.c = z;
                this.d = new LinkedList<>();
            }

            public b a(Class<?> cls) {
                this.e = cls;
                return this;
            }

            public Object a() throws Throwable {
                int size = this.d.size();
                String[] strArr = new String[size];
                Object[] objArr = new Object[size];
                if (!this.d.isEmpty()) {
                    for (int i = 0; i < size; i++) {
                        AbstractMap.SimpleEntry<Class<?>, Object> simpleEntry = this.d.get(i);
                        strArr[i] = a.c(simpleEntry.getKey());
                        objArr[i] = simpleEntry.getValue();
                    }
                }
                Class<?> cls = this.e;
                return XCrash.inv0(this.f1376a, this.b, this.c, cls == null ? ExifInterface.GPS_MEASUREMENT_INTERRUPTED : a.c(cls), strArr, objArr);
            }
        }

        public static Class<?> a(String str) throws Throwable {
            return XCrash.fC(str.replace(FileUtil.FILE_EXTENSION_SEPARATOR, o.a("001l")));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static String c(Class<?> cls) {
            if (cls == Byte.TYPE) {
                return "B";
            }
            if (cls == Short.TYPE) {
                return ExifInterface.LATITUDE_SOUTH;
            }
            if (cls == Integer.TYPE) {
                return "I";
            }
            if (cls == Long.TYPE) {
                return ContentClassification.AD_CONTENT_CLASSIFICATION_J;
            }
            if (cls == Float.TYPE) {
                return "F";
            }
            if (cls == Double.TYPE) {
                return "D";
            }
            if (cls == Character.TYPE) {
                return "C";
            }
            if (cls == Boolean.TYPE) {
                return "Z";
            }
            if (cls.isArray()) {
                return "[" + c(cls.getComponentType());
            }
            if (cls.getEnclosingClass() == null) {
                return "L" + cls.getName().replace(FileUtil.FILE_EXTENSION_SEPARATOR, o.a("001l")) + ";";
            }
            return c(cls.getEnclosingClass()).substring(0, r0.length() - 1) + "$" + cls.getSimpleName() + ";";
        }

        public static b a(Object obj, String str) {
            return new b(obj, str, false);
        }

        public static C0034a b(Object obj, String str) {
            return new C0034a(obj, str, false);
        }

        public static b a(Class<?> cls, String str) {
            return new b(cls, str, true);
        }

        public static C0034a b(Class<?> cls, String str) {
            return new C0034a(cls, str, true);
        }

        public static b a(Class<?> cls) {
            return a(cls, o.a("0064iediOeYdi-iXig"));
        }
    }

    private e() {
    }

    public static e a() {
        if (f1374a == null) {
            synchronized (e.class) {
                try {
                    if (f1374a == null && XCrash.nrInited()) {
                        f1374a = new e();
                    }
                } finally {
                }
            }
        }
        return f1374a;
    }

    @Override // cn.fly.tools.a.a
    public Class b(String str) throws Throwable {
        return a.a(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cn.fly.tools.a.a
    public <T> T a(Class cls, Object obj, String str, Class[] clsArr, Object[] objArr, Class<?> cls2) throws Throwable {
        a.b bVar;
        if (obj != null) {
            bVar = a.a(obj, str);
        } else {
            bVar = a.a((Class<?>) cls, str);
        }
        if (clsArr != null && clsArr.length > 0) {
            for (int i = 0; i < clsArr.length; i++) {
                bVar.a(clsArr[i], objArr[i]);
            }
        }
        return (T) bVar.a(cls2).a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cn.fly.tools.a.a
    public <T> T a(String str, Object obj, String str2, Class[] clsArr, Object[] objArr, Class<?> cls) throws Throwable {
        a.b bVar;
        Class<?> a2 = a.a(str);
        if (a2 == null) {
            return null;
        }
        if (obj != null) {
            bVar = a.a(obj, str2);
        } else {
            bVar = a.a(a2, str2);
        }
        if (clsArr != null && clsArr.length > 0) {
            for (int i = 0; i < clsArr.length; i++) {
                bVar.a(clsArr[i], objArr[i]);
            }
        }
        return (T) bVar.a(cls).a();
    }

    @Override // cn.fly.tools.a.a
    public <T> T a(String str) throws Throwable {
        Class<?> a2 = a.a(str);
        if (a2 != null) {
            return (T) a.a(a2).a();
        }
        return null;
    }

    @Override // cn.fly.tools.a.a
    public <T> T a(String str, String str2, Object obj, Class<?> cls) throws Throwable {
        Class<?> a2 = a.a(str);
        if (a2 == null) {
            return null;
        }
        if (obj == null) {
            return (T) a.b(a2, str2).a(cls);
        }
        return (T) a.b((Object) a2, str2).a(cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cn.fly.tools.a.a
    public <T> T a(String str, Class[] clsArr, Object[] objArr) throws Throwable {
        Class<?> a2 = a.a(str);
        if (a2 == null) {
            return null;
        }
        a.b a3 = a.a(a2);
        if (clsArr != null && clsArr.length > 0) {
            for (int i = 0; i < clsArr.length; i++) {
                a3.a(clsArr[i], objArr[i]);
            }
        }
        return (T) a3.a();
    }
}
