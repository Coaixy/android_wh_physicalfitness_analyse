package com.opos.exoplayer.core;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.opos.exoplayer.core.e.d;
import com.opos.exoplayer.core.e.e;
import com.opos.exoplayer.core.f;
import com.opos.exoplayer.core.g.h;
import com.opos.exoplayer.core.r;
import com.opos.exoplayer.core.z;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class ab implements Handler.Callback, d.a, e.a, f.a, h.a, r.a {
    private int A;
    private boolean B;
    private int C;
    private f D;
    private long E;
    private int F;

    /* renamed from: a, reason: collision with root package name */
    private final t[] f7589a;
    private final u[] b;
    private final com.opos.exoplayer.core.g.h c;
    private final com.opos.exoplayer.core.g.i d;
    private final n e;
    private final com.opos.exoplayer.core.i.j f;
    private final HandlerThread g;
    private final Handler h;
    private final i i;
    private final z.b j;
    private final z.a k;
    private final long l;
    private final boolean m;
    private final com.opos.exoplayer.core.f n;
    private final ArrayList<d> p;
    private final com.opos.exoplayer.core.i.e q;
    private af t;
    private com.opos.exoplayer.core.e.e u;
    private t[] v;
    private boolean w;
    private boolean y;
    private boolean z;
    private volatile boolean x = false;
    private long G = 500;
    private final ae r = new ae();
    private x s = x.e;
    private final e o = new e(null);

    public class a implements com.opos.exoplayer.core.i.v<Boolean> {
        public a() {
        }

        @Override // com.opos.exoplayer.core.i.v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean b() {
            return Boolean.valueOf(ab.this.w);
        }
    }

    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ r f7591a;

        public b(r rVar) {
            this.f7591a = rVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ab.this.e(this.f7591a);
            } catch (h e) {
                com.opos.cmn.an.f.a.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                throw new RuntimeException(e);
            }
        }
    }

    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final com.opos.exoplayer.core.e.e f7592a;
        public final z b;
        public final Object c;

        public c(com.opos.exoplayer.core.e.e eVar, z zVar, Object obj) {
            this.f7592a = eVar;
            this.b = zVar;
            this.c = obj;
        }
    }

    public static final class d implements Comparable<d> {

        /* renamed from: a, reason: collision with root package name */
        public final r f7593a;
        public int b;
        public long c;

        @Nullable
        public Object d;

        public d(r rVar) {
            this.f7593a = rVar;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(@NonNull d dVar) {
            Object obj = this.d;
            if ((obj == null) != (dVar.d == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i = this.b - dVar.b;
            return i != 0 ? i : com.opos.exoplayer.core.i.y.a(this.c, dVar.c);
        }

        public void a(int i, long j, Object obj) {
            this.b = i;
            this.c = j;
            this.d = obj;
        }
    }

    public static final class e {

        /* renamed from: a, reason: collision with root package name */
        private af f7594a;
        private int b;
        private boolean c;
        private int d;

        private e() {
        }

        public void b(int i) {
            if (this.c && this.d != 4) {
                com.opos.exoplayer.core.i.a.a(i == 4);
            } else {
                this.c = true;
                this.d = i;
            }
        }

        public /* synthetic */ e(a aVar) {
            this();
        }

        public void a(int i) {
            this.b += i;
        }

        public void b(af afVar) {
            this.f7594a = afVar;
            this.b = 0;
            this.c = false;
        }

        public boolean a(af afVar) {
            return afVar != this.f7594a || this.b > 0 || this.c;
        }
    }

    public static final class f {

        /* renamed from: a, reason: collision with root package name */
        public final z f7595a;
        public final int b;
        public final long c;

        public f(z zVar, int i, long j) {
            this.f7595a = zVar;
            this.b = i;
            this.c = j;
        }
    }

    public ab(t[] tVarArr, com.opos.exoplayer.core.g.h hVar, com.opos.exoplayer.core.g.i iVar, n nVar, boolean z, int i, boolean z2, Handler handler, i iVar2, com.opos.exoplayer.core.i.e eVar) {
        this.f7589a = tVarArr;
        this.c = hVar;
        this.d = iVar;
        this.e = nVar;
        this.y = z;
        this.A = i;
        this.B = z2;
        this.h = handler;
        this.i = iVar2;
        this.q = eVar;
        this.l = nVar.e();
        this.m = nVar.f();
        this.t = new af(z.f7899a, -9223372036854775807L, iVar);
        this.b = new u[tVarArr.length];
        for (int i2 = 0; i2 < tVarArr.length; i2++) {
            tVarArr[i2].a(i2);
            this.b[i2] = tVarArr[i2].b();
        }
        this.n = new com.opos.exoplayer.core.f(this, eVar);
        this.p = new ArrayList<>();
        this.v = new t[0];
        this.j = new z.b();
        this.k = new z.a();
        hVar.a((h.a) this);
        HandlerThread handlerThread = new HandlerThread("ExoPlayerImplInternal:Handler", -16);
        this.g = handlerThread;
        handlerThread.start();
        this.f = eVar.a(handlerThread.getLooper(), this);
    }

    private int a(int i, z zVar, z zVar2) {
        int c2 = zVar.c();
        int i2 = i;
        int i3 = -1;
        for (int i4 = 0; i4 < c2 && i3 == -1; i4++) {
            i2 = zVar.a(i2, this.k, this.j, this.A, this.B);
            if (i2 == -1) {
                break;
            }
            i3 = zVar2.a(zVar.a(i2, this.k, true).b);
        }
        return i3;
    }

    private void c() {
        if (this.o.a(this.t)) {
            this.h.obtainMessage(0, this.o.b, this.o.c ? this.o.d : -1, this.t).sendToTarget();
            this.o.b(this.t);
        }
    }

    private void d() {
        this.z = false;
        this.n.a();
        for (t tVar : this.v) {
            tVar.b_();
        }
    }

    private void e() {
        this.n.b();
        for (t tVar : this.v) {
            a(tVar);
        }
    }

    private void f() {
        if (this.r.f()) {
            ac c2 = this.r.c();
            long c3 = c2.f7596a.c();
            if (c3 != -9223372036854775807L) {
                a(c3);
                if (c3 != this.t.i) {
                    af afVar = this.t;
                    this.t = afVar.a(afVar.c, c3, afVar.e);
                    this.o.b(4);
                }
            } else {
                long c4 = this.n.c();
                this.E = c4;
                long b2 = c2.b(c4);
                b(this.t.i, b2);
                this.t.i = b2;
            }
            this.t.j = this.v.length == 0 ? c2.h.e : c2.a(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void g() {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.core.ab.g():void");
    }

    private void h() {
        a(true, true, true);
        this.e.c();
        b(1);
        this.g.quit();
        synchronized (this) {
            this.w = true;
            notifyAll();
        }
    }

    private int i() {
        z zVar = this.t.f7599a;
        if (zVar.a()) {
            return 0;
        }
        return zVar.a(zVar.b(this.B), this.j).f;
    }

    private void j() {
        for (int size = this.p.size() - 1; size >= 0; size--) {
            if (!a(this.p.get(size))) {
                this.p.get(size).f7593a.a(false);
                this.p.remove(size);
            }
        }
        Collections.sort(this.p);
    }

    private void k() {
        if (this.r.f()) {
            float f2 = this.n.e().b;
            ac d2 = this.r.d();
            boolean z = true;
            for (ac c2 = this.r.c(); c2 != null && c2.f; c2 = c2.i) {
                if (c2.b(f2)) {
                    if (z) {
                        ac c3 = this.r.c();
                        boolean a2 = this.r.a(c3);
                        boolean[] zArr = new boolean[this.f7589a.length];
                        long a3 = c3.a(this.t.i, a2, zArr);
                        a(c3.j);
                        af afVar = this.t;
                        if (afVar.f != 4 && a3 != afVar.i) {
                            af afVar2 = this.t;
                            this.t = afVar2.a(afVar2.c, a3, afVar2.e);
                            this.o.b(4);
                            a(a3);
                        }
                        boolean[] zArr2 = new boolean[this.f7589a.length];
                        int i = 0;
                        int i2 = 0;
                        while (true) {
                            t[] tVarArr = this.f7589a;
                            if (i >= tVarArr.length) {
                                break;
                            }
                            t tVar = tVarArr[i];
                            boolean z2 = tVar.a_() != 0;
                            zArr2[i] = z2;
                            com.opos.exoplayer.core.e.i iVar = c3.c[i];
                            if (iVar != null) {
                                i2++;
                            }
                            if (z2) {
                                if (iVar != tVar.f()) {
                                    b(tVar);
                                } else if (zArr[i]) {
                                    tVar.a(this.E);
                                }
                            }
                            i++;
                        }
                        this.t = this.t.a(c3.j);
                        a(zArr2, i2);
                    } else {
                        this.r.a(c2);
                        if (c2.f) {
                            c2.a(Math.max(c2.h.b, c2.b(this.E)), false);
                            a(c2.j);
                        }
                    }
                    if (this.t.f != 4) {
                        q();
                        f();
                        this.f.a(2);
                        return;
                    }
                    return;
                }
                if (c2 == d2) {
                    z = false;
                }
            }
        }
    }

    private boolean l() {
        ac acVar;
        ac c2 = this.r.c();
        long j = c2.h.e;
        return j == -9223372036854775807L || this.t.i < j || ((acVar = c2.i) != null && (acVar.f || acVar.h.f7597a.a()));
    }

    private void m() {
        ac b2 = this.r.b();
        ac d2 = this.r.d();
        if (b2 == null || b2.f) {
            return;
        }
        if (d2 == null || d2.i == b2) {
            for (t tVar : this.v) {
                if (!tVar.g()) {
                    return;
                }
            }
            b2.f7596a.c_();
        }
    }

    private void n() {
        b(4);
        a(false, true, false);
    }

    private void o() {
        com.opos.exoplayer.core.e.e eVar = this.u;
        if (eVar == null) {
            return;
        }
        if (this.C > 0) {
            eVar.a();
            return;
        }
        p();
        ac b2 = this.r.b();
        int i = 0;
        if (b2 == null || b2.b()) {
            b(false);
        } else if (!this.t.g) {
            q();
        }
        if (!this.r.f()) {
            return;
        }
        ac c2 = this.r.c();
        ac d2 = this.r.d();
        boolean z = false;
        while (this.y && c2 != d2 && this.E >= c2.i.e) {
            if (z) {
                c();
            }
            int i2 = c2.h.f ? 0 : 3;
            ac h = this.r.h();
            a(c2);
            af afVar = this.t;
            ad adVar = h.h;
            this.t = afVar.a(adVar.f7597a, adVar.b, adVar.d);
            this.o.b(i2);
            f();
            c2 = h;
            z = true;
        }
        if (d2.h.g) {
            while (true) {
                t[] tVarArr = this.f7589a;
                if (i >= tVarArr.length) {
                    return;
                }
                t tVar = tVarArr[i];
                com.opos.exoplayer.core.e.i iVar = d2.c[i];
                if (iVar != null && tVar.f() == iVar && tVar.g()) {
                    tVar.h();
                }
                i++;
            }
        } else {
            ac acVar = d2.i;
            if (acVar == null || !acVar.f) {
                return;
            }
            int i3 = 0;
            while (true) {
                t[] tVarArr2 = this.f7589a;
                if (i3 < tVarArr2.length) {
                    t tVar2 = tVarArr2[i3];
                    com.opos.exoplayer.core.e.i iVar2 = d2.c[i3];
                    if (tVar2.f() != iVar2) {
                        return;
                    }
                    if (iVar2 != null && !tVar2.g()) {
                        return;
                    } else {
                        i3++;
                    }
                } else {
                    com.opos.exoplayer.core.g.i iVar3 = d2.j;
                    ac g = this.r.g();
                    com.opos.exoplayer.core.g.i iVar4 = g.j;
                    boolean z2 = g.f7596a.c() != -9223372036854775807L;
                    int i4 = 0;
                    while (true) {
                        t[] tVarArr3 = this.f7589a;
                        if (i4 >= tVarArr3.length) {
                            return;
                        }
                        t tVar3 = tVarArr3[i4];
                        if (iVar3.b[i4]) {
                            if (!z2) {
                                if (!tVar3.i()) {
                                    com.opos.exoplayer.core.g.f a2 = iVar4.c.a(i4);
                                    boolean z3 = iVar4.b[i4];
                                    boolean z4 = this.b[i4].a() == 5;
                                    v vVar = iVar3.e[i4];
                                    v vVar2 = iVar4.e[i4];
                                    if (z3 && vVar2.equals(vVar) && !z4) {
                                        tVar3.a(a(a2), g.c[i4], g.a());
                                    }
                                }
                            }
                            tVar3.h();
                        }
                        i4++;
                    }
                }
            }
        }
    }

    private void p() {
        this.r.a(this.E);
        if (this.r.a()) {
            ad a2 = this.r.a(this.E, this.t);
            if (a2 == null) {
                this.u.a();
                return;
            }
            this.r.a(this.b, 60000000L, this.c, this.e.d(), this.u, this.t.f7599a.a(a2.f7597a.f7721a, this.k, true).b, a2).a(this, a2.b);
            b(true);
        }
    }

    private void q() {
        ac b2 = this.r.b();
        long c2 = b2.c();
        if (c2 == Long.MIN_VALUE) {
            b(false);
            return;
        }
        boolean a2 = this.e.a(c2 - b2.b(this.E), this.n.e().b);
        b(a2);
        if (a2) {
            b2.d(this.E);
        }
    }

    public Looper b() {
        return this.g.getLooper();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        String a2;
        h e2;
        try {
            switch (message.what) {
                case 0:
                    b((com.opos.exoplayer.core.e.e) message.obj, message.arg1 != 0, message.arg2 != 0);
                    break;
                case 1:
                    c(message.arg1 != 0);
                    break;
                case 2:
                    g();
                    break;
                case 3:
                    a((f) message.obj);
                    break;
                case 4:
                    b((p) message.obj);
                    break;
                case 5:
                    a((x) message.obj);
                    break;
                case 6:
                    a(message.arg1 != 0, true);
                    break;
                case 7:
                    h();
                    return true;
                case 8:
                    a((c) message.obj);
                    break;
                case 9:
                    c((com.opos.exoplayer.core.e.d) message.obj);
                    break;
                case 10:
                    d((com.opos.exoplayer.core.e.d) message.obj);
                    break;
                case 11:
                    k();
                    break;
                case 12:
                    c(message.arg1);
                    break;
                case 13:
                    d(message.arg1 != 0);
                    break;
                case 14:
                    b((r) message.obj);
                    break;
                case 15:
                    d((r) message.obj);
                    break;
                default:
                    return false;
            }
            c();
        } catch (h e3) {
            e2 = e3;
            com.opos.cmn.an.f.a.d("ExoPlayerImplInternal", "Playback error.", e2);
            a(false, false);
            this.h.obtainMessage(2, e2).sendToTarget();
            c();
            return true;
        } catch (IOException e4) {
            com.opos.cmn.an.f.a.d("ExoPlayerImplInternal", "Source error.", e4);
            a(false, false);
            a2 = com.opos.exoplayer.core.i.y.a(e4);
            com.opos.cmn.an.f.a.a("ExoPlayerImplInternal", "Exception class name = " + a2);
            e2 = h.a(e4);
            e2.a(a2);
            this.h.obtainMessage(2, e2).sendToTarget();
            c();
            return true;
        } catch (RuntimeException e5) {
            com.opos.cmn.an.f.a.d("ExoPlayerImplInternal", "Internal runtime error.", e5);
            a(false, false);
            a2 = com.opos.exoplayer.core.i.y.a(e5);
            com.opos.cmn.an.f.a.a("ExoPlayerImplInternal", "Exception class name = " + a2);
            e2 = h.a(e5);
            e2.a(a2);
            this.h.obtainMessage(2, e2).sendToTarget();
            c();
            return true;
        }
        return true;
    }

    private long a(e.b bVar, long j) {
        return a(bVar, j, this.r.c() != this.r.d());
    }

    private Pair<Integer, Long> b(z zVar, int i, long j) {
        return zVar.a(this.j, this.k, i, j);
    }

    private void c(int i) {
        this.A = i;
        if (this.r.a(i)) {
            return;
        }
        e(true);
    }

    private void d(com.opos.exoplayer.core.e.d dVar) {
        if (this.r.a(dVar)) {
            this.r.a(this.E);
            q();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(r rVar) {
        try {
            rVar.b().a(rVar.c(), rVar.d());
        } finally {
            rVar.a(true);
        }
    }

    private boolean f(boolean z) {
        if (this.v.length == 0) {
            return l();
        }
        if (!z) {
            return false;
        }
        if (!this.t.g) {
            return true;
        }
        ac b2 = this.r.b();
        long a2 = b2.a(!b2.h.g);
        return a2 == Long.MIN_VALUE || this.e.a(a2 - b2.b(this.E), this.n.e().b, this.z);
    }

    private long a(e.b bVar, long j, boolean z) {
        e();
        this.z = false;
        b(2);
        ac c2 = this.r.c();
        ac acVar = c2;
        while (true) {
            if (acVar == null) {
                break;
            }
            if (a(bVar, j, acVar)) {
                this.r.a(acVar);
                break;
            }
            acVar = this.r.h();
        }
        if (c2 != acVar || z) {
            for (t tVar : this.v) {
                b(tVar);
            }
            this.v = new t[0];
            c2 = null;
        }
        if (acVar != null) {
            a(c2);
            if (acVar.g) {
                j = acVar.f7596a.b(j);
                acVar.f7596a.a(j - this.l, this.m);
            }
            a(j);
            q();
        } else {
            this.r.i();
            a(j);
        }
        this.f.a(2);
        return j;
    }

    private void b(int i) {
        af afVar = this.t;
        if (afVar.f != i) {
            this.t = afVar.b(i);
        }
    }

    private void c(com.opos.exoplayer.core.e.d dVar) {
        if (this.r.a(dVar)) {
            a(this.r.a(this.n.e().b));
            if (!this.r.f()) {
                a(this.r.h().h.b);
                a((ac) null);
            }
            q();
        }
    }

    private void d(r rVar) {
        rVar.e().post(new b(rVar));
    }

    private void e(boolean z) {
        e.b bVar = this.r.c().h.f7597a;
        long a2 = a(bVar, this.t.i, true);
        if (a2 != this.t.i) {
            af afVar = this.t;
            this.t = afVar.a(bVar, a2, afVar.e);
            if (z) {
                this.o.b(4);
            }
        }
    }

    private Pair<Integer, Long> a(f fVar, boolean z) {
        int a2;
        z zVar = this.t.f7599a;
        z zVar2 = fVar.f7595a;
        if (zVar.a()) {
            return null;
        }
        if (zVar2.a()) {
            zVar2 = zVar;
        }
        try {
            Pair<Integer, Long> a3 = zVar2.a(this.j, this.k, fVar.b, fVar.c);
            if (zVar == zVar2) {
                return a3;
            }
            int a4 = zVar.a(zVar2.a(((Integer) a3.first).intValue(), this.k, true).b);
            if (a4 != -1) {
                return Pair.create(Integer.valueOf(a4), a3.second);
            }
            if (!z || (a2 = a(((Integer) a3.first).intValue(), zVar2, zVar)) == -1) {
                return null;
            }
            return b(zVar, zVar.a(a2, this.k).c, -9223372036854775807L);
        } catch (IndexOutOfBoundsException unused) {
            throw new m(zVar, fVar.b, fVar.c);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
    
        if (r6.F < r6.p.size()) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0059, code lost:
    
        r1 = r6.p.get(r6.F);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0065, code lost:
    
        if (r1 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0069, code lost:
    
        if (r1.d == null) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006b, code lost:
    
        r3 = r1.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006d, code lost:
    
        if (r3 < r0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006f, code lost:
    
        if (r3 != r0) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0075, code lost:
    
        if (r1.c > r7) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0086, code lost:
    
        if (r1 == null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008a, code lost:
    
        if (r1.d == null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008e, code lost:
    
        if (r1.b != r0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0090, code lost:
    
        r3 = r1.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0094, code lost:
    
        if (r3 <= r7) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0098, code lost:
    
        if (r3 > r9) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009a, code lost:
    
        c(r1.f7593a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a5, code lost:
    
        if (r1.f7593a.h() == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a7, code lost:
    
        r6.p.remove(r6.F);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00bd, code lost:
    
        if (r6.F >= r6.p.size()) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ca, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00bf, code lost:
    
        r1 = r6.p.get(r6.F);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00af, code lost:
    
        r6.F++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0077, code lost:
    
        r1 = r6.F + 1;
        r6.F = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0083, code lost:
    
        if (r1 >= r6.p.size()) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0064, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0065, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0034, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x004a -> B:11:0x002c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0083 -> B:23:0x0059). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void b(long r7, long r9) {
        /*
            r6 = this;
            java.util.ArrayList<com.opos.exoplayer.core.ab$d> r0 = r6.p
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lcc
            com.opos.exoplayer.core.af r0 = r6.t
            com.opos.exoplayer.core.e.e$b r0 = r0.c
            boolean r0 = r0.a()
            if (r0 == 0) goto L14
            goto Lcc
        L14:
            com.opos.exoplayer.core.af r0 = r6.t
            long r1 = r0.d
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 != 0) goto L1f
            r1 = 1
            long r7 = r7 - r1
        L1f:
            com.opos.exoplayer.core.e.e$b r0 = r0.c
            int r0 = r0.f7721a
            int r1 = r6.F
            r2 = 0
            if (r1 <= 0) goto L33
            java.util.ArrayList<com.opos.exoplayer.core.ab$d> r3 = r6.p
            int r1 = r1 + (-1)
        L2c:
            java.lang.Object r1 = r3.get(r1)
            com.opos.exoplayer.core.ab$d r1 = (com.opos.exoplayer.core.ab.d) r1
            goto L34
        L33:
            r1 = r2
        L34:
            if (r1 == 0) goto L4f
            int r3 = r1.b
            if (r3 > r0) goto L42
            if (r3 != r0) goto L4f
            long r3 = r1.c
            int r1 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r1 <= 0) goto L4f
        L42:
            int r1 = r6.F
            int r3 = r1 + (-1)
            r6.F = r3
            if (r3 <= 0) goto L33
            java.util.ArrayList<com.opos.exoplayer.core.ab$d> r3 = r6.p
            int r1 = r1 + (-2)
            goto L2c
        L4f:
            int r1 = r6.F
            java.util.ArrayList<com.opos.exoplayer.core.ab$d> r3 = r6.p
            int r3 = r3.size()
            if (r1 >= r3) goto L64
        L59:
            java.util.ArrayList<com.opos.exoplayer.core.ab$d> r1 = r6.p
            int r3 = r6.F
            java.lang.Object r1 = r1.get(r3)
            com.opos.exoplayer.core.ab$d r1 = (com.opos.exoplayer.core.ab.d) r1
            goto L65
        L64:
            r1 = r2
        L65:
            if (r1 == 0) goto L86
            java.lang.Object r3 = r1.d
            if (r3 == 0) goto L86
            int r3 = r1.b
            if (r3 < r0) goto L77
            if (r3 != r0) goto L86
            long r3 = r1.c
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r3 > 0) goto L86
        L77:
            int r1 = r6.F
            int r1 = r1 + 1
            r6.F = r1
            java.util.ArrayList<com.opos.exoplayer.core.ab$d> r3 = r6.p
            int r3 = r3.size()
            if (r1 >= r3) goto L64
            goto L59
        L86:
            if (r1 == 0) goto Lcc
            java.lang.Object r3 = r1.d
            if (r3 == 0) goto Lcc
            int r3 = r1.b
            if (r3 != r0) goto Lcc
            long r3 = r1.c
            int r5 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r5 <= 0) goto Lcc
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r3 > 0) goto Lcc
            com.opos.exoplayer.core.r r3 = r1.f7593a
            r6.c(r3)
            com.opos.exoplayer.core.r r1 = r1.f7593a
            boolean r1 = r1.h()
            if (r1 == 0) goto Laf
            java.util.ArrayList<com.opos.exoplayer.core.ab$d> r1 = r6.p
            int r3 = r6.F
            r1.remove(r3)
            goto Lb5
        Laf:
            int r1 = r6.F
            int r1 = r1 + 1
            r6.F = r1
        Lb5:
            int r1 = r6.F
            java.util.ArrayList<com.opos.exoplayer.core.ab$d> r3 = r6.p
            int r3 = r3.size()
            if (r1 >= r3) goto Lca
            java.util.ArrayList<com.opos.exoplayer.core.ab$d> r1 = r6.p
            int r3 = r6.F
            java.lang.Object r1 = r1.get(r3)
            com.opos.exoplayer.core.ab$d r1 = (com.opos.exoplayer.core.ab.d) r1
            goto L86
        Lca:
            r1 = r2
            goto L86
        Lcc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.core.ab.b(long, long):void");
    }

    private void c(r rVar) {
        if (rVar.e().getLooper() != this.f.a()) {
            this.f.a(15, rVar).sendToTarget();
            return;
        }
        e(rVar);
        int i = this.t.f;
        if (i == 3 || i == 2) {
            this.f.a(2);
        }
    }

    private void d(boolean z) {
        this.B = z;
        if (this.r.a(z)) {
            return;
        }
        e(true);
    }

    private void c(boolean z) {
        this.z = false;
        this.y = z;
        if (!z) {
            e();
            f();
            return;
        }
        int i = this.t.f;
        if (i == 3) {
            d();
        } else if (i != 2) {
            return;
        }
        this.f.a(2);
    }

    public synchronized void a() {
        this.x = true;
        if (this.w) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        this.f.a(7);
        a(new a(), this.G);
        com.opos.cmn.an.f.a.a("ExoPlayerImplInternal", "release success:" + this.w + " costTime:" + (System.currentTimeMillis() - currentTimeMillis) + " releaseTimeoutMs:" + this.G);
    }

    @Override // com.opos.exoplayer.core.e.j.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(com.opos.exoplayer.core.e.d dVar) {
        this.f.a(10, dVar).sendToTarget();
    }

    private void a(float f2) {
        for (ac e2 = this.r.e(); e2 != null; e2 = e2.i) {
            com.opos.exoplayer.core.g.i iVar = e2.j;
            if (iVar != null) {
                for (com.opos.exoplayer.core.g.f fVar : iVar.c.a()) {
                    if (fVar != null) {
                        fVar.a(f2);
                    }
                }
            }
        }
    }

    private void b(com.opos.exoplayer.core.e.e eVar, boolean z, boolean z2) {
        this.C++;
        a(true, z, z2);
        this.e.a();
        this.u = eVar;
        b(2);
        eVar.a(this.i, true, this);
        this.f.a(2);
    }

    private boolean c(t tVar) {
        ac acVar = this.r.d().i;
        return acVar != null && acVar.f && tVar.g();
    }

    private void b(p pVar) {
        this.n.a(pVar);
    }

    public void a(int i) {
        this.f.a(12, i, 0).sendToTarget();
    }

    private void a(int i, boolean z, int i2) {
        ac c2 = this.r.c();
        t tVar = this.f7589a[i];
        this.v[i2] = tVar;
        if (tVar.a_() == 0) {
            com.opos.exoplayer.core.g.i iVar = c2.j;
            v vVar = iVar.e[i];
            Format[] a2 = a(iVar.c.a(i));
            boolean z2 = this.y && this.t.f == 3;
            tVar.a(vVar, a2, c2.c[i], this.E, !z && z2, c2.a());
            this.n.a(tVar);
            if (z2) {
                tVar.b_();
            }
        }
    }

    private void b(r rVar) {
        if (rVar.f() == -9223372036854775807L) {
            c(rVar);
            return;
        }
        if (this.u == null || this.C > 0) {
            this.p.add(new d(rVar));
            return;
        }
        d dVar = new d(rVar);
        if (!a(dVar)) {
            rVar.a(false);
        } else {
            this.p.add(dVar);
            Collections.sort(this.p);
        }
    }

    private void a(long j) {
        long a2 = !this.r.f() ? j + 60000000 : this.r.c().a(j);
        this.E = a2;
        this.n.a(a2);
        for (t tVar : this.v) {
            tVar.a(this.E);
        }
    }

    private void b(t tVar) {
        this.n.b(tVar);
        a(tVar);
        tVar.l();
    }

    private void a(long j, long j2) {
        this.f.b(2);
        this.f.a(2, j + j2);
    }

    private void b(boolean z) {
        af afVar = this.t;
        if (afVar.g != z) {
            this.t = afVar.a(z);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0064, code lost:
    
        if (r11.a() != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0066, code lost:
    
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0068, code lost:
    
        r12 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a5, code lost:
    
        if (r11.a() != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(com.opos.exoplayer.core.ab.c r20) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.core.ab.a(com.opos.exoplayer.core.ab$c):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(com.opos.exoplayer.core.ab.f r21) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.core.ab.a(com.opos.exoplayer.core.ab$f):void");
    }

    private void a(@Nullable ac acVar) {
        ac c2 = this.r.c();
        if (c2 == null || acVar == c2) {
            return;
        }
        boolean[] zArr = new boolean[this.f7589a.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            t[] tVarArr = this.f7589a;
            if (i >= tVarArr.length) {
                this.t = this.t.a(c2.j);
                a(zArr, i2);
                return;
            }
            t tVar = tVarArr[i];
            boolean z = tVar.a_() != 0;
            zArr[i] = z;
            boolean z2 = c2.j.b[i];
            if (z2) {
                i2++;
            }
            if (z && (!z2 || (tVar.i() && tVar.f() == acVar.c[i]))) {
                b(tVar);
            }
            i++;
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.opos.exoplayer.core.e.d.a
    public void a(com.opos.exoplayer.core.e.d dVar) {
        this.f.a(9, dVar).sendToTarget();
    }

    @Override // com.opos.exoplayer.core.e.e.a
    public void a(com.opos.exoplayer.core.e.e eVar, z zVar, Object obj) {
        this.f.a(8, new c(eVar, zVar, obj)).sendToTarget();
    }

    public void a(com.opos.exoplayer.core.e.e eVar, boolean z, boolean z2) {
        this.f.a(0, z ? 1 : 0, z2 ? 1 : 0, eVar).sendToTarget();
    }

    private void a(com.opos.exoplayer.core.g.i iVar) {
        this.e.a(this.f7589a, iVar.f7806a, iVar.c);
    }

    private synchronized void a(com.opos.exoplayer.core.i.v<Boolean> vVar, long j) {
        long a2 = this.q.a() + j;
        boolean z = false;
        while (!vVar.b().booleanValue() && j > 0) {
            try {
                wait(j);
            } catch (InterruptedException unused) {
                z = true;
            }
            j = a2 - this.q.a();
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // com.opos.exoplayer.core.f.a
    public void a(p pVar) {
        this.h.obtainMessage(1, pVar).sendToTarget();
        a(pVar.b);
    }

    @Override // com.opos.exoplayer.core.r.a
    public synchronized void a(r rVar) {
        if (!this.x && !this.w) {
            this.f.a(14, rVar).sendToTarget();
            return;
        }
        com.opos.cmn.an.f.a.c("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        rVar.a(false);
    }

    private void a(t tVar) {
        if (tVar.a_() == 2) {
            tVar.k();
        }
    }

    private void a(x xVar) {
        this.s = xVar;
    }

    public void a(z zVar, int i, long j) {
        this.f.a(3, new f(zVar, i, j)).sendToTarget();
    }

    public void a(boolean z) {
        this.f.a(1, z ? 1 : 0, 0).sendToTarget();
    }

    private void a(boolean z, boolean z2) {
        a(true, z, z);
        this.o.a(this.C + (z2 ? 1 : 0));
        this.C = 0;
        this.e.b();
        b(1);
    }

    private void a(boolean z, boolean z2, boolean z3) {
        com.opos.exoplayer.core.e.e eVar;
        this.f.b(2);
        this.z = false;
        this.n.b();
        this.E = 60000000L;
        for (t tVar : this.v) {
            try {
                b(tVar);
            } catch (h | RuntimeException e2) {
                com.opos.cmn.an.f.a.d("ExoPlayerImplInternal", "Stop failed.", e2);
            }
        }
        this.v = new t[0];
        this.r.i();
        b(false);
        if (z2) {
            this.D = null;
        }
        if (z3) {
            this.r.a(z.f7899a);
            Iterator<d> it = this.p.iterator();
            while (it.hasNext()) {
                it.next().f7593a.a(false);
            }
            this.p.clear();
            this.F = 0;
        }
        z zVar = z3 ? z.f7899a : this.t.f7599a;
        Object obj = z3 ? null : this.t.b;
        e.b bVar = z2 ? new e.b(i()) : this.t.c;
        long j = z2 ? -9223372036854775807L : this.t.i;
        long j2 = z2 ? -9223372036854775807L : this.t.e;
        af afVar = this.t;
        this.t = new af(zVar, obj, bVar, j, j2, afVar.f, false, z3 ? this.d : afVar.h);
        if (!z || (eVar = this.u) == null) {
            return;
        }
        eVar.b();
        this.u = null;
    }

    private void a(boolean[] zArr, int i) {
        this.v = new t[i];
        ac c2 = this.r.c();
        int i2 = 0;
        for (int i3 = 0; i3 < this.f7589a.length; i3++) {
            if (c2.j.b[i3]) {
                a(i3, zArr[i3], i2);
                i2++;
            }
        }
    }

    private boolean a(d dVar) {
        Object obj = dVar.d;
        if (obj == null) {
            Pair<Integer, Long> a2 = a(new f(dVar.f7593a.a(), dVar.f7593a.g(), com.opos.exoplayer.core.b.b(dVar.f7593a.f())), false);
            if (a2 == null) {
                return false;
            }
            dVar.a(((Integer) a2.first).intValue(), ((Long) a2.second).longValue(), this.t.f7599a.a(((Integer) a2.first).intValue(), this.k, true).b);
        } else {
            int a3 = this.t.f7599a.a(obj);
            if (a3 == -1) {
                return false;
            }
            dVar.b = a3;
        }
        return true;
    }

    private boolean a(e.b bVar, long j, ac acVar) {
        if (!bVar.equals(acVar.h.f7597a) || !acVar.f) {
            return false;
        }
        this.t.f7599a.a(acVar.h.f7597a.f7721a, this.k);
        int b2 = this.k.b(j);
        return b2 == -1 || this.k.a(b2) == acVar.h.c;
    }

    @NonNull
    private static Format[] a(com.opos.exoplayer.core.g.f fVar) {
        int e2 = fVar != null ? fVar.e() : 0;
        Format[] formatArr = new Format[e2];
        for (int i = 0; i < e2; i++) {
            formatArr[i] = fVar.a(i);
        }
        return formatArr;
    }
}
