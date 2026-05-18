package com.byazt.zx;

import android.util.SparseArray;
import com.byazt.ze.ek;
import com.tencent.smtt.sdk.TbsListener;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1042, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb implements ek, Function {
    public volatile int[] st = new int[1];

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        int intValue = ((Integer) sparseArray.get(0)).intValue();
        if (intValue == 1) {
            return Integer.valueOf(st(((Integer) sparseArray.get(1)).intValue(), ((Integer) sparseArray.get(2)).intValue()));
        }
        if (intValue == 2) {
            setState(((Integer) sparseArray.get(1)).intValue(), ((Integer) sparseArray.get(2)).intValue(), ((Boolean) sparseArray.get(3)).booleanValue());
            return null;
        }
        if (intValue != 3) {
            if (intValue != 4) {
                return null;
            }
            st(((Integer) sparseArray.get(1)).intValue());
            return null;
        }
        return Boolean.valueOf(assertAndSetState(((Integer) sparseArray.get(1)).intValue(), ((Integer) sparseArray.get(2)).intValue(), ((Boolean) sparseArray.get(3)).booleanValue()));
    }

    @Override // com.byazt.ze.ek
    public synchronized boolean assertAndSetState(int i, int i2, boolean z) {
        try {
            if (i >= this.st.length) {
                st(i + 1);
            }
            if (((this.st[i] & i2) == i2) == z) {
                return true;
            }
            if (z) {
                int[] iArr = this.st;
                iArr[i] = i2 | iArr[i];
            } else {
                int[] iArr2 = this.st;
                iArr2[i] = (~i2) & iArr2[i];
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.byazt.ze.ek
    public synchronized void setState(int i, int i2, boolean z) {
        try {
            if (i >= this.st.length) {
                st(i + 1);
            }
            if (z) {
                int[] iArr = this.st;
                iArr[i] = i2 | iArr[i];
            } else {
                int[] iArr2 = this.st;
                iArr2[i] = (~i2) & iArr2[i];
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized int st(int i, int i2) {
        if (i < this.st.length) {
            return this.st[i] & i2;
        }
        st(i + 1);
        return 0;
    }

    public void st(int i) {
        if (i < this.st.length) {
            return;
        }
        int[] iArr = new int[i];
        System.arraycopy(this.st, 0, iArr, 0, this.st.length);
        this.st = iArr;
    }
}
