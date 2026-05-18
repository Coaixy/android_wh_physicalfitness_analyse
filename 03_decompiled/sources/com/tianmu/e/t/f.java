package com.tianmu.e.t;

import androidx.annotation.NonNull;
import com.tianmu.e.r.n;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private final List<a<?>> f11092a = new ArrayList();

    public static final class a<T> {

        /* renamed from: a, reason: collision with root package name */
        private final Class<T> f11093a;
        final n<T> b;

        public a(@NonNull Class<T> cls, @NonNull n<T> nVar) {
            this.f11093a = cls;
            this.b = nVar;
        }

        public boolean a(@NonNull Class<?> cls) {
            return this.f11093a.isAssignableFrom(cls);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
    
        r5 = (com.tianmu.e.r.n<Z>) r2.b;
     */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <Z> com.tianmu.e.r.n<Z> a(@androidx.annotation.NonNull java.lang.Class<Z> r5) {
        /*
            r4 = this;
            monitor-enter(r4)
            java.util.List<com.tianmu.e.t.f$a<?>> r0 = r4.f11092a     // Catch: java.lang.Throwable -> L1b
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L1b
            r1 = 0
        L8:
            if (r1 >= r0) goto L20
            java.util.List<com.tianmu.e.t.f$a<?>> r2 = r4.f11092a     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r2 = r2.get(r1)     // Catch: java.lang.Throwable -> L1b
            com.tianmu.e.t.f$a r2 = (com.tianmu.e.t.f.a) r2     // Catch: java.lang.Throwable -> L1b
            boolean r3 = r2.a(r5)     // Catch: java.lang.Throwable -> L1b
            if (r3 == 0) goto L1d
            com.tianmu.e.r.n<T> r5 = r2.b     // Catch: java.lang.Throwable -> L1b
            goto L21
        L1b:
            r5 = move-exception
            goto L23
        L1d:
            int r1 = r1 + 1
            goto L8
        L20:
            r5 = 0
        L21:
            monitor-exit(r4)
            return r5
        L23:
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.e.t.f.a(java.lang.Class):com.tianmu.e.r.n");
    }

    public <Z> void a(@NonNull Class<Z> cls, @NonNull n<Z> nVar) {
        synchronized (this) {
            this.f11092a.add(new a<>(cls, nVar));
        }
    }
}
