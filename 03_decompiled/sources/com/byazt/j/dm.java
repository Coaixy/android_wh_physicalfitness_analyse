package com.byazt.j;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 172, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class dm {
    public SharedPreferences st;

    public dm(Context context) {
        this.st = com.byazt.nt.ix.ix(context, "npth", 0);
    }

    public void st(String str) {
        this.st.edit().putString("device_id", str).apply();
    }

    public String st() {
        String eb = com.byazt.ku.dm.st().eb();
        return (TextUtils.isEmpty(eb) || "0".equals(eb)) ? this.st.getString("device_id", "0") : eb;
    }
}
