package com.opos.exoplayer.core.c.b;

import com.opos.exoplayer.core.o;
import java.util.Stack;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class b implements c {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f7617a = new byte[8];
    private final Stack<C0881b> b = new Stack<>();
    private final f c = new f();
    private d d;
    private int e;
    private int f;
    private long g;

    /* renamed from: com.opos.exoplayer.core.c.b.b$b, reason: collision with other inner class name */
    public static final class C0881b {

        /* renamed from: a, reason: collision with root package name */
        private final int f7618a;
        private final long b;

        private C0881b(int i, long j) {
            this.f7618a = i;
            this.b = j;
        }
    }

    private long a(com.opos.exoplayer.core.c.f fVar, int i) {
        fVar.b(this.f7617a, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (this.f7617a[i2] & 255);
        }
        return j;
    }

    private double b(com.opos.exoplayer.core.c.f fVar, int i) {
        return i == 4 ? Float.intBitsToFloat((int) r0) : Double.longBitsToDouble(a(fVar, i));
    }

    private String c(com.opos.exoplayer.core.c.f fVar, int i) {
        if (i == 0) {
            return "";
        }
        byte[] bArr = new byte[i];
        fVar.b(bArr, 0, i);
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        return new String(bArr, 0, i);
    }

    private long b(com.opos.exoplayer.core.c.f fVar) {
        fVar.a();
        while (true) {
            fVar.c(this.f7617a, 0, 4);
            int a2 = f.a(this.f7617a[0]);
            if (a2 != -1 && a2 <= 4) {
                int a3 = (int) f.a(this.f7617a, a2, false);
                if (this.d.b(a3)) {
                    fVar.b(a2);
                    return a3;
                }
            }
            fVar.b(1);
        }
    }

    @Override // com.opos.exoplayer.core.c.b.c
    public void a() {
        this.e = 0;
        this.b.clear();
        this.c.a();
    }

    @Override // com.opos.exoplayer.core.c.b.c
    public void a(d dVar) {
        this.d = dVar;
    }

    @Override // com.opos.exoplayer.core.c.b.c
    public boolean a(com.opos.exoplayer.core.c.f fVar) {
        com.opos.exoplayer.core.i.a.b(this.d != null);
        while (true) {
            if (!this.b.isEmpty() && fVar.c() >= this.b.peek().b) {
                this.d.c(this.b.pop().f7618a);
                return true;
            }
            if (this.e == 0) {
                long a2 = this.c.a(fVar, true, false, 4);
                if (a2 == -2) {
                    a2 = b(fVar);
                }
                if (a2 == -1) {
                    return false;
                }
                this.f = (int) a2;
                this.e = 1;
            }
            if (this.e == 1) {
                this.g = this.c.a(fVar, false, true, 8);
                this.e = 2;
            }
            int a3 = this.d.a(this.f);
            if (a3 != 0) {
                if (a3 == 1) {
                    long c = fVar.c();
                    this.b.add(new C0881b(this.f, this.g + c));
                    this.d.a(this.f, c, this.g);
                    this.e = 0;
                    return true;
                }
                if (a3 == 2) {
                    long j = this.g;
                    if (j <= 8) {
                        this.d.a(this.f, a(fVar, (int) j));
                        this.e = 0;
                        return true;
                    }
                    throw new o("Invalid integer size: " + this.g);
                }
                if (a3 == 3) {
                    long j2 = this.g;
                    if (j2 <= 2147483647L) {
                        this.d.a(this.f, c(fVar, (int) j2));
                        this.e = 0;
                        return true;
                    }
                    throw new o("String element size: " + this.g);
                }
                if (a3 == 4) {
                    this.d.a(this.f, (int) this.g, fVar);
                    this.e = 0;
                    return true;
                }
                if (a3 != 5) {
                    throw new o("Invalid element type " + a3);
                }
                long j3 = this.g;
                if (j3 == 4 || j3 == 8) {
                    this.d.a(this.f, b(fVar, (int) j3));
                    this.e = 0;
                    return true;
                }
                throw new o("Invalid float size: " + this.g);
            }
            fVar.b((int) this.g);
            this.e = 0;
        }
    }
}
