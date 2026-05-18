package com.tianmu.e.r.s;

import androidx.annotation.NonNull;
import com.tianmu.e.r.q.v;
import com.tianmu.e.w.k;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b<T> implements v<T> {

    /* renamed from: a, reason: collision with root package name */
    protected final T f11025a;

    public b(@NonNull T t) {
        this.f11025a = (T) k.a(t);
    }

    @Override // com.tianmu.e.r.q.v
    @NonNull
    public final T a() {
        return this.f11025a;
    }

    @Override // com.tianmu.e.r.q.v
    public final int b() {
        return 1;
    }

    @Override // com.tianmu.e.r.q.v
    @NonNull
    public Class<T> c() {
        return (Class<T>) this.f11025a.getClass();
    }

    @Override // com.tianmu.e.r.q.v
    public void d() {
    }
}
