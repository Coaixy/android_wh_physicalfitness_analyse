package com.amap.api.col.p0003nsl;

import io.flutter.embedding.android.KeyboardMap;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class rg {

    public static class a implements re {

        /* renamed from: a, reason: collision with root package name */
        private int f3124a;
        private int b;
        private int c;

        public a(int i, int i2, int i3) {
            this.f3124a = i;
            this.b = i2;
            this.c = i3;
        }

        @Override // com.amap.api.col.p0003nsl.re
        public final long a() {
            return rg.a(this.f3124a, this.b);
        }

        @Override // com.amap.api.col.p0003nsl.re
        public final int b() {
            return this.c;
        }
    }

    public static class b implements re {

        /* renamed from: a, reason: collision with root package name */
        private long f3125a;
        private int b;

        public b(long j, int i) {
            this.f3125a = j;
            this.b = i;
        }

        @Override // com.amap.api.col.p0003nsl.re
        public final long a() {
            return this.f3125a;
        }

        @Override // com.amap.api.col.p0003nsl.re
        public final int b() {
            return this.b;
        }
    }

    public static long a(int i, int i2) {
        return (i2 & KeyboardMap.kValueMask) | ((i & KeyboardMap.kValueMask) << 32);
    }

    public static synchronized void b(List<rr> list) {
        synchronized (rg.class) {
            if (list != null) {
                try {
                    if (!list.isEmpty()) {
                        ArrayList arrayList = new ArrayList(list.size());
                        for (rr rrVar : list) {
                            arrayList.add(new b(rrVar.f3129a, rrVar.c));
                        }
                        rf.a().b(arrayList);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static synchronized void a(List<rk> list) {
        synchronized (rg.class) {
            if (list != null) {
                try {
                    if (!list.isEmpty()) {
                        ArrayList arrayList = new ArrayList(list.size());
                        for (rk rkVar : list) {
                            if (rkVar instanceof rm) {
                                rm rmVar = (rm) rkVar;
                                arrayList.add(new a(rmVar.j, rmVar.k, rmVar.c));
                            } else if (rkVar instanceof rn) {
                                rn rnVar = (rn) rkVar;
                                arrayList.add(new a(rnVar.j, rnVar.k, rnVar.c));
                            } else if (rkVar instanceof ro) {
                                ro roVar = (ro) rkVar;
                                arrayList.add(new a(roVar.j, roVar.k, roVar.c));
                            } else if (rkVar instanceof rl) {
                                rl rlVar = (rl) rkVar;
                                arrayList.add(new a(rlVar.k, rlVar.l, rlVar.c));
                            }
                        }
                        rf.a().a(arrayList);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static synchronized short b(long j) {
        short b2;
        synchronized (rg.class) {
            b2 = rf.a().b(j);
        }
        return b2;
    }

    public static synchronized short a(long j) {
        short a2;
        synchronized (rg.class) {
            a2 = rf.a().a(j);
        }
        return a2;
    }
}
