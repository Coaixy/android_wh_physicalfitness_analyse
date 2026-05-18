package com.tianmu.e.r.r;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import com.tianmu.e.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    private final s f11000a;
    private final a b;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final Map<Class<?>, C1122a<?>> f11001a = new HashMap();

        /* renamed from: com.tianmu.e.r.r.q$a$a, reason: collision with other inner class name */
        public static class C1122a<Model> {

            /* renamed from: a, reason: collision with root package name */
            final List<o<Model, ?>> f11002a;

            public C1122a(List<o<Model, ?>> list) {
                this.f11002a = list;
            }
        }

        @Nullable
        public <Model> List<o<Model, ?>> a(Class<Model> cls) {
            C1122a<?> c1122a = this.f11001a.get(cls);
            if (c1122a == null) {
                return null;
            }
            return (List<o<Model, ?>>) c1122a.f11002a;
        }

        public void a() {
            this.f11001a.clear();
        }

        public <Model> void a(Class<Model> cls, List<o<Model, ?>> list) {
            if (this.f11001a.put(cls, new C1122a<>(list)) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    public q(@NonNull Pools.Pool<List<Throwable>> pool) {
        this(new s(pool));
    }

    @NonNull
    private static <A> Class<A> b(@NonNull A a2) {
        return (Class<A>) a2.getClass();
    }

    @NonNull
    public List<Class<?>> a(@NonNull Class<?> cls) {
        List<Class<?>> b;
        synchronized (this) {
            b = this.f11000a.b(cls);
        }
        return b;
    }

    private q(@NonNull s sVar) {
        this.b = new a();
        this.f11000a = sVar;
    }

    @NonNull
    private <A> List<o<A, ?>> b(@NonNull Class<A> cls) {
        List<o<A, ?>> a2;
        synchronized (this) {
            a2 = this.b.a(cls);
            if (a2 == null) {
                a2 = Collections.unmodifiableList(this.f11000a.a(cls));
                this.b.a(cls, a2);
            }
        }
        return a2;
    }

    @NonNull
    public <A> List<o<A, ?>> a(@NonNull A a2) {
        List<o<A, ?>> b = b((Class) b(a2));
        if (b.isEmpty()) {
            throw new j.c(a2);
        }
        int size = b.size();
        List<o<A, ?>> emptyList = Collections.emptyList();
        boolean z = true;
        for (int i = 0; i < size; i++) {
            o<A, ?> oVar = b.get(i);
            if (oVar.a(a2)) {
                if (z) {
                    emptyList = new ArrayList<>(size - i);
                    z = false;
                }
                emptyList.add(oVar);
            }
        }
        if (emptyList.isEmpty()) {
            throw new j.c(a2, b);
        }
        return emptyList;
    }

    public <Model, Data> void a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull p<? extends Model, ? extends Data> pVar) {
        synchronized (this) {
            this.f11000a.a(cls, cls2, pVar);
            this.b.a();
        }
    }
}
