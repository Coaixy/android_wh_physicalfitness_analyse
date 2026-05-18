package com.tianmu.e.w;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class f {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class a<T> implements b<T> {

        /* renamed from: a, reason: collision with root package name */
        private volatile T f11113a;
        final b b;

        public a(b bVar) {
            this.b = bVar;
        }

        @Override // com.tianmu.e.w.f.b
        public T a() {
            if (this.f11113a == null) {
                synchronized (this) {
                    try {
                        if (this.f11113a == null) {
                            this.f11113a = (T) k.a(this.b.a());
                        }
                    } finally {
                    }
                }
            }
            return this.f11113a;
        }
    }

    public interface b<T> {
        T a();
    }

    public static <T> b<T> a(b<T> bVar) {
        return new a(bVar);
    }
}
