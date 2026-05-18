package com.byazt.ehs;

import com.huawei.openalliance.ad.constant.ai;

@com.byazt.od.st(st = {0, 1, ai.y, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public int ix;
    public int l;
    public int[] st = new int[32];

    private void mi() {
        int[] iArr = this.st;
        int length = iArr.length;
        int i = this.ix;
        int i2 = length - i;
        if (i2 <= 2) {
            int[] iArr2 = new int[(iArr.length + i2) * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            this.st = iArr2;
        }
    }

    public final void eb() {
        mi();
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

    public final void l() {
        int[] iArr;
        int i;
        int i2 = this.ix;
        if (i2 == 0 || (i = (iArr = this.st)[i2 - 1]) == 0) {
            return;
        }
        int i3 = i - 1;
        int i4 = i2 - 3;
        iArr[i4] = i3;
        iArr[i4 - ((i3 * 2) + 1)] = i3;
        this.ix = i2 - 2;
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
        mi();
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
}
