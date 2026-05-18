package com.byazt.ehs;

import com.huawei.openalliance.ad.constant.ai;
import java.io.IOException;
import java.io.InputStream;

@com.byazt.od.st(st = {0, 1, ai.y, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public ix dm;
    public int[] lg;
    public boolean mi;
    public int re;
    public re v;
    public boolean m = false;
    public final l sl = new l();
    public int st = 0;
    public int ix = 1;
    public int l = 2;
    public int k = 3;
    public int eb = 4;

    public st() {
        k();
    }

    private int eb(int i) {
        if (this.re != 2) {
            throw new IndexOutOfBoundsException("Current event is not START_TAG.");
        }
        int i2 = i * 5;
        if (i2 < this.lg.length) {
            return i2;
        }
        throw new IndexOutOfBoundsException("Invalid attribute index (" + i + ").");
    }

    public int ix() throws IOException {
        try {
            if (this.dm == null) {
                throw new IOException("Parser is not opened.");
            }
            eb();
            return this.re;
        } catch (IOException e) {
            st();
            throw e;
        }
    }

    public String k(int i) {
        int eb = eb(i);
        int[] iArr = this.lg;
        if (iArr[eb + 3] != 3) {
            return "";
        }
        return this.v.st(iArr[eb + 2]);
    }

    public int l() {
        if (this.re != 2) {
            return -1;
        }
        return this.lg.length / 5;
    }

    public void st(InputStream inputStream) {
        st();
        if (inputStream != null) {
            this.dm = new ix(inputStream);
        }
    }

    public int l(int i) {
        return this.lg[eb(i) + 4];
    }

    public void st() {
        if (this.m) {
            this.m = false;
            this.dm.st();
            this.v = null;
            this.dm = null;
            this.sl.st();
            k();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x016b, code lost:
    
        throw new java.io.IOException("Invalid chunk type (" + r2 + ").");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void eb() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.ehs.st.eb():void");
    }

    private void k() {
        this.lg = null;
        this.re = -1;
    }

    public int ix(int i) {
        return this.lg[eb(i) + 3];
    }

    public String st(int i) {
        int i2 = this.lg[eb(i) + 1];
        return i2 == -1 ? "" : this.v.st(i2);
    }
}
