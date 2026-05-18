package com.byazt.ze;

import android.util.SparseArray;
import com.byazt.ze.st;
import com.byazt.zx.ATSKeep;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1709, 18})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements st.ix, Function {
    public st.ix ix;
    public Function st;

    public l(st.ix ixVar) {
        this.ix = ixVar;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        int intValue = ((Integer) sparseArray.get(0)).intValue();
        if (intValue == 1) {
            this.ix.setCryptInitStatus(((Long) sparseArray.get(1)).longValue(), ((Boolean) sparseArray.get(2)).booleanValue());
            return null;
        }
        if (intValue != 2) {
            if (intValue != 3) {
                return null;
            }
            return Long.valueOf(this.ix.getArmorFlags());
        }
        this.ix.reportSoftDecData((String) sparseArray.get(1), (JSONObject) sparseArray.get(2));
        return null;
    }

    @Override // com.byazt.ze.st.ix
    public long getArmorFlags() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return ((Long) this.st.apply(sparseArray)).longValue();
    }

    @Override // com.byazt.ze.st.ix
    public void reportSoftDecData(String str, JSONObject jSONObject) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, str);
        sparseArray.put(2, jSONObject);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.ze.st.ix
    public void setCryptInitStatus(long j, boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, Long.valueOf(j));
        sparseArray.put(3, Boolean.valueOf(z));
        this.st.apply(sparseArray);
    }

    public l(Function function) {
        this.st = function;
    }
}
