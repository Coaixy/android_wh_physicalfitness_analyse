package com.byazt.ehs;

import com.huawei.openalliance.ad.constant.ai;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, ai.y, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re {
    public int[] ix;
    public int[] st;

    private re() {
    }

    public static re st(ix ixVar) throws IOException {
        ixVar.ix(1835009);
        int ix = ixVar.ix();
        int ix2 = ixVar.ix();
        int ix3 = ixVar.ix();
        ixVar.ix();
        int ix4 = ixVar.ix();
        int ix5 = ixVar.ix();
        re reVar = new re();
        reVar.st = ixVar.st(ix2);
        if (ix3 != 0) {
            ixVar.st(ix3);
        }
        int i = (ix5 == 0 ? ix : ix5) - ix4;
        if (i % 4 != 0) {
            throw new IOException();
        }
        reVar.ix = ixVar.st(i / 4);
        if (ix5 != 0) {
            int i2 = ix - ix5;
            if (i2 % 4 != 0) {
                throw new IOException();
            }
            ixVar.st(i2 / 4);
        }
        return reVar;
    }

    public String st(int i) {
        int[] iArr;
        if (i < 0 || (iArr = this.st) == null || i >= iArr.length) {
            return null;
        }
        int i2 = iArr[i];
        int st = st(this.ix, i2);
        StringBuilder sb = new StringBuilder(st);
        while (st != 0) {
            i2 += 2;
            sb.append((char) st(this.ix, i2));
            st--;
        }
        return sb.toString();
    }

    private static final int st(int[] iArr, int i) {
        int i2 = iArr[i / 4];
        return (i % 4) / 2 == 0 ? i2 & 65535 : i2 >>> 16;
    }
}
