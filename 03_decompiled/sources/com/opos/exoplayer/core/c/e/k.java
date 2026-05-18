package com.opos.exoplayer.core.c.e;

import com.google.android.exoplayer2.util.MimeTypes;
import com.opos.exoplayer.core.Format;
import com.opos.exoplayer.core.c.e.b;
import com.opos.exoplayer.core.c.e.i;
import com.opos.exoplayer.core.i.p;
import com.opos.exoplayer.core.o;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class k extends i {

    /* renamed from: a, reason: collision with root package name */
    private a f7662a;
    private int b;
    private boolean c;
    private b.d d;
    private b.C0886b e;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final b.d f7663a;
        public final byte[] b;
        public final b.c[] c;
        public final int d;

        public a(b.d dVar, b.C0886b c0886b, byte[] bArr, b.c[] cVarArr, int i) {
            this.f7663a = dVar;
            this.b = bArr;
            this.c = cVarArr;
            this.d = i;
        }
    }

    public static int a(byte b, int i, int i2) {
        return (b >> i2) & (255 >>> (8 - i));
    }

    @Override // com.opos.exoplayer.core.c.e.i
    public long b(p pVar) {
        byte b = pVar.f7840a[0];
        if ((b & 1) == 1) {
            return -1L;
        }
        int a2 = a(b, this.f7662a);
        long j = this.c ? (this.b + a2) / 4 : 0;
        a(pVar, j);
        this.c = true;
        this.b = a2;
        return j;
    }

    public a c(p pVar) {
        if (this.d == null) {
            this.d = b.a(pVar);
            return null;
        }
        if (this.e == null) {
            this.e = b.b(pVar);
            return null;
        }
        byte[] bArr = new byte[pVar.c()];
        System.arraycopy(pVar.f7840a, 0, bArr, 0, pVar.c());
        return new a(this.d, this.e, bArr, b.a(pVar, this.d.b), b.a(r5.length - 1));
    }

    private static int a(byte b, a aVar) {
        return !aVar.c[a(b, aVar.d, 1)].f7650a ? aVar.f7663a.g : aVar.f7663a.h;
    }

    @Override // com.opos.exoplayer.core.c.e.i
    public void c(long j) {
        super.c(j);
        this.c = j != 0;
        b.d dVar = this.d;
        this.b = dVar != null ? dVar.g : 0;
    }

    public static void a(p pVar, long j) {
        pVar.b(pVar.c() + 4);
        pVar.f7840a[pVar.c() - 4] = (byte) (j & 255);
        pVar.f7840a[pVar.c() - 3] = (byte) ((j >>> 8) & 255);
        pVar.f7840a[pVar.c() - 2] = (byte) ((j >>> 16) & 255);
        pVar.f7840a[pVar.c() - 1] = (byte) ((j >>> 24) & 255);
    }

    @Override // com.opos.exoplayer.core.c.e.i
    public void a(boolean z) {
        super.a(z);
        if (z) {
            this.f7662a = null;
            this.d = null;
            this.e = null;
        }
        this.b = 0;
        this.c = false;
    }

    public static boolean a(p pVar) {
        try {
            return b.a(1, pVar, true);
        } catch (o unused) {
            return false;
        }
    }

    @Override // com.opos.exoplayer.core.c.e.i
    public boolean a(p pVar, long j, i.b bVar) {
        if (this.f7662a != null) {
            return false;
        }
        a c = c(pVar);
        this.f7662a = c;
        if (c == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f7662a.f7663a.j);
        arrayList.add(this.f7662a.b);
        b.d dVar = this.f7662a.f7663a;
        bVar.f7660a = Format.a(null, MimeTypes.AUDIO_VORBIS, null, dVar.e, -1, dVar.b, (int) dVar.c, arrayList, null, 0, null);
        return true;
    }
}
