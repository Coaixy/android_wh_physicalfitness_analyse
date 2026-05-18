package com.byazt.hrl;

import java.nio.ByteOrder;

@com.byazt.od.st(st = {0, 1, 1528, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix extends k {
    public void ix(int i) {
        st((byte) ((i >> 24) & 255));
        st((byte) ((i >> 16) & 255));
        st((byte) ((i >> 8) & 255));
        st((byte) (i & 255));
    }

    @Override // com.byazt.hrl.k
    public void l(int i) {
        super.l(i);
        this.st.order(ByteOrder.BIG_ENDIAN);
    }

    public void st(int i) {
        st((byte) (i & 255));
        st((byte) ((i >> 8) & 255));
        st((byte) ((i >> 16) & 255));
        st((byte) ((i >> 24) & 255));
    }
}
