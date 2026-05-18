package com.byazt.dv;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.byazt.lr.l;
import com.byazt.pvb.e;
import com.byazt.svo.UGFrameLayout;
import com.igexin.assist.sdk.AssistPushConsts;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1594, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st extends com.byazt.mmx.st {
    public st(Context context) {
        super(context);
    }

    @Override // com.byazt.mmx.st, com.byazt.lr.st, com.byazt.lr.l
    public void ix() {
        super.ix();
    }

    @Override // com.byazt.lr.l
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public UGFrameLayout st() {
        UGFrameLayout uGFrameLayout = new UGFrameLayout(this.ix);
        uGFrameLayout.st(this);
        return uGFrameLayout;
    }

    public void st(long j, long j2) {
        e eVar;
        JSONObject l;
        if (!st(12) || (eVar = this.yi.get(12)) == null || (l = eVar.l()) == null) {
            return;
        }
        l.optString("type");
        JSONArray optJSONArray = l.optJSONArray(AssistPushConsts.MSG_TYPE_ACTIONS);
        if (optJSONArray == null || optJSONArray.length() <= 0) {
            return;
        }
        for (int i = 0; i < optJSONArray.length(); i++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                String optString = optJSONObject.optString("type");
                int optInt = optJSONObject.optInt(NotificationCompat.CATEGORY_PROGRESS) * 1000;
                if (optInt > j2) {
                    optInt = (int) j2;
                }
                if (j == optInt && TextUtils.equals(optString, "onShow")) {
                    l ix = ix(this);
                    String optString2 = optJSONObject.optString("nodeId");
                    if (ix != null) {
                        ix.k(optString2).ix(0);
                    }
                }
            }
        }
    }
}
