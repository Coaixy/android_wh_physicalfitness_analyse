package com.tianmu.e.t;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final List<C1127a<?>> f11085a = new ArrayList();

    /* renamed from: com.tianmu.e.t.a$a, reason: collision with other inner class name */
    public static final class C1127a<T> {

        /* renamed from: a, reason: collision with root package name */
        private final Class<T> f11086a;
        final com.tianmu.e.r.d<T> b;

        public C1127a(@NonNull Class<T> cls, @NonNull com.tianmu.e.r.d<T> dVar) {
            this.f11086a = cls;
            this.b = dVar;
        }

        public boolean a(@NonNull Class<?> cls) {
            return this.f11086a.isAssignableFrom(cls);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
    
        r4 = (com.tianmu.e.r.d<T>) r1.b;
     */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> com.tianmu.e.r.d<T> a(@androidx.annotation.NonNull java.lang.Class<T> r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.List<com.tianmu.e.t.a$a<?>> r0 = r3.f11085a     // Catch: java.lang.Throwable -> L1c
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L1c
        L7:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L1c
            if (r1 == 0) goto L1e
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L1c
            com.tianmu.e.t.a$a r1 = (com.tianmu.e.t.a.C1127a) r1     // Catch: java.lang.Throwable -> L1c
            boolean r2 = r1.a(r4)     // Catch: java.lang.Throwable -> L1c
            if (r2 == 0) goto L7
            com.tianmu.e.r.d<T> r4 = r1.b     // Catch: java.lang.Throwable -> L1c
            goto L1f
        L1c:
            r4 = move-exception
            goto L21
        L1e:
            r4 = 0
        L1f:
            monitor-exit(r3)
            return r4
        L21:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.e.t.a.a(java.lang.Class):com.tianmu.e.r.d");
    }

    public <T> void a(@NonNull Class<T> cls, @NonNull com.tianmu.e.r.d<T> dVar) {
        synchronized (this) {
            this.f11085a.add(new C1127a<>(cls, dVar));
        }
    }
}
