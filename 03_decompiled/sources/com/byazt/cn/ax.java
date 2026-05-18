package com.byazt.cn;

import com.tencent.smtt.sdk.TbsListener;
import java.util.Arrays;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ax {
    public final int[] ix = new int[10];
    public int st;

    public int ix(int i) {
        return this.ix[i];
    }

    public int k(int i) {
        return (this.st & 32) != 0 ? this.ix[5] : i;
    }

    public int l() {
        if ((this.st & 2) != 0) {
            return this.ix[1];
        }
        return -1;
    }

    public void st() {
        this.st = 0;
        Arrays.fill(this.ix, 0);
    }

    public int ix() {
        return Integer.bitCount(this.st);
    }

    public int k() {
        if ((this.st & 128) != 0) {
            return this.ix[7];
        }
        return 65535;
    }

    public int l(int i) {
        return (this.st & 16) != 0 ? this.ix[4] : i;
    }

    public ax st(int i, int i2) {
        if (i >= 0) {
            int[] iArr = this.ix;
            if (i < iArr.length) {
                this.st = (1 << i) | this.st;
                iArr[i] = i2;
            }
        }
        return this;
    }

    public boolean st(int i) {
        return ((1 << i) & this.st) != 0;
    }

    public void st(ax axVar) {
        for (int i = 0; i < 10; i++) {
            if (axVar.st(i)) {
                st(i, axVar.ix(i));
            }
        }
    }
}
