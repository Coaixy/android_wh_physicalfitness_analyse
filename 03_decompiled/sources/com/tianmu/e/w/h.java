package com.tianmu.e.w;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class h<T, Y> {

    /* renamed from: a, reason: collision with root package name */
    private final Map<T, a<Y>> f11115a = new LinkedHashMap(100, 0.75f, true);
    private long b;
    private long c;

    public static final class a<Y> {

        /* renamed from: a, reason: collision with root package name */
        final Y f11116a;
        final int b;

        public a(Y y, int i) {
            this.f11116a = y;
            this.b = i;
        }
    }

    public h(long j) {
        this.b = j;
    }

    @Nullable
    public Y a(@NonNull T t) {
        Y y;
        synchronized (this) {
            a<Y> aVar = this.f11115a.get(t);
            y = aVar != null ? aVar.f11116a : null;
        }
        return y;
    }

    public int b(@Nullable Y y) {
        return 1;
    }

    @Nullable
    public Y c(@NonNull T t) {
        Y y;
        synchronized (this) {
            a<Y> remove = this.f11115a.remove(t);
            if (remove == null) {
                y = null;
            } else {
                this.c -= remove.b;
                y = remove.f11116a;
            }
        }
        return y;
    }

    private void c() {
        a(this.b);
    }

    public void a() {
        a(0L);
    }

    public long b() {
        long j;
        synchronized (this) {
            j = this.b;
        }
        return j;
    }

    public void a(long j) {
        synchronized (this) {
            while (this.c > j) {
                Iterator<Map.Entry<T, a<Y>>> it = this.f11115a.entrySet().iterator();
                Map.Entry<T, a<Y>> next = it.next();
                a<Y> value = next.getValue();
                this.c -= value.b;
                T key = next.getKey();
                it.remove();
                a(key, value.f11116a);
            }
        }
    }

    @Nullable
    public Y b(@NonNull T t, @Nullable Y y) {
        Y y2;
        synchronized (this) {
            try {
                int b = b(y);
                long j = b;
                y2 = null;
                if (j >= this.b) {
                    a(t, y);
                } else {
                    if (y != null) {
                        this.c = j + this.c;
                    }
                    a<Y> put = this.f11115a.put(t, y == null ? null : new a<>(y, b));
                    if (put != null) {
                        this.c -= put.b;
                        if (!put.f11116a.equals(y)) {
                            a(t, put.f11116a);
                        }
                    }
                    c();
                    if (put != null) {
                        y2 = put.f11116a;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y2;
    }

    public void a(@NonNull T t, @Nullable Y y) {
    }
}
