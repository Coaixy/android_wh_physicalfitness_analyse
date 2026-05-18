package com.byazt.ze;

import android.util.SparseArray;
import com.byazt.ze.st;
import com.byazt.zx.ATSKeep;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1709, 13})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements st.InterfaceC0328st, Function {
    public st.InterfaceC0328st ix;
    public Function st;

    public ix(st.InterfaceC0328st interfaceC0328st) {
        this.ix = interfaceC0328st;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        if (((Integer) sparseArray.get(0)).intValue() != 1) {
            return null;
        }
        this.ix.reportSensorData((JSONObject) sparseArray.get(1));
        return null;
    }

    @Override // com.byazt.ze.st.InterfaceC0328st
    public void reportSensorData(JSONObject jSONObject) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, jSONObject);
        this.st.apply(sparseArray);
    }

    public ix(Function function) {
        this.st = function;
    }
}
