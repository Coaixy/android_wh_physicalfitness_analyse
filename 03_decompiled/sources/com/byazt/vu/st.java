package com.byazt.vu;

import com.byazt.ahw.lg;
import java.nio.ByteBuffer;

@com.byazt.od.st(st = {0, 1, 208, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends l<com.byazt.ahw.ix> {
    public st(com.byazt.bos.ix ixVar) {
        super(ixVar);
    }

    @Override // com.byazt.vu.l
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public com.byazt.ahw.ix ix(com.byazt.bos.ix ixVar, lg.st stVar) {
        return new com.byazt.ahw.ix(ixVar, stVar);
    }

    public static st st(final ByteBuffer byteBuffer) {
        return new st(new com.byazt.bos.st() { // from class: com.byazt.vu.st.1
            @Override // com.byazt.bos.st
            public ByteBuffer st() {
                byteBuffer.position(0);
                return byteBuffer;
            }
        });
    }
}
