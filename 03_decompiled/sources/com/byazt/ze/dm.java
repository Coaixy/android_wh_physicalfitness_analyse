package com.byazt.ze;

import android.util.SparseArray;
import com.byazt.zx.ATSKeep;
import com.tencent.smtt.sdk.TbsListener;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1709, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm implements mi {
    public Function st;

    public dm(Function function) {
        this.st = function;
    }

    @Override // com.byazt.ze.mi
    public byte[] encrypt(byte[] bArr, int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        sparseArray.put(1, bArr);
        sparseArray.put(2, Integer.valueOf(i));
        return (byte[]) this.st.apply(sparseArray);
    }

    public String getDid() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return (String) this.st.apply(sparseArray);
    }

    public String getOAID() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return (String) this.st.apply(sparseArray);
    }
}
