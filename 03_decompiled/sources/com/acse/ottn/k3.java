package com.acse.ottn;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class k3<T, V> {

    /* renamed from: a, reason: collision with root package name */
    public final String f2041a;
    public final Class<V> b;

    public k3(Class<V> cls, String str) {
        this.f2041a = str;
        this.b = cls;
    }

    public static <T, V> k3<T, V> a(Class<T> cls, Class<V> cls2, String str) {
        return new p3(cls, cls2, str);
    }

    public abstract V a(T t);

    public Class<V> b() {
        return this.b;
    }

    public boolean c() {
        return false;
    }

    public void a(T t, V v) {
        throw new UnsupportedOperationException("Property " + a() + " is read-only");
    }

    public String a() {
        return this.f2041a;
    }
}
