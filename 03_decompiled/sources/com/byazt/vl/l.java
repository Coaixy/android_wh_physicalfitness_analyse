package com.byazt.vl;

import android.util.SparseArray;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 445, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements com.byazt.ze.lg, Function {
    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        int intValue = ((Integer) sparseArray.get(0)).intValue();
        if (intValue == 1) {
            onExceptionEvent((String) sparseArray.get(1), (JSONObject) sparseArray.get(2), (Throwable) sparseArray.get(3));
            return null;
        }
        if (intValue == 2) {
            onStatsEvent((String) sparseArray.get(1), (JSONObject) sparseArray.get(2));
            return null;
        }
        if (intValue == 3) {
            onStatsEvent((String) sparseArray.get(1), (JSONObject) sparseArray.get(2), (JSONObject) sparseArray.get(3));
            return null;
        }
        if (intValue != 4) {
            return null;
        }
        onAppLogMiscEvent((String) sparseArray.get(1), (JSONObject) sparseArray.get(2));
        return null;
    }

    @Override // com.byazt.ze.lg
    public void onAppLogMiscEvent(String str, JSONObject jSONObject) {
        com.byazt.hv.re.st().st(str, jSONObject);
    }

    @Override // com.byazt.ze.lg
    public void onExceptionEvent(String str, JSONObject jSONObject, Throwable th) {
        if (eb.st(str, 1.0d)) {
            ax.st().st(str, jSONObject, th);
        }
    }

    @Override // com.byazt.ze.lg
    public void onStatsEvent(String str, JSONObject jSONObject) {
        ax.st().st(str, jSONObject);
    }

    @Override // com.byazt.ze.lg
    public void onStatsEvent(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        ax.st().st(str, jSONObject, jSONObject2);
    }
}
