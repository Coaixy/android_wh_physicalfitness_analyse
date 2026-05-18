package com.byazt.ehs;

import com.huawei.openalliance.ad.constant.ai;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

@com.byazt.od.st(st = {0, 1, ai.y, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public int ix;
    public InputStream st;

    public ix(InputStream inputStream) {
        st(inputStream);
    }

    public final int ix() throws IOException {
        int i = 0;
        for (int i2 = 0; i2 != 32; i2 += 8) {
            int read = this.st.read();
            if (read == -1) {
                throw new EOFException();
            }
            this.ix++;
            i |= read << i2;
        }
        return i;
    }

    public final void l() throws IOException {
        long skip = this.st.skip(4L);
        this.ix = (int) (this.ix + skip);
        if (skip != 4) {
            throw new EOFException();
        }
    }

    public final void st(InputStream inputStream) {
        this.st = inputStream;
        this.ix = 0;
    }

    public final void st() {
        InputStream inputStream = this.st;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
            st((InputStream) null);
        }
    }

    public void ix(int i) throws IOException {
        int ix = ix();
        if (ix != i) {
            throw new IOException(String.format("Expected: 0x%08x got: 0x%08x", Integer.valueOf(i), Integer.valueOf(ix)));
        }
    }

    public final int[] st(int i) throws IOException {
        int[] iArr = new int[i];
        int i2 = 0;
        while (i > 0) {
            iArr[i2] = ix();
            i--;
            i2++;
        }
        return iArr;
    }
}
