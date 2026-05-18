package com.acse.ottn;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class o4 extends r4 {
    public a N;
    public long O = -1;

    public interface a {
        void a(o4 o4Var, long j, long j2);
    }

    @Override // com.acse.ottn.r4
    public void D() {
    }

    @Override // com.acse.ottn.r4
    public void a(float f) {
    }

    @Override // com.acse.ottn.r4
    public boolean c(long j) {
        if (this.i == 0) {
            this.i = 1;
            long j2 = this.c;
            if (j2 < 0) {
                this.b = j;
            } else {
                this.b = j - j2;
                this.c = -1L;
            }
        }
        a aVar = this.N;
        if (aVar == null) {
            return false;
        }
        long j3 = j - this.b;
        long j4 = this.O;
        long j5 = j4 >= 0 ? j - j4 : 0L;
        this.O = j;
        aVar.a(this, j3, j5);
        return false;
    }

    public void a(a aVar) {
        this.N = aVar;
    }
}
