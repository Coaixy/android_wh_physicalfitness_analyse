package com.byazt.hrl;

import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.io.InputStream;

@com.byazt.od.st(st = {0, 1, 1528, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb implements re {
    public re st;

    public eb(re reVar) {
        this.st = reVar;
    }

    @Override // com.byazt.hrl.re
    public byte c_() throws IOException {
        return this.st.c_();
    }

    @Override // com.byazt.hrl.re
    public void d_() throws IOException {
        this.st.d_();
    }

    @Override // com.byazt.hrl.re
    public InputStream eb() throws IOException {
        d_();
        return this.st.eb();
    }

    @Override // com.byazt.hrl.re
    public int k() throws IOException {
        return this.st.k();
    }

    @Override // com.byazt.hrl.re
    public int l() {
        return this.st.l();
    }

    @Override // com.byazt.hrl.re
    public long st(long j) throws IOException {
        return this.st.st(j);
    }

    @Override // com.byazt.hrl.re
    public int st(byte[] bArr, int i, int i2) throws IOException {
        return this.st.st(bArr, i, i2);
    }
}
