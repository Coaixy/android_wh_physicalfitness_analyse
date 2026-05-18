package com.byazt.ze;

import android.util.SparseArray;
import com.byazt.zx.ATSKeep;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1709, 104})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m implements lg {
    public Function st;

    public m(Function function) {
        this.st = function;
    }

    @Override // com.byazt.ze.lg
    public void onAppLogMiscEvent(String str, JSONObject jSONObject) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        sparseArray.put(1, str);
        sparseArray.put(2, jSONObject);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.ze.lg
    public void onExceptionEvent(String str, JSONObject jSONObject, Throwable th) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, str);
        sparseArray.put(2, jSONObject);
        sparseArray.put(3, th);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.ze.lg
    public void onStatsEvent(String str, JSONObject jSONObject) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, str);
        sparseArray.put(2, jSONObject);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.ze.lg
    public void onStatsEvent(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        sparseArray.put(1, str);
        sparseArray.put(2, jSONObject);
        sparseArray.put(3, jSONObject2);
        this.st.apply(sparseArray);
    }
}
