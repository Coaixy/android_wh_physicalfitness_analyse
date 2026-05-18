package com.igexin.c.a.d;

import android.os.PowerManager;
import com.igexin.c.a.d.a.d;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class f extends b implements com.igexin.c.a.d.a.a, com.igexin.c.a.d.a.f {
    protected static g H;
    public int A;
    public int B;
    public int C;
    public int D;
    public Exception E;
    public Object F;
    public com.igexin.c.a.d.a.g G;
    protected final ReentrantLock I;
    protected final Condition J;
    protected Thread K;
    protected volatile boolean L;
    PowerManager.WakeLock M;
    int N;
    protected com.igexin.c.a.d.a.d O;

    /* renamed from: a, reason: collision with root package name */
    private byte f5983a;
    protected volatile boolean m;
    protected volatile boolean n;
    protected volatile boolean o;
    protected volatile boolean p;
    protected volatile boolean q;
    protected volatile boolean r;
    protected volatile boolean s;
    protected volatile boolean t;
    protected volatile boolean u;
    protected volatile boolean v;
    protected volatile long w;
    volatile int x;
    public long z;

    public f(int i) {
        this(i, (byte) 0);
    }

    private int A() {
        return this.f5983a & 15;
    }

    private boolean B() {
        byte b = this.f5983a;
        return (b >> 4) > (b & 15);
    }

    private Thread C() {
        return this.K;
    }

    private static void D() throws Exception {
    }

    private void E() {
        this.n = true;
    }

    private Object F() {
        return this.F;
    }

    private com.igexin.c.a.d.a.d G() {
        return this.O;
    }

    private void b(int i) {
        if (i != this.D) {
            this.D = i;
            H.s.b(this);
        }
    }

    private ReentrantLock g() {
        this.I.getClass();
        return this.I;
    }

    private PowerManager.WakeLock h() {
        return this.M;
    }

    private void i() {
        this.z = System.currentTimeMillis();
    }

    private boolean q() {
        return this.v;
    }

    private int r() {
        this.N = a(TimeUnit.MILLISECONDS) > 0 ? this.N | 134217728 : this.N & 1090519038;
        return this.N;
    }

    private void s() {
        this.N = (this.N + 1) & 1090519038;
    }

    private long t() {
        return this.w - System.currentTimeMillis();
    }

    private boolean u() {
        return this.q;
    }

    private boolean v() {
        return this.u;
    }

    private boolean w() {
        return this.m;
    }

    private boolean x() {
        return this.s;
    }

    private boolean y() {
        return this.t;
    }

    private void z() {
        this.v = false;
        this.E = null;
        this.w = 0L;
        byte b = this.f5983a;
        this.f5983a = (byte) (b + ((b & 15) < 15 ? (byte) 1 : (byte) 0));
        this.m = false;
        this.q = false;
        this.t = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
    
        if (r0 != 1) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(long r7, java.util.concurrent.TimeUnit r9) {
        /*
            r6 = this;
            r0 = 0
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 <= 0) goto L26
            com.igexin.c.a.d.g r0 = com.igexin.c.a.d.f.H
            com.igexin.c.a.d.e<com.igexin.c.a.d.f> r0 = r0.s
            int r0 = r0.a(r6, r7, r9)
            r1 = -2
            if (r0 == r1) goto L27
            r1 = -1
            if (r0 == r1) goto L18
            r1 = 1
            if (r0 == r1) goto L27
            goto L26
        L18:
            long r2 = java.lang.System.currentTimeMillis()
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r4 = r0.convert(r7, r9)
            long r2 = r2 + r4
            r6.w = r2
            goto L27
        L26:
            r1 = 0
        L27:
            r6.hashCode()
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            r0.convert(r7, r9)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.igexin.c.a.d.f.a(long, java.util.concurrent.TimeUnit):int");
    }

    public void b_() throws Exception {
        this.K = Thread.currentThread();
        this.q = true;
        hashCode();
        this.K.getName();
    }

    public void d() {
        this.t = true;
    }

    @Override // com.igexin.c.a.d.a.f
    public void d_() {
        if (this.m || this.n) {
            a();
        }
    }

    public abstract void e();

    public abstract void f();

    public final void l() {
        this.m = true;
    }

    public final boolean m() {
        return this.o;
    }

    public final boolean n() {
        return this.n;
    }

    public final void o() {
        if (!this.p && !this.r && !this.s) {
            this.m = true;
            this.q = false;
        } else if (this.r && !this.m) {
            this.q = false;
        } else {
            if (!this.p || this.o || this.m) {
                return;
            }
            this.q = false;
        }
    }

    public final void p() {
        if (this.O != null) {
            int i = d.a.f5978a;
        }
    }

    private f(int i, byte b) {
        this.C = i;
        this.O = null;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.I = reentrantLock;
        this.J = reentrantLock.newCondition();
    }

    private void b(long j) {
        this.z = j;
    }

    public final long a(TimeUnit timeUnit) {
        return timeUnit.convert(t(), TimeUnit.MILLISECONDS);
    }

    private void b(Object obj) {
        this.F = obj;
    }

    @Override // com.igexin.c.a.d.a.a
    public void a() {
        this.F = null;
        this.E = null;
        this.K = null;
    }

    public final void a(int i) {
        this.f5983a = (byte) (((i & 15) << 4) | ((byte) (this.f5983a & 15)));
    }

    public final void a(int i, com.igexin.c.a.d.a.g gVar) {
        if (i < 0) {
            throw new IllegalArgumentException("second must > 0");
        }
        this.B = i;
        this.G = gVar;
    }

    private void a(int i, TimeUnit timeUnit) {
        this.v = false;
        this.E = null;
        this.w = 0L;
        byte b = this.f5983a;
        this.f5983a = (byte) (b + ((b & 15) < 15 ? (byte) 1 : (byte) 0));
        this.m = false;
        this.q = false;
        this.t = false;
        a(i, timeUnit);
    }

    private void a(PowerManager.WakeLock wakeLock) {
        this.M = wakeLock;
    }

    public final void a(com.igexin.c.a.d.a.d dVar) {
        this.O = dVar;
    }

    public final void a(f fVar) {
        this.C = fVar.C;
        this.f5983a = (byte) (fVar.f5983a & 240);
        this.A = fVar.A;
        this.D = fVar.D;
        this.O = fVar.O;
        this.B = fVar.B;
        this.G = fVar.G;
    }

    private boolean a(Object obj) {
        if (!this.m) {
            return false;
        }
        this.q = false;
        this.n = false;
        this.m = false;
        this.F = obj;
        return true;
    }
}
