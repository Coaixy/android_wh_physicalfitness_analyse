package com.tianmu.e.r.p;

import androidx.annotation.NonNull;
import com.tianmu.e.r.p.e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class f {
    private static final e.a<?> b = new a();

    /* renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, e.a<?>> f10885a = new HashMap();

    public class a implements e.a<Object> {
        @Override // com.tianmu.e.r.p.e.a
        @NonNull
        public e<Object> a(@NonNull Object obj) {
            return new b(obj);
        }

        @Override // com.tianmu.e.r.p.e.a
        @NonNull
        public Class<Object> a() {
            throw new UnsupportedOperationException("Not implemented");
        }
    }

    public static final class b implements e<Object> {

        /* renamed from: a, reason: collision with root package name */
        private final Object f10886a;

        public b(@NonNull Object obj) {
            this.f10886a = obj;
        }

        @Override // com.tianmu.e.r.p.e
        @NonNull
        public Object a() {
            return this.f10886a;
        }

        @Override // com.tianmu.e.r.p.e
        public void b() {
        }
    }

    @NonNull
    public <T> e<T> a(@NonNull T t) {
        e<T> eVar;
        synchronized (this) {
            try {
                com.tianmu.e.w.k.a(t);
                e.a<?> aVar = this.f10885a.get(t.getClass());
                if (aVar == null) {
                    Iterator<e.a<?>> it = this.f10885a.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        e.a<?> next = it.next();
                        if (next.a().isAssignableFrom(t.getClass())) {
                            aVar = next;
                            break;
                        }
                    }
                }
                if (aVar == null) {
                    aVar = b;
                }
                eVar = (e<T>) aVar.a(t);
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    public void a(@NonNull e.a<?> aVar) {
        synchronized (this) {
            this.f10885a.put(aVar.a(), aVar);
        }
    }
}
