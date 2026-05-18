package com.kwad.sdk.core.b.a;

import com.kwad.sdk.core.response.model.LiveDetailReward;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class hu implements com.kwad.sdk.core.d<LiveDetailReward> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(LiveDetailReward liveDetailReward, JSONObject jSONObject) {
        a2(liveDetailReward, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(LiveDetailReward liveDetailReward, JSONObject jSONObject) {
        return b2(liveDetailReward, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(LiveDetailReward liveDetailReward, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        liveDetailReward.success = jSONObject.optBoolean("success");
        liveDetailReward.countDownSecond = jSONObject.optLong("countDownSecond");
        liveDetailReward.hasRewardTime = jSONObject.optDouble("hasRewardTime");
        liveDetailReward.pageDataKey = jSONObject.optString("pageDataKey");
        if (JSONObject.NULL.toString().equals(liveDetailReward.pageDataKey)) {
            liveDetailReward.pageDataKey = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(LiveDetailReward liveDetailReward, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        boolean z = liveDetailReward.success;
        if (z) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "success", z);
        }
        long j = liveDetailReward.countDownSecond;
        if (j != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "countDownSecond", j);
        }
        double d = liveDetailReward.hasRewardTime;
        if (d != 0.0d) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "hasRewardTime", d);
        }
        String str = liveDetailReward.pageDataKey;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "pageDataKey", liveDetailReward.pageDataKey);
        }
        return jSONObject;
    }
}
