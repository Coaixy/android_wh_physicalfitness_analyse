package com.tianmu.e.w;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private Class<?> f11118a;
    private Class<?> b;
    private Class<?> c;

    public j() {
    }

    public void a(@NonNull Class<?> cls, @NonNull Class<?> cls2, @Nullable Class<?> cls3) {
        this.f11118a = cls;
        this.b = cls2;
        this.c = cls3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || j.class != obj.getClass()) {
                return false;
            }
            j jVar = (j) obj;
            if (!this.f11118a.equals(jVar.f11118a) || !this.b.equals(jVar.b) || !l.b(this.c, jVar.c)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int hashCode = this.f11118a.hashCode();
        int hashCode2 = this.b.hashCode();
        Class<?> cls = this.c;
        return (cls != null ? cls.hashCode() : 0) + (((hashCode * 31) + hashCode2) * 31);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f11118a + ", second=" + this.b + '}';
    }

    public j(@NonNull Class<?> cls, @NonNull Class<?> cls2, @Nullable Class<?> cls3) {
        a(cls, cls2, cls3);
    }
}
