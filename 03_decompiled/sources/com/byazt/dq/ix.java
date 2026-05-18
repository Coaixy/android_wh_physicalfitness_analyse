package com.byazt.dq;

import android.net.Uri;
import android.text.TextUtils;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 225, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix implements lg {
    @Override // com.byazt.dq.lg
    public Object st(JSONObject jSONObject, Object[] objArr) {
        if (objArr == null || objArr.length <= 0) {
            return null;
        }
        String valueOf = String.valueOf(objArr[0]);
        if (TextUtils.isEmpty(valueOf)) {
            return null;
        }
        return Uri.decode(valueOf);
    }
}
