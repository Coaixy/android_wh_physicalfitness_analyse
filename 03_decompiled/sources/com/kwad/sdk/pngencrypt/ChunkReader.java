package com.kwad.sdk.pngencrypt;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class ChunkReader implements f {
    public final ChunkReaderMode biu;
    private final com.kwad.sdk.pngencrypt.chunk.d biv;
    private boolean biy;
    protected int biw = 0;
    private int bix = 0;
    protected ErrorBehaviour biA = ErrorBehaviour.STRICT;

    public enum ChunkReaderMode {
        BUFFER,
        PROCESS,
        SKIP
    }

    public ChunkReader(int i, String str, long j, ChunkReaderMode chunkReaderMode) {
        if (chunkReaderMode == null || str.length() != 4 || i < 0) {
            new PngjException("Bad chunk paramenters: " + chunkReaderMode);
        }
        this.biu = chunkReaderMode;
        com.kwad.sdk.pngencrypt.chunk.d dVar = new com.kwad.sdk.pngencrypt.chunk.d(i, str, chunkReaderMode == ChunkReaderMode.BUFFER);
        this.biv = dVar;
        dVar.aW(j);
        this.biy = chunkReaderMode != ChunkReaderMode.SKIP;
    }

    public final com.kwad.sdk.pngencrypt.chunk.d St() {
        return this.biv;
    }

    public abstract void Su();

    @Override // com.kwad.sdk.pngencrypt.f
    public final int a(byte[] bArr, int i, int i2) {
        int i3 = 0;
        if (i2 == 0) {
            return 0;
        }
        if (i2 < 0) {
            new PngjException("negative length??");
        }
        if (this.biw == 0 && this.bix == 0 && this.biy) {
            com.kwad.sdk.pngencrypt.chunk.d dVar = this.biv;
            dVar.e(dVar.bkD, 0, 4);
        }
        com.kwad.sdk.pngencrypt.chunk.d dVar2 = this.biv;
        int i4 = dVar2.len - this.biw;
        if (i4 > i2) {
            i4 = i2;
        }
        if (i4 > 0 || this.bix == 0) {
            if (this.biy && this.biu != ChunkReaderMode.BUFFER && i4 > 0) {
                dVar2.e(bArr, i, i4);
            }
            ChunkReaderMode chunkReaderMode = this.biu;
            if (chunkReaderMode == ChunkReaderMode.BUFFER) {
                byte[] bArr2 = this.biv.data;
                if (bArr2 != bArr && i4 > 0) {
                    System.arraycopy(bArr, i, bArr2, this.biw, i4);
                }
            } else if (chunkReaderMode == ChunkReaderMode.PROCESS) {
                a(this.biw, bArr, i, i4);
            }
            this.biw += i4;
            i += i4;
            i2 -= i4;
        }
        int i5 = this.biw;
        com.kwad.sdk.pngencrypt.chunk.d dVar3 = this.biv;
        if (i5 == dVar3.len) {
            int i6 = this.bix;
            int i7 = 4 - i6;
            if (i7 <= i2) {
                i2 = i7;
            }
            if (i2 > 0) {
                byte[] bArr3 = dVar3.bkF;
                if (bArr != bArr3) {
                    System.arraycopy(bArr, i, bArr3, i6, i2);
                }
                int i8 = this.bix + i2;
                this.bix = i8;
                if (i8 == 4) {
                    if (this.biy) {
                        if (this.biu == ChunkReaderMode.BUFFER) {
                            com.kwad.sdk.pngencrypt.chunk.d dVar4 = this.biv;
                            dVar4.e(dVar4.data, 0, dVar4.len);
                        }
                        this.biv.cj(this.biA == ErrorBehaviour.STRICT);
                    }
                    Su();
                }
            }
            i3 = i2;
        }
        if (i4 > 0 || i3 > 0) {
            return i4 + i3;
        }
        return -1;
    }

    public abstract void a(int i, byte[] bArr, int i2, int i3);

    public final void ch(boolean z) {
        this.biy = false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ChunkReader chunkReader = (ChunkReader) obj;
        com.kwad.sdk.pngencrypt.chunk.d dVar = this.biv;
        if (dVar == null) {
            if (chunkReader.biv != null) {
                return false;
            }
        } else if (!dVar.equals(chunkReader.biv)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        com.kwad.sdk.pngencrypt.chunk.d dVar = this.biv;
        return (dVar == null ? 0 : dVar.hashCode()) + 31;
    }

    @Override // com.kwad.sdk.pngencrypt.f
    public final boolean isDone() {
        return this.bix == 4;
    }

    public String toString() {
        return this.biv.toString();
    }
}
