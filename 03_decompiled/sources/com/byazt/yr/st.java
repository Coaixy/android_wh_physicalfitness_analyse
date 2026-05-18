package com.byazt.yr;

import java.io.IOException;
import java.io.InputStream;

@com.byazt.od.st(st = {0, 1, 602, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements lg {
    public int ax;
    public int dm;
    public int[] eb;
    public int ek;
    public k ix;
    public re k;
    public int lg;
    public int m;
    public boolean mi;
    public int[] sl;
    public int t;
    public int v;
    public boolean l = false;
    public C0322st re = new C0322st();

    public st() {
        mi();
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x0180, code lost:
    
        throw new java.io.IOException("Invalid chunk type (" + r5 + ").");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void dm() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.yr.st.dm():void");
    }

    private final void mi() {
        this.dm = -1;
        this.lg = -1;
        this.m = -1;
        this.v = -1;
        this.sl = null;
        this.t = -1;
        this.ax = -1;
        this.ek = -1;
    }

    public int eb() {
        if (this.dm != 2) {
            return -1;
        }
        return this.sl.length / 5;
    }

    public int ix() throws dm, IOException {
        if (this.ix == null) {
            throw new dm("Parser is not opened.", this, null);
        }
        try {
            dm();
            return this.dm;
        } catch (IOException e) {
            st();
            throw e;
        }
    }

    @Override // com.byazt.yr.mi
    public String k() {
        return "XML line #" + l();
    }

    @Override // com.byazt.yr.mi
    public int l() {
        return this.lg;
    }

    @Override // com.byazt.yr.mi
    public int re() {
        return -1;
    }

    public void st(InputStream inputStream) {
        st();
        if (inputStream != null) {
            this.ix = new k(inputStream, false);
        }
    }

    @com.byazt.od.st(st = {0, 1, 602, 230})
    /* renamed from: com.byazt.yr.st$st, reason: collision with other inner class name */
    public static final class C0322st {
        public int ix;
        public int l;
        public int[] st = new int[32];

        public final void eb() {
            st(2);
            int i = this.ix;
            int[] iArr = this.st;
            iArr[i] = 0;
            iArr[i + 1] = 0;
            this.ix = i + 2;
            this.l++;
        }

        public final int ix() {
            int i = this.ix;
            if (i == 0) {
                return 0;
            }
            return this.st[i - 1];
        }

        public final int k() {
            return this.l;
        }

        public final boolean l() {
            int[] iArr;
            int i;
            int i2 = this.ix;
            if (i2 == 0 || (i = (iArr = this.st)[i2 - 1]) == 0) {
                return false;
            }
            int i3 = i - 1;
            int i4 = i2 - 3;
            iArr[i4] = i3;
            iArr[i4 - ((i3 * 2) + 1)] = i3;
            this.ix = i2 - 2;
            return true;
        }

        public final void re() {
            int i = this.ix;
            if (i != 0) {
                int i2 = this.st[i - 1] * 2;
                if ((i - 2) - i2 != 0) {
                    this.ix = i - (i2 + 2);
                    this.l--;
                }
            }
        }

        public final void st() {
            this.ix = 0;
            this.l = 0;
        }

        public final void st(int i, int i2) {
            if (this.l == 0) {
                eb();
            }
            st(2);
            int i3 = this.ix;
            int i4 = i3 - 1;
            int[] iArr = this.st;
            int i5 = iArr[i4];
            int i6 = (i3 - 2) - (i5 * 2);
            int i7 = i5 + 1;
            iArr[i6] = i7;
            iArr[i4] = i;
            iArr[i3] = i2;
            iArr[i3 + 1] = i7;
            this.ix = i3 + 2;
        }

        private void st(int i) {
            int[] iArr = this.st;
            int length = iArr.length;
            int i2 = this.ix;
            int i3 = length - i2;
            if (i3 <= i) {
                int[] iArr2 = new int[(iArr.length + i3) * 2];
                System.arraycopy(iArr, 0, iArr2, 0, i2);
                this.st = iArr2;
            }
        }
    }

    private final int eb(int i) {
        if (this.dm != 2) {
            throw new IndexOutOfBoundsException("Current event is not START_TAG.");
        }
        int i2 = i * 5;
        if (i2 < this.sl.length) {
            return i2;
        }
        throw new IndexOutOfBoundsException("Invalid attribute index (" + i + ").");
    }

    public String k(int i) {
        int eb = eb(i);
        int[] iArr = this.sl;
        if (iArr[eb + 3] != 3) {
            return "";
        }
        return this.k.st(iArr[eb + 2]);
    }

    public int l(int i) {
        return this.sl[eb(i) + 4];
    }

    public void st() {
        if (this.l) {
            this.l = false;
            this.ix.st();
            this.ix = null;
            this.k = null;
            this.eb = null;
            this.re.st();
            mi();
        }
    }

    public int ix(int i) {
        return this.sl[eb(i) + 3];
    }

    public String st(int i) {
        int i2 = this.sl[eb(i) + 1];
        return i2 == -1 ? "" : this.k.st(i2);
    }
}
