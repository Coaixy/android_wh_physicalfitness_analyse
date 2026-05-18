package com.opos.exoplayer.core.c.f;

import android.util.SparseArray;
import com.opos.exoplayer.core.c.l;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class p implements com.opos.exoplayer.core.c.e {

    /* renamed from: a, reason: collision with root package name */
    public static final com.opos.exoplayer.core.c.h f7682a = new a();
    private final com.opos.exoplayer.core.i.w b;
    private final SparseArray<b> c;
    private final com.opos.exoplayer.core.i.p d;
    private boolean e;
    private boolean f;
    private boolean g;
    private com.opos.exoplayer.core.c.g h;

    public static class a implements com.opos.exoplayer.core.c.h {
        @Override // com.opos.exoplayer.core.c.h
        public com.opos.exoplayer.core.c.e[] a() {
            return new com.opos.exoplayer.core.c.e[]{new p()};
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final h f7683a;
        private final com.opos.exoplayer.core.i.w b;
        private final com.opos.exoplayer.core.i.o c = new com.opos.exoplayer.core.i.o(new byte[64]);
        private boolean d;
        private boolean e;
        private boolean f;
        private int g;
        private long h;

        public b(h hVar, com.opos.exoplayer.core.i.w wVar) {
            this.f7683a = hVar;
            this.b = wVar;
        }

        private void b() {
            this.c.b(8);
            this.d = this.c.e();
            this.e = this.c.e();
            this.c.b(6);
            this.g = this.c.c(8);
        }

        private void c() {
            this.h = 0L;
            if (this.d) {
                this.c.b(4);
                this.c.b(1);
                this.c.b(1);
                long c = (this.c.c(3) << 30) | (this.c.c(15) << 15) | this.c.c(15);
                this.c.b(1);
                if (!this.f && this.e) {
                    this.c.b(4);
                    this.c.b(1);
                    this.c.b(1);
                    this.c.b(1);
                    this.b.d((this.c.c(3) << 30) | (this.c.c(15) << 15) | this.c.c(15));
                    this.f = true;
                }
                this.h = this.b.d(c);
            }
        }

        public void a() {
            this.f = false;
            this.f7683a.a();
        }

        public void a(com.opos.exoplayer.core.i.p pVar) {
            pVar.a(this.c.f7839a, 0, 3);
            this.c.a(0);
            b();
            pVar.a(this.c.f7839a, 0, this.g);
            this.c.a(0);
            c();
            this.f7683a.a(this.h, true);
            this.f7683a.a(pVar);
            this.f7683a.b();
        }
    }

    public p() {
        this(new com.opos.exoplayer.core.i.w(0L));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a8  */
    @Override // com.opos.exoplayer.core.c.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int a(com.opos.exoplayer.core.c.f r11, com.opos.exoplayer.core.c.k r12) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.core.c.f.p.a(com.opos.exoplayer.core.c.f, com.opos.exoplayer.core.c.k):int");
    }

    @Override // com.opos.exoplayer.core.c.e
    public void c() {
    }

    public p(com.opos.exoplayer.core.i.w wVar) {
        this.b = wVar;
        this.d = new com.opos.exoplayer.core.i.p(4096);
        this.c = new SparseArray<>();
    }

    @Override // com.opos.exoplayer.core.c.e
    public void a(long j, long j2) {
        this.b.d();
        for (int i = 0; i < this.c.size(); i++) {
            this.c.valueAt(i).a();
        }
    }

    @Override // com.opos.exoplayer.core.c.e
    public void a(com.opos.exoplayer.core.c.g gVar) {
        this.h = gVar;
        gVar.a(new l.b(-9223372036854775807L));
    }

    @Override // com.opos.exoplayer.core.c.e
    public boolean a(com.opos.exoplayer.core.c.f fVar) {
        byte[] bArr = new byte[14];
        fVar.c(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        fVar.c(bArr[13] & 7);
        fVar.c(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }
}
