package com.tianmu.e.r.q.a0;

import android.util.Log;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class j implements com.tianmu.e.r.q.a0.b {

    /* renamed from: a, reason: collision with root package name */
    private final h<a, Object> f10907a = new h<>();
    private final b b = new b();
    private final Map<Class<?>, NavigableMap<Integer, Integer>> c = new HashMap();
    private final Map<Class<?>, com.tianmu.e.r.q.a0.a<?>> d = new HashMap();
    private final int e;
    private int f;

    public static final class a implements n {

        /* renamed from: a, reason: collision with root package name */
        private final b f10908a;
        int b;
        private Class<?> c;

        public a(b bVar) {
            this.f10908a = bVar;
        }

        @Override // com.tianmu.e.r.q.a0.n
        public void a() {
            this.f10908a.a(this);
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.b == aVar.b && this.c == aVar.c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i = this.b;
            Class<?> cls = this.c;
            return (cls != null ? cls.hashCode() : 0) + (i * 31);
        }

        public String toString() {
            return "Key{size=" + this.b + "array=" + this.c + '}';
        }

        public void a(int i, Class<?> cls) {
            this.b = i;
            this.c = cls;
        }
    }

    public static final class b extends d<a> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tianmu.e.r.q.a0.d
        public a a() {
            return new a(this);
        }

        public a a(int i, Class<?> cls) {
            a b = b();
            b.a(i, cls);
            return b;
        }
    }

    public j(int i) {
        this.e = i;
    }

    private <T> com.tianmu.e.r.q.a0.a<T> a(Class<T> cls) {
        com.tianmu.e.r.q.a0.a<T> aVar = (com.tianmu.e.r.q.a0.a) this.d.get(cls);
        if (aVar == null) {
            if (cls.equals(int[].class)) {
                aVar = new i();
            } else {
                if (!cls.equals(byte[].class)) {
                    throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
                }
                aVar = new g();
            }
            this.d.put(cls, aVar);
        }
        return aVar;
    }

    private <T> com.tianmu.e.r.q.a0.a<T> b(T t) {
        return a((Class) t.getClass());
    }

    private void c(int i, Class<?> cls) {
        NavigableMap<Integer, Integer> b2 = b(cls);
        Integer num = b2.get(Integer.valueOf(i));
        if (num == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
        }
        int intValue = num.intValue();
        Integer valueOf = Integer.valueOf(i);
        if (intValue == 1) {
            b2.remove(valueOf);
        } else {
            b2.put(valueOf, Integer.valueOf(num.intValue() - 1));
        }
    }

    private boolean c() {
        int i = this.f;
        return i == 0 || this.e / i >= 2;
    }

    @Override // com.tianmu.e.r.q.a0.b
    public <T> T a(int i, Class<T> cls) {
        T t;
        synchronized (this) {
            try {
                Integer ceilingKey = b((Class<?>) cls).ceilingKey(Integer.valueOf(i));
                t = (T) a(a(i, ceilingKey) ? this.b.a(ceilingKey.intValue(), cls) : this.b.a(i, cls), cls);
            } catch (Throwable th) {
                throw th;
            }
        }
        return t;
    }

    @Override // com.tianmu.e.r.q.a0.b
    public <T> T b(int i, Class<T> cls) {
        T t;
        synchronized (this) {
            t = (T) a(this.b.a(i, cls), cls);
        }
        return t;
    }

    @Nullable
    private <T> T a(a aVar) {
        return (T) this.f10907a.a((h<a, Object>) aVar);
    }

    private NavigableMap<Integer, Integer> b(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.c.put(cls, treeMap);
        return treeMap;
    }

    private boolean c(int i) {
        return i <= this.e / 2;
    }

    private <T> T a(a aVar, Class<T> cls) {
        com.tianmu.e.r.q.a0.a<T> a2 = a((Class) cls);
        T t = (T) a(aVar);
        if (t != null) {
            this.f -= a2.a((com.tianmu.e.r.q.a0.a<T>) t) * a2.b();
            c(a2.a((com.tianmu.e.r.q.a0.a<T>) t), cls);
        }
        if (t != null) {
            return t;
        }
        if (Log.isLoggable(a2.a(), 2)) {
            a2.a();
            StringBuilder sb = new StringBuilder();
            sb.append("Allocated ");
            sb.append(aVar.b);
            sb.append(" bytes");
        }
        return a2.a(aVar.b);
    }

    private void b() {
        b(this.e);
    }

    private void b(int i) {
        while (this.f > i) {
            Object a2 = this.f10907a.a();
            com.tianmu.e.w.k.a(a2);
            com.tianmu.e.r.q.a0.a b2 = b((j) a2);
            this.f -= b2.a((com.tianmu.e.r.q.a0.a) a2) * b2.b();
            c(b2.a((com.tianmu.e.r.q.a0.a) a2), a2.getClass());
            if (Log.isLoggable(b2.a(), 2)) {
                b2.a();
                StringBuilder sb = new StringBuilder();
                sb.append("evicted: ");
                sb.append(b2.a((com.tianmu.e.r.q.a0.a) a2));
            }
        }
    }

    @Override // com.tianmu.e.r.q.a0.b
    public void a() {
        synchronized (this) {
            b(0);
        }
    }

    @Override // com.tianmu.e.r.q.a0.b
    public void a(int i) {
        synchronized (this) {
            try {
                if (i >= 40) {
                    a();
                } else if (i >= 20 || i == 15) {
                    b(this.e / 2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.tianmu.e.r.q.a0.b
    public <T> void a(T t) {
        synchronized (this) {
            Class<?> cls = t.getClass();
            com.tianmu.e.r.q.a0.a<T> a2 = a((Class) cls);
            int a3 = a2.a((com.tianmu.e.r.q.a0.a<T>) t);
            int b2 = a2.b() * a3;
            if (c(b2)) {
                a a4 = this.b.a(a3, cls);
                this.f10907a.a(a4, t);
                NavigableMap<Integer, Integer> b3 = b(cls);
                Integer num = b3.get(Integer.valueOf(a4.b));
                int i = a4.b;
                int i2 = 1;
                if (num != null) {
                    i2 = 1 + num.intValue();
                }
                b3.put(Integer.valueOf(i), Integer.valueOf(i2));
                this.f += b2;
                b();
            }
        }
    }

    private boolean a(int i, Integer num) {
        return num != null && (c() || num.intValue() <= i * 8);
    }
}
