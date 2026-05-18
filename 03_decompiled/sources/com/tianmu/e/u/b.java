package com.tianmu.e.u;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.tianmu.e.u.e;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class b implements e, d {

    /* renamed from: a, reason: collision with root package name */
    private final Object f11095a;

    @Nullable
    private final e b;
    private volatile d c;
    private volatile d d;

    @GuardedBy("requestLock")
    private e.a e;

    @GuardedBy("requestLock")
    private e.a f;

    public b(Object obj, @Nullable e eVar) {
        e.a aVar = e.a.CLEARED;
        this.e = aVar;
        this.f = aVar;
        this.f11095a = obj;
        this.b = eVar;
    }

    @GuardedBy("requestLock")
    private boolean g() {
        e eVar = this.b;
        return eVar == null || eVar.d(this);
    }

    @GuardedBy("requestLock")
    private boolean h() {
        e eVar = this.b;
        return eVar == null || eVar.b(this);
    }

    @GuardedBy("requestLock")
    private boolean i() {
        e eVar = this.b;
        return eVar == null || eVar.f(this);
    }

    public void a(d dVar, d dVar2) {
        this.c = dVar;
        this.d = dVar2;
    }

    @Override // com.tianmu.e.u.d
    public boolean b() {
        boolean z;
        synchronized (this.f11095a) {
            try {
                e.a aVar = this.e;
                e.a aVar2 = e.a.SUCCESS;
                z = aVar == aVar2 || this.f == aVar2;
            } finally {
            }
        }
        return z;
    }

    @Override // com.tianmu.e.u.d
    public void c() {
        synchronized (this.f11095a) {
            try {
                e.a aVar = this.e;
                e.a aVar2 = e.a.RUNNING;
                if (aVar == aVar2) {
                    this.e = e.a.PAUSED;
                    this.c.c();
                }
                if (this.f == aVar2) {
                    this.f = e.a.PAUSED;
                    this.d.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.tianmu.e.u.d
    public void clear() {
        synchronized (this.f11095a) {
            try {
                e.a aVar = e.a.CLEARED;
                this.e = aVar;
                this.c.clear();
                if (this.f != aVar) {
                    this.f = aVar;
                    this.d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.tianmu.e.u.d
    public boolean d() {
        boolean z;
        synchronized (this.f11095a) {
            try {
                e.a aVar = this.e;
                e.a aVar2 = e.a.CLEARED;
                z = aVar == aVar2 && this.f == aVar2;
            } finally {
            }
        }
        return z;
    }

    @Override // com.tianmu.e.u.d
    public void e() {
        synchronized (this.f11095a) {
            try {
                e.a aVar = this.e;
                e.a aVar2 = e.a.RUNNING;
                if (aVar != aVar2) {
                    this.e = aVar2;
                    this.c.e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.tianmu.e.u.e
    public e f() {
        e f;
        synchronized (this.f11095a) {
            try {
                e eVar = this.b;
                f = eVar != null ? eVar.f() : this;
            } catch (Throwable th) {
                throw th;
            }
        }
        return f;
    }

    @Override // com.tianmu.e.u.d
    public boolean isRunning() {
        boolean z;
        synchronized (this.f11095a) {
            try {
                e.a aVar = this.e;
                e.a aVar2 = e.a.RUNNING;
                z = aVar == aVar2 || this.f == aVar2;
            } finally {
            }
        }
        return z;
    }

    @GuardedBy("requestLock")
    private boolean g(d dVar) {
        e.a aVar;
        e.a aVar2 = this.e;
        e.a aVar3 = e.a.FAILED;
        return aVar2 != aVar3 ? dVar.equals(this.c) : dVar.equals(this.d) && ((aVar = this.f) == e.a.SUCCESS || aVar == aVar3);
    }

    @Override // com.tianmu.e.u.e, com.tianmu.e.u.d
    public boolean a() {
        boolean z;
        synchronized (this.f11095a) {
            try {
                z = this.c.a() || this.d.a();
            } finally {
            }
        }
        return z;
    }

    @Override // com.tianmu.e.u.e
    public boolean b(d dVar) {
        boolean z;
        synchronized (this.f11095a) {
            try {
                z = h() && g(dVar);
            } finally {
            }
        }
        return z;
    }

    @Override // com.tianmu.e.u.e
    public void c(d dVar) {
        synchronized (this.f11095a) {
            try {
                if (dVar.equals(this.d)) {
                    this.f = e.a.FAILED;
                    e eVar = this.b;
                    if (eVar != null) {
                        eVar.c(this);
                    }
                } else {
                    this.e = e.a.FAILED;
                    e.a aVar = this.f;
                    e.a aVar2 = e.a.RUNNING;
                    if (aVar != aVar2) {
                        this.f = aVar2;
                        this.d.e();
                    }
                }
            } finally {
            }
        }
    }

    @Override // com.tianmu.e.u.e
    public boolean d(d dVar) {
        boolean z;
        synchronized (this.f11095a) {
            try {
                z = g() && dVar.equals(this.c);
            } finally {
            }
        }
        return z;
    }

    @Override // com.tianmu.e.u.e
    public void e(d dVar) {
        synchronized (this.f11095a) {
            try {
                if (dVar.equals(this.c)) {
                    this.e = e.a.SUCCESS;
                } else if (dVar.equals(this.d)) {
                    this.f = e.a.SUCCESS;
                }
                e eVar = this.b;
                if (eVar != null) {
                    eVar.e(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.tianmu.e.u.e
    public boolean f(d dVar) {
        boolean i;
        synchronized (this.f11095a) {
            i = i();
        }
        return i;
    }

    @Override // com.tianmu.e.u.d
    public boolean a(d dVar) {
        if (dVar instanceof b) {
            b bVar = (b) dVar;
            if (this.c.a(bVar.c) && this.d.a(bVar.d)) {
                return true;
            }
        }
        return false;
    }
}
