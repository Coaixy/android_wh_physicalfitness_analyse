package com.amap.api.col.p0003nsl;

import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class kn {

    /* renamed from: a, reason: collision with root package name */
    private static volatile kn f2827a;
    private HashMap<String, ko> b = new HashMap<>();

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private boolean f2828a = true;
        private long b = 86400;
        private int c = 10;
        private double d = 0.0d;

        public final boolean a() {
            return this.f2828a;
        }

        public final long b() {
            return this.b;
        }

        public final int c() {
            return this.c;
        }

        public final double d() {
            return this.d;
        }

        public final void a(boolean z) {
            this.f2828a = z;
        }

        public final void a(long j) {
            this.b = j;
        }

        public final void a(int i) {
            this.c = i;
        }

        public final void a(double d) {
            this.d = d;
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        String f2829a;
        Object b;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class == obj.getClass()) {
                b bVar = (b) obj;
                String str = this.f2829a;
                if (str == null) {
                    return bVar.f2829a == null && this.b == bVar.b;
                }
                if (str.equals(bVar.f2829a) && this.b == bVar.b) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            String str = this.f2829a;
            int hashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            Object obj = this.b;
            return hashCode + (obj != null ? obj.hashCode() : 0);
        }
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        Object f2830a;
        boolean b;

        public c(Object obj, boolean z) {
            this.f2830a = obj;
            this.b = z;
        }
    }

    public static kn a() {
        if (f2827a == null) {
            synchronized (kn.class) {
                try {
                    if (f2827a == null) {
                        f2827a = new kn();
                    }
                } finally {
                }
            }
        }
        return f2827a;
    }

    public final boolean b(b bVar) {
        if (bVar == null) {
            return false;
        }
        for (ko koVar : this.b.values()) {
            if (koVar != null && koVar.b(bVar)) {
                return true;
            }
        }
        return false;
    }

    public final synchronized ko a(String str) {
        return this.b.get(str);
    }

    public final synchronized void a(String str, ko koVar) {
        this.b.put(str, koVar);
    }

    public final c a(b bVar) {
        c a2;
        if (bVar == null) {
            return null;
        }
        for (ko koVar : this.b.values()) {
            if (koVar != null && (a2 = koVar.a(bVar)) != null) {
                return a2;
            }
        }
        return null;
    }

    public final void a(b bVar, Object obj) {
        for (ko koVar : this.b.values()) {
            if (koVar != null) {
                koVar.a(bVar, obj);
            }
        }
    }

    public final void a(a aVar) {
        if (aVar == null) {
            return;
        }
        for (ko koVar : this.b.values()) {
            if (koVar != null) {
                koVar.a(aVar);
            }
        }
    }

    public final void a(String str, a aVar) {
        ko koVar;
        if (str == null || aVar == null || (koVar = this.b.get(str)) == null) {
            return;
        }
        koVar.a(aVar);
    }
}
