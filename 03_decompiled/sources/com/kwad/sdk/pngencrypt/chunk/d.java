package com.kwad.sdk.pngencrypt.chunk;

import com.kwad.sdk.pngencrypt.PngjException;
import java.io.ByteArrayInputStream;
import java.util.zip.CRC32;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {
    public final byte[] bkD;
    private CRC32 bkG;
    public final String id;
    public final int len;
    public byte[] data = null;
    private long bkE = 0;
    public byte[] bkF = new byte[4];

    public d(int i, String str, boolean z) {
        this.len = i;
        this.id = str;
        this.bkD = b.hn(str);
        for (int i2 = 0; i2 < 4; i2++) {
            byte b = this.bkD[i2];
            if (b < 65 || b > 122 || (b > 90 && b < 97)) {
                new PngjException("Bad id chunk: must be ascii letters " + str);
            }
        }
        if (z) {
            Te();
        }
    }

    private void Te() {
        byte[] bArr = this.data;
        if (bArr == null || bArr.length < this.len) {
            this.data = new byte[this.len];
        }
    }

    public final ByteArrayInputStream Tf() {
        return new ByteArrayInputStream(this.data);
    }

    public final long Tg() {
        return this.bkE;
    }

    public final void aW(long j) {
        this.bkE = j;
    }

    public final void cj(boolean z) {
        int value = (int) this.bkG.getValue();
        int g = com.kwad.sdk.pngencrypt.n.g(this.bkF, 0);
        if (value != g) {
            String format = String.format("Bad CRC in chunk: %s (offset:%d). Expected:%x Got:%x", this.id, Long.valueOf(this.bkE), Integer.valueOf(g), Integer.valueOf(value));
            if (z) {
                new PngjException(format);
            }
        }
    }

    public final void e(byte[] bArr, int i, int i2) {
        if (this.bkG == null) {
            this.bkG = new CRC32();
        }
        this.bkG.update(bArr, i, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        String str = this.id;
        if (str == null) {
            if (dVar.id != null) {
                return false;
            }
        } else if (!str.equals(dVar.id)) {
            return false;
        }
        return this.bkE == dVar.bkE;
    }

    public final int hashCode() {
        String str = this.id;
        int hashCode = str == null ? 0 : str.hashCode();
        long j = this.bkE;
        return ((hashCode + 31) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        return "chunkid=" + b.m(this.bkD) + " len=" + this.len;
    }
}
