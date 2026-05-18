package com.byazt.iq;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Arrays;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_BACKGROUND_STATUS, TbsListener.ErrorCode.RENAME_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class iy extends re {
    public final transient int[] mi;
    public final transient byte[][] re;

    public iy(l lVar, int i) {
        super(null);
        jf.st(lVar.ix, 0L, i);
        ek ekVar = lVar.st;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = ekVar.l;
            int i6 = ekVar.ix;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            ekVar = ekVar.re;
        }
        this.re = new byte[i4][];
        this.mi = new int[i4 * 2];
        ek ekVar2 = lVar.st;
        int i7 = 0;
        while (i2 < i) {
            byte[][] bArr = this.re;
            bArr[i7] = ekVar2.st;
            int i8 = ekVar2.l;
            int i9 = ekVar2.ix;
            i2 += i8 - i9;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.mi;
            iArr[i7] = i2;
            iArr[bArr.length + i7] = i9;
            ekVar2.k = true;
            i7++;
            ekVar2 = ekVar2.re;
        }
    }

    private re lg() {
        return new re(dm());
    }

    @Override // com.byazt.iq.re
    public byte[] dm() {
        int[] iArr = this.mi;
        byte[][] bArr = this.re;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.mi;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.re[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // com.byazt.iq.re
    public String eb() {
        return lg().eb();
    }

    @Override // com.byazt.iq.re
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof re) {
            re reVar = (re) obj;
            if (reVar.mi() == mi() && st(0, reVar, 0, mi())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.byazt.iq.re
    public int hashCode() {
        int i = this.k;
        if (i != 0) {
            return i;
        }
        int length = this.re.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            byte[] bArr = this.re[i2];
            int[] iArr = this.mi;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.k = i3;
        return i3;
    }

    @Override // com.byazt.iq.re
    public String ix() {
        return lg().ix();
    }

    @Override // com.byazt.iq.re
    public re k() {
        return lg().k();
    }

    @Override // com.byazt.iq.re
    public re l() {
        return lg().l();
    }

    @Override // com.byazt.iq.re
    public int mi() {
        return this.mi[this.re.length - 1];
    }

    @Override // com.byazt.iq.re
    public re re() {
        return lg().re();
    }

    @Override // com.byazt.iq.re
    public String st() {
        return lg().st();
    }

    @Override // com.byazt.iq.re
    public String toString() {
        return lg().toString();
    }

    private int ix(int i) {
        int binarySearch = Arrays.binarySearch(this.mi, 0, this.re.length, i + 1);
        return binarySearch >= 0 ? binarySearch : ~binarySearch;
    }

    @Override // com.byazt.iq.re
    public re st(int i, int i2) {
        return lg().st(i, i2);
    }

    @Override // com.byazt.iq.re
    public byte st(int i) {
        jf.st(this.mi[this.re.length - 1], i, 1L);
        int ix = ix(i);
        int i2 = ix == 0 ? 0 : this.mi[ix - 1];
        int[] iArr = this.mi;
        byte[][] bArr = this.re;
        return bArr[ix][(i - i2) + iArr[bArr.length + ix]];
    }

    @Override // com.byazt.iq.re
    public void st(l lVar) {
        int length = this.re.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.mi;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            ek ekVar = new ek(this.re[i], i3, (i3 + i4) - i2, true, false);
            ek ekVar2 = lVar.st;
            if (ekVar2 == null) {
                ekVar.mi = ekVar;
                ekVar.re = ekVar;
                lVar.st = ekVar;
            } else {
                ekVar2.mi.st(ekVar);
            }
            i++;
            i2 = i4;
        }
        lVar.ix += i2;
    }

    @Override // com.byazt.iq.re
    public boolean st(int i, re reVar, int i2, int i3) {
        if (i < 0 || i > mi() - i3) {
            return false;
        }
        int ix = ix(i);
        while (i3 > 0) {
            int i4 = ix == 0 ? 0 : this.mi[ix - 1];
            int min = Math.min(i3, ((this.mi[ix] - i4) + i4) - i);
            int[] iArr = this.mi;
            byte[][] bArr = this.re;
            if (!reVar.st(i2, bArr[ix], (i - i4) + iArr[bArr.length + ix], min)) {
                return false;
            }
            i += min;
            i2 += min;
            i3 -= min;
            ix++;
        }
        return true;
    }

    @Override // com.byazt.iq.re
    public boolean st(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > mi() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int ix = ix(i);
        while (i3 > 0) {
            int i4 = ix == 0 ? 0 : this.mi[ix - 1];
            int min = Math.min(i3, ((this.mi[ix] - i4) + i4) - i);
            int[] iArr = this.mi;
            byte[][] bArr2 = this.re;
            if (!jf.st(bArr2[ix], (i - i4) + iArr[bArr2.length + ix], bArr, i2, min)) {
                return false;
            }
            i += min;
            i2 += min;
            i3 -= min;
            ix++;
        }
        return true;
    }
}
