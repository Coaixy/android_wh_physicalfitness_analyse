package com.tianmu.e.u;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.tianmu.e.u.e;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class j implements e, d {

    /* renamed from: a, reason: collision with root package name */
    @Nullable
    private final e f11099a;
    private final Object b;
    private volatile d c;
    private volatile d d;

    @GuardedBy("requestLock")
    private e.a e;

    @GuardedBy("requestLock")
    private e.a f;

    @GuardedBy("requestLock")
    private boolean g;

    public j(Object obj, @Nullable e eVar) {
        e.a aVar = e.a.CLEARED;
        this.e = aVar;
        this.f = aVar;
        this.b = obj;
        this.f11099a = eVar;
    }

    @GuardedBy("requestLock")
    private boolean g() {
        e eVar = this.f11099a;
        return eVar == null || eVar.d(this);
    }

    @GuardedBy("requestLock")
    private boolean h() {
        e eVar = this.f11099a;
        return eVar == null || eVar.b(this);
    }

    @GuardedBy("requestLock")
    private boolean i() {
        e eVar = this.f11099a;
        return eVar == null || eVar.f(this);
    }

    public void a(d dVar, d dVar2) {
        this.c = dVar;
        this.d = dVar2;
    }

    @Override // com.tianmu.e.u.d
    public boolean b() {
        boolean z;
        synchronized (this.b) {
            z = this.e == e.a.SUCCESS;
        }
        return z;
    }

    @Override // com.tianmu.e.u.d
    public void c() {
        synchronized (this.b) {
            try {
                if (!this.f.a()) {
                    this.f = e.a.PAUSED;
                    this.d.c();
                }
                if (!this.e.a()) {
                    this.e = e.a.PAUSED;
                    this.c.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.tianmu.e.u.d
    public void clear() {
        synchronized (this.b) {
            this.g = false;
            e.a aVar = e.a.CLEARED;
            this.e = aVar;
            this.f = aVar;
            this.d.clear();
            this.c.clear();
        }
    }

    @Override // com.tianmu.e.u.d
    public boolean d() {
        boolean z;
        synchronized (this.b) {
            z = this.e == e.a.CLEARED;
        }
        return z;
    }

    @Override // com.tianmu.e.u.d
    public void e() {
        synchronized (this.b) {
            try {
                this.g = true;
                try {
                    if (this.e != e.a.SUCCESS) {
                        e.a aVar = this.f;
                        e.a aVar2 = e.a.RUNNING;
                        if (aVar != aVar2) {
                            this.f = aVar2;
                            this.d.e();
                        }
                    }
                    if (this.g) {
                        e.a aVar3 = this.e;
                        e.a aVar4 = e.a.RUNNING;
                        if (aVar3 != aVar4) {
                            this.e = aVar4;
                            this.c.e();
                        }
                    }
                    this.g = false;
                } catch (Throwable th) {
                    this.g = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.tianmu.e.u.e
    public e f() {
        e f;
        synchronized (this.b) {
            try {
                e eVar = this.f11099a;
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
        synchronized (this.b) {
            z = this.e == e.a.RUNNING;
        }
        return z;
    }

    @Override // com.tianmu.e.u.e, com.tianmu.e.u.d
    public boolean a() {
        boolean z;
        synchronized (this.b) {
            try {
                z = this.d.a() || this.c.a();
            } finally {
            }
        }
        return z;
    }

    @Override // com.tianmu.e.u.e
    public boolean b(d dVar) {
        boolean z;
        synchronized (this.b) {
            try {
                z = h() && dVar.equals(this.c) && !a();
            } finally {
            }
        }
        return z;
    }

    @Override // com.tianmu.e.u.e
    public void c(d dVar) {
        synchronized (this.b) {
            try {
                if (dVar.equals(this.c)) {
                    this.e = e.a.FAILED;
                    e eVar = this.f11099a;
                    if (eVar != null) {
                        eVar.c(this);
                    }
                } else {
                    this.f = e.a.FAILED;
                }
            } finally {
            }
        }
    }

    @Override // com.tianmu.e.u.e
    public boolean d(d dVar) {
        boolean z;
        synchronized (this.b) {
            try {
                z = g() && dVar.equals(this.c) && this.e != e.a.PAUSED;
            } finally {
            }
        }
        return z;
    }

    @Override // com.tianmu.e.u.e
    public void e(d dVar) {
        synchronized (this.b) {
            try {
                if (dVar.equals(this.d)) {
                    this.f = e.a.SUCCESS;
                } else {
                    this.e = e.a.SUCCESS;
                    e eVar = this.f11099a;
                    if (eVar != null) {
                        eVar.e(this);
                    }
                    if (!this.f.a()) {
                        this.d.clear();
                    }
                }
            } finally {
            }
        }
    }

    @Override // com.tianmu.e.u.e
    public boolean f(d dVar) {
        boolean z;
        synchronized (this.b) {
            try {
                z = i() && (dVar.equals(this.c) || this.e != e.a.SUCCESS);
            } finally {
            }
        }
        return z;
    }

    @Override // com.tianmu.e.u.d
    public boolean a(d dVar) {
        if (dVar instanceof j) {
            j jVar = (j) dVar;
            if (this.c == null ? jVar.c == null : this.c.a(jVar.c)) {
                if (this.d == null ? jVar.d == null : this.d.a(jVar.d)) {
                    return true;
                }
            }
        }
        return false;
    }
}
