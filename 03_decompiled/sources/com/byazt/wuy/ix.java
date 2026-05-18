package com.byazt.wuy;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;

@com.byazt.od.st(st = {0, 1, 56, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public boolean ax;
    public final dm dm;
    public int[] e;
    public int ek;
    public int iy;
    public final byte[] lg;
    public mi m;
    public int[] sl;
    public HashMap<Integer, Integer> st = new HashMap<>();
    public boolean ix = false;
    public boolean v = false;
    public final st t = new st();
    public int l = 0;
    public int k = 1;
    public int eb = 2;
    public int re = 3;
    public int mi = 4;

    public ix(byte[] bArr, dm dmVar) {
        this.dm = dmVar;
        this.lg = bArr;
        k();
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x0213, code lost:
    
        throw new java.io.IOException("Invalid chunk type (" + r2 + ").");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void eb() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.wuy.ix.eb():void");
    }

    private void k() {
        this.ek = -1;
        this.e = null;
        this.iy = -1;
    }

    public int ix() throws IOException {
        if (this.m == null) {
            throw new RuntimeException("Parser is not opened.");
        }
        try {
            eb();
            return this.ek;
        } catch (IOException e) {
            st();
            throw e;
        }
    }

    public int l() throws IOException {
        return ix();
    }

    public void st(InputStream inputStream) {
        st();
        if (inputStream != null) {
            this.m = new mi(new lg(new eb(inputStream)));
        }
    }

    @com.byazt.od.st(st = {0, 1, 56, 29})
    public static final class st {
        public int ix;
        public int l;
        public int[] st = new int[32];

        public void eb() {
            st(2);
            int i = this.ix;
            int[] iArr = this.st;
            iArr[i] = 0;
            iArr[i + 1] = 0;
            this.ix = i + 2;
            this.l++;
        }

        public int ix() {
            int i = this.ix;
            if (i == 0) {
                return 0;
            }
            return this.st[i - 1];
        }

        public int k() {
            return this.l;
        }

        public boolean l() {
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

        public void re() {
            int i = this.ix;
            if (i == 0) {
                return;
            }
            int i2 = this.st[i - 1] * 2;
            if ((i - 2) - i2 == 0) {
                return;
            }
            this.ix = i - (i2 + 2);
            this.l--;
        }

        public void st() {
            this.ix = 0;
            this.l = 0;
        }

        public void st(int i, int i2) {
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
            if (i3 > i) {
                return;
            }
            int[] iArr2 = new int[(iArr.length + i3) * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.st = iArr2;
        }
    }

    public void st() {
        if (this.v) {
            this.v = false;
            this.m = null;
            this.sl = null;
            this.t.st();
            k();
        }
    }

    public void ix(InputStream inputStream) {
        st(inputStream);
    }
}
