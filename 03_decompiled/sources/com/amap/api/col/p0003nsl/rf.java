package com.amap.api.col.p0003nsl;

import android.os.SystemClock;
import android.util.LongSparseArray;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class rf {
    private static volatile rf g;
    private static Object h = new Object();
    private Object e = new Object();
    private Object f = new Object();

    /* renamed from: a, reason: collision with root package name */
    private LongSparseArray<a> f3122a = new LongSparseArray<>();
    private LongSparseArray<a> b = new LongSparseArray<>();
    private LongSparseArray<a> c = new LongSparseArray<>();
    private LongSparseArray<a> d = new LongSparseArray<>();

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        int f3123a;
        long b;
        boolean c;

        private a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    private rf() {
    }

    public static rf a() {
        if (g == null) {
            synchronized (h) {
                try {
                    if (g == null) {
                        g = new rf();
                    }
                } finally {
                }
            }
        }
        return g;
    }

    public final void b(List<re> list) {
        if (list.isEmpty()) {
            return;
        }
        synchronized (this.f) {
            a(list, this.c, this.d);
            LongSparseArray<a> longSparseArray = this.c;
            this.c = this.d;
            this.d = longSparseArray;
            longSparseArray.clear();
        }
    }

    public final void a(List<re> list) {
        if (list.isEmpty()) {
            return;
        }
        synchronized (this.e) {
            a(list, this.f3122a, this.b);
            LongSparseArray<a> longSparseArray = this.f3122a;
            this.f3122a = this.b;
            this.b = longSparseArray;
            longSparseArray.clear();
        }
    }

    public final short b(long j) {
        return a(this.c, j);
    }

    private static long b() {
        return SystemClock.elapsedRealtime();
    }

    public final short a(long j) {
        return a(this.f3122a, j);
    }

    private static void a(List<re> list, LongSparseArray<a> longSparseArray, LongSparseArray<a> longSparseArray2) {
        long b = b();
        byte b2 = 0;
        if (longSparseArray.size() == 0) {
            for (re reVar : list) {
                a aVar = new a(b2);
                aVar.f3123a = reVar.b();
                aVar.b = b;
                aVar.c = false;
                longSparseArray2.put(reVar.a(), aVar);
            }
            return;
        }
        for (re reVar2 : list) {
            long a2 = reVar2.a();
            a aVar2 = longSparseArray.get(a2);
            if (aVar2 == null) {
                aVar2 = new a(b2);
                aVar2.f3123a = reVar2.b();
                aVar2.b = b;
                aVar2.c = true;
            } else if (aVar2.f3123a != reVar2.b()) {
                aVar2.f3123a = reVar2.b();
                aVar2.b = b;
                aVar2.c = true;
            }
            longSparseArray2.put(a2, aVar2);
        }
    }

    private static short a(LongSparseArray<a> longSparseArray, long j) {
        synchronized (longSparseArray) {
            try {
                a aVar = longSparseArray.get(j);
                if (aVar == null) {
                    return (short) 0;
                }
                short max = (short) Math.max(1L, Math.min(32767L, (b() - aVar.b) / 1000));
                if (!aVar.c) {
                    max = (short) (-max);
                }
                return max;
            } finally {
            }
        }
    }
}
