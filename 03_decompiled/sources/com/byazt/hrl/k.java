package com.byazt.hrl;

import androidx.work.Data;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

@com.byazt.od.st(st = {0, 1, 1528, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k implements mi {
    public ByteBuffer st;

    public k() {
        l(Data.MAX_DATA_BYTES);
    }

    public byte[] ix() {
        return this.st.array();
    }

    public void k(int i) {
        this.st.position(i + st());
    }

    public void l(int i) {
        ByteBuffer byteBuffer = this.st;
        if (byteBuffer == null || i > byteBuffer.capacity()) {
            ByteBuffer allocate = ByteBuffer.allocate(i);
            this.st = allocate;
            allocate.order(ByteOrder.LITTLE_ENDIAN);
        }
        this.st.clear();
    }

    public void st(byte b) {
        this.st.put(b);
    }

    public void st(byte[] bArr) {
        this.st.put(bArr);
    }

    public int st() {
        return this.st.position();
    }
}
