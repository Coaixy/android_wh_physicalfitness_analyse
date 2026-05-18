package com.opos.exoplayer.core;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.opos.exoplayer.core.e.e;
import com.opos.exoplayer.core.z;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class ae {

    /* renamed from: a, reason: collision with root package name */
    private final z.a f7598a = new z.a();
    private final z.b b = new z.b();
    private long c;
    private z d;
    private int e;
    private boolean f;
    private ac g;
    private ac h;
    private ac i;
    private int j;

    private ad a(int i, int i2, int i3, long j, long j2) {
        e.b bVar = new e.b(i, i2, i3, j2);
        boolean b = b(bVar, Long.MIN_VALUE);
        boolean a2 = a(bVar, b);
        return new ad(bVar, i3 == this.f7598a.b(i2) ? this.f7598a.e() : 0L, Long.MIN_VALUE, j, this.d.a(bVar.f7721a, this.f7598a).c(bVar.b, bVar.c), b, a2);
    }

    private long b(int i) {
        Object obj = this.d.a(i, this.f7598a, true).b;
        for (ac e = e(); e != null; e = e.i) {
            if (e.b.equals(obj)) {
                return e.h.f7597a.d;
            }
        }
        int i2 = this.f7598a.c;
        for (ac e2 = e(); e2 != null; e2 = e2.i) {
            int a2 = this.d.a(e2.b);
            if (a2 != -1 && this.d.a(a2, this.f7598a).c == i2) {
                return e2.h.f7597a.d;
            }
        }
        long j = this.c;
        this.c = 1 + j;
        return j;
    }

    private boolean j() {
        ac acVar;
        ac e = e();
        if (e == null) {
            return true;
        }
        while (true) {
            int a2 = this.d.a(e.h.f7597a.f7721a, this.f7598a, this.b, this.e, this.f);
            while (true) {
                acVar = e.i;
                if (acVar == null || e.h.f) {
                    break;
                }
                e = acVar;
            }
            if (a2 == -1 || acVar == null || acVar.h.f7597a.f7721a != a2) {
                break;
            }
            e = acVar;
        }
        boolean a3 = a(e);
        ad adVar = e.h;
        e.h = a(adVar, adVar.f7597a);
        return (a3 && f()) ? false : true;
    }

    public ac c() {
        return this.g;
    }

    public ac d() {
        return this.h;
    }

    public ac e() {
        return f() ? this.g : this.i;
    }

    public boolean f() {
        return this.g != null;
    }

    public ac g() {
        ac acVar = this.h;
        com.opos.exoplayer.core.i.a.b((acVar == null || acVar.i == null) ? false : true);
        ac acVar2 = this.h.i;
        this.h = acVar2;
        return acVar2;
    }

    public ac h() {
        ac acVar = this.g;
        if (acVar != null) {
            if (acVar == this.h) {
                this.h = acVar.i;
            }
            acVar.d();
            this.g = this.g.i;
            int i = this.j - 1;
            this.j = i;
            if (i == 0) {
                this.i = null;
            }
        } else {
            ac acVar2 = this.i;
            this.g = acVar2;
            this.h = acVar2;
        }
        return this.g;
    }

    public void i() {
        ac e = e();
        if (e != null) {
            e.d();
            a(e);
        }
        this.g = null;
        this.i = null;
        this.h = null;
        this.j = 0;
    }

    @Nullable
    public ad a(long j, af afVar) {
        ac acVar = this.i;
        return acVar == null ? a(afVar) : a(acVar, j);
    }

    public ac b() {
        return this.i;
    }

    @Nullable
    private ad a(ac acVar, long j) {
        int i;
        long j2;
        long j3;
        ad adVar = acVar.h;
        if (adVar.f) {
            int a2 = this.d.a(adVar.f7597a.f7721a, this.f7598a, this.b, this.e, this.f);
            if (a2 == -1) {
                return null;
            }
            int i2 = this.d.a(a2, this.f7598a, true).c;
            Object obj = this.f7598a.b;
            long j4 = adVar.f7597a.d;
            long j5 = 0;
            if (this.d.a(i2, this.b).f == a2) {
                Pair<Integer, Long> a3 = this.d.a(this.b, this.f7598a, i2, -9223372036854775807L, Math.max(0L, (acVar.a() + adVar.e) - j));
                if (a3 == null) {
                    return null;
                }
                int intValue = ((Integer) a3.first).intValue();
                long longValue = ((Long) a3.second).longValue();
                ac acVar2 = acVar.i;
                if (acVar2 == null || !acVar2.b.equals(obj)) {
                    j3 = this.c;
                    this.c = 1 + j3;
                } else {
                    j3 = acVar.i.h.f7597a.d;
                }
                j5 = longValue;
                j2 = j3;
                i = intValue;
            } else {
                i = a2;
                j2 = j4;
            }
            long j6 = j5;
            return a(a(i, j6, j2), j6, j5);
        }
        e.b bVar = adVar.f7597a;
        this.d.a(bVar.f7721a, this.f7598a);
        if (bVar.a()) {
            int i3 = bVar.b;
            int d = this.f7598a.d(i3);
            if (d == -1) {
                return null;
            }
            int a4 = this.f7598a.a(i3, bVar.c);
            if (a4 >= d) {
                return b(bVar.f7721a, adVar.d, bVar.d);
            }
            if (this.f7598a.b(i3, a4)) {
                return a(bVar.f7721a, i3, a4, adVar.d, bVar.d);
            }
            return null;
        }
        long j7 = adVar.c;
        if (j7 != Long.MIN_VALUE) {
            int a5 = this.f7598a.a(j7);
            if (a5 == -1) {
                return b(bVar.f7721a, adVar.c, bVar.d);
            }
            int b = this.f7598a.b(a5);
            if (this.f7598a.b(a5, b)) {
                return a(bVar.f7721a, a5, b, adVar.c, bVar.d);
            }
            return null;
        }
        int d2 = this.f7598a.d();
        if (d2 == 0) {
            return null;
        }
        int i4 = d2 - 1;
        if (this.f7598a.a(i4) != Long.MIN_VALUE || this.f7598a.c(i4)) {
            return null;
        }
        int b2 = this.f7598a.b(i4);
        if (!this.f7598a.b(i4, b2)) {
            return null;
        }
        return a(bVar.f7721a, i4, b2, this.f7598a.a(), bVar.d);
    }

    private ad b(int i, long j, long j2) {
        e.b bVar = new e.b(i, j2);
        this.d.a(bVar.f7721a, this.f7598a);
        int b = this.f7598a.b(j);
        long a2 = b == -1 ? Long.MIN_VALUE : this.f7598a.a(b);
        boolean b2 = b(bVar, a2);
        return new ad(bVar, j, a2, -9223372036854775807L, a2 == Long.MIN_VALUE ? this.f7598a.a() : a2, b2, a(bVar, b2));
    }

    private boolean b(e.b bVar, long j) {
        int d = this.d.a(bVar.f7721a, this.f7598a).d();
        if (d == 0) {
            return true;
        }
        int i = d - 1;
        boolean a2 = bVar.a();
        if (this.f7598a.a(i) != Long.MIN_VALUE) {
            return !a2 && j == Long.MIN_VALUE;
        }
        int d2 = this.f7598a.d(i);
        if (d2 == -1) {
            return false;
        }
        if (a2 && bVar.b == i && bVar.c == d2 - 1) {
            return true;
        }
        return !a2 && this.f7598a.b(i) == d2;
    }

    public ad a(ad adVar, int i) {
        return a(adVar, adVar.f7597a.a(i));
    }

    private ad a(ad adVar, e.b bVar) {
        long j;
        long a2;
        long j2 = adVar.b;
        long j3 = adVar.c;
        boolean b = b(bVar, j3);
        boolean a3 = a(bVar, b);
        this.d.a(bVar.f7721a, this.f7598a);
        if (bVar.a()) {
            a2 = this.f7598a.c(bVar.b, bVar.c);
        } else {
            if (j3 != Long.MIN_VALUE) {
                j = j3;
                return new ad(bVar, j2, j3, adVar.d, j, b, a3);
            }
            a2 = this.f7598a.a();
        }
        j = a2;
        return new ad(bVar, j2, j3, adVar.d, j, b, a3);
    }

    private ad a(af afVar) {
        return a(afVar.c, afVar.e, afVar.d);
    }

    private ad a(e.b bVar, long j, long j2) {
        this.d.a(bVar.f7721a, this.f7598a);
        if (!bVar.a()) {
            return b(bVar.f7721a, j2, bVar.d);
        }
        if (this.f7598a.b(bVar.b, bVar.c)) {
            return a(bVar.f7721a, bVar.b, bVar.c, j, bVar.d);
        }
        return null;
    }

    public com.opos.exoplayer.core.e.d a(u[] uVarArr, long j, com.opos.exoplayer.core.g.h hVar, com.opos.exoplayer.core.h.b bVar, com.opos.exoplayer.core.e.e eVar, Object obj, ad adVar) {
        ac acVar = this.i;
        ac acVar2 = new ac(uVarArr, acVar == null ? adVar.b + j : acVar.a() + this.i.h.e, hVar, bVar, eVar, obj, adVar);
        if (this.i != null) {
            com.opos.exoplayer.core.i.a.b(f());
            this.i.i = acVar2;
        }
        this.i = acVar2;
        this.j++;
        return acVar2.f7596a;
    }

    public e.b a(int i, long j) {
        return a(i, j, b(i));
    }

    private e.b a(int i, long j, long j2) {
        this.d.a(i, this.f7598a);
        int a2 = this.f7598a.a(j);
        return a2 == -1 ? new e.b(i, j2) : new e.b(i, a2, this.f7598a.b(a2), j2);
    }

    public com.opos.exoplayer.core.g.i a(float f) {
        return this.i.a(f);
    }

    public void a(long j) {
        ac acVar = this.i;
        if (acVar != null) {
            acVar.c(j);
        }
    }

    public void a(z zVar) {
        this.d = zVar;
    }

    public boolean a() {
        ac acVar = this.i;
        return acVar == null || (!acVar.h.g && acVar.b() && this.i.h.e != -9223372036854775807L && this.j < 100);
    }

    public boolean a(int i) {
        this.e = i;
        return j();
    }

    public boolean a(ac acVar) {
        boolean z = false;
        com.opos.exoplayer.core.i.a.b(acVar != null);
        this.i = acVar;
        while (true) {
            acVar = acVar.i;
            if (acVar == null) {
                this.i.i = null;
                return z;
            }
            if (acVar == this.h) {
                this.h = this.g;
                z = true;
            }
            acVar.d();
            this.j--;
        }
    }

    private boolean a(ac acVar, ad adVar) {
        ad adVar2 = acVar.h;
        return adVar2.b == adVar.b && adVar2.c == adVar.c && adVar2.f7597a.equals(adVar.f7597a);
    }

    public boolean a(com.opos.exoplayer.core.e.d dVar) {
        ac acVar = this.i;
        return acVar != null && acVar.f7596a == dVar;
    }

    public boolean a(e.b bVar, long j) {
        ad a2;
        int i = bVar.f7721a;
        ac acVar = null;
        int i2 = i;
        for (ac e = e(); e != null; e = e.i) {
            if (acVar != null) {
                if (i2 != -1 && e.b.equals(this.d.a(i2, this.f7598a, true).b) && (a2 = a(acVar, j)) != null) {
                    e.h = a(e.h, i2);
                    if (!a(e, a2)) {
                    }
                }
                return true ^ a(acVar);
            }
            e.h = a(e.h, i2);
            if (e.h.f) {
                i2 = this.d.a(i2, this.f7598a, this.b, this.e, this.f);
            }
            acVar = e;
        }
        return true;
    }

    private boolean a(e.b bVar, boolean z) {
        return !this.d.a(this.d.a(bVar.f7721a, this.f7598a).c, this.b).e && this.d.b(bVar.f7721a, this.f7598a, this.b, this.e, this.f) && z;
    }

    public boolean a(boolean z) {
        this.f = z;
        return j();
    }
}
