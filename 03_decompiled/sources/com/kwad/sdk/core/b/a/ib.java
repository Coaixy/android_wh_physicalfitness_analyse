package com.kwad.sdk.core.b.a;

import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.kwad.sdk.core.response.model.LiveRewardInfo;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ib implements com.kwad.sdk.core.d<LiveRewardInfo> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(LiveRewardInfo liveRewardInfo, JSONObject jSONObject) {
        a2(liveRewardInfo, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(LiveRewardInfo liveRewardInfo, JSONObject jSONObject) {
        return b2(liveRewardInfo, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(LiveRewardInfo liveRewardInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        liveRewardInfo.rewardTimeSecond = jSONObject.optLong("rewardTimeSecond");
        liveRewardInfo.rewardAmount = jSONObject.optLong("rewardAmount");
        liveRewardInfo.rewardType = jSONObject.optInt(MediationConstant.KEY_REWARD_TYPE);
        liveRewardInfo.rewardVerified = jSONObject.optBoolean("rewardVerified");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(LiveRewardInfo liveRewardInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = liveRewardInfo.rewardTimeSecond;
        if (j != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "rewardTimeSecond", j);
        }
        long j2 = liveRewardInfo.rewardAmount;
        if (j2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "rewardAmount", j2);
        }
        int i = liveRewardInfo.rewardType;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, MediationConstant.KEY_REWARD_TYPE, i);
        }
        boolean z = liveRewardInfo.rewardVerified;
        if (z) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "rewardVerified", z);
        }
        return jSONObject;
    }
}
