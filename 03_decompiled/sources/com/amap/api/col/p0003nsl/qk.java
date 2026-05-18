package com.amap.api.col.p0003nsl;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class qk {

    /* renamed from: a, reason: collision with root package name */
    private rk f3113a;
    private rk b;
    private rq c;
    private a d = new a();
    private final List<rk> e = new ArrayList(3);

    public final a a(rq rqVar, boolean z, byte b, String str, List<rk> list) {
        if (z) {
            this.d.a();
            return null;
        }
        this.d.a(b, str, list);
        if (this.d.c == null) {
            return null;
        }
        if (this.c != null && !a(rqVar) && a.a(this.d.d, this.f3113a) && a.a(this.d.e, this.b)) {
            return null;
        }
        a aVar = this.d;
        this.f3113a = aVar.d;
        this.b = aVar.e;
        this.c = rqVar;
        rg.a(aVar.f);
        a(this.d);
        return this.d;
    }

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public byte f3114a;
        public String b;
        public rk c;
        public rk d;
        public rk e;
        public List<rk> f = new ArrayList();
        public List<rk> g = new ArrayList();

        public final void a() {
            this.f3114a = (byte) 0;
            this.b = "";
            this.c = null;
            this.d = null;
            this.e = null;
            this.f.clear();
            this.g.clear();
        }

        public final String toString() {
            return "CellInfo{radio=" + ((int) this.f3114a) + ", operator='" + this.b + "', mainCell=" + this.c + ", mainOldInterCell=" + this.d + ", mainNewInterCell=" + this.e + ", cells=" + this.f + ", historyMainCellList=" + this.g + '}';
        }

        public final void a(byte b, String str, List<rk> list) {
            a();
            this.f3114a = b;
            this.b = str;
            if (list != null) {
                this.f.addAll(list);
                for (rk rkVar : this.f) {
                    boolean z = rkVar.i;
                    if (!z && rkVar.h) {
                        this.d = rkVar;
                    } else if (z && rkVar.h) {
                        this.e = rkVar;
                    }
                }
            }
            rk rkVar2 = this.d;
            if (rkVar2 == null) {
                rkVar2 = this.e;
            }
            this.c = rkVar2;
        }

        public static boolean a(rk rkVar, rk rkVar2) {
            if (rkVar == null || rkVar2 == null) {
                return (rkVar == null) == (rkVar2 == null);
            }
            if ((rkVar instanceof rm) && (rkVar2 instanceof rm)) {
                rm rmVar = (rm) rkVar;
                rm rmVar2 = (rm) rkVar2;
                return rmVar.j == rmVar2.j && rmVar.k == rmVar2.k;
            }
            if ((rkVar instanceof rl) && (rkVar2 instanceof rl)) {
                rl rlVar = (rl) rkVar;
                rl rlVar2 = (rl) rkVar2;
                return rlVar.l == rlVar2.l && rlVar.k == rlVar2.k && rlVar.j == rlVar2.j;
            }
            if ((rkVar instanceof rn) && (rkVar2 instanceof rn)) {
                rn rnVar = (rn) rkVar;
                rn rnVar2 = (rn) rkVar2;
                return rnVar.j == rnVar2.j && rnVar.k == rnVar2.k;
            }
            if ((rkVar instanceof ro) && (rkVar2 instanceof ro)) {
                ro roVar = (ro) rkVar;
                ro roVar2 = (ro) rkVar2;
                if (roVar.j == roVar2.j && roVar.k == roVar2.k) {
                    return true;
                }
            }
            return false;
        }
    }

    private boolean a(rq rqVar) {
        float f = rqVar.g;
        return rqVar.a(this.c) > ((double) ((f > 10.0f ? 1 : (f == 10.0f ? 0 : -1)) > 0 ? 2000.0f : (f > 2.0f ? 1 : (f == 2.0f ? 0 : -1)) > 0 ? 500.0f : 100.0f));
    }

    private void a(a aVar) {
        synchronized (this.e) {
            try {
                for (rk rkVar : aVar.f) {
                    if (rkVar != null && rkVar.h) {
                        rk clone = rkVar.clone();
                        clone.e = SystemClock.elapsedRealtime();
                        a(clone);
                    }
                }
                this.d.g.clear();
                this.d.g.addAll(this.e);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void a(rk rkVar) {
        if (rkVar == null) {
            return;
        }
        int size = this.e.size();
        if (size == 0) {
            this.e.add(rkVar);
            return;
        }
        int i = -1;
        long j = Long.MAX_VALUE;
        int i2 = 0;
        int i3 = -1;
        while (true) {
            if (i2 >= size) {
                i = i3;
                break;
            }
            rk rkVar2 = this.e.get(i2);
            if (rkVar.equals(rkVar2)) {
                int i4 = rkVar.c;
                if (i4 != rkVar2.c) {
                    rkVar2.e = i4;
                    rkVar2.c = i4;
                }
            } else {
                j = Math.min(j, rkVar2.e);
                if (j == rkVar2.e) {
                    i3 = i2;
                }
                i2++;
            }
        }
        if (i >= 0) {
            if (size < 3) {
                this.e.add(rkVar);
            } else {
                if (rkVar.e <= j || i >= size) {
                    return;
                }
                this.e.remove(i);
                this.e.add(rkVar);
            }
        }
    }
}
