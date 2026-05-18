package com.tianmu.c.r.a;

import android.content.Context;
import androidx.annotation.NonNull;
import com.tianmu.c.j.i;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a extends c {
    private i t;
    private int u;

    public a(@NonNull Context context) {
        super(context);
    }

    @Override // com.tianmu.c.r.a.c
    public void a(long j) {
        i iVar = this.t;
        if (iVar == null || iVar.z0() == null || this.t.B0() == null) {
            return;
        }
        this.t.z0().f(this.t.B0());
    }

    @Override // com.tianmu.c.r.a.c
    public void b(int i, int i2) {
        i iVar;
        this.u = i2;
        if (i <= 0 || i2 <= 0 || (iVar = this.t) == null || iVar.z0() == null) {
            return;
        }
        float f = i / i2;
        if (f >= 0.75f) {
            if (this.t.C0() != null) {
                this.t.z0().f(this.t.C0(), i);
            }
        } else if (f >= 0.5f) {
            if (this.t.r0() != null) {
                this.t.z0().c(this.t.r0(), i);
            }
        } else {
            if (f < 0.25f || this.t.x0() == null) {
                return;
            }
            this.t.z0().e(this.t.x0(), i);
        }
    }

    @Override // com.tianmu.c.r.a.c
    public void d(int i) {
        i iVar = this.t;
        if (iVar == null || iVar.z0() == null || this.t.q0() == null) {
            return;
        }
        this.t.z0().b(this.t.q0(), this.u);
    }

    @Override // com.tianmu.c.r.a.c
    public void e(int i) {
        i iVar = this.t;
        if (iVar == null || iVar.z0() == null || this.t.v0() == null) {
            return;
        }
        this.t.z0().b(this.t.v0());
    }

    @Override // com.tianmu.c.r.a.c
    public void k() {
        i iVar = this.t;
        if (iVar == null || iVar.z0() == null || this.t.w0() == null) {
            return;
        }
        this.t.z0().c(this.t.w0());
    }

    @Override // com.tianmu.c.r.a.c
    public void l() {
        i iVar = this.t;
        if (iVar == null || iVar.z0() == null || this.t.y0() == null) {
            return;
        }
        this.t.z0().d(this.t.y0());
    }

    @Override // com.tianmu.c.r.a.c
    public void m() {
    }

    public void setAdVideoData(i iVar) {
        this.t = iVar;
    }
}
