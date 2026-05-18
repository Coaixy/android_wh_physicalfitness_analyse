package com.kwad.sdk.pngencrypt.chunk;

import com.kwad.sdk.pngencrypt.PngjException;
import java.io.ByteArrayInputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class i extends p {
    private int bjx;
    private int bjy;
    private int bkS;
    private int bkT;
    private int bkU;
    private int bkV;
    private int bkW;

    public i(com.kwad.sdk.pngencrypt.k kVar) {
        super("IHDR", kVar);
        if (kVar != null) {
            Tn();
        }
    }

    private int SP() {
        return this.bjx;
    }

    private int SQ() {
        return this.bjy;
    }

    private int Tj() {
        return this.bkS;
    }

    private int Tk() {
        return this.bkT;
    }

    private int Tl() {
        return this.bkW;
    }

    private void Tn() {
        fl(this.bjM.bjy);
        fm(this.bjM.bjx);
        fn(this.bjM.bjQ);
        com.kwad.sdk.pngencrypt.k kVar = this.bjM;
        int i = kVar.bjS ? 4 : 0;
        if (kVar.bjU) {
            i++;
        }
        if (!kVar.bjT) {
            i += 2;
        }
        fo(i);
        fp(0);
        fq(0);
        fr(0);
    }

    private void Tp() {
        if (this.bjy <= 0 || this.bjx <= 0 || this.bkU != 0 || this.bkV != 0) {
            throw new PngjException("bad IHDR: col/row/compmethod/filmethod invalid");
        }
        int i = this.bkS;
        if (i != 1 && i != 2 && i != 4 && i != 8 && i != 16) {
            throw new PngjException("bad IHDR: bitdepth invalid");
        }
        int i2 = this.bkW;
        if (i2 < 0 || i2 > 1) {
            throw new PngjException("bad IHDR: interlace invalid");
        }
        int i3 = this.bkT;
        if (i3 != 0) {
            if (i3 != 6 && i3 != 2) {
                if (i3 == 3) {
                    if (i == 16) {
                        throw new PngjException("bad IHDR: bitdepth invalid");
                    }
                    return;
                } else if (i3 != 4) {
                    throw new PngjException("bad IHDR: invalid colormodel");
                }
            }
            if (i != 8 && i != 16) {
                throw new PngjException("bad IHDR: bitdepth invalid");
            }
        }
    }

    private void fl(int i) {
        this.bjy = i;
    }

    private void fm(int i) {
        this.bjx = i;
    }

    private void fn(int i) {
        this.bkS = i;
    }

    private void fo(int i) {
        this.bkT = i;
    }

    private void fp(int i) {
        this.bkU = 0;
    }

    private void fq(int i) {
        this.bkV = 0;
    }

    private void fr(int i) {
        this.bkW = 0;
    }

    public final boolean Tm() {
        return Tl() == 1;
    }

    public final com.kwad.sdk.pngencrypt.k To() {
        Tp();
        return new com.kwad.sdk.pngencrypt.k(SQ(), SP(), Tj(), (Tk() & 4) != 0, Tk() == 0 || Tk() == 4, (Tk() & 1) != 0);
    }

    @Override // com.kwad.sdk.pngencrypt.chunk.PngChunk
    public final void a(d dVar) {
        if (dVar.len != 13) {
            throw new PngjException("Bad IDHR len " + dVar.len);
        }
        ByteArrayInputStream Tf = dVar.Tf();
        this.bjy = com.kwad.sdk.pngencrypt.n.f(Tf);
        this.bjx = com.kwad.sdk.pngencrypt.n.f(Tf);
        this.bkS = com.kwad.sdk.pngencrypt.n.e(Tf);
        this.bkT = com.kwad.sdk.pngencrypt.n.e(Tf);
        this.bkU = com.kwad.sdk.pngencrypt.n.e(Tf);
        this.bkV = com.kwad.sdk.pngencrypt.n.e(Tf);
        this.bkW = com.kwad.sdk.pngencrypt.n.e(Tf);
    }
}
