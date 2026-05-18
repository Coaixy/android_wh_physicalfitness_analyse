package com.kwad.sdk.pngencrypt;

import com.kwad.sdk.pngencrypt.ChunkReader;
import com.kwad.sdk.pngencrypt.chunk.ChunkLoadBehaviour;
import java.util.HashSet;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c extends b {
    protected k biO;
    protected k biP;
    protected e biQ;
    protected int biR = -1;
    protected com.kwad.sdk.pngencrypt.chunk.e biS = null;
    private long biU = 0;
    private boolean biV = true;
    private boolean biW = false;
    private Set<String> biX = new HashSet();
    private long biY = 0;
    private long biZ = 0;
    private long bja = 0;
    private ChunkLoadBehaviour bjc = ChunkLoadBehaviour.LOAD_CHUNK_ALWAYS;
    protected final boolean biT = false;
    private g bjb = new com.kwad.sdk.pngencrypt.chunk.a();

    /* renamed from: com.kwad.sdk.pngencrypt.c$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] bjd;

        static {
            int[] iArr = new int[ChunkLoadBehaviour.values().length];
            bjd = iArr;
            try {
                iArr[ChunkLoadBehaviour.LOAD_CHUNK_IF_SAFE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                bjd[ChunkLoadBehaviour.LOAD_CHUNK_NEVER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public c(boolean z) {
    }

    private int SA() {
        return this.biR;
    }

    private k SF() {
        return this.biP;
    }

    private void hk(String str) {
        if (str.equals("IHDR")) {
            if (this.biR < 0) {
                this.biR = 0;
                return;
            }
            new PngjException("unexpected chunk " + str);
            return;
        }
        if (str.equals("PLTE")) {
            int i = this.biR;
            if (i == 0 || i == 1) {
                this.biR = 2;
                return;
            }
            new PngjException("unexpected chunk here " + str);
            return;
        }
        if (str.equals("IDAT")) {
            int i2 = this.biR;
            if (i2 >= 0 && i2 <= 4) {
                this.biR = 4;
                return;
            }
            new PngjException("unexpected chunk " + str);
            return;
        }
        if (str.equals("IEND")) {
            if (this.biR >= 4) {
                this.biR = 6;
                return;
            }
            new PngjException("unexpected chunk " + str);
            return;
        }
        int i3 = this.biR;
        if (i3 <= 1) {
            this.biR = 1;
        } else if (i3 <= 3) {
            this.biR = 3;
        } else {
            this.biR = 5;
        }
    }

    private static boolean hl(String str) {
        return !com.kwad.sdk.pngencrypt.chunk.b.ho(str);
    }

    @Override // com.kwad.sdk.pngencrypt.b
    public final boolean C(int i, String str) {
        if (super.C(i, str)) {
            return true;
        }
        if (this.biY > 0 && i + Sw() > this.biY) {
            new PngjException("Maximum total bytes to read exceeeded: " + this.biY + " offset:" + Sw() + " len=" + i);
        }
        if (this.biX.contains(str)) {
            return true;
        }
        if (com.kwad.sdk.pngencrypt.chunk.b.ho(str)) {
            return false;
        }
        long j = this.biZ;
        if (j > 0 && i > j) {
            return true;
        }
        long j2 = this.bja;
        if (j2 > 0 && i > j2 - this.biU) {
            return true;
        }
        int i2 = AnonymousClass1.bjd[this.bjc.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                return true;
            }
        } else if (!com.kwad.sdk.pngencrypt.chunk.b.hq(str)) {
            return true;
        }
        return false;
    }

    public final boolean SB() {
        return SA() < 4;
    }

    public final j SC() {
        DeflatedChunksSet Sx = Sx();
        if (Sx instanceof j) {
            return (j) Sx;
        }
        return null;
    }

    public final k SD() {
        return this.biO;
    }

    public final e SE() {
        return this.biQ;
    }

    @Override // com.kwad.sdk.pngencrypt.b
    public final boolean Sv() {
        return this.biV;
    }

    @Override // com.kwad.sdk.pngencrypt.b
    public final void a(ChunkReader chunkReader) {
        super.a(chunkReader);
        if (chunkReader.St().id.equals("IHDR")) {
            com.kwad.sdk.pngencrypt.chunk.i iVar = new com.kwad.sdk.pngencrypt.chunk.i(null);
            iVar.a(chunkReader.St());
            k To = iVar.To();
            this.biO = To;
            this.biP = To;
            if (iVar.Tm()) {
                this.biQ = new e(this.biP);
            }
            this.biS = new com.kwad.sdk.pngencrypt.chunk.e(this.biO);
        }
        ChunkReader.ChunkReaderMode chunkReaderMode = chunkReader.biu;
        ChunkReader.ChunkReaderMode chunkReaderMode2 = ChunkReader.ChunkReaderMode.BUFFER;
        if (chunkReaderMode == chunkReaderMode2 && hl(chunkReader.St().id)) {
            this.biU += chunkReader.St().len;
        }
        if (chunkReader.biu == chunkReaderMode2 || this.biW) {
            this.biS.a(this.bjb.a(chunkReader.St(), SD()), this.biR);
        }
    }

    public final void aT(long j) {
        this.biY = j;
    }

    public final void aU(long j) {
        this.biZ = j;
    }

    public final void aV(long j) {
        this.bja = j;
    }

    @Override // com.kwad.sdk.pngencrypt.b
    public final void c(int i, String str, long j) {
        hk(str);
        super.c(i, str, j);
    }

    public final void ci(boolean z) {
        this.biV = false;
    }

    @Override // com.kwad.sdk.pngencrypt.b, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.biR != 6) {
            this.biR = 6;
        }
        super.close();
    }

    @Override // com.kwad.sdk.pngencrypt.b
    public final DeflatedChunksSet hi(String str) {
        return new j(str, this.biT, SF(), this.biQ);
    }

    @Override // com.kwad.sdk.pngencrypt.b
    public final boolean hj(String str) {
        return str.equals("IDAT");
    }

    @Override // com.kwad.sdk.pngencrypt.b, com.kwad.sdk.pngencrypt.f
    public final int a(byte[] bArr, int i, int i2) {
        return super.a(bArr, i, i2);
    }
}
