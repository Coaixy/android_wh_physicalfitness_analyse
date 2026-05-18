package com.opos.exoplayer.core.c.f;

import android.util.SparseArray;
import com.google.android.exoplayer2.util.MimeTypes;
import com.opos.exoplayer.core.Format;
import com.opos.exoplayer.core.c.f.u;
import com.opos.exoplayer.core.drm.DrmInitData;
import com.opos.exoplayer.core.i.n;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class j implements h {

    /* renamed from: a, reason: collision with root package name */
    private final w f7673a;
    private final boolean b;
    private final boolean c;
    private long g;
    private String i;
    private com.opos.exoplayer.core.c.n j;
    private b k;
    private boolean l;
    private long m;
    private final boolean[] h = new boolean[3];
    private final v d = new v(7, 128);
    private final v e = new v(8, 128);
    private final v f = new v(6, 128);
    private final com.opos.exoplayer.core.i.p n = new com.opos.exoplayer.core.i.p();

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final com.opos.exoplayer.core.c.n f7674a;
        private final boolean b;
        private final boolean c;
        private final SparseArray<n.b> d = new SparseArray<>();
        private final SparseArray<n.a> e = new SparseArray<>();
        private final com.opos.exoplayer.core.i.q f;
        private byte[] g;
        private int h;
        private int i;
        private long j;
        private boolean k;
        private long l;
        private a m;
        private a n;
        private boolean o;
        private long p;
        private long q;
        private boolean r;

        public static final class a {

            /* renamed from: a, reason: collision with root package name */
            private boolean f7675a;
            private boolean b;
            private n.b c;
            private int d;
            private int e;
            private int f;
            private int g;
            private boolean h;
            private boolean i;
            private boolean j;
            private boolean k;
            private int l;
            private int m;
            private int n;
            private int o;
            private int p;

            private a() {
            }

            public void a() {
                this.b = false;
                this.f7675a = false;
            }

            public boolean b() {
                int i;
                return this.b && ((i = this.e) == 7 || i == 2);
            }

            public void a(int i) {
                this.e = i;
                this.b = true;
            }

            public void a(n.b bVar, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, int i5, int i6, int i7, int i8, int i9) {
                this.c = bVar;
                this.d = i;
                this.e = i2;
                this.f = i3;
                this.g = i4;
                this.h = z;
                this.i = z2;
                this.j = z3;
                this.k = z4;
                this.l = i5;
                this.m = i6;
                this.n = i7;
                this.o = i8;
                this.p = i9;
                this.f7675a = true;
                this.b = true;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public boolean a(a aVar) {
                boolean z;
                boolean z2;
                if (this.f7675a) {
                    if (!aVar.f7675a || this.f != aVar.f || this.g != aVar.g || this.h != aVar.h) {
                        return true;
                    }
                    if (this.i && aVar.i && this.j != aVar.j) {
                        return true;
                    }
                    int i = this.d;
                    int i2 = aVar.d;
                    if (i != i2 && (i == 0 || i2 == 0)) {
                        return true;
                    }
                    int i3 = this.c.h;
                    if (i3 == 0 && aVar.c.h == 0 && (this.m != aVar.m || this.n != aVar.n)) {
                        return true;
                    }
                    if ((i3 == 1 && aVar.c.h == 1 && (this.o != aVar.o || this.p != aVar.p)) || (z = this.k) != (z2 = aVar.k)) {
                        return true;
                    }
                    if (z && z2 && this.l != aVar.l) {
                        return true;
                    }
                }
                return false;
            }
        }

        public b(com.opos.exoplayer.core.c.n nVar, boolean z, boolean z2) {
            this.f7674a = nVar;
            this.b = z;
            this.c = z2;
            this.m = new a();
            this.n = new a();
            byte[] bArr = new byte[128];
            this.g = bArr;
            this.f = new com.opos.exoplayer.core.i.q(bArr, 0, 0);
            b();
        }

        private void a(int i) {
            boolean z = this.r;
            this.f7674a.a(this.q, z ? 1 : 0, (int) (this.j - this.p), i, null);
        }

        public void b() {
            this.k = false;
            this.o = false;
            this.n.a();
        }

        public void a(long j, int i) {
            boolean z = false;
            if (this.i == 9 || (this.c && this.n.a(this.m))) {
                if (this.o) {
                    a(i + ((int) (j - this.j)));
                }
                this.p = this.j;
                this.q = this.l;
                this.r = false;
                this.o = true;
            }
            boolean z2 = this.r;
            int i2 = this.i;
            if (i2 == 5 || (this.b && i2 == 1 && this.n.b())) {
                z = true;
            }
            this.r = z2 | z;
        }

        public void a(long j, int i, long j2) {
            this.i = i;
            this.l = j2;
            this.j = j;
            if (!this.b || i != 1) {
                if (!this.c) {
                    return;
                }
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            }
            a aVar = this.m;
            this.m = this.n;
            this.n = aVar;
            aVar.a();
            this.h = 0;
            this.k = true;
        }

        public void a(n.a aVar) {
            this.e.append(aVar.f7837a, aVar);
        }

        public void a(n.b bVar) {
            this.d.append(bVar.f7838a, bVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:50:0x00fc  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x0103  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x011b  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x0153  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x0115  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x00ff  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a(byte[] r23, int r24, int r25) {
            /*
                Method dump skipped, instructions count: 412
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.core.c.f.j.b.a(byte[], int, int):void");
        }

        public boolean a() {
            return this.c;
        }
    }

    public j(w wVar, boolean z, boolean z2) {
        this.f7673a = wVar;
        this.b = z;
        this.c = z2;
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void a() {
        com.opos.exoplayer.core.i.n.a(this.h);
        this.d.a();
        this.e.a();
        this.f.a();
        this.k.b();
        this.g = 0L;
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void b() {
    }

    private void a(long j, int i, int i2, long j2) {
        v vVar;
        if (!this.l || this.k.a()) {
            this.d.b(i2);
            this.e.b(i2);
            if (this.l) {
                if (this.d.b()) {
                    v vVar2 = this.d;
                    this.k.a(com.opos.exoplayer.core.i.n.a(vVar2.f7692a, 3, vVar2.b));
                    vVar = this.d;
                } else if (this.e.b()) {
                    v vVar3 = this.e;
                    this.k.a(com.opos.exoplayer.core.i.n.b(vVar3.f7692a, 3, vVar3.b));
                    vVar = this.e;
                }
            } else if (this.d.b() && this.e.b()) {
                ArrayList arrayList = new ArrayList();
                v vVar4 = this.d;
                arrayList.add(Arrays.copyOf(vVar4.f7692a, vVar4.b));
                v vVar5 = this.e;
                arrayList.add(Arrays.copyOf(vVar5.f7692a, vVar5.b));
                v vVar6 = this.d;
                n.b a2 = com.opos.exoplayer.core.i.n.a(vVar6.f7692a, 3, vVar6.b);
                v vVar7 = this.e;
                n.a b2 = com.opos.exoplayer.core.i.n.b(vVar7.f7692a, 3, vVar7.b);
                this.j.a(Format.a(this.i, MimeTypes.VIDEO_H264, (String) null, -1, -1, a2.b, a2.c, -1.0f, arrayList, -1, a2.d, (DrmInitData) null));
                this.l = true;
                this.k.a(a2);
                this.k.a(b2);
                this.d.a();
                vVar = this.e;
            }
            vVar.a();
        }
        if (this.f.b(i2)) {
            v vVar8 = this.f;
            this.n.a(this.f.f7692a, com.opos.exoplayer.core.i.n.a(vVar8.f7692a, vVar8.b));
            this.n.c(4);
            this.f7673a.a(j2, this.n);
        }
        this.k.a(j, i);
    }

    private void a(long j, int i, long j2) {
        if (!this.l || this.k.a()) {
            this.d.a(i);
            this.e.a(i);
        }
        this.f.a(i);
        this.k.a(j, i, j2);
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void a(long j, boolean z) {
        this.m = j;
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void a(com.opos.exoplayer.core.c.g gVar, u.d dVar) {
        dVar.a();
        this.i = dVar.c();
        com.opos.exoplayer.core.c.n a2 = gVar.a(dVar.b(), 2);
        this.j = a2;
        this.k = new b(a2, this.b, this.c);
        this.f7673a.a(gVar, dVar);
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void a(com.opos.exoplayer.core.i.p pVar) {
        int d = pVar.d();
        int c = pVar.c();
        byte[] bArr = pVar.f7840a;
        this.g += pVar.b();
        this.j.a(pVar, pVar.b());
        while (true) {
            int a2 = com.opos.exoplayer.core.i.n.a(bArr, d, c, this.h);
            if (a2 == c) {
                a(bArr, d, c);
                return;
            }
            int b2 = com.opos.exoplayer.core.i.n.b(bArr, a2);
            int i = a2 - d;
            if (i > 0) {
                a(bArr, d, a2);
            }
            int i2 = c - a2;
            long j = this.g - i2;
            a(j, i2, i < 0 ? -i : 0, this.m);
            a(j, b2, this.m);
            d = a2 + 3;
        }
    }

    private void a(byte[] bArr, int i, int i2) {
        if (!this.l || this.k.a()) {
            this.d.a(bArr, i, i2);
            this.e.a(bArr, i, i2);
        }
        this.f.a(bArr, i, i2);
        this.k.a(bArr, i, i2);
    }
}
