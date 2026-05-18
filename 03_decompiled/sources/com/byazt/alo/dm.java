package com.byazt.alo;

import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.DigestException;

@com.byazt.od.st(st = {0, 1, 212, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class dm implements v {
    public final ByteBuffer st;

    public dm(ByteBuffer byteBuffer) {
        this.st = byteBuffer.slice();
    }

    @Override // com.byazt.alo.v
    public long st() {
        return this.st.capacity();
    }

    @Override // com.byazt.alo.v
    public void st(m mVar, long j, int i) throws IOException, DigestException {
        ByteBuffer slice;
        synchronized (this.st) {
            this.st.position(0);
            int i2 = (int) j;
            this.st.limit(i + i2);
            this.st.position(i2);
            slice = this.st.slice();
        }
        mVar.st(slice);
    }
}
