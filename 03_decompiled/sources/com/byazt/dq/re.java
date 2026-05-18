package com.byazt.dq;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 225, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re implements lg {
    @Override // com.byazt.dq.lg
    /* renamed from: ix, reason: merged with bridge method [inline-methods] */
    public String st(JSONObject jSONObject, Object[] objArr) {
        if (objArr != null && objArr.length >= 2) {
            String valueOf = String.valueOf(objArr[0]);
            if (TextUtils.isEmpty(valueOf)) {
                return null;
            }
            try {
                JSONObject jSONObject2 = new JSONObject(valueOf);
                String valueOf2 = String.valueOf(objArr[1]);
                if (TextUtils.isEmpty(valueOf2)) {
                    return null;
                }
                Object st = com.byazt.fb.st.st(valueOf2).st(jSONObject2);
                if (!TextUtils.isEmpty(String.valueOf(st))) {
                    return String.valueOf(st);
                }
                if (objArr.length >= 3) {
                    return String.valueOf(objArr[2]);
                }
                return null;
            } catch (JSONException e) {
                com.byazt.hd.ax.st(e);
            }
        }
        return null;
    }
}
