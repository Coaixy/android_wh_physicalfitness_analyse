package com.kwad.sdk.pngencrypt;

import com.kwad.sdk.pngencrypt.ChunkReader;
import java.io.Closeable;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class b implements f, Closeable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final byte[] biB;
    private final int biC;
    private byte[] biD;
    private int biE;
    protected boolean biF;
    protected boolean biG;
    private int biH;
    private long biI;
    private DeflatedChunksSet biJ;
    private ChunkReader biK;
    private long biL;
    private ErrorBehaviour biM;
    protected boolean closed;

    public b() {
        this(n.SX());
    }

    private static String Sy() {
        return "IHDR";
    }

    private static String Sz() {
        return "IEND";
    }

    private static void l(byte[] bArr) {
        if (Arrays.equals(bArr, n.SX())) {
            return;
        }
        new PngjException("Bad signature:" + Arrays.toString(bArr));
    }

    public boolean C(int i, String str) {
        return false;
    }

    public boolean Sv() {
        return true;
    }

    public final long Sw() {
        return this.biI;
    }

    public final DeflatedChunksSet Sx() {
        return this.biJ;
    }

    @Override // com.kwad.sdk.pngencrypt.f
    public int a(byte[] bArr, int i, int i2) {
        if (this.closed) {
            return -1;
        }
        if (i2 == 0) {
            return 0;
        }
        if (i2 < 0) {
            new PngjException("This should not happen. Bad length: " + i2);
        }
        if (this.biF) {
            ChunkReader chunkReader = this.biK;
            if (chunkReader != null && !chunkReader.isDone()) {
                int a2 = this.biK.a(bArr, i, i2);
                if (a2 < 0) {
                    return -1;
                }
                this.biI += a2;
                return a2;
            }
            int i3 = this.biE;
            int i4 = 8 - i3;
            if (i4 <= i2) {
                i2 = i4;
            }
            System.arraycopy(bArr, i, this.biD, i3, i2);
            int i5 = this.biE + i2;
            this.biE = i5;
            this.biI += i2;
            if (i5 == 8) {
                this.biH++;
                c(n.g(this.biD, 0), com.kwad.sdk.pngencrypt.chunk.b.i(this.biD, 4), this.biI - 8);
                this.biE = 0;
            }
        } else {
            int i6 = this.biC;
            int i7 = this.biE;
            int i8 = i6 - i7;
            if (i8 <= i2) {
                i2 = i8;
            }
            System.arraycopy(bArr, i, this.biD, i7, i2);
            int i9 = this.biE + i2;
            this.biE = i9;
            if (i9 == this.biC) {
                l(this.biD);
                this.biE = 0;
                this.biF = true;
            }
            this.biI += i2;
        }
        return i2;
    }

    public void c(int i, String str, long j) {
        if (str.length() != 4 || !com.kwad.sdk.pngencrypt.chunk.b.bkC.matcher(str).matches()) {
            new PngjException("Bad chunk id: " + str);
        }
        if (i < 0) {
            new PngjException("Bad chunk len: " + i);
        }
        if (str.equals("IDAT")) {
            this.biL += i;
        }
        boolean Sv = Sv();
        boolean C = C(i, str);
        boolean hj = hj(str);
        DeflatedChunksSet deflatedChunksSet = this.biJ;
        boolean hm = (deflatedChunksSet == null || deflatedChunksSet.isClosed()) ? false : this.biJ.hm(str);
        if (!hj || C) {
            this.biK = a(str, i, j, C);
        } else {
            if (!hm) {
                DeflatedChunksSet deflatedChunksSet2 = this.biJ;
                if (deflatedChunksSet2 != null && !deflatedChunksSet2.isDone()) {
                    new PngjException("new IDAT-like chunk when previous was not done");
                }
                this.biJ = hi(str);
            }
            this.biK = new d(i, str, Sv, j, this.biJ) { // from class: com.kwad.sdk.pngencrypt.b.1
                @Override // com.kwad.sdk.pngencrypt.d, com.kwad.sdk.pngencrypt.ChunkReader
                public final void Su() {
                    super.Su();
                    b.this.a(this);
                }
            };
        }
        ChunkReader chunkReader = this.biK;
        if (chunkReader == null || Sv) {
            return;
        }
        chunkReader.ch(false);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        DeflatedChunksSet deflatedChunksSet = this.biJ;
        if (deflatedChunksSet != null) {
            deflatedChunksSet.close();
        }
        this.closed = true;
    }

    public abstract DeflatedChunksSet hi(String str);

    public boolean hj(String str) {
        return false;
    }

    @Override // com.kwad.sdk.pngencrypt.f
    public final boolean isDone() {
        return this.biG;
    }

    private b(byte[] bArr) {
        this.biD = new byte[8];
        this.biE = 0;
        this.biF = false;
        this.biG = false;
        this.closed = false;
        this.biH = 0;
        this.biI = 0L;
        this.biM = ErrorBehaviour.STRICT;
        this.biB = bArr;
        int length = bArr == null ? 0 : bArr.length;
        this.biC = length;
        this.biF = length <= 0;
    }

    private ChunkReader a(String str, int i, long j, boolean z) {
        return new ChunkReader(i, str, j, z ? ChunkReader.ChunkReaderMode.SKIP : ChunkReader.ChunkReaderMode.BUFFER) { // from class: com.kwad.sdk.pngencrypt.b.2
            @Override // com.kwad.sdk.pngencrypt.ChunkReader
            public final void Su() {
                b.this.a(this);
            }

            @Override // com.kwad.sdk.pngencrypt.ChunkReader
            public final void a(int i2, byte[] bArr, int i3, int i4) {
                new PngjException("should never happen");
            }
        };
    }

    public void a(ChunkReader chunkReader) {
        if (this.biH == 1 && !Sy().equals(chunkReader.St().id)) {
            String str = "Bad first chunk: " + chunkReader.St().id + " expected: " + Sy();
            if (this.biM.c < ErrorBehaviour.SUPER_LENIENT.c) {
                new PngjException(str);
            }
        }
        Sz();
        if (chunkReader.St().id.equals(Sz())) {
            this.biG = true;
            close();
        }
    }
}
