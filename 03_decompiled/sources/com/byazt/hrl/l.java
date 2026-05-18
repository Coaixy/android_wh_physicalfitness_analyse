package com.byazt.hrl;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

@com.byazt.od.st(st = {0, 1, 1528, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l implements re {
    public final ByteBuffer st;

    public l(ByteBuffer byteBuffer) {
        this.st = byteBuffer;
        byteBuffer.position(0);
    }

    @Override // com.byazt.hrl.re
    public byte c_() throws IOException {
        return this.st.get();
    }

    @Override // com.byazt.hrl.re
    public void d_() throws IOException {
        this.st.position(0);
    }

    @Override // com.byazt.hrl.re
    public InputStream eb() throws IOException {
        return new ByteArrayInputStream(this.st.array());
    }

    @Override // com.byazt.hrl.re
    public int k() throws IOException {
        return this.st.limit() - this.st.position();
    }

    @Override // com.byazt.hrl.re
    public int l() {
        return this.st.position();
    }

    @Override // com.byazt.hrl.re
    public long st(long j) throws IOException {
        this.st.position((int) (r0.position() + j));
        return j;
    }

    @Override // com.byazt.hrl.re
    public int st(byte[] bArr, int i, int i2) throws IOException {
        this.st.get(bArr, i, i2);
        return i2;
    }
}
