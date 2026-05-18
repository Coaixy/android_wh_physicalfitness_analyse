package com.opos.exoplayer.core.c.e;

import com.opos.exoplayer.core.c.l;
import com.opos.exoplayer.core.c.m;
import java.io.EOFException;
import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class c implements g {

    /* renamed from: a, reason: collision with root package name */
    private final f f7652a = new f();
    private final long b;
    private final long c;
    private final i d;
    private int e;
    private long f;
    private long g;
    private long h;
    private long i;
    private long j;
    private long k;
    private long l;

    public class b implements l {
        private b() {
        }

        @Override // com.opos.exoplayer.core.c.l
        public boolean a() {
            return true;
        }

        @Override // com.opos.exoplayer.core.c.l
        public long b() {
            return c.this.d.a(c.this.f);
        }

        @Override // com.opos.exoplayer.core.c.l
        public l.a b(long j) {
            if (j == 0) {
                return new l.a(new m(0L, c.this.b));
            }
            long b = c.this.d.b(j);
            c cVar = c.this;
            return new l.a(new m(j, cVar.a(cVar.b, b, 30000L)));
        }
    }

    public c(long j, long j2, i iVar, int i, long j3) {
        com.opos.exoplayer.core.i.a.a(j >= 0 && j2 > j);
        this.d = iVar;
        this.b = j;
        this.c = j2;
        if (i != j2 - j) {
            this.e = 0;
        } else {
            this.f = j3;
            this.e = 3;
        }
    }

    @Override // com.opos.exoplayer.core.c.e.g
    public long a(long j) {
        int i = this.e;
        com.opos.exoplayer.core.i.a.a(i == 3 || i == 2);
        this.h = j != 0 ? this.d.b(j) : 0L;
        this.e = 2;
        b();
        return this.h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long a(long j, long j2, long j3) {
        long j4 = this.c;
        long j5 = this.b;
        long j6 = j + (((j2 * (j4 - j5)) / this.f) - j3);
        if (j6 >= j5) {
            j5 = j6;
        }
        return j5 >= j4 ? j4 - 1 : j5;
    }

    public void b() {
        this.i = this.b;
        this.j = this.c;
        this.k = 0L;
        this.l = this.f;
    }

    public long c(com.opos.exoplayer.core.c.f fVar) {
        b(fVar);
        this.f7652a.a();
        while ((this.f7652a.b & 4) != 4 && fVar.c() < this.c) {
            this.f7652a.a(fVar, false);
            f fVar2 = this.f7652a;
            fVar.b(fVar2.e + fVar2.f);
        }
        return this.f7652a.c;
    }

    public long a(long j, com.opos.exoplayer.core.c.f fVar) {
        if (this.i == this.j) {
            return -(this.k + 2);
        }
        long c = fVar.c();
        if (!a(fVar, this.j)) {
            long j2 = this.i;
            if (j2 != c) {
                return j2;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f7652a.a(fVar, false);
        fVar.a();
        f fVar2 = this.f7652a;
        long j3 = fVar2.c;
        long j4 = j - j3;
        int i = fVar2.e + fVar2.f;
        if (j4 >= 0 && j4 <= 72000) {
            fVar.b(i);
            return -(this.f7652a.c + 2);
        }
        if (j4 < 0) {
            this.j = c;
            this.l = j3;
        } else {
            long j5 = i;
            long c2 = fVar.c() + j5;
            this.i = c2;
            this.k = this.f7652a.c;
            if ((this.j - c2) + j5 < 100000) {
                fVar.b(i);
                return -(this.k + 2);
            }
        }
        long j6 = this.j;
        long j7 = this.i;
        if (j6 - j7 < 100000) {
            this.j = j7;
            return j7;
        }
        long j8 = i;
        long j9 = j4 > 0 ? 1L : 2L;
        long c3 = fVar.c();
        long j10 = this.j;
        long j11 = this.i;
        return Math.min(Math.max((c3 - (j8 * j9)) + ((j4 * (j10 - j11)) / (this.l - this.k)), j11), this.j - 1);
    }

    public void b(com.opos.exoplayer.core.c.f fVar) {
        if (!a(fVar, this.c)) {
            throw new EOFException();
        }
    }

    @Override // com.opos.exoplayer.core.c.e.g
    public long a(com.opos.exoplayer.core.c.f fVar) {
        int i = this.e;
        if (i == 0) {
            long c = fVar.c();
            this.g = c;
            this.e = 1;
            long j = this.c - 65307;
            if (j > c) {
                return j;
            }
        } else if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            long j2 = this.h;
            long j3 = 0;
            if (j2 != 0) {
                long a2 = a(j2, fVar);
                if (a2 >= 0) {
                    return a2;
                }
                j3 = a(fVar, this.h, -(a2 + 2));
            }
            this.e = 3;
            return -(j3 + 2);
        }
        this.f = c(fVar);
        this.e = 3;
        return this.g;
    }

    public long a(com.opos.exoplayer.core.c.f fVar, long j, long j2) {
        this.f7652a.a(fVar, false);
        while (true) {
            f fVar2 = this.f7652a;
            if (fVar2.c >= j) {
                fVar.a();
                return j2;
            }
            fVar.b(fVar2.e + fVar2.f);
            f fVar3 = this.f7652a;
            long j3 = fVar3.c;
            fVar3.a(fVar, false);
            j2 = j3;
        }
    }

    @Override // com.opos.exoplayer.core.c.e.g
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public b c() {
        if (this.f != 0) {
            return new b();
        }
        return null;
    }

    public boolean a(com.opos.exoplayer.core.c.f fVar, long j) {
        int i;
        long min = Math.min(j + 3, this.c);
        int i2 = 2048;
        byte[] bArr = new byte[2048];
        while (true) {
            int i3 = 0;
            if (fVar.c() + i2 > min && (i2 = (int) (min - fVar.c())) < 4) {
                return false;
            }
            fVar.b(bArr, 0, i2, false);
            while (true) {
                i = i2 - 3;
                if (i3 < i) {
                    if (bArr[i3] == 79 && bArr[i3 + 1] == 103 && bArr[i3 + 2] == 103 && bArr[i3 + 3] == 83) {
                        fVar.b(i3);
                        return true;
                    }
                    i3++;
                }
            }
            fVar.b(i);
        }
    }
}
