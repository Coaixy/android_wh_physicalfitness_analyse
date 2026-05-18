package com.tianmu.e.r.s.i;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private final List<a<?, ?>> f11081a = new ArrayList();

    public static final class a<Z, R> {

        /* renamed from: a, reason: collision with root package name */
        final Class<Z> f11082a;
        final Class<R> b;
        final e<Z, R> c;

        public a(@NonNull Class<Z> cls, @NonNull Class<R> cls2, @NonNull e<Z, R> eVar) {
            this.f11082a = cls;
            this.b = cls2;
            this.c = eVar;
        }

        public boolean a(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return this.f11082a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.b);
        }
    }

    @NonNull
    public <Z, R> e<Z, R> a(@NonNull Class<Z> cls, @NonNull Class<R> cls2) {
        e<Z, R> eVar;
        synchronized (this) {
            try {
                if (!cls2.isAssignableFrom(cls)) {
                    for (a<?, ?> aVar : this.f11081a) {
                        if (aVar.a(cls, cls2)) {
                            eVar = (e<Z, R>) aVar.c;
                        }
                    }
                    throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
                }
                eVar = g.a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    @NonNull
    public <Z, R> List<Class<R>> b(@NonNull Class<Z> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList;
        synchronized (this) {
            try {
                arrayList = new ArrayList();
                if (cls2.isAssignableFrom(cls)) {
                    arrayList.add(cls2);
                } else {
                    for (a<?, ?> aVar : this.f11081a) {
                        if (aVar.a(cls, cls2) && !arrayList.contains(aVar.b)) {
                            arrayList.add(aVar.b);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public <Z, R> void a(@NonNull Class<Z> cls, @NonNull Class<R> cls2, @NonNull e<Z, R> eVar) {
        synchronized (this) {
            this.f11081a.add(new a<>(cls, cls2, eVar));
        }
    }
}
