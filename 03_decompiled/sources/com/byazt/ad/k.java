package com.byazt.ad;

import android.content.Context;
import android.util.SparseArray;
import com.byazt.zx.ATSKeep;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 730, 44})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k implements l {
    public Function st;

    public k(Function function) {
        this.st = function;
    }

    @Override // com.byazt.ad.l
    public void init(Context context, Function function) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, context);
        sparseArray.put(2, function);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.ad.l
    public boolean isPitayaEnvAvailable() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.ad.l
    public boolean isPitayaInitSuccess() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.ad.l
    public void queryPackage(String str, Function function) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        sparseArray.put(1, str);
        sparseArray.put(2, function);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.ad.l
    public void runTask(String str, JSONObject jSONObject, Function function) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        sparseArray.put(1, str);
        sparseArray.put(2, jSONObject);
        sparseArray.put(3, function);
        this.st.apply(sparseArray);
    }
}
