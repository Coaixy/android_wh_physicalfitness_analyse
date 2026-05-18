package com.byazt.cr;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re extends com.byazt.se.eb<JSONObject, JSONObject> {
    public WeakReference<com.byazt.hv.mp> st;

    public re(com.byazt.hv.mp mpVar) {
        this.st = new WeakReference<>(mpVar);
    }

    public static void st(com.byazt.se.iy iyVar, com.byazt.hv.mp mpVar) {
        iyVar.st("changePlaySpeedRatio", (com.byazt.se.eb<?, ?>) new re(mpVar));
    }

    @Override // com.byazt.se.eb
    @Nullable
    public JSONObject st(@NonNull JSONObject jSONObject, @NonNull com.byazt.se.re reVar) throws Exception {
        WeakReference<com.byazt.hv.mp> weakReference = this.st;
        if (weakReference != null && weakReference.get() != null) {
            float optDouble = (float) jSONObject.optDouble("ratio");
            if (optDouble > 0.0f && optDouble <= 3.0f) {
                this.st.get().st(optDouble);
            }
            return new JSONObject();
        }
        return new JSONObject();
    }
}
