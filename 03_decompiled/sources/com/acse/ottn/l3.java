package com.acse.ottn;

import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l3 implements Cloneable {
    public static final q4 k = new x1();
    public static final q4 l = new h1();
    public static Class[] m;
    public static Class[] n;
    public static Class[] o;
    public static final HashMap<Class, HashMap<String, Method>> p;
    public static final HashMap<Class, HashMap<String, Method>> q;

    /* renamed from: a, reason: collision with root package name */
    public String f2046a;
    public k3 b;
    public Method c;
    public Method d;
    public Class e;
    public c2 f;
    public final ReentrantReadWriteLock g;
    public final Object[] h;
    public q4 i;
    public Object j;

    public static class b extends l3 {
        public k1 r;
        public j1 s;
        public float t;

        public b(String str, j1 j1Var) {
            super(str);
            this.e = Float.TYPE;
            this.f = j1Var;
            this.s = j1Var;
        }

        @Override // com.acse.ottn.l3
        public Object b() {
            return Float.valueOf(this.t);
        }

        @Override // com.acse.ottn.l3
        /* renamed from: e, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public b clone() {
            b bVar = (b) super.clone();
            bVar.s = (j1) bVar.f;
            return bVar;
        }

        @Override // com.acse.ottn.l3
        public void a(float... fArr) {
            super.a(fArr);
            this.s = (j1) this.f;
        }

        @Override // com.acse.ottn.l3
        public void b(Class cls) {
            if (this.b != null) {
                return;
            }
            super.b(cls);
        }

        @Override // com.acse.ottn.l3
        public void a(float f) {
            this.t = this.s.b(f);
        }

        public b(k3 k3Var, j1 j1Var) {
            super(k3Var);
            this.e = Float.TYPE;
            this.f = j1Var;
            this.s = j1Var;
            if (k3Var instanceof k1) {
                this.r = (k1) this.b;
            }
        }

        @Override // com.acse.ottn.l3
        public void a(Object obj) {
            k1 k1Var = this.r;
            if (k1Var != null) {
                k1Var.a((k1) obj, this.t);
                return;
            }
            k3 k3Var = this.b;
            if (k3Var != null) {
                k3Var.a(obj, Float.valueOf(this.t));
                return;
            }
            if (this.c != null) {
                try {
                    this.h[0] = Float.valueOf(this.t);
                    this.c.invoke(obj, this.h);
                } catch (IllegalAccessException e) {
                    Log.e("PropertyValuesHolder", e.toString());
                } catch (InvocationTargetException e2) {
                    Log.e("PropertyValuesHolder", e2.toString());
                }
            }
        }

        public b(String str, float... fArr) {
            super(str);
            a(fArr);
        }

        public b(k3 k3Var, float... fArr) {
            super(k3Var);
            a(fArr);
            if (k3Var instanceof k1) {
                this.r = (k1) this.b;
            }
        }
    }

    public static class c extends l3 {
        public z1 r;
        public y1 s;
        public int t;

        public c(String str, y1 y1Var) {
            super(str);
            this.e = Integer.TYPE;
            this.f = y1Var;
            this.s = y1Var;
        }

        @Override // com.acse.ottn.l3
        public Object b() {
            return Integer.valueOf(this.t);
        }

        @Override // com.acse.ottn.l3
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public c clone() {
            c cVar = (c) super.clone();
            cVar.s = (y1) cVar.f;
            return cVar;
        }

        @Override // com.acse.ottn.l3
        public void a(int... iArr) {
            super.a(iArr);
            this.s = (y1) this.f;
        }

        @Override // com.acse.ottn.l3
        public void b(Class cls) {
            if (this.b != null) {
                return;
            }
            super.b(cls);
        }

        @Override // com.acse.ottn.l3
        public void a(float f) {
            this.t = this.s.b(f);
        }

        public c(k3 k3Var, y1 y1Var) {
            super(k3Var);
            this.e = Integer.TYPE;
            this.f = y1Var;
            this.s = y1Var;
            if (k3Var instanceof z1) {
                this.r = (z1) this.b;
            }
        }

        @Override // com.acse.ottn.l3
        public void a(Object obj) {
            z1 z1Var = this.r;
            if (z1Var != null) {
                z1Var.a((z1) obj, this.t);
                return;
            }
            k3 k3Var = this.b;
            if (k3Var != null) {
                k3Var.a(obj, Integer.valueOf(this.t));
                return;
            }
            if (this.c != null) {
                try {
                    this.h[0] = Integer.valueOf(this.t);
                    this.c.invoke(obj, this.h);
                } catch (IllegalAccessException e) {
                    Log.e("PropertyValuesHolder", e.toString());
                } catch (InvocationTargetException e2) {
                    Log.e("PropertyValuesHolder", e2.toString());
                }
            }
        }

        public c(String str, int... iArr) {
            super(str);
            a(iArr);
        }

        public c(k3 k3Var, int... iArr) {
            super(k3Var);
            a(iArr);
            if (k3Var instanceof z1) {
                this.r = (z1) this.b;
            }
        }
    }

    static {
        Class cls = Float.TYPE;
        Class cls2 = Double.TYPE;
        Class cls3 = Integer.TYPE;
        m = new Class[]{cls, Float.class, cls2, cls3, Double.class, Integer.class};
        n = new Class[]{cls3, Integer.class, cls, cls2, Float.class, Double.class};
        o = new Class[]{cls2, Double.class, cls, cls3, Float.class, Integer.class};
        p = new HashMap<>();
        q = new HashMap<>();
    }

    public static l3 a(String str, int... iArr) {
        return new c(str, iArr);
    }

    public void b(Class cls) {
        this.c = a(cls, p, p3.h, this.e);
    }

    public void c(Object obj) {
        k3 k3Var = this.b;
        if (k3Var != null) {
            try {
                k3Var.a(obj);
                Iterator<b2> it = this.f.e.iterator();
                while (it.hasNext()) {
                    b2 next = it.next();
                    if (!next.f()) {
                        next.a(this.b.a(obj));
                    }
                }
                return;
            } catch (ClassCastException unused) {
                Log.e("PropertyValuesHolder", "No such property (" + this.b.a() + ") on target object " + obj + ". Trying reflection instead");
                this.b = null;
            }
        }
        Class<?> cls = obj.getClass();
        if (this.c == null) {
            b((Class) cls);
        }
        Iterator<b2> it2 = this.f.e.iterator();
        while (it2.hasNext()) {
            b2 next2 = it2.next();
            if (!next2.f()) {
                if (this.d == null) {
                    a((Class) cls);
                }
                try {
                    next2.a(this.d.invoke(obj, null));
                } catch (IllegalAccessException e) {
                    Log.e("PropertyValuesHolder", e.toString());
                } catch (InvocationTargetException e2) {
                    Log.e("PropertyValuesHolder", e2.toString());
                }
            }
        }
    }

    public void d(Object obj) {
        a(obj, this.f.e.get(0));
    }

    public String toString() {
        return this.f2046a + ": " + this.f.toString();
    }

    public static l3 a(k3<?, Integer> k3Var, int... iArr) {
        return new c(k3Var, iArr);
    }

    public void b(Object obj) {
        a(obj, this.f.e.get(r0.size() - 1));
    }

    public void d() {
        if (this.i == null) {
            Class cls = this.e;
            this.i = cls == Integer.class ? k : cls == Float.class ? l : null;
        }
        q4 q4Var = this.i;
        if (q4Var != null) {
            this.f.a(q4Var);
        }
    }

    public l3(String str) {
        this.c = null;
        this.d = null;
        this.f = null;
        this.g = new ReentrantReadWriteLock();
        this.h = new Object[1];
        this.f2046a = str;
    }

    public static l3 a(String str, float... fArr) {
        return new b(str, fArr);
    }

    public Object b() {
        return this.j;
    }

    public static l3 a(k3<?, Float> k3Var, float... fArr) {
        return new b(k3Var, fArr);
    }

    public static l3 a(String str, q4 q4Var, Object... objArr) {
        l3 l3Var = new l3(str);
        l3Var.a(objArr);
        l3Var.a(q4Var);
        return l3Var;
    }

    public static <V> l3 a(k3 k3Var, q4<V> q4Var, V... vArr) {
        l3 l3Var = new l3(k3Var);
        l3Var.a((Object[]) vArr);
        l3Var.a((q4) q4Var);
        return l3Var;
    }

    public l3(k3 k3Var) {
        this.c = null;
        this.d = null;
        this.f = null;
        this.g = new ReentrantReadWriteLock();
        this.h = new Object[1];
        this.b = k3Var;
        if (k3Var != null) {
            this.f2046a = k3Var.a();
        }
    }

    public static l3 a(String str, b2... b2VarArr) {
        c2 a2 = c2.a(b2VarArr);
        if (a2 instanceof y1) {
            return new c(str, (y1) a2);
        }
        if (a2 instanceof j1) {
            return new b(str, (j1) a2);
        }
        l3 l3Var = new l3(str);
        l3Var.f = a2;
        l3Var.e = b2VarArr[0].d();
        return l3Var;
    }

    public String c() {
        return this.f2046a;
    }

    public static l3 a(k3 k3Var, b2... b2VarArr) {
        c2 a2 = c2.a(b2VarArr);
        if (a2 instanceof y1) {
            return new c(k3Var, (y1) a2);
        }
        if (a2 instanceof j1) {
            return new b(k3Var, (j1) a2);
        }
        l3 l3Var = new l3(k3Var);
        l3Var.f = a2;
        l3Var.e = b2VarArr[0].d();
        return l3Var;
    }

    public void a(int... iArr) {
        this.e = Integer.TYPE;
        this.f = c2.a(iArr);
    }

    public void a(float... fArr) {
        this.e = Float.TYPE;
        this.f = c2.a(fArr);
    }

    public void a(b2... b2VarArr) {
        int length = b2VarArr.length;
        b2[] b2VarArr2 = new b2[Math.max(length, 2)];
        this.e = b2VarArr[0].d();
        for (int i = 0; i < length; i++) {
            b2VarArr2[i] = b2VarArr[i];
        }
        this.f = new c2(b2VarArr2);
    }

    public void a(Object... objArr) {
        this.e = objArr[0].getClass();
        this.f = c2.a(objArr);
    }

    public final Method a(Class cls, String str, Class cls2) {
        Class[] clsArr;
        String a2 = a(str, this.f2046a);
        Method method = null;
        if (cls2 == null) {
            try {
                return cls.getMethod(a2, null);
            } catch (NoSuchMethodException e) {
                try {
                    method = cls.getDeclaredMethod(a2, null);
                    method.setAccessible(true);
                } catch (NoSuchMethodException unused) {
                    Log.e("PropertyValuesHolder", "Couldn't find no-arg method for property " + this.f2046a + ": " + e);
                }
            }
        } else {
            if (this.e.equals(Float.class)) {
                clsArr = m;
            } else if (this.e.equals(Integer.class)) {
                clsArr = n;
            } else if (this.e.equals(Double.class)) {
                clsArr = o;
            } else {
                clsArr = new Class[]{this.e};
            }
            for (Class cls3 : clsArr) {
                Class<?>[] clsArr2 = {cls3};
                try {
                    try {
                        Method method2 = cls.getMethod(a2, clsArr2);
                        this.e = cls3;
                        return method2;
                    } catch (NoSuchMethodException unused2) {
                        method = cls.getDeclaredMethod(a2, clsArr2);
                        method.setAccessible(true);
                        this.e = cls3;
                        return method;
                    }
                } catch (NoSuchMethodException unused3) {
                }
            }
            Log.e("PropertyValuesHolder", "Couldn't find setter/getter for property " + this.f2046a + " with value type " + this.e);
        }
        return method;
    }

    public final Method a(Class cls, HashMap<Class, HashMap<String, Method>> hashMap, String str, Class cls2) {
        try {
            this.g.writeLock().lock();
            HashMap<String, Method> hashMap2 = hashMap.get(cls);
            Method method = hashMap2 != null ? hashMap2.get(this.f2046a) : null;
            if (method == null) {
                method = a(cls, str, cls2);
                if (hashMap2 == null) {
                    hashMap2 = new HashMap<>();
                    hashMap.put(cls, hashMap2);
                }
                hashMap2.put(this.f2046a, method);
            }
            this.g.writeLock().unlock();
            return method;
        } catch (Throwable th) {
            this.g.writeLock().unlock();
            throw th;
        }
    }

    public final void a(Class cls) {
        this.d = a(cls, q, p3.f, null);
    }

    public final void a(Object obj, b2 b2Var) {
        k3 k3Var = this.b;
        if (k3Var != null) {
            b2Var.a(k3Var.a(obj));
        }
        try {
            if (this.d == null) {
                a((Class) obj.getClass());
            }
            b2Var.a(this.d.invoke(obj, null));
        } catch (IllegalAccessException e) {
            Log.e("PropertyValuesHolder", e.toString());
        } catch (InvocationTargetException e2) {
            Log.e("PropertyValuesHolder", e2.toString());
        }
    }

    @Override // 
    /* renamed from: a */
    public l3 clone() {
        try {
            l3 l3Var = (l3) super.clone();
            l3Var.f2046a = this.f2046a;
            l3Var.b = this.b;
            l3Var.f = this.f.clone();
            l3Var.i = this.i;
            return l3Var;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public void a(Object obj) {
        k3 k3Var = this.b;
        if (k3Var != null) {
            k3Var.a(obj, b());
        }
        if (this.c != null) {
            try {
                this.h[0] = b();
                this.c.invoke(obj, this.h);
            } catch (IllegalAccessException e) {
                Log.e("PropertyValuesHolder", e.toString());
            } catch (InvocationTargetException e2) {
                Log.e("PropertyValuesHolder", e2.toString());
            }
        }
    }

    public void a(q4 q4Var) {
        this.i = q4Var;
        this.f.a(q4Var);
    }

    public void a(float f) {
        this.j = this.f.a(f);
    }

    public void a(String str) {
        this.f2046a = str;
    }

    public void a(k3 k3Var) {
        this.b = k3Var;
    }

    public static String a(String str, String str2) {
        if (str2 == null || str2.length() == 0) {
            return str;
        }
        return str + Character.toUpperCase(str2.charAt(0)) + str2.substring(1);
    }
}
