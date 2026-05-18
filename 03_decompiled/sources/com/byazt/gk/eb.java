package com.byazt.gk;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1488, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class eb extends l {
    public final dm eb;

    public eb(Context context, dm dmVar) {
        super(true, false);
        this.eb = dmVar;
    }

    @Override // com.byazt.gk.l
    public boolean st(JSONObject jSONObject) throws JSONException, SecurityException {
        String st = com.byazt.wax.mi.st(this.eb.eb());
        if (TextUtils.isEmpty(st)) {
            return false;
        }
        jSONObject.put("cdid", st);
        return true;
    }
}
