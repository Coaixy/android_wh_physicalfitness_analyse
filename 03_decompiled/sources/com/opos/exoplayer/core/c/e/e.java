package com.opos.exoplayer.core.c.e;

import com.google.android.exoplayer2.extractor.ogg.OggPageHeader;
import com.opos.exoplayer.core.i.p;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class e {

    /* renamed from: a, reason: collision with root package name */
    private final f f7656a = new f();
    private final p b = new p(new byte[OggPageHeader.MAX_PAGE_PAYLOAD], 0);
    private int c = -1;
    private int d;
    private boolean e;

    private int a(int i) {
        int i2;
        int i3 = 0;
        this.d = 0;
        do {
            int i4 = this.d;
            int i5 = i + i4;
            f fVar = this.f7656a;
            if (i5 >= fVar.d) {
                break;
            }
            int[] iArr = fVar.g;
            this.d = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public f b() {
        return this.f7656a;
    }

    public p c() {
        return this.b;
    }

    public void d() {
        p pVar = this.b;
        byte[] bArr = pVar.f7840a;
        if (bArr.length == 65025) {
            return;
        }
        pVar.f7840a = Arrays.copyOf(bArr, Math.max(OggPageHeader.MAX_PAGE_PAYLOAD, pVar.c()));
    }

    public void a() {
        this.f7656a.a();
        this.b.a();
        this.c = -1;
        this.e = false;
    }

    public boolean a(com.opos.exoplayer.core.c.f fVar) {
        int i;
        com.opos.exoplayer.core.i.a.b(fVar != null);
        if (this.e) {
            this.e = false;
            this.b.a();
        }
        while (!this.e) {
            if (this.c < 0) {
                if (!this.f7656a.a(fVar, true)) {
                    return false;
                }
                f fVar2 = this.f7656a;
                int i2 = fVar2.e;
                if ((fVar2.b & 1) != 1 || this.b.c() != 0) {
                    i = 0;
                } else {
                    i2 += a(0);
                    i = this.d;
                }
                fVar.b(i2);
                this.c = i;
            }
            int a2 = a(this.c);
            int i3 = this.c + this.d;
            if (a2 > 0) {
                if (this.b.e() < this.b.c() + a2) {
                    p pVar = this.b;
                    pVar.f7840a = Arrays.copyOf(pVar.f7840a, pVar.c() + a2);
                }
                p pVar2 = this.b;
                fVar.b(pVar2.f7840a, pVar2.c(), a2);
                p pVar3 = this.b;
                pVar3.b(pVar3.c() + a2);
                this.e = this.f7656a.g[i3 + (-1)] != 255;
            }
            if (i3 == this.f7656a.d) {
                i3 = -1;
            }
            this.c = i3;
        }
        return true;
    }
}
