package com.byazt.yr;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

@com.byazt.od.st(st = {0, 1, 602, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public boolean ix;
    public int l;
    public InputStream st;

    public k() {
    }

    public final int ix() throws IOException {
        return st(4);
    }

    public final void l(int i) throws IOException {
        if (i > 0) {
            long j = i;
            long skip = this.st.skip(j);
            this.l = (int) (this.l + skip);
            if (skip != j) {
                throw new EOFException();
            }
        }
    }

    public final void st(InputStream inputStream, boolean z) {
        this.st = inputStream;
        this.ix = z;
        this.l = 0;
    }

    public k(InputStream inputStream, boolean z) {
        st(inputStream, z);
    }

    public final int[] ix(int i) throws IOException {
        int[] iArr = new int[i];
        st(iArr, 0, i);
        return iArr;
    }

    public final void l() throws IOException {
        l(4);
    }

    public final void st() {
        InputStream inputStream = this.st;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
            st(null, false);
        }
    }

    public final int st(int i) throws IOException {
        if (i >= 0 && i <= 4) {
            int i2 = 0;
            if (this.ix) {
                for (int i3 = (i - 1) * 8; i3 >= 0; i3 -= 8) {
                    int read = this.st.read();
                    if (read == -1) {
                        throw new EOFException();
                    }
                    this.l++;
                    i2 |= read << i3;
                }
                return i2;
            }
            int i4 = i * 8;
            int i5 = 0;
            while (i2 != i4) {
                int read2 = this.st.read();
                if (read2 == -1) {
                    throw new EOFException();
                }
                this.l++;
                i5 |= read2 << i2;
                i2 += 8;
            }
            return i5;
        }
        throw new IllegalArgumentException();
    }

    public final void st(int[] iArr, int i, int i2) throws IOException {
        while (i2 > 0) {
            iArr[i] = ix();
            i2--;
            i++;
        }
    }
}
